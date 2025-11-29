package p393d.p394a.p401r.p402a;

import java.util.concurrent.atomic.AtomicReference;
import p393d.p394a.p398o.AbstractC6901b;
import p393d.p394a.p399p.C6912d;
import p393d.p394a.p401r.p403b.C6941b;
import p393d.p394a.p414t.C7034a;

/* renamed from: d.a.r.a.b */
/* loaded from: classes2.dex */
public enum EnumC6922b implements AbstractC6901b {
    DISPOSED;

    public static boolean dispose(AtomicReference<AbstractC6901b> atomicReference) {
        AbstractC6901b andSet;
        AbstractC6901b abstractC6901b = atomicReference.get();
        EnumC6922b enumC6922b = DISPOSED;
        if (abstractC6901b == enumC6922b || (andSet = atomicReference.getAndSet(enumC6922b)) == enumC6922b) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.dispose();
        return true;
    }

    public static boolean isDisposed(AbstractC6901b abstractC6901b) {
        return abstractC6901b == DISPOSED;
    }

    public static boolean replace(AtomicReference<AbstractC6901b> atomicReference, AbstractC6901b abstractC6901b) {
        AbstractC6901b abstractC6901b2;
        do {
            abstractC6901b2 = atomicReference.get();
            if (abstractC6901b2 == DISPOSED) {
                if (abstractC6901b == null) {
                    return false;
                }
                abstractC6901b.dispose();
                return false;
            }
        } while (!atomicReference.compareAndSet(abstractC6901b2, abstractC6901b));
        return true;
    }

    public static void reportDisposableSet() {
        C7034a.m30179p(new C6912d("Disposable already set!"));
    }

    public static boolean set(AtomicReference<AbstractC6901b> atomicReference, AbstractC6901b abstractC6901b) {
        AbstractC6901b abstractC6901b2;
        do {
            abstractC6901b2 = atomicReference.get();
            if (abstractC6901b2 == DISPOSED) {
                if (abstractC6901b == null) {
                    return false;
                }
                abstractC6901b.dispose();
                return false;
            }
        } while (!atomicReference.compareAndSet(abstractC6901b2, abstractC6901b));
        if (abstractC6901b2 != null) {
            abstractC6901b2.dispose();
            return true;
        }
        return true;
    }

    public static boolean setOnce(AtomicReference<AbstractC6901b> atomicReference, AbstractC6901b abstractC6901b) {
        C6941b.m29982d(abstractC6901b, "d is null");
        if (!atomicReference.compareAndSet(null, abstractC6901b)) {
            abstractC6901b.dispose();
            if (atomicReference.get() == DISPOSED) {
                return false;
            }
            reportDisposableSet();
            return false;
        }
        return true;
    }

    public static boolean trySet(AtomicReference<AbstractC6901b> atomicReference, AbstractC6901b abstractC6901b) {
        if (!atomicReference.compareAndSet(null, abstractC6901b)) {
            if (atomicReference.get() != DISPOSED) {
                return false;
            }
            abstractC6901b.dispose();
            return false;
        }
        return true;
    }

    public static boolean validate(AbstractC6901b abstractC6901b, AbstractC6901b abstractC6901b2) {
        if (abstractC6901b2 == null) {
            C7034a.m30179p(new NullPointerException("next is null"));
            return false;
        } else if (abstractC6901b == null) {
            return true;
        } else {
            abstractC6901b2.dispose();
            reportDisposableSet();
            return false;
        }
    }

    @Override // p393d.p394a.p398o.AbstractC6901b
    public void dispose() {
    }

    public boolean isDisposed() {
        return true;
    }
}
