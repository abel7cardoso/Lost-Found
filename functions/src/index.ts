
import {setGlobalOptions} from "firebase-functions";
import {onDocumentWritten} from "firebase-functions/v2/firestore";
import {initializeApp} from "firebase-admin/app";
import {getFirestore, FieldValue} from "firebase-admin/firestore";

initializeApp();

const db = getFirestore();

setGlobalOptions({maxInstances: 10});

const COLLECTION = "items";
const DAY_MS = 24 * 60 * 60 * 1000;

export const validateItem = onDocumentWritten(
  `${COLLECTION}/{itemId}`,
  async (event) => {
    const after = event.data?.after;

    if (!after?.exists) return;

    const item = after.data();

    if (!item || item.status !== "pending") return;

    const ownerId = item.ownerId;
    const title = String(item.title ?? "").trim().toLowerCase();
    const itemId = after.id;

    if (!ownerId || !title) return;

    const createdAt = item.createdAt?.toMillis?.() ?? Date.now();

    const snapshot = await db.collection(COLLECTION)
      .where("ownerId", "==", ownerId)
      .get();

    const duplicates = snapshot.docs
      .filter((doc) => {
        if (doc.id === itemId) return false;

        const other = doc.data();
        const otherTitle = String(other.title ?? "").trim().toLowerCase();
        const otherTime = other.createdAt?.toMillis?.() ?? 0;

        return (
          otherTitle === title &&
          ["pending", "confirmed"].includes(other.status) &&
          Math.abs(createdAt - otherTime) <= DAY_MS
        );
      })
      .sort((a, b) => {
        const aTime = a.data().createdAt?.toMillis?.() ?? 0;
        const bTime = b.data().createdAt?.toMillis?.() ?? 0;

        return aTime - bTime || a.id.localeCompare(b.id);
      });

    const currentIsDuplicate = duplicates.some(() => {
      const first = duplicates[0];

      return first && (
        first.id !== itemId &&
        (
          (first.data().createdAt?.toMillis?.() ?? 0) < createdAt ||
          (
            (first.data().createdAt?.toMillis?.() ?? 0) === createdAt &&
            first.id.localeCompare(itemId) < 0
          )
        )
      );
    });

    const reject = currentIsDuplicate;

    await after.ref.update({
      status: reject ? "rejected" : "confirmed",
      rejectReason: reject ?
        "You have already posted an item with this title within 24 hours." :
        FieldValue.delete(),
      updatedAt: FieldValue.serverTimestamp(),
    });

    console.log(
      `Item ${itemId}: ${reject ? "rejected" : "confirmed"}`
    );
  }
);
