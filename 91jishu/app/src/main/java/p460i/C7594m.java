package p460i;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import p421f.p435x.p437c.C7261l;

/* renamed from: i.m */
/* loaded from: classes2.dex */
public final class C7594m implements AbstractC7570b0 {

    /* renamed from: a */
    private byte f30260a;

    /* renamed from: b */
    private final C7604v f30261b;

    /* renamed from: c */
    private final Inflater f30262c;

    /* renamed from: d */
    private final C7595n f30263d;

    /* renamed from: e */
    private final CRC32 f30264e = new CRC32();

    public C7594m(AbstractC7570b0 abstractC7570b0) {
        C7261l.m1863e(abstractC7570b0, "source");
        C7604v c7604v = new C7604v(abstractC7570b0);
        this.f30261b = c7604v;
        Inflater inflater = new Inflater(true);
        this.f30262c = inflater;
        this.f30263d = new C7595n(c7604v, inflater);
    }

    /* renamed from: B */
    private final void m578B(C7584f c7584f, long j, long j2) {
        int i;
        C7606w c7606w = c7584f.f30248a;
        while (true) {
            C7261l.m1865c(c7606w);
            int i2 = c7606w.f30287d;
            int i3 = c7606w.f30286c;
            if (j >= i2 - i3) {
                j -= i2 - i3;
                c7606w = c7606w.f30290g;
            }
        }
        while (j2 > 0) {
            int min = (int) Math.min(c7606w.f30287d - i, j2);
            this.f30264e.update(c7606w.f30285b, (int) (c7606w.f30286c + j), min);
            j2 -= min;
            c7606w = c7606w.f30290g;
            C7261l.m1865c(c7606w);
            j = 0;
        }
    }

    /* renamed from: b */
    private final void m577b(String str, int i, int i2) {
        if (i2 == i) {
            return;
        }
        String format = String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i2), Integer.valueOf(i)}, 3));
        C7261l.m1864d(format, "java.lang.String.format(this, *args)");
        throw new IOException(format);
    }

    /* renamed from: d */
    private final void m576d() {
        this.f30261b.mo511w(10L);
        byte m639F = this.f30261b.f30280a.m639F(3L);
        boolean z = true;
        boolean z2 = ((m639F >> 1) & 1) == 1;
        if (z2) {
            m578B(this.f30261b.f30280a, 0L, 10L);
        }
        m577b("ID1ID2", 8075, this.f30261b.readShort());
        this.f30261b.skip(8L);
        if (((m639F >> 2) & 1) == 1) {
            this.f30261b.mo511w(2L);
            if (z2) {
                m578B(this.f30261b.f30280a, 0L, 2L);
            }
            long m631N = this.f30261b.f30280a.m631N();
            this.f30261b.mo511w(m631N);
            if (z2) {
                m578B(this.f30261b.f30280a, 0L, m631N);
            }
            this.f30261b.skip(m631N);
        }
        if (((m639F >> 3) & 1) == 1) {
            long m525b = this.f30261b.m525b((byte) 0);
            if (m525b == -1) {
                throw new EOFException();
            }
            if (z2) {
                m578B(this.f30261b.f30280a, 0L, m525b + 1);
            }
            this.f30261b.skip(m525b + 1);
        }
        if (((m639F >> 4) & 1) != 1) {
            z = false;
        }
        if (z) {
            long m525b2 = this.f30261b.m525b((byte) 0);
            if (m525b2 == -1) {
                throw new EOFException();
            }
            if (z2) {
                m578B(this.f30261b.f30280a, 0L, m525b2 + 1);
            }
            this.f30261b.skip(m525b2 + 1);
        }
        if (z2) {
            m577b("FHCRC", this.f30261b.m528B(), (short) this.f30264e.getValue());
            this.f30264e.reset();
        }
    }

    /* renamed from: l */
    private final void m575l() {
        m577b("CRC", this.f30261b.m517l(), (int) this.f30264e.getValue());
        m577b("ISIZE", this.f30261b.m517l(), (int) this.f30262c.getBytesWritten());
    }

    @Override // p460i.AbstractC7570b0
    /* renamed from: c */
    public long mo320c(C7584f c7584f, long j) {
        C7261l.m1863e(c7584f, "sink");
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        } else if (i == 0) {
            return 0L;
        } else {
            if (this.f30260a == 0) {
                m576d();
                this.f30260a = (byte) 1;
            }
            if (this.f30260a == 1) {
                long m626X = c7584f.m626X();
                long mo320c = this.f30263d.mo320c(c7584f, j);
                if (mo320c != -1) {
                    m578B(c7584f, m626X, mo320c);
                    return mo320c;
                }
                this.f30260a = (byte) 2;
            }
            if (this.f30260a == 2) {
                m575l();
                this.f30260a = (byte) 3;
                if (!this.f30261b.mo520h()) {
                    throw new IOException("gzip finished without exhausting source");
                }
            }
            return -1L;
        }
    }

    @Override // p460i.AbstractC7570b0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f30263d.close();
    }

    @Override // p460i.AbstractC7570b0
    /* renamed from: f */
    public C7572c0 mo522f() {
        return this.f30261b.mo522f();
    }
}
