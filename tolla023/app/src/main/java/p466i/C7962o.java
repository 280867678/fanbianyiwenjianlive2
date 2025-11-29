package p466i;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import p426f.p440x.p442c.C7603l;

/* renamed from: i.o */
/* loaded from: classes2.dex */
public final class C7962o implements AbstractC7936c0 {

    /* renamed from: a */
    private int f31137a;

    /* renamed from: b */
    private boolean f31138b;

    /* renamed from: c */
    private final AbstractC7954h f31139c;

    /* renamed from: d */
    private final Inflater f31140d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C7962o(AbstractC7936c0 abstractC7936c0, Inflater inflater) {
        this(C7964q.m603d(abstractC7936c0), inflater);
        C7603l.m1980e(abstractC7936c0, "source");
        C7603l.m1980e(inflater, "inflater");
    }

    public C7962o(AbstractC7954h abstractC7954h, Inflater inflater) {
        C7603l.m1980e(abstractC7954h, "source");
        C7603l.m1980e(inflater, "inflater");
        this.f31139c = abstractC7954h;
        this.f31140d = inflater;
    }

    /* renamed from: n */
    private final void m607n() {
        int i = this.f31137a;
        if (i == 0) {
            return;
        }
        int remaining = i - this.f31140d.getRemaining();
        this.f31137a -= remaining;
        this.f31139c.skip(remaining);
    }

    /* renamed from: b */
    public final long m609b(C7949f c7949f, long j) {
        C7603l.m1980e(c7949f, "sink");
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        } else if (!(!this.f31138b)) {
            throw new IllegalStateException("closed".toString());
        } else {
            if (i == 0) {
                return 0L;
            }
            try {
                C7973x m663g0 = c7949f.m663g0(1);
                int min = (int) Math.min(j, 8192 - m663g0.f31159d);
                m608d();
                int inflate = this.f31140d.inflate(m663g0.f31157b, m663g0.f31159d, min);
                m607n();
                if (inflate > 0) {
                    m663g0.f31159d += inflate;
                    long j2 = inflate;
                    c7949f.m668c0(c7949f.m666d0() + j2);
                    return j2;
                }
                if (m663g0.f31158c == m663g0.f31159d) {
                    c7949f.f31110a = m663g0.m538b();
                    C7975y.m531b(m663g0);
                }
                return 0L;
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        }
    }

    @Override // p466i.AbstractC7936c0
    /* renamed from: c */
    public long mo352c(C7949f c7949f, long j) {
        C7603l.m1980e(c7949f, "sink");
        do {
            long m609b = m609b(c7949f, j);
            if (m609b > 0) {
                return m609b;
            }
            if (this.f31140d.finished() || this.f31140d.needsDictionary()) {
                return -1L;
            }
        } while (!this.f31139c.mo550i());
        throw new EOFException("source exhausted prematurely");
    }

    @Override // p466i.AbstractC7936c0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f31138b) {
            return;
        }
        this.f31140d.end();
        this.f31138b = true;
        this.f31139c.close();
    }

    /* renamed from: d */
    public final boolean m608d() {
        if (!this.f31140d.needsInput()) {
            return false;
        }
        if (this.f31139c.mo550i()) {
            return true;
        }
        C7973x c7973x = this.f31139c.mo553e().f31110a;
        C7603l.m1982c(c7973x);
        int i = c7973x.f31159d;
        int i2 = c7973x.f31158c;
        int i3 = i - i2;
        this.f31137a = i3;
        this.f31140d.setInput(c7973x.f31157b, i2, i3);
        return false;
    }

    @Override // p466i.AbstractC7936c0
    /* renamed from: f */
    public C7942d0 mo552f() {
        return this.f31139c.mo552f();
    }
}
