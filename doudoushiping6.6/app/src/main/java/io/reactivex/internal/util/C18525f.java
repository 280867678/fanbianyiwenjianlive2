package io.reactivex.internal.util;

import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.ProtocolViolationException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.util.f */
/* loaded from: classes.dex */
public final class C18525f {
    private C18525f() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: a */
    public static boolean m16568a(AbstractC17789b bVar, AbstractC17789b bVar2, Class<?> cls) {
        C17871a.m16931a(bVar2, "next is null");
        if (bVar == null) {
            return true;
        }
        bVar2.dispose();
        if (bVar == DisposableHelper.DISPOSED) {
            return false;
        }
        m16567a(cls);
        return false;
    }

    /* renamed from: a */
    public static boolean m16565a(AtomicReference<AbstractC17789b> atomicReference, AbstractC17789b bVar, Class<?> cls) {
        C17871a.m16931a(bVar, "next is null");
        if (atomicReference.compareAndSet(null, bVar)) {
            return true;
        }
        bVar.dispose();
        if (atomicReference.get() == DisposableHelper.DISPOSED) {
            return false;
        }
        m16567a(cls);
        return false;
    }

    /* renamed from: a */
    public static boolean m16563a(AbstractC20361d dVar, AbstractC20361d dVar2, Class<?> cls) {
        C17871a.m16931a(dVar2, "next is null");
        if (dVar == null) {
            return true;
        }
        dVar2.cancel();
        if (dVar == SubscriptionHelper.CANCELLED) {
            return false;
        }
        m16567a(cls);
        return false;
    }

    /* renamed from: a */
    public static boolean m16564a(AtomicReference<AbstractC20361d> atomicReference, AbstractC20361d dVar, Class<?> cls) {
        C17871a.m16931a(dVar, "next is null");
        if (atomicReference.compareAndSet(null, dVar)) {
            return true;
        }
        dVar.cancel();
        if (atomicReference.get() == SubscriptionHelper.CANCELLED) {
            return false;
        }
        m16567a(cls);
        return false;
    }

    /* renamed from: a */
    public static String m16566a(String str) {
        return "It is not allowed to subscribe with a(n) " + str + " multiple times. Please create a fresh instance of " + str + " and subscribe that to the target source instead.";
    }

    /* renamed from: a */
    public static void m16567a(Class<?> cls) {
        C17793a.m17090a(new ProtocolViolationException(m16566a(cls.getName())));
    }
}
