package p460i;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import p421f.p424c0.C7104b;
import p421f.p435x.p437c.C7261l;
import p460i.p461d0.C7580a;

/* renamed from: i.v */
/* loaded from: classes2.dex */
public final class C7604v implements AbstractC7588h {

    /* renamed from: a */
    public final C7584f f30280a = new C7584f();

    /* renamed from: b */
    public boolean f30281b;

    /* renamed from: c */
    public final AbstractC7570b0 f30282c;

    /* renamed from: i.v$a */
    /* loaded from: classes2.dex */
    public static final class C7605a extends InputStream {
        C7605a() {
            C7604v.this = r1;
        }

        @Override // java.io.InputStream
        public int available() {
            C7604v c7604v = C7604v.this;
            if (!c7604v.f30281b) {
                return (int) Math.min(c7604v.f30280a.m626X(), (long) SubsamplingScaleImageView.TILE_SIZE_AUTO);
            }
            throw new IOException("closed");
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            C7604v.this.close();
        }

        @Override // java.io.InputStream
        public int read() {
            C7604v c7604v = C7604v.this;
            if (!c7604v.f30281b) {
                if (c7604v.f30280a.m626X() == 0) {
                    C7604v c7604v2 = C7604v.this;
                    if (c7604v2.f30282c.mo320c(c7604v2.f30280a, 8192) == -1) {
                        return -1;
                    }
                }
                return C7604v.this.f30280a.readByte() & 255;
            }
            throw new IOException("closed");
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            C7261l.m1863e(bArr, "data");
            if (!C7604v.this.f30281b) {
                C7571c.m684b(bArr.length, i, i2);
                if (C7604v.this.f30280a.m626X() == 0) {
                    C7604v c7604v = C7604v.this;
                    if (c7604v.f30282c.mo320c(c7604v.f30280a, 8192) == -1) {
                        return -1;
                    }
                }
                return C7604v.this.f30280a.m634K(bArr, i, i2);
            }
            throw new IOException("closed");
        }

        public String toString() {
            return C7604v.this + ".inputStream()";
        }
    }

    public C7604v(AbstractC7570b0 abstractC7570b0) {
        C7261l.m1863e(abstractC7570b0, "source");
        this.f30282c = abstractC7570b0;
    }

    @Override // p460i.AbstractC7588h
    /* renamed from: A */
    public int mo529A(C7600s c7600s) {
        C7261l.m1863e(c7600s, "options");
        if (!this.f30281b) {
            while (true) {
                int m653c = C7580a.m653c(this.f30280a, c7600s, true);
                if (m653c == -2) {
                    if (this.f30282c.mo320c(this.f30280a, 8192) == -1) {
                        break;
                    }
                } else if (m653c != -1) {
                    this.f30280a.skip(c7600s.m543e()[m653c].m597s());
                    return m653c;
                }
            }
            return -1;
        }
        throw new IllegalStateException("closed".toString());
    }

    /* renamed from: B */
    public short m528B() {
        mo511w(2L);
        return this.f30280a.m631N();
    }

