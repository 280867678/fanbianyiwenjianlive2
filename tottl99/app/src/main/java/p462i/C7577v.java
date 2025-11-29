package p462i;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import p423f.p426c0.C7077b;
import p423f.p437x.p439c.C7234l;
import p462i.p463d0.C7553a;

/* renamed from: i.v */
/* loaded from: classes2.dex */
public final class C7577v implements AbstractC7561h {

    /* renamed from: a */
    public final C7557f f27431a = new C7557f();

    /* renamed from: b */
    public boolean f27432b;

    /* renamed from: c */
    public final AbstractC7543b0 f27433c;

    /* renamed from: i.v$a */
    /* loaded from: classes2.dex */
    public static final class C7578a extends InputStream {
        C7578a() {
            C7577v.this = r1;
        }

        @Override // java.io.InputStream
        public int available() {
            C7577v c7577v = C7577v.this;
            if (!c7577v.f27432b) {
                return (int) Math.min(c7577v.f27431a.mo25987X(), (long) SubsamplingScaleImageView.TILE_SIZE_AUTO);
            }
            throw new IOException("closed");
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            C7577v.this.close();
        }

        @Override // java.io.InputStream
        public int read() {
            C7577v c7577v = C7577v.this;
            if (!c7577v.f27432b) {
                if (c7577v.f27431a.mo25987X() == 0) {
                    C7577v c7577v2 = C7577v.this;
                    if (c7577v2.f27433c.mo25333c(c7577v2.f27431a, 8192) == -1) {
                        return -1;
                    }
                }
                return C7577v.this.f27431a.readByte() & 255;
            }
            throw new IOException("closed");
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            C7234l.m30617e(bArr, "data");
            if (!C7577v.this.f27432b) {
                C7544c.m31996b(bArr.length, i, i2);
                if (C7577v.this.f27431a.mo25987X() == 0) {
                    C7577v c7577v = C7577v.this;
                    if (c7577v.f27433c.mo25333c(c7577v.f27431a, 8192) == -1) {
                        return -1;
                    }
                }
                return C7577v.this.f27431a.mo25979K(bArr, i, i2);
            }
            throw new IOException("closed");
        }

        public String toString() {
            return C7577v.this + ".inputStream()";
        }
    }

    public C7577v(AbstractC7543b0 abstractC7543b0) {
        C7234l.m30617e(abstractC7543b0, "source");
        this.f27433c = abstractC7543b0;
    }

    @Override // p462i.AbstractC7561h
    /* renamed from: A */
    public int mo25969A(C7573s c7573s) {
        C7234l.m30617e(c7573s, "options");
        if (!this.f27432b) {
            while (true) {
                int m32041c = C7553a.m32041c(this.f27431a, c7573s, true);
                if (m32041c == -2) {
                    if (this.f27433c.mo25333c(this.f27431a, 8192) == -1) {
                        break;
                    }
                } else if (m32041c != -1) {
                    this.f27431a.skip(c7573s.mo26094e()[m32041c].mo26073s());
                    return m32041c;
                }
            }
            return -1;
        }
        throw new IllegalStateException("closed".toString());
    }

    /* renamed from: B */
    public short mo26103B() {
        mo26032w(2L);
        return this.f27431a.mo25982N();
    }

