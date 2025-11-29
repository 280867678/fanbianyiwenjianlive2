package p392d.p393a.p400r.p401a;

import java.util.concurrent.atomic.AtomicReference;
import p392d.p393a.p397o.AbstractC6928b;
import p392d.p393a.p398p.C6939d;
import p392d.p393a.p400r.p402b.C6968b;
import p392d.p393a.p413t.C7061a;

/* renamed from: d.a.r.a.b */
/* loaded from: classes2.dex */
public enum EnumC6949b implements AbstractC6928b {
    DISPOSED;

    public static boolean dispose(AtomicReference<AbstractC6928b> atomicReference) {
        AbstractC6928b andSet;
        AbstractC6928b abstractC6928b = atomicReference.get();
        EnumC6949b enumC6949b = DISPOSED;
        if (abstractC6928b == enumC6949b || (andSet = atomicReference.getAndSet(enumC6949b)) == enumC6949b) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.dispose();
        return true;
    }

    public static boolean isDisposed(AbstractC6928b abstractC6928b) {
        return abstractC6928b == DISPOSED;
    }

    public static boolean replace(AtomicReference<AbstractC6928b> atomicReference, AbstractC6928b abstractC6928b) {
        AbstractC6928b abstractC6928b2;
        do {
            abstractC6928b2 = atomicReference.get();
            if (abstractC6928b2 == DISPOSED) {
                if (abstractC6928b == null) {
                    return false;
                }
                abstractC6928b.dispose();
                return false;
            }
        } while (!atomicReference.compareAndSet(abstractC6928b2, abstractC6928b));
        return true;
    }

    public static void reportDisposableSet() {
        C7061a.m2274p(new C6939d("Disposable already set!"));
    }

    public static boolean set(AtomicReference<AbstractC6928b> atomicReference, AbstractC6928b abstractC6928b) {
        AbstractC6928b abstractC6928b2;
        do {
            abstractC6928b2 = atomicReference.get();
            if (abstractC6928b2 == DISPOSED) {
                if (abstractC6928b == null) {
                    return false;
                }
                abstractC6928b.dispose();
                return false;
            }
        } while (!atomicReference.compareAndSet(abstractC6928b2, abstractC6928b));
        if (abstractC6928b2 != null) {
            abstractC6928b2.dispose();
            return true;
        }
        return true;
    }

    public static boolean setOnce(AtomicReference<AbstractC6928b> atomicReference, AbstractC6928b abstractC6928b) {
        C6968b.m2399d(abstractC6928b, "d is null");
        if (!atomicReference.compareAndSet(null, abstractC6928b)) {
            abstractC6928b.dispose();
            if (atomicReference.get() == DISPOSED) {
                return false;
            }
            reportDisposableSet();
            return false;
        }
        return true;
    }

    public static boolean trySet(AtomicReference<AbstractC6928b> atomicReference, AbstractC6928b abstractC6928b) {
        if (!atomicReference.compareAndSet(null, abstractC6928b)) {
            if (atomicReference.get() != DISPOSED) {
                return false;
            }
            abstractC6928b.dispose();
            return false;
        }
        return true;
    }

    public static boolean validate(AbstractC6928b abstractC6928b, AbstractC6928b abstractC6928b2) {
        if (abstractC6928b2 == null) {
            C7061a.m2274p(new NullPointerException("next is null"));
            return false;
        } else if (abstractC6928b == null) {
            return true;
        } else {
            abstractC6928b2.dispose();
            reportDisposableSet();
            return false;
        }
    }

    @Override // p392d.p393a.p397o.AbstractC6928b
    public void dispose() {
    }

    public boolean isDisposed() {
        return true;
    }
}
