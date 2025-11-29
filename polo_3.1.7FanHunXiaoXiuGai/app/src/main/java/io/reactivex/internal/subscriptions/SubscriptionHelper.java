package io.reactivex.internal.subscriptions;

import io.reactivex.exceptions.ProtocolViolationException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import io1.reactivex.p484b0.p486b.ObjectHelper;
import io1.reactivex.p484b0.p497i.BackpressureHelper;
import io1.reactivex.plugins.RxJavaPlugins;
import org1.p534b.AbstractC6273c;

/* loaded from: classes2.dex */
public enum SubscriptionHelper implements AbstractC6273c {
    CANCELLED;

    public static boolean cancel(AtomicReference<AbstractC6273c> atomicReference) {
        AbstractC6273c andSet;
        AbstractC6273c cVar = atomicReference.get();
        SubscriptionHelper subscriptionHelper = CANCELLED;
        if (cVar == subscriptionHelper || (andSet = atomicReference.getAndSet(subscriptionHelper)) == CANCELLED) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.cancel();
        return true;
    }

    public static void deferredRequest(AtomicReference<AbstractC6273c> atomicReference, AtomicLong atomicLong, long j) {
        AbstractC6273c cVar = atomicReference.get();
        if (cVar != null) {
            cVar.request(j);
        } else if (validate(j)) {
            BackpressureHelper.m627a(atomicLong, j);
            AbstractC6273c cVar2 = atomicReference.get();
            if (cVar2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    cVar2.request(andSet);
                }
            }
        }
    }

    public static boolean deferredSetOnce(AtomicReference<AbstractC6273c> atomicReference, AtomicLong atomicLong, AbstractC6273c cVar) {
        if (!setOnce(atomicReference, cVar)) {
            return false;
        }
        long andSet = atomicLong.getAndSet(0L);
        if (andSet == 0) {
            return true;
        }
        cVar.request(andSet);
        return true;
    }

    public static boolean replace(AtomicReference<AbstractC6273c> atomicReference, AbstractC6273c cVar) {
        AbstractC6273c cVar2;
        do {
            cVar2 = atomicReference.get();
            if (cVar2 == CANCELLED) {
                if (cVar == null) {
                    return false;
                }
                cVar.cancel();
                return false;
            }
        } while (!atomicReference.compareAndSet(cVar2, cVar));
        return true;
    }

    public static void reportMoreProduced(long j) {
        RxJavaPlugins.m586b(new ProtocolViolationException("More produced than requested: " + j));
    }

    public static void reportSubscriptionSet() {
        RxJavaPlugins.m586b(new ProtocolViolationException("Subscription already set!"));
    }

    public static boolean set(AtomicReference<AbstractC6273c> atomicReference, AbstractC6273c cVar) {
        AbstractC6273c cVar2;
        do {
            cVar2 = atomicReference.get();
            if (cVar2 == CANCELLED) {
                if (cVar == null) {
                    return false;
                }
                cVar.cancel();
                return false;
            }
        } while (!atomicReference.compareAndSet(cVar2, cVar));
        if (cVar2 == null) {
            return true;
        }
        cVar2.cancel();
        return true;
    }

    public static boolean setOnce(AtomicReference<AbstractC6273c> atomicReference, AbstractC6273c cVar) {
        ObjectHelper.m694a(cVar, "s is null");
        if (atomicReference.compareAndSet(null, cVar)) {
            return true;
        }
        cVar.cancel();
        if (atomicReference.get() == CANCELLED) {
            return false;
        }
        reportSubscriptionSet();
        return false;
    }

    public static boolean validate(AbstractC6273c cVar, AbstractC6273c cVar2) {
        if (cVar2 == null) {
            RxJavaPlugins.m586b(new NullPointerException("next is null"));
            return false;
        } else if (cVar == null) {
            return true;
        } else {
            cVar2.cancel();
            reportSubscriptionSet();
            return false;
        }
    }

    @Override // p522h.p534b.AbstractC6273c
    public void cancel() {
    }

    @Override // p522h.p534b.AbstractC6273c
    public void request(long j) {
    }

    public static boolean validate(long j) {
        if (j > 0) {
            return true;
        }
        RxJavaPlugins.m586b(new IllegalArgumentException("n > 0 required but it was " + j));
        return false;
    }

    public static boolean setOnce(AtomicReference<AbstractC6273c> atomicReference, AbstractC6273c cVar, long j) {
        if (!setOnce(atomicReference, cVar)) {
            return false;
        }
        cVar.request(j);
        return true;
    }
}
