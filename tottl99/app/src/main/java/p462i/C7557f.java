package p462i;

import com.arialyy.aria.util.BufferedRandomAccessFile;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.EOFException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.util.Objects;
import p423f.p426c0.C7079d;
import p423f.p427s.C7136g;
import p423f.p437x.p439c.C7234l;
import p462i.p463d0.C7553a;

/* renamed from: i.f */
/* loaded from: classes2.dex */
public final class C7557f implements AbstractC7561h, AbstractC7560g, Cloneable, ByteChannel {

    /* renamed from: a */
    public C7579w f27399a;

    /* renamed from: b */
    private long f27400b;

    /* renamed from: i.f$a */
    /* loaded from: classes2.dex */
    public static final class C7558a extends InputStream {
        C7558a() {
            C7557f.this = r1;
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(C7557f.this.mo25987X(), (long) SubsamplingScaleImageView.TILE_SIZE_AUTO);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.InputStream
        public int read() {
            if (C7557f.this.mo25987X() > 0) {
                return C7557f.this.readByte() & 255;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            C7234l.m30617e(bArr, "sink");
            return C7557f.this.mo25979K(bArr, i, i2);
        }

        public String toString() {
            return C7557f.this + ".inputStream()";
        }
    }

    /* renamed from: i.f$b */
    /* loaded from: classes2.dex */
    public static final class C7559b extends OutputStream {
        C7559b() {
            C7557f.this = r1;
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }

        public String toString() {
            return C7557f.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i) {
            C7557f.this.writeByte(i);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
            C7234l.m30617e(bArr, "data");
            C7557f.this.write(bArr, i, i2);
        }
    }

    @Override // p462i.AbstractC7561h
    /* renamed from: A */
    public int mo25969A(C7573s c7573s) {
        C7234l.m30617e(c7573s, "options");
        int m32042d = C7553a.m32042d(this, c7573s, false, 2, null);
        if (m32042d == -1) {
            return -1;
        }
        skip(c7573s.mo26094e()[m32042d].mo26073s());
        return m32042d;
    }

    /* renamed from: B */
    public final long mo25970B() {
        long mo25987X = mo25987X();
        if (mo25987X == 0) {
            return 0L;
        }
        C7579w c7579w = this.f27399a;
        C7234l.m30615c(c7579w);
        C7579w c7579w2 = c7579w.f27442h;
        C7234l.m30615c(c7579w2);
        int i = c7579w2.f27438d;
        if (i < 8192 && c7579w2.f27440f) {
            mo25987X -= i - c7579w2.f27437c;
        }
        return mo25987X;
    }

    /* renamed from: C */
    public final C7557f mo25971C() {
        C7557f c7557f = new C7557f();
        if (mo25987X() != 0) {
            C7579w c7579w = this.f27399a;
            C7234l.m30615c(c7579w);
            C7579w mo26119d = c7579w.mo26119d();
            c7557f.f27399a = mo26119d;
            mo26119d.f27442h = mo26119d;
            mo26119d.f27441g = mo26119d;
            for (C7579w c7579w2 = c7579w.f27441g; c7579w2 != c7579w; c7579w2 = c7579w2.f27441g) {
                C7579w c7579w3 = mo26119d.f27442h;
                C7234l.m30615c(c7579w3);
                C7234l.m30615c(c7579w2);
                c7579w3.mo26118c(c7579w2.mo26119d());
            }
            c7557f.mo25986R(mo25987X());
        }
        return c7557f;
    }

    /* renamed from: D */
    public final C7557f mo25972D(C7557f c7557f, long j, long j2) {
        C7234l.m30617e(c7557f, "out");
        C7544c.m31996b(mo25987X(), j, j2);
        if (j2 != 0) {
            c7557f.mo25986R(c7557f.mo25987X() + j2);
            C7579w c7579w = this.f27399a;
            while (true) {
                C7234l.m30615c(c7579w);
                int i = c7579w.f27438d;
                int i2 = c7579w.f27437c;
                if (j >= i - i2) {
                    j -= i - i2;
                    c7579w = c7579w.f27441g;
                }
            }
            while (j2 > 0) {
                C7234l.m30615c(c7579w);
                C7579w mo26119d = c7579w.mo26119d();
                int i3 = mo26119d.f27437c + ((int) j);
                mo26119d.f27437c = i3;
                mo26119d.f27438d = Math.min(i3 + ((int) j2), mo26119d.f27438d);
                C7579w c7579w2 = c7557f.f27399a;
                if (c7579w2 == null) {
                    mo26119d.f27442h = mo26119d;
                    mo26119d.f27441g = mo26119d;
                    c7557f.f27399a = mo26119d;
                } else {
                    C7234l.m30615c(c7579w2);
                    C7579w c7579w3 = c7579w2.f27442h;
                    C7234l.m30615c(c7579w3);
                    c7579w3.mo26118c(mo26119d);
                }
                j2 -= mo26119d.f27438d - mo26119d.f27437c;
                c7579w = c7579w.f27441g;
                j = 0;
            }
        }
        return this;
    }

    @Override // p462i.AbstractC7560g
    /* renamed from: E */
    public C7557f mo26007i() {
        return this;
    }

    /* renamed from: F */
    public final byte mo25974F(long j) {
        C7544c.m31996b(mo25987X(), j, 1L);
        C7579w c7579w = this.f27399a;
        if (c7579w == null) {
            C7234l.m30615c(null);
            throw null;
        } else if (mo25987X() - j < j) {
            long mo25987X = mo25987X();
            while (mo25987X > j) {
                c7579w = c7579w.f27442h;
                C7234l.m30615c(c7579w);
                mo25987X -= c7579w.f27438d - c7579w.f27437c;
            }
            C7234l.m30615c(c7579w);
            return c7579w.f27436b[(int) ((c7579w.f27437c + j) - mo25987X)];
        } else {
            long j2 = 0;
            while (true) {
                long j3 = (c7579w.f27438d - c7579w.f27437c) + j2;
                if (j3 > j) {
                    C7234l.m30615c(c7579w);
                    return c7579w.f27436b[(int) ((c7579w.f27437c + j) - j2)];
                }
                c7579w = c7579w.f27441g;
                C7234l.m30615c(c7579w);
                j2 = j3;
            }
        }
    }

    /* renamed from: G */
    public long mo25975G(byte b, long j, long j2) {
        C7579w c7579w;
        int i;
        long j3 = 0;
        if (!(0 <= j && j2 >= j)) {
            throw new IllegalArgumentException(("size=" + mo25987X() + " fromIndex=" + j + " toIndex=" + j2).toString());
        }
        if (j2 > mo25987X()) {
            j2 = mo25987X();
        }
        if (j == j2 || (c7579w = this.f27399a) == null) {
            return -1L;
        }
        if (mo25987X() - j < j) {
            j3 = mo25987X();
            while (j3 > j) {
                c7579w = c7579w.f27442h;
                C7234l.m30615c(c7579w);
                j3 -= c7579w.f27438d - c7579w.f27437c;
            }
            while (j3 < j2) {
                byte[] bArr = c7579w.f27436b;
                int min = (int) Math.min(c7579w.f27438d, (c7579w.f27437c + j2) - j3);
                i = (int) ((c7579w.f27437c + j) - j3);
                while (i < min) {
                    if (bArr[i] != b) {
                        i++;
                    }
                }
                j3 += c7579w.f27438d - c7579w.f27437c;
                c7579w = c7579w.f27441g;
                C7234l.m30615c(c7579w);
                j = j3;
            }
            return -1L;
        }
        while (true) {
            long j4 = (c7579w.f27438d - c7579w.f27437c) + j3;
            if (j4 > j) {
                break;
            }
            c7579w = c7579w.f27441g;
            C7234l.m30615c(c7579w);
            j3 = j4;
        }
        while (j3 < j2) {
            byte[] bArr2 = c7579w.f27436b;
            int min2 = (int) Math.min(c7579w.f27438d, (c7579w.f27437c + j2) - j3);
            i = (int) ((c7579w.f27437c + j) - j3);
            while (i < min2) {
                if (bArr2[i] != b) {
                    i++;
                }
            }
            j3 += c7579w.f27438d - c7579w.f27437c;
            c7579w = c7579w.f27441g;
            C7234l.m30615c(c7579w);
            j = j3;
        }
        return -1L;
        return (i - c7579w.f27437c) + j3;
    }

    /* renamed from: H */
    public long mo25976H(C7562i c7562i) {
        C7234l.m30617e(c7562i, "targetBytes");
        return mo25977I(c7562i, 0L);
    }

    /* renamed from: I */
    public long mo25977I(C7562i c7562i, long j) {
        int i;
        C7234l.m30617e(c7562i, "targetBytes");
        long j2 = 0;
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j).toString());
        }
        C7579w c7579w = this.f27399a;
        if (c7579w == null) {
            return -1L;
        }
        if (mo25987X() - j < j) {
            j2 = mo25987X();
            while (j2 > j) {
                c7579w = c7579w.f27442h;
                C7234l.m30615c(c7579w);
                j2 -= c7579w.f27438d - c7579w.f27437c;
            }
            if (c7562i.mo26073s() == 2) {
                byte mo26056d = c7562i.mo26056d(0);
                byte mo26056d2 = c7562i.mo26056d(1);
                while (j2 < mo25987X()) {
                    byte[] bArr = c7579w.f27436b;
                    i = (int) ((c7579w.f27437c + j) - j2);
                    int i2 = c7579w.f27438d;
                    while (i < i2) {
                        byte b = bArr[i];
                        if (b != mo26056d && b != mo26056d2) {
                            i++;
                        }
                    }
                    j2 += c7579w.f27438d - c7579w.f27437c;
                    c7579w = c7579w.f27441g;
                    C7234l.m30615c(c7579w);
                    j = j2;
                }
                return -1L;
            }
            byte[] mo26064j = c7562i.mo26064j();
            while (j2 < mo25987X()) {
                byte[] bArr2 = c7579w.f27436b;
                i = (int) ((c7579w.f27437c + j) - j2);
                int i3 = c7579w.f27438d;
                while (i < i3) {
                    byte b2 = bArr2[i];
                    for (byte b3 : mo26064j) {
                        if (b2 != b3) {
                        }
                    }
                    i++;
                }
                j2 += c7579w.f27438d - c7579w.f27437c;
                c7579w = c7579w.f27441g;
                C7234l.m30615c(c7579w);
                j = j2;
            }
            return -1L;
        }
        while (true) {
            long j3 = (c7579w.f27438d - c7579w.f27437c) + j2;
            if (j3 > j) {
                break;
            }
            c7579w = c7579w.f27441g;
            C7234l.m30615c(c7579w);
            j2 = j3;
        }
        if (c7562i.mo26073s() == 2) {
            byte mo26056d3 = c7562i.mo26056d(0);
            byte mo26056d4 = c7562i.mo26056d(1);
            while (j2 < mo25987X()) {
                byte[] bArr3 = c7579w.f27436b;
                i = (int) ((c7579w.f27437c + j) - j2);
                int i4 = c7579w.f27438d;
                while (i < i4) {
                    byte b4 = bArr3[i];
                    if (b4 != mo26056d3 && b4 != mo26056d4) {
                        i++;
                    }
                }
                j2 += c7579w.f27438d - c7579w.f27437c;
                c7579w = c7579w.f27441g;
                C7234l.m30615c(c7579w);
                j = j2;
            }
            return -1L;
        }
        byte[] mo26064j2 = c7562i.mo26064j();
        while (j2 < mo25987X()) {
            byte[] bArr4 = c7579w.f27436b;
            i = (int) ((c7579w.f27437c + j) - j2);
            int i5 = c7579w.f27438d;
            while (i < i5) {
                byte b5 = bArr4[i];
                for (byte b6 : mo26064j2) {
                    if (b5 != b6) {
                    }
                }
                i++;
            }
            j2 += c7579w.f27438d - c7579w.f27437c;
            c7579w = c7579w.f27441g;
            C7234l.m30615c(c7579w);
            j = j2;
        }
        return -1L;
        return (i - c7579w.f27437c) + j2;
    }

    /* renamed from: J */
    public OutputStream mo25978J() {
        return new C7559b();
    }

    /* renamed from: K */
    public int mo25979K(byte[] bArr, int i, int i2) {
        C7234l.m30617e(bArr, "sink");
        C7544c.m31996b(bArr.length, i, i2);
        C7579w c7579w = this.f27399a;
        if (c7579w != null) {
            int min = Math.min(i2, c7579w.f27438d - c7579w.f27437c);
            byte[] bArr2 = c7579w.f27436b;
            int i3 = c7579w.f27437c;
            C7136g.m30433c(bArr2, bArr, i, i3, i3 + min);
            c7579w.f27437c += min;
            mo25986R(mo25987X() - min);
            if (c7579w.f27437c != c7579w.f27438d) {
                return min;
            }
            this.f27399a = c7579w.mo26117b();
            C7581x.m32267b(c7579w);
            return min;
        }
        return -1;
    }

    /* renamed from: L */
    public void mo25980L(byte[] bArr) {
        C7234l.m30617e(bArr, "sink");
        int i = 0;
        while (i < bArr.length) {
            int mo25979K = mo25979K(bArr, i, bArr.length - i);
            if (mo25979K == -1) {
                throw new EOFException();
            }
            i += mo25979K;
        }
    }

    /* renamed from: M */
    public int mo25981M() {
        return C7544c.m31997c(readInt());
    }

    /* renamed from: N */
    public short mo25982N() {
        return C7544c.m31998d(readShort());
    }

    /* renamed from: O */
    public String mo25983O(long j, Charset charset) {
        C7234l.m30617e(charset, "charset");
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (!(i >= 0 && j <= ((long) SubsamplingScaleImageView.TILE_SIZE_AUTO))) {
            throw new IllegalArgumentException(("byteCount: " + j).toString());
        } else if (this.f27400b < j) {
            throw new EOFException();
        } else {
            if (i == 0) {
                return "";
            }
            C7579w c7579w = this.f27399a;
            C7234l.m30615c(c7579w);
            int i2 = c7579w.f27437c;
            if (i2 + j > c7579w.f27438d) {
                return new String(mo26028t(j), charset);
            }
            int i3 = (int) j;
            String str = new String(c7579w.f27436b, i2, i3, charset);
            int i4 = c7579w.f27437c + i3;
            c7579w.f27437c = i4;
            this.f27400b -= j;
            if (i4 == c7579w.f27438d) {
                this.f27399a = c7579w.mo26117b();
                C7581x.m32267b(c7579w);
            }
            return str;
        }
    }

    /* renamed from: P */
    public String mo25984P() {
        return mo25983O(this.f27400b, C7079d.f26255a);
    }

    /* renamed from: Q */
    public String mo25985Q(long j) {
        return mo25983O(j, C7079d.f26255a);
    }

    /* renamed from: R */
    public final void mo25986R(long j) {
        this.f27400b = j;
    }

    /* renamed from: X */
    public final long mo25987X() {
        return this.f27400b;
    }

    /* renamed from: Y */
    public final C7562i mo25988Y() {
        if (mo25987X() <= ((long) SubsamplingScaleImageView.TILE_SIZE_AUTO)) {
            return mo25989Z((int) mo25987X());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + mo25987X()).toString());
    }

    /* renamed from: Z */
    public final C7562i mo25989Z(int i) {
        if (i == 0) {
            return C7562i.f27403a;
        }
        C7544c.m31996b(mo25987X(), 0L, i);
        C7579w c7579w = this.f27399a;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            C7234l.m30615c(c7579w);
            int i5 = c7579w.f27438d;
            int i6 = c7579w.f27437c;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            c7579w = c7579w.f27441g;
        }
        byte[][] bArr = new byte[i4];
        int[] iArr = new int[i4 * 2];
        C7579w c7579w2 = this.f27399a;
        int i7 = 0;
        while (i2 < i) {
            C7234l.m30615c(c7579w2);
            bArr[i7] = c7579w2.f27436b;
            i2 += c7579w2.f27438d - c7579w2.f27437c;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = c7579w2.f27437c;
            c7579w2.f27439e = true;
            i7++;
            c7579w2 = c7579w2.f27441g;
        }
        return new C7582y(bArr, iArr);
    }

    @Override // p462i.AbstractC7561h
    /* renamed from: a */
    public C7562i mo25990a(long j) {
        if (!(j >= 0 && j <= ((long) SubsamplingScaleImageView.TILE_SIZE_AUTO))) {
            throw new IllegalArgumentException(("byteCount: " + j).toString());
        } else if (mo25987X() < j) {
            throw new EOFException();
        } else {
            if (j < 4096) {
                return new C7562i(mo26028t(j));
            }
            C7562i mo25989Z = mo25989Z((int) j);
            skip(j);
            return mo25989Z;
        }
    }

    /* renamed from: a0 */
    public final C7579w mo25991a0(int i) {
        boolean z = true;
        if (i < 1 || i > 8192) {
            z = false;
        }
        if (z) {
            C7579w c7579w = this.f27399a;
            if (c7579w != null) {
                C7234l.m30615c(c7579w);
                C7579w c7579w2 = c7579w.f27442h;
                C7234l.m30615c(c7579w2);
                return (c7579w2.f27438d + i > 8192 || !c7579w2.f27440f) ? c7579w2.mo26118c(C7581x.m32268c()) : c7579w2;
            }
            C7579w m32268c = C7581x.m32268c();
            this.f27399a = m32268c;
            m32268c.f27442h = m32268c;
            m32268c.f27441g = m32268c;
            return m32268c;
        }
        throw new IllegalArgumentException("unexpected capacity".toString());
    }

    /* renamed from: b */
    public final void mo25992b() {
        skip(mo25987X());
    }

    @Override // p462i.AbstractC7560g
    /* renamed from: b0 */
    public C7557f mo26030u(C7562i c7562i) {
        C7234l.m30617e(c7562i, "byteString");
        c7562i.mo26078w(this, 0, c7562i.mo26073s());
        return this;
    }

    @Override // p462i.AbstractC7543b0
    /* renamed from: c */
    public long mo25333c(C7557f c7557f, long j) {
        C7234l.m30617e(c7557f, "sink");
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        } else if (mo25987X() == 0) {
            return -1L;
        } else {
            if (j > mo25987X()) {
                j = mo25987X();
            }
            c7557f.mo25384o(this, j);
            return j;
        }
    }

    @Override // p462i.AbstractC7560g
    /* renamed from: c0 */
    public C7557f write(byte[] bArr) {
        C7234l.m30617e(bArr, "source");
        return write(bArr, 0, bArr.length);
    }

    @Override // p462i.AbstractC7543b0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    /* renamed from: d */
    public C7557f clone() {
        return mo25971C();
    }

    @Override // p462i.AbstractC7560g
    /* renamed from: d0 */
    public C7557f write(byte[] bArr, int i, int i2) {
        C7234l.m30617e(bArr, "source");
        long j = i2;
        C7544c.m31996b(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            C7579w mo25991a0 = mo25991a0(1);
            int min = Math.min(i3 - i, 8192 - mo25991a0.f27438d);
            int i4 = i + min;
            C7136g.m30433c(bArr, mo25991a0.f27436b, mo25991a0.f27438d, i, i4);
            mo25991a0.f27438d += min;
            i = i4;
        }
        mo25986R(mo25987X() + j);
        return this;
    }

    @Override // p462i.AbstractC7561h, p462i.AbstractC7560g
    /* renamed from: e */
    public C7557f mo25998e() {
        return this;
    }

    @Override // p462i.AbstractC7560g
    /* renamed from: e0 */
    public C7557f writeByte(int i) {
        C7579w mo25991a0 = mo25991a0(1);
        byte[] bArr = mo25991a0.f27436b;
        int i2 = mo25991a0.f27438d;
        mo25991a0.f27438d = i2 + 1;
        bArr[i2] = (byte) i;
        mo25986R(mo25987X() + 1);
        return this;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof C7557f)) {
                return false;
            }
            C7557f c7557f = (C7557f) obj;
            if (mo25987X() != c7557f.mo25987X()) {
                return false;
            }
            if (mo25987X() != 0) {
                C7579w c7579w = this.f27399a;
                C7234l.m30615c(c7579w);
                C7579w c7579w2 = c7557f.f27399a;
                C7234l.m30615c(c7579w2);
                int i = c7579w.f27437c;
                int i2 = c7579w2.f27437c;
                long j = 0;
                while (j < mo25987X()) {
                    long min = Math.min(c7579w.f27438d - i, c7579w2.f27438d - i2);
                    long j2 = 0;
                    while (j2 < min) {
                        int i3 = i + 1;
                        int i4 = i2 + 1;
                        if (c7579w.f27436b[i] != c7579w2.f27436b[i2]) {
                            return false;
                        }
                        j2++;
                        i = i3;
                        i2 = i4;
                    }
                    if (i == c7579w.f27438d) {
                        c7579w = c7579w.f27441g;
                        C7234l.m30615c(c7579w);
                        i = c7579w.f27437c;
                    }
                    if (i2 == c7579w2.f27438d) {
                        c7579w2 = c7579w2.f27441g;
                        C7234l.m30615c(c7579w2);
                        i2 = c7579w2.f27437c;
                    }
                    j += min;
                }
            }
        }
        return true;
    }

    @Override // p462i.AbstractC7543b0
    /* renamed from: f */
    public C7545c0 mo25334f() {
        return C7545c0.f27381a;
    }

    @Override // p462i.AbstractC7560g
    /* renamed from: f0 */
    public C7557f mo26039x(long j) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0) {
            return writeByte(48);
        }
        boolean z = false;
        int i2 = 1;
        if (i < 0) {
            j = -j;
            if (j < 0) {
                return mo26015m("-9223372036854775808");
            }
            z = true;
        }
        if (j >= 100000000) {
            i2 = j < 1000000000000L ? j < 10000000000L ? j < 1000000000 ? 9 : 10 : j < 100000000000L ? 11 : 12 : j < 1000000000000000L ? j < 10000000000000L ? 13 : j < 100000000000000L ? 14 : 15 : j < 100000000000000000L ? j < 10000000000000000L ? 16 : 17 : j < 1000000000000000000L ? 18 : 19;
        } else if (j >= 10000) {
            i2 = j < 1000000 ? j < 100000 ? 5 : 6 : j < 10000000 ? 7 : 8;
        } else if (j >= 100) {
            i2 = j < 1000 ? 3 : 4;
        } else if (j >= 10) {
            i2 = 2;
        }
        if (z) {
            i2++;
        }
        C7579w mo25991a0 = mo25991a0(i2);
        byte[] bArr = mo25991a0.f27436b;
        int i3 = mo25991a0.f27438d + i2;
        while (j != 0) {
            long j2 = 10;
            i3--;
            bArr[i3] = C7553a.m32039a()[(int) (j % j2)];
            j /= j2;
        }
        if (z) {
            bArr[i3 - 1] = (byte) 45;
        }
        mo25991a0.f27438d += i2;
        mo25986R(mo25987X() + i2);
        return this;
    }

    @Override // p462i.AbstractC7560g, p462i.AbstractC7583z, java.io.Flushable
    public void flush() {
    }

    @Override // p462i.AbstractC7561h
    /* renamed from: g */
    public byte[] mo26002g() {
        return mo26028t(mo25987X());
    }

    @Override // p462i.AbstractC7560g
    /* renamed from: g0 */
    public C7557f mo26020q(long j) {
        if (j == 0) {
            return writeByte(48);
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + 3) / 4);
        C7579w mo25991a0 = mo25991a0(i);
        byte[] bArr = mo25991a0.f27436b;
        int i2 = mo25991a0.f27438d;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = C7553a.m32039a()[(int) (15 & j)];
            j >>>= 4;
        }
        mo25991a0.f27438d += i;
        mo25986R(mo25987X() + i);
        return this;
    }

    @Override // p462i.AbstractC7561h
    /* renamed from: h */
    public boolean mo26004h() {
        return this.f27400b == 0;
    }

    @Override // p462i.AbstractC7560g
    /* renamed from: h0 */
    public C7557f writeInt(int i) {
        C7579w mo25991a0 = mo25991a0(4);
        byte[] bArr = mo25991a0.f27436b;
        int i2 = mo25991a0.f27438d;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i >>> 16) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i >>> 8) & 255);
        bArr[i5] = (byte) (i & 255);
        mo25991a0.f27438d = i5 + 1;
        mo25986R(mo25987X() + 4);
        return this;
    }

    public int hashCode() {
        C7579w c7579w = this.f27399a;
        if (c7579w != null) {
            int i = 1;
            do {
                int i2 = c7579w.f27438d;
                for (int i3 = c7579w.f27437c; i3 < i2; i3++) {
                    i = (i * 31) + c7579w.f27436b[i3];
                }
                c7579w = c7579w.f27441g;
                C7234l.m30615c(c7579w);
            } while (c7579w != this.f27399a);
            return i;
        }
        return 0;
    }

    @Override // p462i.AbstractC7560g
    /* renamed from: i0 */
    public C7557f writeShort(int i) {
        C7579w mo25991a0 = mo25991a0(2);
        byte[] bArr = mo25991a0.f27436b;
        int i2 = mo25991a0.f27438d;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i3] = (byte) (i & 255);
        mo25991a0.f27438d = i3 + 1;
        mo25986R(mo25987X() + 2);
        return this;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c2 A[EDGE_INSN: B:47:0x00c2->B:42:0x00c2 ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b8  */
    @Override // p462i.AbstractC7561h
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo26010j() {
        C7579w c7579w;
        boolean z;
        long j = 0;
        if (mo25987X() != 0) {
            long j2 = -7;
            int i = 0;
            boolean z2 = false;
            boolean z3 = false;
            do {
                C7579w c7579w2 = this.f27399a;
                C7234l.m30615c(c7579w2);
                byte[] bArr = c7579w2.f27436b;
                int i2 = c7579w2.f27437c;
                int i3 = c7579w2.f27438d;
                while (i2 < i3) {
                    byte b = bArr[i2];
                    byte b2 = (byte) 48;
                    if (b >= b2 && b <= ((byte) 57)) {
                        int i4 = b2 - b;
                        int i5 = (j > (-922337203685477580L) ? 1 : (j == (-922337203685477580L) ? 0 : -1));
                        if (i5 >= 0) {
                            z = z3;
                            c7579w = c7579w2;
                            if (i5 != 0 || i4 >= j2) {
                                j = (j * 10) + i4;
                            }
                        }
                        C7557f writeByte = new C7557f().mo26039x(j).writeByte(b);
                        if (!z2) {
                            writeByte.readByte();
                        }
                        throw new NumberFormatException("Number too large: " + writeByte.mo25984P());
                    }
                    z = z3;
                    c7579w = c7579w2;
                    if (b == ((byte) 45) && i == 0) {
                        j2--;
                        z2 = true;
                    } else if (i == 0) {
                        throw new NumberFormatException("Expected leading [0-9] or '-' character but was 0x" + C7544c.m31999e(b));
                    } else {
                        z3 = true;
                        if (i2 != i3) {
                            this.f27399a = c7579w.mo26117b();
                            C7581x.m32267b(c7579w);
                        } else {
                            c7579w.f27437c = i2;
                        }
                        if (!z3) {
                            break;
                        }
                    }
                    i2++;
                    i++;
                    z3 = z;
                    c7579w2 = c7579w;
                }
                c7579w = c7579w2;
                if (i2 != i3) {
                }
                if (!z3) {
                }
            } while (this.f27399a != null);
            mo25986R(mo25987X() - i);
            return z2 ? j : -j;
        }
        throw new EOFException();
    }

    /* renamed from: j0 */
    public C7557f mo26011j0(String str, int i, int i2, Charset charset) {
        C7234l.m30617e(str, "string");
        C7234l.m30617e(charset, "charset");
        boolean z = true;
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i).toString());
        }
        if (!(i2 >= i)) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i2 + " < " + i).toString());
        }
        if (i2 > str.length()) {
            z = false;
        }
        if (!z) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i2 + " > " + str.length()).toString());
        } else if (C7234l.m30613a(charset, C7079d.f26255a)) {
            return mo26016m0(str, i, i2);
        } else {
            String substring = str.substring(i, i2);
            C7234l.m30616d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            Objects.requireNonNull(substring, "null cannot be cast to non-null type java.lang.String");
            byte[] bytes = substring.getBytes(charset);
            C7234l.m30616d(bytes, "(this as java.lang.String).getBytes(charset)");
            return write(bytes, 0, bytes.length);
        }
    }

    @Override // p462i.AbstractC7561h
    /* renamed from: k */
    public String mo26012k(long j) {
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("limit < 0: " + j).toString());
        }
        long j2 = Long.MAX_VALUE;
        if (j != Long.MAX_VALUE) {
            j2 = j + 1;
        }
        byte b = (byte) 10;
        long mo25975G = mo25975G(b, 0L, j2);
        if (mo25975G != -1) {
            return C7553a.m32040b(this, mo25975G);
        }
        if (j2 < mo25987X() && mo25974F(j2 - 1) == ((byte) 13) && mo25974F(j2) == b) {
            return C7553a.m32040b(this, j2);
        }
        C7557f c7557f = new C7557f();
        mo25972D(c7557f, 0L, Math.min(32, mo25987X()));
        throw new EOFException("\\n not found: limit=" + Math.min(mo25987X(), j) + " content=" + c7557f.mo26021r().mo26063i() + (char) 8230);
    }

    /* renamed from: k0 */
    public C7557f mo26013k0(String str, Charset charset) {
        C7234l.m30617e(str, "string");
        C7234l.m30617e(charset, "charset");
        return mo26011j0(str, 0, str.length(), charset);
    }

    @Override // p462i.AbstractC7560g
    /* renamed from: l0 */
    public C7557f mo26015m(String str) {
        C7234l.m30617e(str, "string");
        return mo26016m0(str, 0, str.length());
    }

    /* renamed from: m0 */
    public C7557f mo26016m0(String str, int i, int i2) {
        long mo25987X;
        long j;
        C7234l.m30617e(str, "string");
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i).toString());
        }
        if (!(i2 >= i)) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i2 + " < " + i).toString());
        }
        if (!(i2 <= str.length())) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i2 + " > " + str.length()).toString());
        }
        while (i < i2) {
            char charAt = str.charAt(i);
            if (charAt < 128) {
                C7579w mo25991a0 = mo25991a0(1);
                byte[] bArr = mo25991a0.f27436b;
                int i3 = mo25991a0.f27438d - i;
                int min = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) charAt;
                while (i4 < min) {
                    char charAt2 = str.charAt(i4);
                    if (charAt2 >= 128) {
                        break;
                    }
                    bArr[i4 + i3] = (byte) charAt2;
                    i4++;
                }
                int i5 = mo25991a0.f27438d;
                int i6 = (i3 + i4) - i5;
                mo25991a0.f27438d = i5 + i6;
                mo25986R(mo25987X() + i6);
                i = i4;
            } else {
                if (charAt < 2048) {
                    C7579w mo25991a02 = mo25991a0(2);
                    byte[] bArr2 = mo25991a02.f27436b;
                    int i7 = mo25991a02.f27438d;
                    bArr2[i7] = (byte) ((charAt >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((charAt & '?') | 128);
                    mo25991a02.f27438d = i7 + 2;
                    mo25987X = mo25987X();
                    j = 2;
                } else if (charAt < 55296 || charAt > 57343) {
                    C7579w mo25991a03 = mo25991a0(3);
                    byte[] bArr3 = mo25991a03.f27436b;
                    int i8 = mo25991a03.f27438d;
                    bArr3[i8] = (byte) ((charAt >> '\f') | 224);
                    bArr3[i8 + 1] = (byte) ((63 & (charAt >> 6)) | 128);
                    bArr3[i8 + 2] = (byte) ((charAt & '?') | 128);
                    mo25991a03.f27438d = i8 + 3;
                    mo25987X = mo25987X();
                    j = 3;
                } else {
                    int i9 = i + 1;
                    char charAt3 = i9 < i2 ? str.charAt(i9) : (char) 0;
                    if (charAt > 56319 || 56320 > charAt3 || 57343 < charAt3) {
                        writeByte(63);
                        i = i9;
                    } else {
                        int i10 = (((charAt & 1023) << 10) | (charAt3 & 1023)) + BufferedRandomAccessFile.BuffSz_;
                        C7579w mo25991a04 = mo25991a0(4);
                        byte[] bArr4 = mo25991a04.f27436b;
                        int i11 = mo25991a04.f27438d;
                        bArr4[i11] = (byte) ((i10 >> 18) | 240);
                        bArr4[i11 + 1] = (byte) (((i10 >> 12) & 63) | 128);
                        bArr4[i11 + 2] = (byte) (((i10 >> 6) & 63) | 128);
                        bArr4[i11 + 3] = (byte) ((i10 & 63) | 128);
                        mo25991a04.f27438d = i11 + 4;
                        mo25986R(mo25987X() + 4);
                        i += 2;
                    }
                }
                mo25986R(mo25987X + j);
                i++;
            }
        }
        return this;
    }

    @Override // p462i.AbstractC7561h
    /* renamed from: n */
    public String mo26017n(Charset charset) {
        C7234l.m30617e(charset, "charset");
        return mo25983O(this.f27400b, charset);
    }

    /* renamed from: n0 */
    public C7557f mo26018n0(int i) {
        long mo25987X;
        long j;
        if (i < 128) {
            writeByte(i);
        } else {
            if (i < 2048) {
                C7579w mo25991a0 = mo25991a0(2);
                byte[] bArr = mo25991a0.f27436b;
                int i2 = mo25991a0.f27438d;
                bArr[i2] = (byte) ((i >> 6) | 192);
                bArr[i2 + 1] = (byte) ((i & 63) | 128);
                mo25991a0.f27438d = i2 + 2;
                mo25987X = mo25987X();
                j = 2;
            } else if (55296 <= i && 57343 >= i) {
                writeByte(63);
            } else if (i < 65536) {
                C7579w mo25991a02 = mo25991a0(3);
                byte[] bArr2 = mo25991a02.f27436b;
                int i3 = mo25991a02.f27438d;
                bArr2[i3] = (byte) ((i >> 12) | 224);
                bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | 128);
                bArr2[i3 + 2] = (byte) ((i & 63) | 128);
                mo25991a02.f27438d = i3 + 3;
                mo25987X = mo25987X();
                j = 3;
            } else if (i > 1114111) {
                throw new IllegalArgumentException("Unexpected code point: 0x" + C7544c.m32000f(i));
            } else {
                C7579w mo25991a03 = mo25991a0(4);
                byte[] bArr3 = mo25991a03.f27436b;
                int i4 = mo25991a03.f27438d;
                bArr3[i4] = (byte) ((i >> 18) | 240);
                bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | 128);
                bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | 128);
                bArr3[i4 + 3] = (byte) ((i & 63) | 128);
                mo25991a03.f27438d = i4 + 4;
                mo25987X = mo25987X();
                j = 4;
            }
            mo25986R(mo25987X + j);
        }
        return this;
    }

    @Override // p462i.AbstractC7583z
    /* renamed from: o */
    public void mo25384o(C7557f c7557f, long j) {
        C7579w c7579w;
        C7579w c7579w2;
        C7234l.m30617e(c7557f, "source");
        if (c7557f != this) {
            C7544c.m31996b(c7557f.mo25987X(), 0L, j);
            while (j > 0) {
                C7579w c7579w3 = c7557f.f27399a;
                C7234l.m30615c(c7579w3);
                int i = c7579w3.f27438d;
                C7234l.m30615c(c7557f.f27399a);
                if (j < i - c7579w.f27437c) {
                    C7579w c7579w4 = this.f27399a;
                    if (c7579w4 != null) {
                        C7234l.m30615c(c7579w4);
                        c7579w2 = c7579w4.f27442h;
                    } else {
                        c7579w2 = null;
                    }
                    if (c7579w2 != null && c7579w2.f27440f) {
                        if ((c7579w2.f27438d + j) - (c7579w2.f27439e ? 0 : c7579w2.f27437c) <= 8192) {
                            C7579w c7579w5 = c7557f.f27399a;
                            C7234l.m30615c(c7579w5);
                            c7579w5.mo26121f(c7579w2, (int) j);
                            c7557f.mo25986R(c7557f.mo25987X() - j);
                            mo25986R(mo25987X() + j);
                            return;
                        }
                    }
                    C7579w c7579w6 = c7557f.f27399a;
                    C7234l.m30615c(c7579w6);
                    c7557f.f27399a = c7579w6.mo26120e((int) j);
                }
                C7579w c7579w7 = c7557f.f27399a;
                C7234l.m30615c(c7579w7);
                long j2 = c7579w7.f27438d - c7579w7.f27437c;
                c7557f.f27399a = c7579w7.mo26117b();
                C7579w c7579w8 = this.f27399a;
                if (c7579w8 == null) {
                    this.f27399a = c7579w7;
                    c7579w7.f27442h = c7579w7;
                    c7579w7.f27441g = c7579w7;
                } else {
                    C7234l.m30615c(c7579w8);
                    C7579w c7579w9 = c7579w8.f27442h;
                    C7234l.m30615c(c7579w9);
                    c7579w9.mo26118c(c7579w7).mo26116a();
                }
                c7557f.mo25986R(c7557f.mo25987X() - j2);
                mo25986R(mo25987X() + j2);
                j -= j2;
            }
            return;
        }
        throw new IllegalArgumentException("source == this".toString());
    }

    @Override // p462i.AbstractC7560g
    /* renamed from: p */
    public long mo26019p(AbstractC7543b0 abstractC7543b0) {
        C7234l.m30617e(abstractC7543b0, "source");
        long j = 0;
        while (true) {
            long mo25333c = abstractC7543b0.mo25333c(this, 8192);
            if (mo25333c == -1) {
                return j;
            }
            j += mo25333c;
        }
    }

    @Override // p462i.AbstractC7561h
    /* renamed from: r */
    public C7562i mo26021r() {
        return mo25990a(mo25987X());
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        C7234l.m30617e(byteBuffer, "sink");
        C7579w c7579w = this.f27399a;
        if (c7579w != null) {
            int min = Math.min(byteBuffer.remaining(), c7579w.f27438d - c7579w.f27437c);
            byteBuffer.put(c7579w.f27436b, c7579w.f27437c, min);
            int i = c7579w.f27437c + min;
            c7579w.f27437c = i;
            this.f27400b -= min;
            if (i == c7579w.f27438d) {
                this.f27399a = c7579w.mo26117b();
                C7581x.m32267b(c7579w);
            }
            return min;
        }
        return -1;
    }

    @Override // p462i.AbstractC7561h
    public byte readByte() {
        if (mo25987X() != 0) {
            C7579w c7579w = this.f27399a;
            C7234l.m30615c(c7579w);
            int i = c7579w.f27437c;
            int i2 = c7579w.f27438d;
            int i3 = i + 1;
            byte b = c7579w.f27436b[i];
            mo25986R(mo25987X() - 1);
            if (i3 == i2) {
                this.f27399a = c7579w.mo26117b();
                C7581x.m32267b(c7579w);
            } else {
                c7579w.f27437c = i3;
            }
            return b;
        }
        throw new EOFException();
    }

    @Override // p462i.AbstractC7561h
    public int readInt() {
        if (mo25987X() >= 4) {
            C7579w c7579w = this.f27399a;
            C7234l.m30615c(c7579w);
            int i = c7579w.f27437c;
            int i2 = c7579w.f27438d;
            if (i2 - i < 4) {
                return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
            }
            byte[] bArr = c7579w.f27436b;
            int i3 = i + 1;
            int i4 = i3 + 1;
            int i5 = ((bArr[i] & 255) << 24) | ((bArr[i3] & 255) << 16);
            int i6 = i4 + 1;
            int i7 = i5 | ((bArr[i4] & 255) << 8);
            int i8 = i6 + 1;
            int i9 = i7 | (bArr[i6] & 255);
            mo25986R(mo25987X() - 4);
            if (i8 == i2) {
                this.f27399a = c7579w.mo26117b();
                C7581x.m32267b(c7579w);
            } else {
                c7579w.f27437c = i8;
            }
            return i9;
        }
        throw new EOFException();
    }

    @Override // p462i.AbstractC7561h
    public short readShort() {
        if (mo25987X() >= 2) {
            C7579w c7579w = this.f27399a;
            C7234l.m30615c(c7579w);
            int i = c7579w.f27437c;
            int i2 = c7579w.f27438d;
            if (i2 - i < 2) {
                return (short) (((readByte() & 255) << 8) | (readByte() & 255));
            }
            byte[] bArr = c7579w.f27436b;
            int i3 = i + 1;
            int i4 = i3 + 1;
            int i5 = ((bArr[i] & 255) << 8) | (bArr[i3] & 255);
            mo25986R(mo25987X() - 2);
            if (i4 == i2) {
                this.f27399a = c7579w.mo26117b();
                C7581x.m32267b(c7579w);
            } else {
                c7579w.f27437c = i4;
            }
            return (short) i5;
        }
        throw new EOFException();
    }

    @Override // p462i.AbstractC7561h
    /* renamed from: s */
    public String mo26026s() {
        return mo26012k(Long.MAX_VALUE);
    }

    @Override // p462i.AbstractC7561h
    public void skip(long j) {
        while (j > 0) {
            C7579w c7579w = this.f27399a;
            if (c7579w == null) {
                throw new EOFException();
            }
            int min = (int) Math.min(j, c7579w.f27438d - c7579w.f27437c);
            long j2 = min;
            mo25986R(mo25987X() - j2);
            j -= j2;
            int i = c7579w.f27437c + min;
            c7579w.f27437c = i;
            if (i == c7579w.f27438d) {
                this.f27399a = c7579w.mo26117b();
                C7581x.m32267b(c7579w);
            }
        }
    }

    @Override // p462i.AbstractC7561h
    /* renamed from: t */
    public byte[] mo26028t(long j) {
        if (!(j >= 0 && j <= ((long) SubsamplingScaleImageView.TILE_SIZE_AUTO))) {
            throw new IllegalArgumentException(("byteCount: " + j).toString());
        } else if (mo25987X() < j) {
            throw new EOFException();
        } else {
            byte[] bArr = new byte[(int) j];
            mo25980L(bArr);
            return bArr;
        }
    }

    public String toString() {
        return mo25988Y().toString();
    }

    @Override // p462i.AbstractC7561h
    /* renamed from: v */
    public long mo26031v(AbstractC7583z abstractC7583z) {
        C7234l.m30617e(abstractC7583z, "sink");
        long mo25987X = mo25987X();
        if (mo25987X > 0) {
            abstractC7583z.mo25384o(this, mo25987X);
        }
        return mo25987X;
    }

    @Override // p462i.AbstractC7561h
    /* renamed from: w */
    public void mo26032w(long j) {
        if (this.f27400b >= j) {
            return;
        }
        throw new EOFException();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        C7234l.m30617e(byteBuffer, "source");
        int remaining = byteBuffer.remaining();
        int i = remaining;
        while (i > 0) {
            C7579w mo25991a0 = mo25991a0(1);
            int min = Math.min(i, 8192 - mo25991a0.f27438d);
            byteBuffer.get(mo25991a0.f27436b, mo25991a0.f27438d, min);
            i -= min;
            mo25991a0.f27438d += min;
        }
        this.f27400b += remaining;
        return remaining;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ae A[EDGE_INSN: B:38:0x00ae->B:36:0x00ae ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a6  */
    @Override // p462i.AbstractC7561h
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo26040y() {
        int i;
        if (mo25987X() != 0) {
            int i2 = 0;
            long j = 0;
            boolean z = false;
            do {
                C7579w c7579w = this.f27399a;
                C7234l.m30615c(c7579w);
                byte[] bArr = c7579w.f27436b;
                int i3 = c7579w.f27437c;
                int i4 = c7579w.f27438d;
                while (i3 < i4) {
                    byte b = bArr[i3];
                    byte b2 = (byte) 48;
                    if (b < b2 || b > ((byte) 57)) {
                        byte b3 = (byte) 97;
                        if ((b >= b3 && b <= ((byte) 102)) || (b >= (b3 = (byte) 65) && b <= ((byte) 70))) {
                            i = (b - b3) + 10;
                        } else if (i2 == 0) {
                            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + C7544c.m31999e(b));
                        } else {
                            z = true;
                            if (i3 != i4) {
                                this.f27399a = c7579w.mo26117b();
                                C7581x.m32267b(c7579w);
                            } else {
                                c7579w.f27437c = i3;
                            }
                            if (!z) {
                                break;
                            }
                        }
                    } else {
                        i = b - b2;
                    }
                    if (((-1152921504606846976L) & j) != 0) {
                        C7557f writeByte = new C7557f().mo26020q(j).writeByte(b);
                        throw new NumberFormatException("Number too large: " + writeByte.mo25984P());
                    }
                    j = (j << 4) | i;
                    i3++;
                    i2++;
                }
                if (i3 != i4) {
                }
                if (!z) {
                }
            } while (this.f27399a != null);
            mo25986R(mo25987X() - i2);
            return j;
        }
        throw new EOFException();
    }

    @Override // p462i.AbstractC7561h
    /* renamed from: z */
    public InputStream mo26041z() {
        return new C7558a();
    }
}
