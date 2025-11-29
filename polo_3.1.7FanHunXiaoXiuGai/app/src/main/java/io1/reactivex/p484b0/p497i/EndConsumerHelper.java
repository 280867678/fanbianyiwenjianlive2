package io1.reactivex.p484b0.p497i;

import io.reactivex.exceptions.ProtocolViolationException;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import io1.reactivex.p484b0.p486b.ObjectHelper;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.disposables.Disposable;

/* renamed from: f.a.b0.i.c */
/* loaded from: classes2.dex */
public final class EndConsumerHelper {
    /* renamed from: a */
    public static boolean m625a(Disposable bVar, Disposable bVar2, Class<?> cls) {
        ObjectHelper.m694a(bVar2, "next is null");
        if (bVar == null) {
            return true;
        }
        bVar2.dispose();
        if (bVar == DisposableHelper.DISPOSED) {
            return false;
        }
        m624a(cls);
        return false;
    }

    /* renamed from: a */
    public static boolean m622a(AtomicReference<Disposable> atomicReference, Disposable bVar, Class<?> cls) {
        ObjectHelper.m694a(bVar, "next is null");
        if (atomicReference.compareAndSet(null, bVar)) {
            return true;
        }
        bVar.dispose();
        if (atomicReference.get() == DisposableHelper.DISPOSED) {
            return false;
        }
        m624a(cls);
        return false;
    }

    /* renamed from: a */
    public static String m623a(String str) {
        return "It is not allowed to subscribe with a(n) " + str + " multiple times. Please create a fresh instance of " + str + " and subscribe that to the target source instead.";
    }

    /* renamed from: a */
    public static void m624a(Class<?> cls) {
        RxJavaPlugins.m586b(new ProtocolViolationException(m623a(cls.getName())));
    }
}
