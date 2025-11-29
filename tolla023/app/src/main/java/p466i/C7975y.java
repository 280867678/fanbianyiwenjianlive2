package p466i;

import com.arialyy.aria.util.BufferedRandomAccessFile;
import java.util.concurrent.atomic.AtomicReference;
import p426f.p440x.p442c.C7603l;

/* renamed from: i.y */
/* loaded from: classes2.dex */
public final class C7975y {

    /* renamed from: c */
    private static final int f31166c;

    /* renamed from: d */
    private static final AtomicReference<C7973x>[] f31167d;

    /* renamed from: e */
    public static final C7975y f31168e = new C7975y();

    /* renamed from: a */
    private static final int f31164a = BufferedRandomAccessFile.BuffSz_;

    /* renamed from: b */
    private static final C7973x f31165b = new C7973x(new byte[0], 0, 0, false, false);

    static {
        int highestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f31166c = highestOneBit;
        AtomicReference<C7973x>[] atomicReferenceArr = new AtomicReference[highestOneBit];
        for (int i = 0; i < highestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference<>();
        }
        f31167d = atomicReferenceArr;
    }

    private C7975y() {
    }

    /* renamed from: a */
    private final AtomicReference<C7973x> m532a() {
        Thread currentThread = Thread.currentThread();
        C7603l.m1981d(currentThread, "Thread.currentThread()");
        return f31167d[(int) (currentThread.getId() & (f31166c - 1))];
    }

    /* renamed from: b */
    public static final void m531b(C7973x c7973x) {
        AtomicReference<C7973x> m532a;
        C7973x c7973x2;
        C7603l.m1980e(c7973x, "segment");
        if (c7973x.f31162g == null && c7973x.f31163h == null) {
            if (c7973x.f31160e || (c7973x2 = (m532a = f31168e.m532a()).get()) == f31165b) {
                return;
            }
            int i = c7973x2 != null ? c7973x2.f31159d : 0;
            if (i >= f31164a) {
                return;
            }
            c7973x.f31162g = c7973x2;
            c7973x.f31158c = 0;
            c7973x.f31159d = i + 8192;
            if (m532a.compareAndSet(c7973x2, c7973x)) {
                return;
            }
            c7973x.f31162g = null;
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    /* renamed from: c */
    public static final C7973x m530c() {
        AtomicReference<C7973x> m532a = f31168e.m532a();
        C7973x c7973x = f31165b;
        C7973x andSet = m532a.getAndSet(c7973x);
        if (andSet == c7973x) {
            return new C7973x();
        }
        if (andSet == null) {
            m532a.set(null);
            return new C7973x();
        }
        m532a.set(andSet.f31162g);
        andSet.f31162g = null;
        andSet.f31159d = 0;
        return andSet;
    }
}
