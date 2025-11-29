package io.reactivex.internal.disposables;

import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.ProtocolViolationException;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public enum DisposableHelper implements AbstractC17789b {
    DISPOSED;

    @Override // io.reactivex.disposables.AbstractC17789b
    public void dispose() {
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public boolean isDisposed() {
        return true;
    }

    public static boolean isDisposed(AbstractC17789b bVar) {
        return bVar == DISPOSED;
    }

    public static boolean set(AtomicReference<AbstractC17789b> atomicReference, AbstractC17789b bVar) {
        AbstractC17789b bVar2;
        do {
            bVar2 = atomicReference.get();
            if (bVar2 == DISPOSED) {
                if (bVar == null) {
                    return false;
                }
                bVar.dispose();
                return false;
            }
        } while (!atomicReference.compareAndSet(bVar2, bVar));
        if (bVar2 == null) {
            return true;
        }
        bVar2.dispose();
        return true;
    }

    public static boolean setOnce(AtomicReference<AbstractC17789b> atomicReference, AbstractC17789b bVar) {
        C17871a.m16931a(bVar, "d is null");
        if (atomicReference.compareAndSet(null, bVar)) {
            return true;
        }
        bVar.dispose();
        if (atomicReference.get() == DISPOSED) {
            return false;
        }
        reportDisposableSet();
        return false;
    }

    public static boolean replace(AtomicReference<AbstractC17789b> atomicReference, AbstractC17789b bVar) {
        AbstractC17789b bVar2;
        do {
            bVar2 = atomicReference.get();
            if (bVar2 == DISPOSED) {
                if (bVar == null) {
                    return false;
                }
                bVar.dispose();
                return false;
            }
        } while (!atomicReference.compareAndSet(bVar2, bVar));
        return true;
    }

    public static boolean dispose(AtomicReference<AbstractC17789b> atomicReference) {
        AbstractC17789b andSet;
        AbstractC17789b bVar = atomicReference.get();
        DisposableHelper disposableHelper = DISPOSED;
        if (bVar == disposableHelper || (andSet = atomicReference.getAndSet(disposableHelper)) == disposableHelper) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.dispose();
        return true;
    }

    public static boolean validate(AbstractC17789b bVar, AbstractC17789b bVar2) {
        if (bVar2 == null) {
            C17793a.m17090a(new NullPointerException("next is null"));
            return false;
        } else if (bVar == null) {
            return true;
        } else {
            bVar2.dispose();
            reportDisposableSet();
            return false;
        }
    }

    public static void reportDisposableSet() {
        C17793a.m17090a(new ProtocolViolationException("Disposable already set!"));
    }

    public static boolean trySet(AtomicReference<AbstractC17789b> atomicReference, AbstractC17789b bVar) {
        if (atomicReference.compareAndSet(null, bVar)) {
            return true;
        }
        if (atomicReference.get() != DISPOSED) {
            return false;
        }
        bVar.dispose();
        return false;
    }
}
