package p462i;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import p423f.p437x.p439c.C7234l;

/* renamed from: i.m */
/* loaded from: classes2.dex */
public final class C7567m implements AbstractC7543b0 {

    /* renamed from: a */
    private byte f27411a;

    /* renamed from: b */
    private final C7577v f27412b;

    /* renamed from: c */
    private final Inflater f27413c;

    /* renamed from: d */
    private final C7568n f27414d;

    /* renamed from: e */
    private final CRC32 f27415e = new CRC32();

    public C7567m(AbstractC7543b0 abstractC7543b0) {
        C7234l.m30617e(abstractC7543b0, "source");
        C7577v c7577v = new C7577v(abstractC7543b0);
        this.f27412b = c7577v;
        Inflater inflater = new Inflater(true);
        this.f27413c = inflater;
        this.f27414d = new C7568n(c7577v, inflater);
    }

    /* renamed from: B */
    private final void m32178B(C7557f c7557f, long j, long j2) {
        int i;
        C7579w c7579w = c7557f.f27399a;
        while (true) {
            C7234l.m30615c(c7579w);
            int i2 = c7579w.f27438d;
            int i3 = c7579w.f27437c;
            if (j >= i2 - i3) {
                j -= i2 - i3;
                c7579w = c7579w.f27441g;
            }
        }
        while (j2 > 0) {
            int min = (int) Math.min(c7579w.f27438d - i, j2);
            this.f27415e.update(c7579w.f27436b, (int) (c7579w.f27437c + j), min);
            j2 -= min;
            c7579w = c7579w.f27441g;
            C7234l.m30615c(c7579w);
            j = 0;
        }
    }

    /* renamed from: b */
    private final void m32179b(String str, int i, int i2) {
        if (i2 == i) {
            return;
        }
        String format = String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i2), Integer.valueOf(i)}, 3));
        C7234l.m30616d(format, "java.lang.String.format(this, *args)");
        throw new IOException(format);
    }

    /* renamed from: d */
    private final void m32180d() {
        this.f27412b.mo26032w(10L);
        byte mo25974F = this.f27412b.f27431a.mo25974F(3L);
        boolean z = true;
        boolean z2 = ((mo25974F >> 1) & 1) == 1;
        if (z2) {
            m32178B(this.f27412b.f27431a, 0L, 10L);
        }
        m32179b("ID1ID2", 8075, this.f27412b.readShort());
        this.f27412b.skip(8L);
        if (((mo25974F >> 2) & 1) == 1) {
            this.f27412b.mo26032w(2L);
            if (z2) {
                m32178B(this.f27412b.f27431a, 0L, 2L);
            }
            long mo25982N = this.f27412b.f27431a.mo25982N();
            this.f27412b.mo26032w(mo25982N);
            if (z2) {
                m32178B(this.f27412b.f27431a, 0L, mo25982N);
            }
            this.f27412b.skip(mo25982N);
        }
        if (((mo25974F >> 3) & 1) == 1) {
            long mo26105b = this.f27412b.mo26105b((byte) 0);
            if (mo26105b == -1) {
                throw new EOFException();
            }
            if (z2) {
                m32178B(this.f27412b.f27431a, 0L, mo26105b + 1);
            }
            this.f27412b.skip(mo26105b + 1);
        }
        if (((mo25974F >> 4) & 1) != 1) {
            z = false;
        }
        if (z) {
            long mo26105b2 = this.f27412b.mo26105b((byte) 0);
            if (mo26105b2 == -1) {
                throw new EOFException();
            }
            if (z2) {
                m32178B(this.f27412b.f27431a, 0L, mo26105b2 + 1);
            }
            this.f27412b.skip(mo26105b2 + 1);
        }
        if (z2) {
            m32179b("FHCRC", this.f27412b.mo26103B(), (short) this.f27415e.getValue());
            this.f27415e.reset();
        }
    }

    /* renamed from: l */
    private final void m32181l() {
        m32179b("CRC", this.f27412b.mo26108l(), (int) this.f27415e.getValue());
        m32179b("ISIZE", this.f27412b.mo26108l(), (int) this.f27413c.getBytesWritten());
    }

    @Override // p462i.AbstractC7543b0
    /* renamed from: c */
    public long mo25333c(C7557f c7557f, long j) {
        C7234l.m30617e(c7557f, "sink");
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        } else if (i == 0) {
            return 0L;
        } else {
            if (this.f27411a == 0) {
                m32180d();
                this.f27411a = (byte) 1;
            }
            if (this.f27411a == 1) {
                long mo25987X = c7557f.mo25987X();
                long mo25333c = this.f27414d.mo25333c(c7557f, j);
                if (mo25333c != -1) {
                    m32178B(c7557f, mo25987X, mo25333c);
                    return mo25333c;
                }
                this.f27411a = (byte) 2;
            }
            if (this.f27411a == 2) {
                m32181l();
                this.f27411a = (byte) 3;
                if (!this.f27412b.mo26004h()) {
                    throw new IOException("gzip finished without exhausting source");
                }
            }
            return -1L;
        }
    }

    @Override // p462i.AbstractC7543b0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f27414d.close();
    }

    @Override // p462i.AbstractC7543b0
    /* renamed from: f */
    public C7545c0 mo25334f() {
        return this.f27412b.mo25334f();
    }
}
