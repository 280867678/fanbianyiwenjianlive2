package p462i;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import p423f.p437x.p439c.C7234l;

/* renamed from: i.n */
/* loaded from: classes2.dex */
public final class C7568n implements AbstractC7543b0 {

    /* renamed from: a */
    private int f27416a;

    /* renamed from: b */
    private boolean f27417b;

    /* renamed from: c */
    private final AbstractC7561h f27418c;

    /* renamed from: d */
    private final Inflater f27419d;

    public C7568n(AbstractC7561h abstractC7561h, Inflater inflater) {
        C7234l.m30617e(abstractC7561h, "source");
        C7234l.m30617e(inflater, "inflater");
        this.f27418c = abstractC7561h;
        this.f27419d = inflater;
    }

    /* renamed from: l */
    private final void m32184l() {
        int i = this.f27416a;
        if (i == 0) {
            return;
        }
        int remaining = i - this.f27419d.getRemaining();
        this.f27416a -= remaining;
        this.f27418c.skip(remaining);
    }

    /* renamed from: b */
    public final long mo26089b(C7557f c7557f, long j) {
        C7234l.m30617e(c7557f, "sink");
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        } else if (!(!this.f27417b)) {
            throw new IllegalStateException("closed".toString());
        } else {
            if (i == 0) {
                return 0L;
            }
            try {
                C7579w mo25991a0 = c7557f.mo25991a0(1);
                int min = (int) Math.min(j, 8192 - mo25991a0.f27438d);
                mo26090d();
                int inflate = this.f27419d.inflate(mo25991a0.f27436b, mo25991a0.f27438d, min);
                m32184l();
                if (inflate > 0) {
                    mo25991a0.f27438d += inflate;
                    long j2 = inflate;
                    c7557f.mo25986R(c7557f.mo25987X() + j2);
                    return j2;
                }
                if (mo25991a0.f27437c == mo25991a0.f27438d) {
                    c7557f.f27399a = mo25991a0.mo26117b();
                    C7581x.m32267b(mo25991a0);
                }
                return 0L;
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        }
    }

    @Override // p462i.AbstractC7543b0
    /* renamed from: c */
    public long mo25333c(C7557f c7557f, long j) {
        C7234l.m30617e(c7557f, "sink");
        do {
            long mo26089b = mo26089b(c7557f, j);
            if (mo26089b > 0) {
                return mo26089b;
            }
            if (this.f27419d.finished() || this.f27419d.needsDictionary()) {
                return -1L;
            }
        } while (!this.f27418c.mo26004h());
        throw new EOFException("source exhausted prematurely");
    }

    @Override // p462i.AbstractC7543b0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f27417b) {
            return;
        }
        this.f27419d.end();
        this.f27417b = true;
        this.f27418c.close();
    }

    /* renamed from: d */
    public final boolean mo26090d() {
        if (!this.f27419d.needsInput()) {
            return false;
        }
        if (this.f27418c.mo26004h()) {
            return true;
        }
        C7579w c7579w = this.f27418c.mo25998e().f27399a;
        C7234l.m30615c(c7579w);
        int i = c7579w.f27438d;
        int i2 = c7579w.f27437c;
        int i3 = i - i2;
        this.f27416a = i3;
        this.f27419d.setInput(c7579w.f27436b, i2, i3);
        return false;
    }

    @Override // p462i.AbstractC7543b0
    /* renamed from: f */
    public C7545c0 mo25334f() {
        return this.f27418c.mo25334f();
    }
}
