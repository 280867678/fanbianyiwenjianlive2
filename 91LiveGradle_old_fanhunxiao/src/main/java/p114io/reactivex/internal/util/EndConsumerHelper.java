package p114io.reactivex.internal.util;

import java.util.concurrent.atomic.AtomicReference;
import p114io.reactivex.disposables.Disposable;
import p114io.reactivex.exceptions.ProtocolViolationException;
import p114io.reactivex.internal.disposables.DisposableHelper;
import p114io.reactivex.internal.functions.ObjectHelper;
import p114io.reactivex.plugins.RxJavaPlugins;

/* renamed from: io.reactivex.internal.util.EndConsumerHelper */
public final class EndConsumerHelper {
    public static boolean validate(Disposable disposable, Disposable disposable2, Class<?> cls) {
        ObjectHelper.requireNonNull(disposable2, "next is null");
        if (disposable == null) {
            return true;
        }
        disposable2.dispose();
        if (disposable == DisposableHelper.DISPOSED) {
            return false;
        }
        reportDoubleSubscription(cls);
        return false;
    }

    public static boolean setOnce(AtomicReference<Disposable> atomicReference, Disposable disposable, Class<?> cls) {
        ObjectHelper.requireNonNull(disposable, "next is null");
        if (atomicReference.compareAndSet(null, disposable)) {
            return true;
        }
        disposable.dispose();
        if (atomicReference.get() == DisposableHelper.DISPOSED) {
            return false;
        }
        reportDoubleSubscription(cls);
        return false;
    }

    public static String composeMessage(String str) {
        return "It is not allowed to subscribe with a(n) " + str + " multiple times. Please create a fresh instance of " + str + " and subscribe that to the target source instead.";
    }

    public static void reportDoubleSubscription(Class<?> cls) {
        RxJavaPlugins.onError(new ProtocolViolationException(composeMessage(cls.getName())));
    }
}
