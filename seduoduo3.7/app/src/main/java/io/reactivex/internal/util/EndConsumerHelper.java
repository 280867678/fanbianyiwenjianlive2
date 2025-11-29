package io.reactivex.internal.util;

import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.ProtocolViolationException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class EndConsumerHelper {
    public EndConsumerHelper() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: a */
    public static boolean m4683a(Disposable disposable, Disposable disposable2, Class<?> cls) {
        ObjectHelper.m5573a(disposable2, "next is null");
        if (disposable == null) {
            return true;
        }
        disposable2.mo124a();
        if (disposable == DisposableHelper.DISPOSED) {
            return false;
        }
        m4682a(cls);
        return false;
    }

    /* renamed from: a */
    public static boolean m4680a(AtomicReference<Disposable> atomicReference, Disposable disposable, Class<?> cls) {
        ObjectHelper.m5573a(disposable, "next is null");
        if (atomicReference.compareAndSet(null, disposable)) {
            return true;
        }
        disposable.mo124a();
        if (atomicReference.get() == DisposableHelper.DISPOSED) {
            return false;
        }
        m4682a(cls);
        return false;
    }

    /* renamed from: a */
    public static boolean m4678a(Subscription subscription, Subscription subscription2, Class<?> cls) {
        ObjectHelper.m5573a(subscription2, "next is null");
        if (subscription == null) {
            return true;
        }
        subscription2.cancel();
        if (subscription == SubscriptionHelper.CANCELLED) {
            return false;
        }
        m4682a(cls);
        return false;
    }

    /* renamed from: a */
    public static boolean m4679a(AtomicReference<Subscription> atomicReference, Subscription subscription, Class<?> cls) {
        ObjectHelper.m5573a(subscription, "next is null");
        if (atomicReference.compareAndSet(null, subscription)) {
            return true;
        }
        subscription.cancel();
        if (atomicReference.get() == SubscriptionHelper.CANCELLED) {
            return false;
        }
        m4682a(cls);
        return false;
    }

    /* renamed from: a */
    public static String m4681a(String str) {
        return "It is not allowed to subscribe with a(n) " + str + " multiple times. Please create a fresh instance of " + str + " and subscribe that to the target source instead.";
    }

    /* renamed from: a */
    public static void m4682a(Class<?> cls) {
        RxJavaPlugins.m4582b(new ProtocolViolationException(m4681a(cls.getName())));
    }
}
