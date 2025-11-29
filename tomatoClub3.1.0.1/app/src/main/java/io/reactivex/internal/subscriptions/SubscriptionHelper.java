package io.reactivex.internal.subscriptions;

import io.reactivex.exceptions.ProtocolViolationException;
import io.reactivex.internal.functions.a;
import io.reactivex.internal.util.b;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public enum SubscriptionHelper implements tw {
    CANCELLED;

    public static boolean cancel(AtomicReference<tw> atomicReference) {
        tw andSet;
        tw twVar = atomicReference.get();
        SubscriptionHelper subscriptionHelper = CANCELLED;
        if (twVar == subscriptionHelper || (andSet = atomicReference.getAndSet(subscriptionHelper)) == CANCELLED) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.cancel();
        return true;
    }

    public static void deferredRequest(AtomicReference<tw> atomicReference, AtomicLong atomicLong, long j) {
        tw twVar = atomicReference.get();
        if (twVar != null) {
            twVar.request(j);
        } else if (validate(j)) {
            b.a(atomicLong, j);
            tw twVar2 = atomicReference.get();
            if (twVar2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    twVar2.request(andSet);
                }
            }
        }
    }

    public static boolean deferredSetOnce(AtomicReference<tw> atomicReference, AtomicLong atomicLong, tw twVar) {
        if (!setOnce(atomicReference, twVar)) {
            return false;
        }
        long andSet = atomicLong.getAndSet(0L);
        if (andSet == 0) {
            return true;
        }
        twVar.request(andSet);
        return true;
    }

    public static boolean isCancelled(tw twVar) {
        return twVar == CANCELLED;
    }

    public static boolean replace(AtomicReference<tw> atomicReference, tw twVar) {
        tw twVar2;
        do {
            twVar2 = atomicReference.get();
            if (twVar2 == CANCELLED) {
                if (twVar == null) {
                    return false;
                }
                twVar.cancel();
                return false;
            }
        } while (!atomicReference.compareAndSet(twVar2, twVar));
        return true;
    }

    public static void reportMoreProduced(long j) {
        ht.b(new ProtocolViolationException("More produced than requested: " + j));
    }

    public static void reportSubscriptionSet() {
        ht.b(new ProtocolViolationException("Subscription already set!"));
    }

    public static boolean set(AtomicReference<tw> atomicReference, tw twVar) {
        tw twVar2;
        do {
            twVar2 = atomicReference.get();
            if (twVar2 == CANCELLED) {
                if (twVar == null) {
                    return false;
                }
                twVar.cancel();
                return false;
            }
        } while (!atomicReference.compareAndSet(twVar2, twVar));
        if (twVar2 == null) {
            return true;
        }
        twVar2.cancel();
        return true;
    }

    public static boolean setOnce(AtomicReference<tw> atomicReference, tw twVar) {
        a.a(twVar, "s is null");
        if (atomicReference.compareAndSet(null, twVar)) {
            return true;
        }
        twVar.cancel();
        if (atomicReference.get() == CANCELLED) {
            return false;
        }
        reportSubscriptionSet();
        return false;
    }

    public static boolean validate(tw twVar, tw twVar2) {
        if (twVar2 == null) {
            ht.b(new NullPointerException("next is null"));
            return false;
        } else if (twVar == null) {
            return true;
        } else {
            twVar2.cancel();
            reportSubscriptionSet();
            return false;
        }
    }

    @Override // defpackage.tw
    public void cancel() {
    }

    @Override // defpackage.tw
    public void request(long j) {
    }

    public static boolean validate(long j) {
        if (j > 0) {
            return true;
        }
        ht.b(new IllegalArgumentException("n > 0 required but it was " + j));
        return false;
    }

    public static boolean setOnce(AtomicReference<tw> atomicReference, tw twVar, long j) {
        if (!setOnce(atomicReference, twVar)) {
            return false;
        }
        twVar.request(j);
        return true;
    }
}
