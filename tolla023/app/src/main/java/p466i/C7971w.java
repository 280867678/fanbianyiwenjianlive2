package p466i;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import p426f.p429c0.C7446b;
import p426f.p440x.p442c.C7603l;
import p466i.p467e0.C7946a;

/* renamed from: i.w */
/* loaded from: classes2.dex */
public final class C7971w implements AbstractC7954h {

    /* renamed from: a */
    public final C7949f f31152a = new C7949f();

    /* renamed from: b */
    public boolean f31153b;

    /* renamed from: c */
    public final AbstractC7936c0 f31154c;

    /* renamed from: i.w$a */
    /* loaded from: classes2.dex */
    public static final class C7972a extends InputStream {
        C7972a() {
            C7971w.this = r1;
        }

        @Override // java.io.InputStream
        public int available() {
            C7971w c7971w = C7971w.this;
            if (!c7971w.f31153b) {
                return (int) Math.min(c7971w.f31152a.m666d0(), (long) SubsamplingScaleImageView.TILE_SIZE_AUTO);
            }
            throw new IOException("closed");
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            C7971w.this.close();
        }

        @Override // java.io.InputStream
        public int read() {
            C7971w c7971w = C7971w.this;
            if (!c7971w.f31153b) {
                if (c7971w.f31152a.m666d0() == 0) {
                    C7971w c7971w2 = C7971w.this;
                    if (c7971w2.f31154c.mo352c(c7971w2.f31152a, 8192) == -1) {
                        return -1;
                    }
                }
                return C7971w.this.f31152a.readByte() & 255;
            }
            throw new IOException("closed");
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            C7603l.m1980e(bArr, "data");
            if (!C7971w.this.f31153b) {
                C7935c.m729b(bArr.length, i, i2);
                if (C7971w.this.f31152a.m666d0() == 0) {
                    C7971w c7971w = C7971w.this;
                    if (c7971w.f31154c.mo352c(c7971w.f31152a, 8192) == -1) {
                        return -1;
                    }
                }
                return C7971w.this.f31152a.m677P(bArr, i, i2);
            }
            throw new IOException("closed");
        }

        public String toString() {
            return C7971w.this + ".inputStream()";
        }
    }

    public C7971w(AbstractC7936c0 abstractC7936c0) {
        C7603l.m1980e(abstractC7936c0, "source");
        this.f31154c = abstractC7936c0;
    }

