package f;

import d.j.b.d;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: b  reason: collision with root package name */
    public static final int f3476b;

    /* renamed from: c  reason: collision with root package name */
    public static final AtomicReference<t>[] f3477c;

    /* renamed from: d  reason: collision with root package name */
    public static final u f3478d = new u();

    /* renamed from: a  reason: collision with root package name */
    public static final t f3475a = new t(new byte[0], 0, 0, false, false);

    static {
        int highestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f3476b = highestOneBit;
        AtomicReference<t>[] atomicReferenceArr = new AtomicReference[highestOneBit];
        for (int i = 0; i < highestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference<>();
        }
        f3477c = atomicReferenceArr;
    }

    public static final void a(t tVar) {
        d.d(tVar, "segment");
        if (!(tVar.f3473f == null && tVar.f3474g == null)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        } else if (!tVar.f3471d) {
            Thread currentThread = Thread.currentThread();
            d.c(currentThread, "Thread.currentThread()");
            AtomicReference<t> atomicReference = f3477c[(int) (currentThread.getId() & (f3476b - 1))];
            t tVar2 = atomicReference.get();
            if (tVar2 != f3475a) {
                int i = tVar2 != null ? tVar2.f3470c : 0;
                if (i < 65536) {
                    tVar.f3473f = tVar2;
                    tVar.f3469b = 0;
                    tVar.f3470c = i + 8192;
                    if (!atomicReference.compareAndSet(tVar2, tVar)) {
                        tVar.f3473f = null;
                    }
                }
            }
        }
    }

    public static final t b() {
        Thread currentThread = Thread.currentThread();
        d.c(currentThread, "Thread.currentThread()");
        AtomicReference<t> atomicReference = f3477c[(int) (currentThread.getId() & (f3476b - 1))];
        t tVar = f3475a;
        t andSet = atomicReference.getAndSet(tVar);
        if (andSet == tVar) {
            return new t();
        }
        if (andSet == null) {
            atomicReference.set(null);
            return new t();
        }
        atomicReference.set(andSet.f3473f);
        andSet.f3473f = null;
        andSet.f3470c = 0;
        return andSet;
    }
}
