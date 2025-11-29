package p460i;

import com.arialyy.aria.util.BufferedRandomAccessFile;
import java.util.concurrent.atomic.AtomicReference;
import p421f.p435x.p437c.C7261l;

/* renamed from: i.x */
/* loaded from: classes2.dex */
public final class C7608x {

    /* renamed from: c */
    private static final int f30294c;

    /* renamed from: d */
    private static final AtomicReference<C7606w>[] f30295d;

    /* renamed from: e */
    public static final C7608x f30296e = new C7608x();

    /* renamed from: a */
    private static final int f30292a = BufferedRandomAccessFile.BuffSz_;

    /* renamed from: b */
    private static final C7606w f30293b = new C7606w(new byte[0], 0, 0, false, false);

    static {
        int highestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f30294c = highestOneBit;
        AtomicReference<C7606w>[] atomicReferenceArr = new AtomicReference[highestOneBit];
        for (int i = 0; i < highestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference<>();
        }
        f30295d = atomicReferenceArr;
    }

    private C7608x() {
    }

    /* renamed from: a */
    private final AtomicReference<C7606w> m502a() {
        Thread currentThread = Thread.currentThread();
        C7261l.m1864d(currentThread, "Thread.currentThread()");
        return f30295d[(int) (currentThread.getId() & (f30294c - 1))];
    }

    /* renamed from: b */
    public static final void m501b(C7606w c7606w) {
        AtomicReference<C7606w> m502a;
        C7606w c7606w2;
        C7261l.m1863e(c7606w, "segment");
        if (c7606w.f30290g == null && c7606w.f30291h == null) {
            if (c7606w.f30288e || (c7606w2 = (m502a = f30296e.m502a()).get()) == f30293b) {
                return;
            }
            int i = c7606w2 != null ? c7606w2.f30287d : 0;
            if (i >= f30292a) {
                return;
            }
            c7606w.f30290g = c7606w2;
            c7606w.f30286c = 0;
            c7606w.f30287d = i + 8192;
            if (m502a.compareAndSet(c7606w2, c7606w)) {
                return;
            }
            c7606w.f30290g = null;
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    /* renamed from: c */
    public static final C7606w m500c() {
        AtomicReference<C7606w> m502a = f30296e.m502a();
        C7606w c7606w = f30293b;
        C7606w andSet = m502a.getAndSet(c7606w);
        if (andSet == c7606w) {
            return new C7606w();
        }
        if (andSet == null) {
            m502a.set(null);
            return new C7606w();
        }
        m502a.set(andSet.f30290g);
        andSet.f30290g = null;
        andSet.f30287d = 0;
        return andSet;
    }
}
