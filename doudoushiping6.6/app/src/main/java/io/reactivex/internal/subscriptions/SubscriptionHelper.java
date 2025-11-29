package io.reactivex.internal.subscriptions;

import io.reactivex.exceptions.ProtocolViolationException;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.util.C18521b;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20361d;

/* loaded from: classes.dex */
public enum SubscriptionHelper implements AbstractC20361d {
    CANCELLED;

    @Override // org.p551b.AbstractC20361d
    public void cancel() {
    }

    @Override // org.p551b.AbstractC20361d
    public void request(long j) {
    }

    public static boolean validate(AbstractC20361d dVar, AbstractC20361d dVar2) {
        if (dVar2 == null) {
            C17793a.m17090a(new NullPointerException("next is null"));
            return false;
        } else if (dVar == null) {
            return true;
        } else {
            dVar2.cancel();
            reportSubscriptionSet();
            return false;
        }
    }

    public static void reportSubscriptionSet() {
        C17793a.m17090a(new ProtocolViolationException("Subscription already set!"));
    }

    public static boolean validate(long j) {
        if (j > 0) {
            return true;
        }
        C17793a.m17090a(new IllegalArgumentException("n > 0 required but it was " + j));
        return false;
    }

    public static void reportMoreProduced(long j) {
        C17793a.m17090a(new ProtocolViolationException("More produced than requested: " + j));
    }

    public static boolean isCancelled(AbstractC20361d dVar) {
        return dVar == CANCELLED;
    }

    public static boolean set(AtomicReference<AbstractC20361d> atomicReference, AbstractC20361d dVar) {
        AbstractC20361d dVar2;
        do {
            dVar2 = atomicReference.get();
            if (dVar2 == CANCELLED) {
                if (dVar == null) {
                    return false;
                }
                dVar.cancel();
                return false;
            }
        } while (!atomicReference.compareAndSet(dVar2, dVar));
        if (dVar2 == null) {
            return true;
        }
        dVar2.cancel();
        return true;
    }

    public static boolean setOnce(AtomicReference<AbstractC20361d> atomicReference, AbstractC20361d dVar) {
        C17871a.m16931a(dVar, "s is null");
        if (atomicReference.compareAndSet(null, dVar)) {
            return true;
        }
        dVar.cancel();
        if (atomicReference.get() == CANCELLED) {
            return false;
        }
        reportSubscriptionSet();
        return false;
    }

    public static boolean replace(AtomicReference<AbstractC20361d> atomicReference, AbstractC20361d dVar) {
        AbstractC20361d dVar2;
        do {
            dVar2 = atomicReference.get();
            if (dVar2 == CANCELLED) {
                if (dVar == null) {
                    return false;
                }
                dVar.cancel();
                return false;
            }
        } while (!atomicReference.compareAndSet(dVar2, dVar));
        return true;
    }

    public static boolean cancel(AtomicReference<AbstractC20361d> atomicReference) {
        AbstractC20361d andSet;
        AbstractC20361d dVar = atomicReference.get();
        SubscriptionHelper subscriptionHelper = CANCELLED;
        if (dVar == subscriptionHelper || (andSet = atomicReference.getAndSet(subscriptionHelper)) == CANCELLED) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.cancel();
        return true;
    }

    public static boolean deferredSetOnce(AtomicReference<AbstractC20361d> atomicReference, AtomicLong atomicLong, AbstractC20361d dVar) {
        if (!setOnce(atomicReference, dVar)) {
            return false;
        }
        long andSet = atomicLong.getAndSet(0L);
        if (andSet == 0) {
            return true;
        }
        dVar.request(andSet);
        return true;
    }

    public static void deferredRequest(AtomicReference<AbstractC20361d> atomicReference, AtomicLong atomicLong, long j) {
        AbstractC20361d dVar = atomicReference.get();
        if (dVar != null) {
            dVar.request(j);
        } else if (validate(j)) {
            C18521b.m16577a(atomicLong, j);
            AbstractC20361d dVar2 = atomicReference.get();
            if (dVar2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    dVar2.request(andSet);
                }
            }
        }
    }

    public static boolean setOnce(AtomicReference<AbstractC20361d> atomicReference, AbstractC20361d dVar, long j) {
        if (!setOnce(atomicReference, dVar)) {
            return false;
        }
        dVar.request(j);
        return true;
    }
}
