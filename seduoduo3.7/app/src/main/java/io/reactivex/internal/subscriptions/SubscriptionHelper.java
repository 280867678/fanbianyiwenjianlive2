package io.reactivex.internal.subscriptions;

import io.reactivex.exceptions.ProtocolViolationException;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public enum SubscriptionHelper implements Subscription {
    CANCELLED;

    /* renamed from: a */
    public static boolean m4704a(Subscription subscription, Subscription subscription2) {
        if (subscription2 == null) {
            RxJavaPlugins.m4582b(new NullPointerException("next is null"));
            return false;
        } else if (subscription == null) {
            return true;
        } else {
            subscription2.cancel();
            m4702c();
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m4703b(long j) {
        if (j > 0) {
            return true;
        }
        RxJavaPlugins.m4582b(new IllegalArgumentException("n > 0 required but it was " + j));
        return false;
    }

    /* renamed from: c */
    public static void m4702c() {
        RxJavaPlugins.m4582b(new ProtocolViolationException("Subscription already set!"));
    }

    @Override // org.reactivestreams.Subscription
    /* renamed from: c */
    public void mo287c(long j) {
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
    }

    /* renamed from: a */
    public static void m4710a(long j) {
        RxJavaPlugins.m4582b(new ProtocolViolationException("More produced than requested: " + j));
    }

    /* renamed from: a */
    public static boolean m4706a(AtomicReference<Subscription> atomicReference, Subscription subscription) {
        ObjectHelper.m5573a(subscription, "s is null");
        if (atomicReference.compareAndSet(null, subscription)) {
            return true;
        }
        subscription.cancel();
        if (atomicReference.get() == CANCELLED) {
            return false;
        }
        m4702c();
        return false;
    }

    /* renamed from: a */
    public static boolean m4709a(AtomicReference<Subscription> atomicReference) {
        Subscription andSet;
        Subscription subscription = atomicReference.get();
        SubscriptionHelper subscriptionHelper = CANCELLED;
        if (subscription == subscriptionHelper || (andSet = atomicReference.getAndSet(subscriptionHelper)) == CANCELLED) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.cancel();
        return true;
    }

    /* renamed from: a */
    public static boolean m4707a(AtomicReference<Subscription> atomicReference, AtomicLong atomicLong, Subscription subscription) {
        if (!m4706a(atomicReference, subscription)) {
            return false;
        }
        long andSet = atomicLong.getAndSet(0L);
        if (andSet == 0) {
            return true;
        }
        subscription.mo287c(andSet);
        return true;
    }

    /* renamed from: a */
    public static void m4708a(AtomicReference<Subscription> atomicReference, AtomicLong atomicLong, long j) {
        Subscription subscription = atomicReference.get();
        if (subscription != null) {
            subscription.mo287c(j);
        } else if (m4703b(j)) {
            BackpressureHelper.m4693a(atomicLong, j);
            Subscription subscription2 = atomicReference.get();
            if (subscription2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    subscription2.mo287c(andSet);
                }
            }
        }
    }

    /* renamed from: a */
    public static boolean m4705a(AtomicReference<Subscription> atomicReference, Subscription subscription, long j) {
        if (!m4706a(atomicReference, subscription)) {
            return false;
        }
        subscription.mo287c(j);
        return true;
    }
}
