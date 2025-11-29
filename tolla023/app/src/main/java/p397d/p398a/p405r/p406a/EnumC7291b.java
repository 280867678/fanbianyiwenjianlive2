package p397d.p398a.p405r.p406a;

import java.util.concurrent.atomic.AtomicReference;
import p397d.p398a.p402o.AbstractC7270b;
import p397d.p398a.p403p.C7281d;
import p397d.p398a.p405r.p407b.C7310b;
import p397d.p398a.p418t.C7403a;

/* renamed from: d.a.r.a.b */
/* loaded from: classes2.dex */
public enum EnumC7291b implements AbstractC7270b {
    DISPOSED;

    public static boolean dispose(AtomicReference<AbstractC7270b> atomicReference) {
        AbstractC7270b andSet;
        AbstractC7270b abstractC7270b = atomicReference.get();
        EnumC7291b enumC7291b = DISPOSED;
        if (abstractC7270b == enumC7291b || (andSet = atomicReference.getAndSet(enumC7291b)) == enumC7291b) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.dispose();
        return true;
    }

    public static boolean isDisposed(AbstractC7270b abstractC7270b) {
        return abstractC7270b == DISPOSED;
    }

    public static boolean replace(AtomicReference<AbstractC7270b> atomicReference, AbstractC7270b abstractC7270b) {
        AbstractC7270b abstractC7270b2;
        do {
            abstractC7270b2 = atomicReference.get();
            if (abstractC7270b2 == DISPOSED) {
                if (abstractC7270b == null) {
                    return false;
                }
                abstractC7270b.dispose();
                return false;
            }
        } while (!atomicReference.compareAndSet(abstractC7270b2, abstractC7270b));
        return true;
    }

    public static void reportDisposableSet() {
        C7403a.m2403p(new C7281d("Disposable already set!"));
    }

    public static boolean set(AtomicReference<AbstractC7270b> atomicReference, AbstractC7270b abstractC7270b) {
        AbstractC7270b abstractC7270b2;
        do {
            abstractC7270b2 = atomicReference.get();
            if (abstractC7270b2 == DISPOSED) {
                if (abstractC7270b == null) {
                    return false;
                }
                abstractC7270b.dispose();
                return false;
            }
        } while (!atomicReference.compareAndSet(abstractC7270b2, abstractC7270b));
        if (abstractC7270b2 != null) {
            abstractC7270b2.dispose();
            return true;
        }
        return true;
    }

    public static boolean setOnce(AtomicReference<AbstractC7270b> atomicReference, AbstractC7270b abstractC7270b) {
        C7310b.m2528d(abstractC7270b, "d is null");
        if (!atomicReference.compareAndSet(null, abstractC7270b)) {
            abstractC7270b.dispose();
            if (atomicReference.get() == DISPOSED) {
                return false;
            }
            reportDisposableSet();
            return false;
        }
        return true;
    }

    public static boolean trySet(AtomicReference<AbstractC7270b> atomicReference, AbstractC7270b abstractC7270b) {
        if (!atomicReference.compareAndSet(null, abstractC7270b)) {
            if (atomicReference.get() != DISPOSED) {
                return false;
            }
            abstractC7270b.dispose();
            return false;
        }
        return true;
    }

    public static boolean validate(AbstractC7270b abstractC7270b, AbstractC7270b abstractC7270b2) {
        if (abstractC7270b2 == null) {
            C7403a.m2403p(new NullPointerException("next is null"));
            return false;
        } else if (abstractC7270b == null) {
            return true;
        } else {
            abstractC7270b2.dispose();
            reportDisposableSet();
            return false;
        }
    }

    @Override // p397d.p398a.p402o.AbstractC7270b
    public void dispose() {
    }

    public boolean isDisposed() {
        return true;
    }
}