    @Override // p466i.AbstractC7954h
    /* renamed from: A */
    public long mo561A() {
        byte m684I;
        int m2331a;
        int m2331a2;
        mo540y(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!m557E(i2)) {
                break;
            }
            m684I = this.f31152a.m684I(i);
            if ((m684I < ((byte) 48) || m684I > ((byte) 57)) && ((m684I < ((byte) 97) || m684I > ((byte) 102)) && (m684I < ((byte) 65) || m684I > ((byte) 70)))) {
                break;
            }
            i = i2;
        }
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            sb.append("Expected leading [0-9a-fA-F] character but was 0x");
            m2331a = C7446b.m2331a(16);
            m2331a2 = C7446b.m2331a(m2331a);
            String num = Integer.toString(m684I, m2331a2);
            C7603l.m1981d(num, "java.lang.Integer.toStri…(this, checkRadix(radix))");
            sb.append(num);
            throw new NumberFormatException(sb.toString());
        }
        return this.f31152a.mo561A();
    }

    @Override // p466i.AbstractC7954h
    /* renamed from: B */
    public InputStream mo560B() {
        return new C7972a();
    }

    @Override // p466i.AbstractC7954h
    /* renamed from: C */
    public int mo559C(C7967t c7967t) {
        C7603l.m1980e(c7967t, "options");
        if (!this.f31153b) {
            while (true) {
                int m699c = C7946a.m699c(this.f31152a, c7967t, true);
                if (m699c == -2) {
                    if (this.f31154c.mo352c(this.f31152a, 8192) == -1) {
                        break;
                    }
                } else if (m699c != -1) {
                    this.f31152a.skip(c7967t.m578e()[m699c].m635s());
                    return m699c;
                }
            }
            return -1;
        }
        throw new IllegalStateException("closed".toString());
    }

    /* renamed from: D */
    public short m558D() {
        mo540y(2L);
        return this.f31152a.m673Y();
    }

    /* renamed from: E */
    public boolean m557E(long j) {
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        } else if (!(!this.f31153b)) {
            throw new IllegalStateException("closed".toString());
        } else {
            while (this.f31152a.m666d0() < j) {
                if (this.f31154c.mo352c(this.f31152a, 8192) == -1) {
                    return false;
                }
            }
            return true;
        }
    }

    @Override // p466i.AbstractC7954h
    /* renamed from: a */
    public C7955i mo556a(long j) {
        mo540y(j);
        return this.f31152a.mo556a(j);
    }

    /* renamed from: b */
    public long m555b(byte b) {
        return m554d(b, 0L, Long.MAX_VALUE);
    }

    @Override // p466i.AbstractC7936c0
    /* renamed from: c */
    public long mo352c(C7949f c7949f, long j) {
        C7603l.m1980e(c7949f, "sink");
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        } else if (!(true ^ this.f31153b)) {
            throw new IllegalStateException("closed".toString());
        } else {
            if (this.f31152a.m666d0() == 0 && this.f31154c.mo352c(this.f31152a, 8192) == -1) {
                return -1L;
            }
            return this.f31152a.mo352c(c7949f, Math.min(j, this.f31152a.m666d0()));
        }
    }

    @Override // p466i.AbstractC7936c0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f31153b) {
            return;
        }
        this.f31153b = true;
        this.f31154c.close();
        this.f31152a.m670b();
    }

    /* renamed from: d */
    public long m554d(byte b, long j, long j2) {
        boolean z = true;
        if (!this.f31153b) {
            if (0 > j || j2 < j) {
                z = false;
            }
            if (!z) {
                throw new IllegalArgumentException(("fromIndex=" + j + " toIndex=" + j2).toString());
            }
            while (j < j2) {
                long m683J = this.f31152a.m683J(b, j, j2);
                if (m683J != -1) {
                    return m683J;
                }
                long m666d0 = this.f31152a.m666d0();
                if (m666d0 >= j2 || this.f31154c.mo352c(this.f31152a, 8192) == -1) {
                    return -1L;
                }
                j = Math.max(j, m666d0);
            }
            return -1L;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p466i.AbstractC7954h, p466i.AbstractC7953g
    /* renamed from: e */
    public C7949f mo553e() {
        return this.f31152a;
    }

    @Override // p466i.AbstractC7936c0
    /* renamed from: f */
    public C7942d0 mo552f() {
        return this.f31154c.mo552f();
    }

    @Override // p466i.AbstractC7954h
    /* renamed from: h */
    public byte[] mo551h() {
        this.f31152a.mo565r(this.f31154c);
        return this.f31152a.mo551h();
    }

    @Override // p466i.AbstractC7954h
    /* renamed from: i */
    public boolean mo550i() {
        if (!this.f31153b) {
            return this.f31152a.mo550i() && this.f31154c.mo352c(this.f31152a, (long) 8192) == -1;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f31153b;
    }

    @Override // p466i.AbstractC7954h
    /* renamed from: j */
    public void mo549j(C7949f c7949f, long j) {
        C7603l.m1980e(c7949f, "sink");
        try {
            mo540y(j);
            this.f31152a.mo549j(c7949f, j);
        } catch (EOFException e) {
            c7949f.mo565r(this.f31152a);
            throw e;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002c, code lost:
        if (r9 == 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
        r1 = new java.lang.StringBuilder();
        r1.append("Expected leading [0-9] or '-' character but was 0x");
        r2 = p426f.p429c0.C7446b.m2331a(16);
        r2 = p426f.p429c0.C7446b.m2331a(r2);
        r2 = java.lang.Integer.toString(r8, r2);
        p426f.p440x.p442c.C7603l.m1981d(r2, "java.lang.Integer.toStri…(this, checkRadix(radix))");
        r1.append(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0058, code lost:
        throw new java.lang.NumberFormatException(r1.toString());
     */
    @Override // p466i.AbstractC7954h
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo548l() {
        mo540y(1L);
        long j = 0;
        while (true) {
            long j2 = j + 1;
            if (!m557E(j2)) {
                break;
            }
            byte m684I = this.f31152a.m684I(j);
            if ((m684I < ((byte) 48) || m684I > ((byte) 57)) && !(j == 0 && m684I == ((byte) 45))) {
                break;
            }
            j = j2;
        }
        return this.f31152a.mo548l();
    }

    @Override // p466i.AbstractC7954h
    /* renamed from: m */
    public String mo547m(long j) {
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("limit < 0: " + j).toString());
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        byte b = (byte) 10;
        long m554d = m554d(b, 0L, j2);
        if (m554d != -1) {
            return C7946a.m700b(this.f31152a, m554d);
        }
        if (j2 < Long.MAX_VALUE && m557E(j2) && this.f31152a.m684I(j2 - 1) == ((byte) 13) && m557E(1 + j2) && this.f31152a.m684I(j2) == b) {
            return C7946a.m700b(this.f31152a, j2);
        }
        C7949f c7949f = new C7949f();
        C7949f c7949f2 = this.f31152a;
        c7949f2.m687F(c7949f, 0L, Math.min(32, c7949f2.m666d0()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f31152a.m666d0(), j) + " content=" + c7949f.mo544t().mo525i() + "…");
    }

    /* renamed from: n */
    public int m546n() {
        mo540y(4L);
        return this.f31152a.m674X();
    }

    @Override // p466i.AbstractC7954h
    /* renamed from: p */
    public String mo545p(Charset charset) {
        C7603l.m1980e(charset, "charset");
        this.f31152a.mo565r(this.f31154c);
        return this.f31152a.mo545p(charset);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        C7603l.m1980e(byteBuffer, "sink");
        if (this.f31152a.m666d0() == 0 && this.f31154c.mo352c(this.f31152a, 8192) == -1) {
            return -1;
        }
        return this.f31152a.read(byteBuffer);
    }

    @Override // p466i.AbstractC7954h
    public byte readByte() {
        mo540y(1L);
        return this.f31152a.readByte();
    }

    @Override // p466i.AbstractC7954h
    public void readFully(byte[] bArr) {
        C7603l.m1980e(bArr, "sink");
        try {
            mo540y(bArr.length);
            this.f31152a.readFully(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (this.f31152a.m666d0() > 0) {
                C7949f c7949f = this.f31152a;
                int m677P = c7949f.m677P(bArr, i, (int) c7949f.m666d0());
                if (m677P == -1) {
                    throw new AssertionError();
                }
                i += m677P;
            }
            throw e;
        }
    }

    @Override // p466i.AbstractC7954h
    public int readInt() {
        mo540y(4L);
        return this.f31152a.readInt();
    }

    @Override // p466i.AbstractC7954h
    public long readLong() {
        mo540y(8L);
        return this.f31152a.readLong();
    }

    @Override // p466i.AbstractC7954h
    public short readShort() {
        mo540y(2L);
        return this.f31152a.readShort();
    }

    @Override // p466i.AbstractC7954h
    public void skip(long j) {
        if (!this.f31153b) {
            while (j > 0) {
                if (this.f31152a.m666d0() == 0 && this.f31154c.mo352c(this.f31152a, 8192) == -1) {
                    throw new EOFException();
                }
                long min = Math.min(j, this.f31152a.m666d0());
                this.f31152a.skip(min);
                j -= min;
            }
            return;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p466i.AbstractC7954h
    /* renamed from: t */
    public C7955i mo544t() {
        this.f31152a.mo565r(this.f31154c);
        return this.f31152a.mo544t();
    }

    public String toString() {
        return "buffer(" + this.f31154c + ')';
    }

    @Override // p466i.AbstractC7954h
    /* renamed from: u */
    public String mo543u() {
        return mo547m(Long.MAX_VALUE);
    }

    @Override // p466i.AbstractC7954h
    /* renamed from: v */
    public byte[] mo542v(long j) {
        mo540y(j);
        return this.f31152a.mo542v(j);
    }

    @Override // p466i.AbstractC7954h
    /* renamed from: x */
    public long mo541x(AbstractC7932a0 abstractC7932a0) {
        C7949f c7949f;
        C7603l.m1980e(abstractC7932a0, "sink");
        long j = 0;
        while (true) {
            int i = (this.f31154c.mo352c(this.f31152a, 8192) > (-1L) ? 1 : (this.f31154c.mo352c(this.f31152a, 8192) == (-1L) ? 0 : -1));
            c7949f = this.f31152a;
            if (i == 0) {
                break;
            }
            long m689D = c7949f.m689D();
            if (m689D > 0) {
                j += m689D;
                abstractC7932a0.mo566q(this.f31152a, m689D);
            }
        }
        if (c7949f.m666d0() > 0) {
            long m666d0 = j + this.f31152a.m666d0();
            C7949f c7949f2 = this.f31152a;
            abstractC7932a0.mo566q(c7949f2, c7949f2.m666d0());
            return m666d0;
        }
        return j;
    }

    @Override // p466i.AbstractC7954h
    /* renamed from: y */
    public void mo540y(long j) {
        if (m557E(j)) {
            return;
        }
        throw new EOFException();
    }
}
