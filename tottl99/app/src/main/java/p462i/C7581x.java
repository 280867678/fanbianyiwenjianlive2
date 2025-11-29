package p462i;

import com.arialyy.aria.util.BufferedRandomAccessFile;
import java.util.concurrent.atomic.AtomicReference;
import p423f.p437x.p439c.C7234l;

/* renamed from: i.x */
/* loaded from: classes2.dex */
public final class C7581x {

    /* renamed from: c */
    private static final int f27445c;

    /* renamed from: d */
    private static final AtomicReference<C7579w>[] f27446d;

    /* renamed from: e */
    public static final C7581x f27447e = new C7581x();

    /* renamed from: a */
    private static final int f27443a = BufferedRandomAccessFile.BuffSz_;

    /* renamed from: b */
    private static final C7579w f27444b = new C7579w(new byte[0], 0, 0, false, false);

    static {
        int highestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f27445c = highestOneBit;
        AtomicReference<C7579w>[] atomicReferenceArr = new AtomicReference[highestOneBit];
        for (int i = 0; i < highestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference<>();
        }
        f27446d = atomicReferenceArr;
    }

    private C7581x() {
    }

    /* renamed from: a */
    private final AtomicReference<C7579w> m32266a() {
        Thread currentThread = Thread.currentThread();
        C7234l.m30616d(currentThread, "Thread.currentThread()");
        return f27446d[(int) (currentThread.getId() & (f27445c - 1))];
    }

    /* renamed from: b */
    public static final void m32267b(C7579w c7579w) {
        AtomicReference<C7579w> m32266a;
        C7579w c7579w2;
        C7234l.m30617e(c7579w, "segment");
        if (c7579w.f27441g == null && c7579w.f27442h == null) {
            if (c7579w.f27439e || (c7579w2 = (m32266a = f27447e.m32266a()).get()) == f27444b) {
                return;
            }
            int i = c7579w2 != null ? c7579w2.f27438d : 0;
            if (i >= f27443a) {
                return;
            }
            c7579w.f27441g = c7579w2;
            c7579w.f27437c = 0;
            c7579w.f27438d = i + 8192;
            if (m32266a.compareAndSet(c7579w2, c7579w)) {
                return;
            }
            c7579w.f27441g = null;
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    /* renamed from: c */
    public static final C7579w m32268c() {
        AtomicReference<C7579w> m32266a = f27447e.m32266a();
        C7579w c7579w = f27444b;
        C7579w andSet = m32266a.getAndSet(c7579w);
        if (andSet == c7579w) {
            return new C7579w();
        }
        if (andSet == null) {
            m32266a.set(null);
            return new C7579w();
        }
        m32266a.set(andSet.f27441g);
        andSet.f27441g = null;
        andSet.f27438d = 0;
        return andSet;
    }
}
