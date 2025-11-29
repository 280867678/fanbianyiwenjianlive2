package tencent.p733wr;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import tencent.p331js.RxJavaPlugins;
import tencent.p640tr.Disposable;
import tencent.p671ur.ProtocolViolationException;

/* renamed from: tencent.wr.b */
/* loaded from: classes.dex */
public enum DisposableHelper implements Disposable {
    DISPOSED;

    /* renamed from: a */
    public static boolean m1736a(AtomicReference<Disposable> atomicReference) {
        Disposable andSet;
        Disposable bVar = atomicReference.get();
        DisposableHelper bVar2 = DISPOSED;
        if (bVar == bVar2 || (andSet = atomicReference.getAndSet(bVar2)) == bVar2) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.mo21f();
        return true;
    }

    /* renamed from: b */
    public static boolean m1735b(Disposable bVar) {
        return bVar == DISPOSED;
    }

    /* renamed from: g */
    public static boolean m1734g(AtomicReference<Disposable> atomicReference, Disposable bVar) {
        Disposable bVar2;
        do {
            bVar2 = atomicReference.get();
            if (bVar2 == DISPOSED) {
                if (bVar == null) {
                    return false;
                }
                bVar.mo21f();
                return false;
            }
        } while (!atomicReference.compareAndSet(bVar2, bVar));
        return true;
    }

    /* renamed from: h */
    public static boolean m1733h(AtomicReference<Disposable> atomicReference, Disposable bVar) {
        Objects.requireNonNull(bVar, "d is null");
        if (atomicReference.compareAndSet(null, bVar)) {
            return true;
        }
        bVar.mo21f();
        if (atomicReference.get() == DISPOSED) {
            return false;
        }
        RxJavaPlugins.m7678m(new ProtocolViolationException("Disposable already set!"));
        return false;
    }

    /* renamed from: j */
    public static boolean m1732j(Disposable bVar, Disposable bVar2) {
        if (bVar2 == null) {
            RxJavaPlugins.m7678m(new NullPointerException("next is null"));
            return false;
        } else if (bVar == null) {
            return true;
        } else {
            bVar2.mo21f();
            RxJavaPlugins.m7678m(new ProtocolViolationException("Disposable already set!"));
            return false;
        }
    }

    @Override // tencent.p640tr.Disposable
    /* renamed from: f */
    public void mo21f() {
    }

    @Override // tencent.p640tr.Disposable
    /* renamed from: i */
    public boolean mo20i() {
        return true;
    }
}