    /* renamed from: C */
    public boolean mo26104C(long j) {
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        } else if (!(!this.f27432b)) {
            throw new IllegalStateException("closed".toString());
        } else {
            while (this.f27431a.mo25987X() < j) {
                if (this.f27433c.mo25333c(this.f27431a, 8192) == -1) {
                    return false;
                }
            }
            return true;
        }
    }

    @Override // p462i.AbstractC7561h
    /* renamed from: a */
    public C7562i mo25990a(long j) {
        mo26032w(j);
        return this.f27431a.mo25990a(j);
    }

    /* renamed from: b */
    public long mo26105b(byte b) {
        return mo26106d(b, 0L, Long.MAX_VALUE);
    }

    @Override // p462i.AbstractC7543b0
    /* renamed from: c */
    public long mo25333c(C7557f c7557f, long j) {
        C7234l.m30617e(c7557f, "sink");
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        } else if (!(true ^ this.f27432b)) {
            throw new IllegalStateException("closed".toString());
        } else {
            if (this.f27431a.mo25987X() == 0 && this.f27433c.mo25333c(this.f27431a, 8192) == -1) {
                return -1L;
            }
            return this.f27431a.mo25333c(c7557f, Math.min(j, this.f27431a.mo25987X()));
        }
    }

    @Override // p462i.AbstractC7543b0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f27432b) {
            return;
        }
        this.f27432b = true;
        this.f27433c.close();
        this.f27431a.mo25992b();
    }

    /* renamed from: d */
    public long mo26106d(byte b, long j, long j2) {
        boolean z = true;
        if (!this.f27432b) {
            if (0 > j || j2 < j) {
                z = false;
            }
            if (!z) {
                throw new IllegalArgumentException(("fromIndex=" + j + " toIndex=" + j2).toString());
            }
            while (j < j2) {
                long mo25975G = this.f27431a.mo25975G(b, j, j2);
                if (mo25975G != -1) {
                    return mo25975G;
                }
                long mo25987X = this.f27431a.mo25987X();
                if (mo25987X >= j2 || this.f27433c.mo25333c(this.f27431a, 8192) == -1) {
                    return -1L;
                }
                j = Math.max(j, mo25987X);
            }
            return -1L;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p462i.AbstractC7561h, p462i.AbstractC7560g
    /* renamed from: e */
    public C7557f mo25998e() {
        return this.f27431a;
    }

    @Override // p462i.AbstractC7543b0
    /* renamed from: f */
    public C7545c0 mo25334f() {
        return this.f27433c.mo25334f();
    }

    @Override // p462i.AbstractC7561h
    /* renamed from: g */
    public byte[] mo26002g() {
        this.f27431a.mo26019p(this.f27433c);
        return this.f27431a.mo26002g();
    }

    @Override // p462i.AbstractC7561h
    /* renamed from: h */
    public boolean mo26004h() {
        if (!this.f27432b) {
            return this.f27431a.mo26004h() && this.f27433c.mo25333c(this.f27431a, (long) 8192) == -1;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f27432b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002c, code lost:
        if (r9 == 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
        r1 = new java.lang.StringBuilder();
        r1.append("Expected leading [0-9] or '-' character but was 0x");
        r2 = p423f.p426c0.C7077b.m30256a(16);
        r2 = p423f.p426c0.C7077b.m30256a(r2);
        r2 = java.lang.Integer.toString(r8, r2);
        p423f.p437x.p439c.C7234l.m30616d(r2, "java.lang.Integer.toStri…(this, checkRadix(radix))");
        r1.append(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0058, code lost:
        throw new java.lang.NumberFormatException(r1.toString());
     */
    @Override // p462i.AbstractC7561h
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo26010j() {
        mo26032w(1L);
        long j = 0;
        while (true) {
            long j2 = j + 1;
            if (!mo26104C(j2)) {
                break;
            }
            byte mo25974F = this.f27431a.mo25974F(j);
            if ((mo25974F < ((byte) 48) || mo25974F > ((byte) 57)) && !(j == 0 && mo25974F == ((byte) 45))) {
                break;
            }
            j = j2;
        }
        return this.f27431a.mo26010j();
    }

    @Override // p462i.AbstractC7561h
    /* renamed from: k */
    public String mo26012k(long j) {
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("limit < 0: " + j).toString());
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        byte b = (byte) 10;
        long mo26106d = mo26106d(b, 0L, j2);
        if (mo26106d != -1) {
            return C7553a.m32040b(this.f27431a, mo26106d);
        }
        if (j2 < Long.MAX_VALUE && mo26104C(j2) && this.f27431a.mo25974F(j2 - 1) == ((byte) 13) && mo26104C(1 + j2) && this.f27431a.mo25974F(j2) == b) {
            return C7553a.m32040b(this.f27431a, j2);
        }
        C7557f c7557f = new C7557f();
        C7557f c7557f2 = this.f27431a;
        c7557f2.mo25972D(c7557f, 0L, Math.min(32, c7557f2.mo25987X()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f27431a.mo25987X(), j) + " content=" + c7557f.mo26021r().mo26063i() + "…");
    }

    /* renamed from: l */
    public int mo26108l() {
        mo26032w(4L);
        return this.f27431a.mo25981M();
    }

    @Override // p462i.AbstractC7561h
    /* renamed from: n */
    public String mo26017n(Charset charset) {
        C7234l.m30617e(charset, "charset");
        this.f27431a.mo26019p(this.f27433c);
        return this.f27431a.mo26017n(charset);
    }

    @Override // p462i.AbstractC7561h
    /* renamed from: r */
    public C7562i mo26021r() {
        this.f27431a.mo26019p(this.f27433c);
        return this.f27431a.mo26021r();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        C7234l.m30617e(byteBuffer, "sink");
        if (this.f27431a.mo25987X() == 0 && this.f27433c.mo25333c(this.f27431a, 8192) == -1) {
            return -1;
        }
        return this.f27431a.read(byteBuffer);
    }

    @Override // p462i.AbstractC7561h
    public byte readByte() {
        mo26032w(1L);
        return this.f27431a.readByte();
    }

    @Override // p462i.AbstractC7561h
    public int readInt() {
        mo26032w(4L);
        return this.f27431a.readInt();
    }

    @Override // p462i.AbstractC7561h
    public short readShort() {
        mo26032w(2L);
        return this.f27431a.readShort();
    }

    @Override // p462i.AbstractC7561h
    /* renamed from: s */
    public String mo26026s() {
        return mo26012k(Long.MAX_VALUE);
    }

    @Override // p462i.AbstractC7561h
    public void skip(long j) {
        if (!this.f27432b) {
            while (j > 0) {
                if (this.f27431a.mo25987X() == 0 && this.f27433c.mo25333c(this.f27431a, 8192) == -1) {
                    throw new EOFException();
                }
                long min = Math.min(j, this.f27431a.mo25987X());
                this.f27431a.skip(min);
                j -= min;
            }
            return;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p462i.AbstractC7561h
    /* renamed from: t */
    public byte[] mo26028t(long j) {
        mo26032w(j);
        return this.f27431a.mo26028t(j);
    }

    public String toString() {
        return "buffer(" + this.f27433c + ')';
    }

    @Override // p462i.AbstractC7561h
    /* renamed from: v */
    public long mo26031v(AbstractC7583z abstractC7583z) {
        C7557f c7557f;
        C7234l.m30617e(abstractC7583z, "sink");
        long j = 0;
        while (true) {
            int i = (this.f27433c.mo25333c(this.f27431a, 8192) > (-1L) ? 1 : (this.f27433c.mo25333c(this.f27431a, 8192) == (-1L) ? 0 : -1));
            c7557f = this.f27431a;
            if (i == 0) {
                break;
            }
            long mo25970B = c7557f.mo25970B();
            if (mo25970B > 0) {
                j += mo25970B;
                abstractC7583z.mo25384o(this.f27431a, mo25970B);
            }
        }
        if (c7557f.mo25987X() > 0) {
            long mo25987X = j + this.f27431a.mo25987X();
            C7557f c7557f2 = this.f27431a;
            abstractC7583z.mo25384o(c7557f2, c7557f2.mo25987X());
            return mo25987X;
        }
        return j;
    }

    @Override // p462i.AbstractC7561h
    /* renamed from: w */
    public void mo26032w(long j) {
        if (mo26104C(j)) {
            return;
        }
        throw new EOFException();
    }

    @Override // p462i.AbstractC7561h
    /* renamed from: y */
    public long mo26040y() {
        byte mo25974F;
        int m30256a;
        int m30256a2;
        mo26032w(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!mo26104C(i2)) {
                break;
            }
            mo25974F = this.f27431a.mo25974F(i);
            if ((mo25974F < ((byte) 48) || mo25974F > ((byte) 57)) && ((mo25974F < ((byte) 97) || mo25974F > ((byte) 102)) && (mo25974F < ((byte) 65) || mo25974F > ((byte) 70)))) {
                break;
            }
            i = i2;
        }
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            sb.append("Expected leading [0-9a-fA-F] character but was 0x");
            m30256a = C7077b.m30256a(16);
            m30256a2 = C7077b.m30256a(m30256a);
            String num = Integer.toString(mo25974F, m30256a2);
            C7234l.m30616d(num, "java.lang.Integer.toStri…(this, checkRadix(radix))");
            sb.append(num);
            throw new NumberFormatException(sb.toString());
        }
        return this.f27431a.mo26040y();
    }

    @Override // p462i.AbstractC7561h
    /* renamed from: z */
    public InputStream mo26041z() {
        return new C7578a();
    }
}
