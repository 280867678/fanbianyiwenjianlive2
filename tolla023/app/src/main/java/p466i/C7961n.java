package p466i;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import p426f.p440x.p442c.C7603l;

/* renamed from: i.n */
/* loaded from: classes2.dex */
public final class C7961n implements AbstractC7936c0 {

    /* renamed from: a */
    private byte f31132a;

    /* renamed from: b */
    private final C7971w f31133b;

    /* renamed from: c */
    private final Inflater f31134c;

    /* renamed from: d */
    private final C7962o f31135d;

    /* renamed from: e */
    private final CRC32 f31136e = new CRC32();

    public C7961n(AbstractC7936c0 abstractC7936c0) {
        C7603l.m1980e(abstractC7936c0, "source");
        C7971w c7971w = new C7971w(abstractC7936c0);
        this.f31133b = c7971w;
        Inflater inflater = new Inflater(true);
        this.f31134c = inflater;
        this.f31135d = new C7962o((AbstractC7954h) c7971w, inflater);
    }

    /* renamed from: D */
    private final void m613D(C7949f c7949f, long j, long j2) {
        int i;
        C7973x c7973x = c7949f.f31110a;
        while (true) {
            C7603l.m1982c(c7973x);
            int i2 = c7973x.f31159d;
            int i3 = c7973x.f31158c;
            if (j >= i2 - i3) {
                j -= i2 - i3;
                c7973x = c7973x.f31162g;
            }
        }
        while (j2 > 0) {
            int min = (int) Math.min(c7973x.f31159d - i, j2);
            this.f31136e.update(c7973x.f31157b, (int) (c7973x.f31158c + j), min);
            j2 -= min;
            c7973x = c7973x.f31162g;
            C7603l.m1982c(c7973x);
            j = 0;
        }
    }

    /* renamed from: b */
    private final void m612b(String str, int i, int i2) {
        if (i2 == i) {
            return;
        }
        String format = String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i2), Integer.valueOf(i)}, 3));
        C7603l.m1981d(format, "java.lang.String.format(this, *args)");
        throw new IOException(format);
    }

    /* renamed from: d */
    private final void m611d() {
        this.f31133b.mo540y(10L);
        byte m684I = this.f31133b.f31152a.m684I(3L);
        boolean z = true;
        boolean z2 = ((m684I >> 1) & 1) == 1;
        if (z2) {
            m613D(this.f31133b.f31152a, 0L, 10L);
        }
        m612b("ID1ID2", 8075, this.f31133b.readShort());
        this.f31133b.skip(8L);
        if (((m684I >> 2) & 1) == 1) {
            this.f31133b.mo540y(2L);
            if (z2) {
                m613D(this.f31133b.f31152a, 0L, 2L);
            }
            long m673Y = this.f31133b.f31152a.m673Y();
            this.f31133b.mo540y(m673Y);
            if (z2) {
                m613D(this.f31133b.f31152a, 0L, m673Y);
            }
            this.f31133b.skip(m673Y);
        }
        if (((m684I >> 3) & 1) == 1) {
            long m555b = this.f31133b.m555b((byte) 0);
            if (m555b == -1) {
                throw new EOFException();
            }
            if (z2) {
                m613D(this.f31133b.f31152a, 0L, m555b + 1);
            }
            this.f31133b.skip(m555b + 1);
        }
        if (((m684I >> 4) & 1) != 1) {
            z = false;
        }
        if (z) {
            long m555b2 = this.f31133b.m555b((byte) 0);
            if (m555b2 == -1) {
                throw new EOFException();
            }
            if (z2) {
                m613D(this.f31133b.f31152a, 0L, m555b2 + 1);
            }
            this.f31133b.skip(m555b2 + 1);
        }
        if (z2) {
            m612b("FHCRC", this.f31133b.m558D(), (short) this.f31136e.getValue());
            this.f31136e.reset();
        }
    }

    /* renamed from: n */
    private final void m610n() {
        m612b("CRC", this.f31133b.m546n(), (int) this.f31136e.getValue());
        m612b("ISIZE", this.f31133b.m546n(), (int) this.f31134c.getBytesWritten());
    }

    @Override // p466i.AbstractC7936c0
    /* renamed from: c */
    public long mo352c(C7949f c7949f, long j) {
        C7603l.m1980e(c7949f, "sink");
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        } else if (i == 0) {
            return 0L;
        } else {
            if (this.f31132a == 0) {
                m611d();
                this.f31132a = (byte) 1;
            }
            if (this.f31132a == 1) {
                long m666d0 = c7949f.m666d0();
                long mo352c = this.f31135d.mo352c(c7949f, j);
                if (mo352c != -1) {
                    m613D(c7949f, m666d0, mo352c);
                    return mo352c;
                }
                this.f31132a = (byte) 2;
            }
            if (this.f31132a == 2) {
                m610n();
                this.f31132a = (byte) 3;
                if (!this.f31133b.mo550i()) {
                    throw new IOException("gzip finished without exhausting source");
                }
            }
            return -1L;
        }
    }

    @Override // p466i.AbstractC7936c0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f31135d.close();
    }

    @Override // p466i.AbstractC7936c0
    /* renamed from: f */
    public C7942d0 mo552f() {
        return this.f31133b.mo552f();
    }
}
