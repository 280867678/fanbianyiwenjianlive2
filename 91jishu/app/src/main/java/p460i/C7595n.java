package p460i;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import p421f.p435x.p437c.C7261l;

/* renamed from: i.n */
/* loaded from: classes2.dex */
public final class C7595n implements AbstractC7570b0 {

    /* renamed from: a */
    private int f30265a;

    /* renamed from: b */
    private boolean f30266b;

    /* renamed from: c */
    private final AbstractC7588h f30267c;

    /* renamed from: d */
    private final Inflater f30268d;

    public C7595n(AbstractC7588h abstractC7588h, Inflater inflater) {
        C7261l.m1863e(abstractC7588h, "source");
        C7261l.m1863e(inflater, "inflater");
        this.f30267c = abstractC7588h;
        this.f30268d = inflater;
    }

    /* renamed from: l */
    private final void m572l() {
        int i = this.f30265a;
        if (i == 0) {
            return;
        }
        int remaining = i - this.f30268d.getRemaining();
        this.f30265a -= remaining;
        this.f30267c.skip(remaining);
    }

    /* renamed from: b */
    public final long m574b(C7584f c7584f, long j) {
        C7261l.m1863e(c7584f, "sink");
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        } else if (!(!this.f30266b)) {
            throw new IllegalStateException("closed".toString());
        } else {
            if (i == 0) {
                return 0L;
            }
            try {
                C7606w m623a0 = c7584f.m623a0(1);
                int min = (int) Math.min(j, 8192 - m623a0.f30287d);
                m573d();
                int inflate = this.f30268d.inflate(m623a0.f30285b, m623a0.f30287d, min);
                m572l();
                if (inflate > 0) {
                    m623a0.f30287d += inflate;
                    long j2 = inflate;
                    c7584f.m627R(c7584f.m626X() + j2);
                    return j2;
                }
                if (m623a0.f30286c == m623a0.f30287d) {
                    c7584f.f30248a = m623a0.m507b();
                    C7608x.m501b(m623a0);
                }
                return 0L;
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        }
    }

    @Override // p460i.AbstractC7570b0
    /* renamed from: c */
    public long mo320c(C7584f c7584f, long j) {
        C7261l.m1863e(c7584f, "sink");
        do {
            long m574b = m574b(c7584f, j);
            if (m574b > 0) {
                return m574b;
            }
            if (this.f30268d.finished() || this.f30268d.needsDictionary()) {
                return -1L;
            }
        } while (!this.f30267c.mo520h());
        throw new EOFException("source exhausted prematurely");
    }

    @Override // p460i.AbstractC7570b0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f30266b) {
            return;
        }
        this.f30268d.end();
        this.f30266b = true;
        this.f30267c.close();
    }

    /* renamed from: d */
    public final boolean m573d() {
        if (!this.f30268d.needsInput()) {
            return false;
        }
        if (this.f30267c.mo520h()) {
            return true;
        }
        C7606w c7606w = this.f30267c.mo523e().f30248a;
        C7261l.m1865c(c7606w);
        int i = c7606w.f30287d;
        int i2 = c7606w.f30286c;
        int i3 = i - i2;
        this.f30265a = i3;
        this.f30268d.setInput(c7606w.f30285b, i2, i3);
        return false;
    }

    @Override // p460i.AbstractC7570b0
    /* renamed from: f */
    public C7572c0 mo522f() {
        return this.f30267c.mo522f();
    }
}