    /* renamed from: C */
    public boolean m527C(long j) {
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        } else if (!(!this.f30281b)) {
            throw new IllegalStateException("closed".toString());
        } else {
            while (this.f30280a.m626X() < j) {
                if (this.f30282c.mo320c(this.f30280a, 8192) == -1) {
                    return false;
                }
            }
            return true;
        }
    }

    @Override // p460i.AbstractC7588h
    /* renamed from: a */
    public C7589i mo526a(long j) {
        mo511w(j);
        return this.f30280a.mo526a(j);
    }

    /* renamed from: b */
    public long m525b(byte b) {
        return m524d(b, 0L, Long.MAX_VALUE);
    }

    @Override // p460i.AbstractC7570b0
    /* renamed from: c */
    public long mo320c(C7584f c7584f, long j) {
        C7261l.m1863e(c7584f, "sink");
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        } else if (!(true ^ this.f30281b)) {
            throw new IllegalStateException("closed".toString());
        } else {
            if (this.f30280a.m626X() == 0 && this.f30282c.mo320c(this.f30280a, 8192) == -1) {
                return -1L;
            }
            return this.f30280a.mo320c(c7584f, Math.min(j, this.f30280a.m626X()));
        }
    }

    @Override // p460i.AbstractC7570b0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f30281b) {
            return;
        }
        this.f30281b = true;
        this.f30282c.close();
        this.f30280a.m622b();
    }

    /* renamed from: d */
    public long m524d(byte b, long j, long j2) {
        boolean z = true;
        if (!this.f30281b) {
            if (0 > j || j2 < j) {
                z = false;
            }
            if (!z) {
                throw new IllegalArgumentException(("fromIndex=" + j + " toIndex=" + j2).toString());
            }
            while (j < j2) {
                long m638G = this.f30280a.m638G(b, j, j2);
                if (m638G != -1) {
                    return m638G;
                }
                long m626X = this.f30280a.m626X();
                if (m626X >= j2 || this.f30282c.mo320c(this.f30280a, 8192) == -1) {
                    return -1L;
                }
                j = Math.max(j, m626X);
            }
            return -1L;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p460i.AbstractC7588h, p460i.AbstractC7587g
    /* renamed from: e */
    public C7584f mo523e() {
        return this.f30280a;
    }

    @Override // p460i.AbstractC7570b0
    /* renamed from: f */
    public C7572c0 mo522f() {
        return this.f30282c.mo522f();
    }

    @Override // p460i.AbstractC7588h
    /* renamed from: g */
    public byte[] mo521g() {
        this.f30280a.mo533p(this.f30282c);
        return this.f30280a.mo521g();
    }

    @Override // p460i.AbstractC7588h
    /* renamed from: h */
    public boolean mo520h() {
        if (!this.f30281b) {
            return this.f30280a.mo520h() && this.f30282c.mo320c(this.f30280a, (long) 8192) == -1;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f30281b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002c, code lost:
        if (r9 == 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
        r1 = new java.lang.StringBuilder();
        r1.append("Expected leading [0-9] or '-' character but was 0x");
        r2 = p421f.p424c0.C7104b.m2202a(16);
        r2 = p421f.p424c0.C7104b.m2202a(r2);
        r2 = java.lang.Integer.toString(r8, r2);
        p421f.p435x.p437c.C7261l.m1864d(r2, "java.lang.Integer.toStri…(this, checkRadix(radix))");
        r1.append(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0058, code lost:
        throw new java.lang.NumberFormatException(r1.toString());
     */
    @Override // p460i.AbstractC7588h
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo519j() {
        mo511w(1L);
        long j = 0;
        while (true) {
            long j2 = j + 1;
            if (!m527C(j2)) {
                break;
            }
            byte m639F = this.f30280a.m639F(j);
            if ((m639F < ((byte) 48) || m639F > ((byte) 57)) && !(j == 0 && m639F == ((byte) 45))) {
                break;
            }
            j = j2;
        }
        return this.f30280a.mo519j();
    }

    @Override // p460i.AbstractC7588h
    /* renamed from: k */
    public String mo518k(long j) {
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("limit < 0: " + j).toString());
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        byte b = (byte) 10;
        long m524d = m524d(b, 0L, j2);
        if (m524d != -1) {
            return C7580a.m654b(this.f30280a, m524d);
        }
        if (j2 < Long.MAX_VALUE && m527C(j2) && this.f30280a.m639F(j2 - 1) == ((byte) 13) && m527C(1 + j2) && this.f30280a.m639F(j2) == b) {
            return C7580a.m654b(this.f30280a, j2);
        }
        C7584f c7584f = new C7584f();
        C7584f c7584f2 = this.f30280a;
        c7584f2.m641D(c7584f, 0L, Math.min(32, c7584f2.m626X()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f30280a.m626X(), j) + " content=" + c7584f.mo515r().mo495i() + "…");
    }

    /* renamed from: l */
    public int m517l() {
        mo511w(4L);
        return this.f30280a.m632M();
    }

    @Override // p460i.AbstractC7588h
    /* renamed from: n */
    public String mo516n(Charset charset) {
        C7261l.m1863e(charset, "charset");
        this.f30280a.mo533p(this.f30282c);
        return this.f30280a.mo516n(charset);
    }

    @Override // p460i.AbstractC7588h
    /* renamed from: r */
    public C7589i mo515r() {
        this.f30280a.mo533p(this.f30282c);
        return this.f30280a.mo515r();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        C7261l.m1863e(byteBuffer, "sink");
        if (this.f30280a.m626X() == 0 && this.f30282c.mo320c(this.f30280a, 8192) == -1) {
            return -1;
        }
        return this.f30280a.read(byteBuffer);
    }

    @Override // p460i.AbstractC7588h
    public byte readByte() {
        mo511w(1L);
        return this.f30280a.readByte();
    }

    @Override // p460i.AbstractC7588h
    public int readInt() {
        mo511w(4L);
        return this.f30280a.readInt();
    }

    @Override // p460i.AbstractC7588h
    public short readShort() {
        mo511w(2L);
        return this.f30280a.readShort();
    }

    @Override // p460i.AbstractC7588h
    /* renamed from: s */
    public String mo514s() {
        return mo518k(Long.MAX_VALUE);
    }

    @Override // p460i.AbstractC7588h
    public void skip(long j) {
        if (!this.f30281b) {
            while (j > 0) {
                if (this.f30280a.m626X() == 0 && this.f30282c.mo320c(this.f30280a, 8192) == -1) {
                    throw new EOFException();
                }
                long min = Math.min(j, this.f30280a.m626X());
                this.f30280a.skip(min);
                j -= min;
            }
            return;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p460i.AbstractC7588h
    /* renamed from: t */
    public byte[] mo513t(long j) {
        mo511w(j);
        return this.f30280a.mo513t(j);
    }

    public String toString() {
        return "buffer(" + this.f30282c + ')';
    }

    @Override // p460i.AbstractC7588h
    /* renamed from: v */
    public long mo512v(AbstractC7610z abstractC7610z) {
        C7584f c7584f;
        C7261l.m1863e(abstractC7610z, "sink");
        long j = 0;
        while (true) {
            int i = (this.f30282c.mo320c(this.f30280a, 8192) > (-1L) ? 1 : (this.f30282c.mo320c(this.f30280a, 8192) == (-1L) ? 0 : -1));
            c7584f = this.f30280a;
            if (i == 0) {
                break;
            }
            long m643B = c7584f.m643B();
            if (m643B > 0) {
                j += m643B;
                abstractC7610z.mo484o(this.f30280a, m643B);
            }
        }
        if (c7584f.m626X() > 0) {
            long m626X = j + this.f30280a.m626X();
            C7584f c7584f2 = this.f30280a;
            abstractC7610z.mo484o(c7584f2, c7584f2.m626X());
            return m626X;
        }
        return j;
    }

    @Override // p460i.AbstractC7588h
    /* renamed from: w */
    public void mo511w(long j) {
        if (m527C(j)) {
            return;
        }
        throw new EOFException();
    }

    @Override // p460i.AbstractC7588h
    /* renamed from: y */
    public long mo510y() {
        byte m639F;
        int m2202a;
        int m2202a2;
        mo511w(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!m527C(i2)) {
                break;
            }
            m639F = this.f30280a.m639F(i);
            if ((m639F < ((byte) 48) || m639F > ((byte) 57)) && ((m639F < ((byte) 97) || m639F > ((byte) 102)) && (m639F < ((byte) 65) || m639F > ((byte) 70)))) {
                break;
            }
            i = i2;
        }
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            sb.append("Expected leading [0-9a-fA-F] character but was 0x");
            m2202a = C7104b.m2202a(16);
            m2202a2 = C7104b.m2202a(m2202a);
            String num = Integer.toString(m639F, m2202a2);
            C7261l.m1864d(num, "java.lang.Integer.toStri…(this, checkRadix(radix))");
            sb.append(num);
            throw new NumberFormatException(sb.toString());
        }
        return this.f30280a.mo510y();
    }

    @Override // p460i.AbstractC7588h
    /* renamed from: z */
    public InputStream mo509z() {
        return new C7605a();
    }
}
