package p460i;

import com.arialyy.aria.util.BufferedRandomAccessFile;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.EOFException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.util.Objects;
import p421f.p424c0.C7106d;
import p421f.p425s.C7163g;
import p421f.p435x.p437c.C7261l;
import p460i.p461d0.C7580a;

/* renamed from: i.f */
/* loaded from: classes2.dex */
public final class C7584f implements AbstractC7588h, AbstractC7587g, Cloneable, ByteChannel {

    /* renamed from: a */
    public C7606w f30248a;

    /* renamed from: b */
    private long f30249b;

    /* renamed from: i.f$a */
    /* loaded from: classes2.dex */
    public static final class C7585a extends InputStream {
        C7585a() {
            C7584f.this = r1;
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(C7584f.this.m626X(), (long) SubsamplingScaleImageView.TILE_SIZE_AUTO);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.InputStream
        public int read() {
            if (C7584f.this.m626X() > 0) {
                return C7584f.this.readByte() & 255;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            C7261l.m1863e(bArr, "sink");
            return C7584f.this.m634K(bArr, i, i2);
        }

        public String toString() {
            return C7584f.this + ".inputStream()";
        }
    }

    /* renamed from: i.f$b */
    /* loaded from: classes2.dex */
    public static final class C7586b extends OutputStream {
        C7586b() {
            C7584f.this = r1;
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }

        public String toString() {
            return C7584f.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i) {
            C7584f.this.writeByte(i);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
            C7261l.m1863e(bArr, "data");
            C7584f.this.write(bArr, i, i2);
        }
    }

    @Override // p460i.AbstractC7588h
    /* renamed from: A */
    public int mo529A(C7600s c7600s) {
        C7261l.m1863e(c7600s, "options");
        int m652d = C7580a.m652d(this, c7600s, false, 2, null);
        if (m652d == -1) {
            return -1;
        }
        skip(c7600s.m543e()[m652d].m597s());
        return m652d;
    }

    /* renamed from: B */
    public final long m643B() {
        long m626X = m626X();
        if (m626X == 0) {
            return 0L;
        }
        C7606w c7606w = this.f30248a;
        C7261l.m1865c(c7606w);
        C7606w c7606w2 = c7606w.f30291h;
        C7261l.m1865c(c7606w2);
        int i = c7606w2.f30287d;
        if (i < 8192 && c7606w2.f30289f) {
            m626X -= i - c7606w2.f30286c;
        }
        return m626X;
    }

    /* renamed from: C */
    public final C7584f m642C() {
        C7584f c7584f = new C7584f();
        if (m626X() != 0) {
            C7606w c7606w = this.f30248a;
            C7261l.m1865c(c7606w);
            C7606w m505d = c7606w.m505d();
            c7584f.f30248a = m505d;
            m505d.f30291h = m505d;
            m505d.f30290g = m505d;
            for (C7606w c7606w2 = c7606w.f30290g; c7606w2 != c7606w; c7606w2 = c7606w2.f30290g) {
                C7606w c7606w3 = m505d.f30291h;
                C7261l.m1865c(c7606w3);
                C7261l.m1865c(c7606w2);
                c7606w3.m506c(c7606w2.m505d());
            }
            c7584f.m627R(m626X());
        }
        return c7584f;
    }

    /* renamed from: D */
    public final C7584f m641D(C7584f c7584f, long j, long j2) {
        C7261l.m1863e(c7584f, "out");
        C7571c.m684b(m626X(), j, j2);
        if (j2 != 0) {
            c7584f.m627R(c7584f.m626X() + j2);
            C7606w c7606w = this.f30248a;
            while (true) {
                C7261l.m1865c(c7606w);
                int i = c7606w.f30287d;
                int i2 = c7606w.f30286c;
                if (j >= i - i2) {
                    j -= i - i2;
                    c7606w = c7606w.f30290g;
                }
            }
            while (j2 > 0) {
                C7261l.m1865c(c7606w);
                C7606w m505d = c7606w.m505d();
                int i3 = m505d.f30286c + ((int) j);
                m505d.f30286c = i3;
                m505d.f30287d = Math.min(i3 + ((int) j2), m505d.f30287d);
                C7606w c7606w2 = c7584f.f30248a;
                if (c7606w2 == null) {
                    m505d.f30291h = m505d;
                    m505d.f30290g = m505d;
                    c7584f.f30248a = m505d;
                } else {
                    C7261l.m1865c(c7606w2);
                    C7606w c7606w3 = c7606w2.f30291h;
                    C7261l.m1865c(c7606w3);
                    c7606w3.m506c(m505d);
                }
                j2 -= m505d.f30287d - m505d.f30286c;
                c7606w = c7606w.f30290g;
                j = 0;
            }
        }
        return this;
    }

    @Override // p460i.AbstractC7587g
    /* renamed from: E */
    public C7584f mo535i() {
        return this;
    }

    /* renamed from: F */
    public final byte m639F(long j) {
        C7571c.m684b(m626X(), j, 1L);
        C7606w c7606w = this.f30248a;
        if (c7606w == null) {
            C7261l.m1865c(null);
            throw null;
        } else if (m626X() - j < j) {
            long m626X = m626X();
            while (m626X > j) {
                c7606w = c7606w.f30291h;
                C7261l.m1865c(c7606w);
                m626X -= c7606w.f30287d - c7606w.f30286c;
            }
            C7261l.m1865c(c7606w);
            return c7606w.f30285b[(int) ((c7606w.f30286c + j) - m626X)];
        } else {
            long j2 = 0;
            while (true) {
                long j3 = (c7606w.f30287d - c7606w.f30286c) + j2;
                if (j3 > j) {
                    C7261l.m1865c(c7606w);
                    return c7606w.f30285b[(int) ((c7606w.f30286c + j) - j2)];
                }
                c7606w = c7606w.f30290g;
                C7261l.m1865c(c7606w);
                j2 = j3;
            }
        }
    }

    /* renamed from: G */
    public long m638G(byte b, long j, long j2) {
        C7606w c7606w;
        int i;
        long j3 = 0;
        if (!(0 <= j && j2 >= j)) {
            throw new IllegalArgumentException(("size=" + m626X() + " fromIndex=" + j + " toIndex=" + j2).toString());
        }
        if (j2 > m626X()) {
            j2 = m626X();
        }
        if (j == j2 || (c7606w = this.f30248a) == null) {
            return -1L;
        }
        if (m626X() - j < j) {
            j3 = m626X();
            while (j3 > j) {
                c7606w = c7606w.f30291h;
                C7261l.m1865c(c7606w);
                j3 -= c7606w.f30287d - c7606w.f30286c;
            }
            while (j3 < j2) {
                byte[] bArr = c7606w.f30285b;
                int min = (int) Math.min(c7606w.f30287d, (c7606w.f30286c + j2) - j3);
                i = (int) ((c7606w.f30286c + j) - j3);
                while (i < min) {
                    if (bArr[i] != b) {
                        i++;
                    }
                }
                j3 += c7606w.f30287d - c7606w.f30286c;
                c7606w = c7606w.f30290g;
                C7261l.m1865c(c7606w);
                j = j3;
            }
            return -1L;
        }
        while (true) {
            long j4 = (c7606w.f30287d - c7606w.f30286c) + j3;
            if (j4 > j) {
                break;
            }
            c7606w = c7606w.f30290g;
            C7261l.m1865c(c7606w);
            j3 = j4;
        }
        while (j3 < j2) {
            byte[] bArr2 = c7606w.f30285b;
            int min2 = (int) Math.min(c7606w.f30287d, (c7606w.f30286c + j2) - j3);
            i = (int) ((c7606w.f30286c + j) - j3);
            while (i < min2) {
                if (bArr2[i] != b) {
                    i++;
                }
            }
            j3 += c7606w.f30287d - c7606w.f30286c;
            c7606w = c7606w.f30290g;
            C7261l.m1865c(c7606w);
            j = j3;
        }
        return -1L;
        return (i - c7606w.f30286c) + j3;
    }

    /* renamed from: H */
    public long m637H(C7589i c7589i) {
        C7261l.m1863e(c7589i, "targetBytes");
        return m636I(c7589i, 0L);
    }

    /* renamed from: I */
    public long m636I(C7589i c7589i, long j) {
        int i;
        C7261l.m1863e(c7589i, "targetBytes");
        long j2 = 0;
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j).toString());
        }
        C7606w c7606w = this.f30248a;
        if (c7606w == null) {
            return -1L;
        }
        if (m626X() - j < j) {
            j2 = m626X();
            while (j2 > j) {
                c7606w = c7606w.f30291h;
                C7261l.m1865c(c7606w);
                j2 -= c7606w.f30287d - c7606w.f30286c;
            }
            if (c7589i.m597s() == 2) {
                byte m606d = c7589i.m606d(0);
                byte m606d2 = c7589i.m606d(1);
                while (j2 < m626X()) {
                    byte[] bArr = c7606w.f30285b;
                    i = (int) ((c7606w.f30286c + j) - j2);
                    int i2 = c7606w.f30287d;
                    while (i < i2) {
                        byte b = bArr[i];
                        if (b != m606d && b != m606d2) {
                            i++;
                        }
                    }
                    j2 += c7606w.f30287d - c7606w.f30286c;
                    c7606w = c7606w.f30290g;
                    C7261l.m1865c(c7606w);
                    j = j2;
                }
                return -1L;
            }
            byte[] mo494j = c7589i.mo494j();
            while (j2 < m626X()) {
                byte[] bArr2 = c7606w.f30285b;
                i = (int) ((c7606w.f30286c + j) - j2);
                int i3 = c7606w.f30287d;
                while (i < i3) {
                    byte b2 = bArr2[i];
                    for (byte b3 : mo494j) {
                        if (b2 != b3) {
                        }
                    }
                    i++;
                }
                j2 += c7606w.f30287d - c7606w.f30286c;
                c7606w = c7606w.f30290g;
                C7261l.m1865c(c7606w);
                j = j2;
            }
            return -1L;
        }
        while (true) {
            long j3 = (c7606w.f30287d - c7606w.f30286c) + j2;
            if (j3 > j) {
                break;
            }
            c7606w = c7606w.f30290g;
            C7261l.m1865c(c7606w);
            j2 = j3;
        }
        if (c7589i.m597s() == 2) {
            byte m606d3 = c7589i.m606d(0);
            byte m606d4 = c7589i.m606d(1);
            while (j2 < m626X()) {
                byte[] bArr3 = c7606w.f30285b;
                i = (int) ((c7606w.f30286c + j) - j2);
                int i4 = c7606w.f30287d;
                while (i < i4) {
                    byte b4 = bArr3[i];
                    if (b4 != m606d3 && b4 != m606d4) {
                        i++;
                    }
                }
                j2 += c7606w.f30287d - c7606w.f30286c;
                c7606w = c7606w.f30290g;
                C7261l.m1865c(c7606w);
                j = j2;
            }
            return -1L;
        }
        byte[] mo494j2 = c7589i.mo494j();
        while (j2 < m626X()) {
            byte[] bArr4 = c7606w.f30285b;
            i = (int) ((c7606w.f30286c + j) - j2);
            int i5 = c7606w.f30287d;
            while (i < i5) {
                byte b5 = bArr4[i];
                for (byte b6 : mo494j2) {
                    if (b5 != b6) {
                    }
                }
                i++;
            }
            j2 += c7606w.f30287d - c7606w.f30286c;
            c7606w = c7606w.f30290g;
            C7261l.m1865c(c7606w);
            j = j2;
        }
        return -1L;
        return (i - c7606w.f30286c) + j2;
    }

    /* renamed from: J */
    public OutputStream m635J() {
        return new C7586b();
    }

    /* renamed from: K */
    public int m634K(byte[] bArr, int i, int i2) {
        C7261l.m1863e(bArr, "sink");
        C7571c.m684b(bArr.length, i, i2);
        C7606w c7606w = this.f30248a;
        if (c7606w != null) {
            int min = Math.min(i2, c7606w.f30287d - c7606w.f30286c);
            byte[] bArr2 = c7606w.f30285b;
            int i3 = c7606w.f30286c;
            C7163g.m2033c(bArr2, bArr, i, i3, i3 + min);
            c7606w.f30286c += min;
            m627R(m626X() - min);
            if (c7606w.f30286c != c7606w.f30287d) {
                return min;
            }
            this.f30248a = c7606w.m507b();
            C7608x.m501b(c7606w);
            return min;
        }
        return -1;
    }

    /* renamed from: L */
    public void m633L(byte[] bArr) {
        C7261l.m1863e(bArr, "sink");
        int i = 0;
        while (i < bArr.length) {
            int m634K = m634K(bArr, i, bArr.length - i);
            if (m634K == -1) {
                throw new EOFException();
            }
            i += m634K;
        }
    }

    /* renamed from: M */
    public int m632M() {
        return C7571c.m683c(readInt());
    }

    /* renamed from: N */
    public short m631N() {
        return C7571c.m682d(readShort());
    }

    /* renamed from: O */
    public String m630O(long j, Charset charset) {
        C7261l.m1863e(charset, "charset");
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (!(i >= 0 && j <= ((long) SubsamplingScaleImageView.TILE_SIZE_AUTO))) {
            throw new IllegalArgumentException(("byteCount: " + j).toString());
        } else if (this.f30249b < j) {
            throw new EOFException();
        } else {
            if (i == 0) {
                return "";
            }
            C7606w c7606w = this.f30248a;
            C7261l.m1865c(c7606w);
            int i2 = c7606w.f30286c;
            if (i2 + j > c7606w.f30287d) {
                return new String(mo513t(j), charset);
            }
            int i3 = (int) j;
            String str = new String(c7606w.f30285b, i2, i3, charset);
            int i4 = c7606w.f30286c + i3;
            c7606w.f30286c = i4;
            this.f30249b -= j;
            if (i4 == c7606w.f30287d) {
                this.f30248a = c7606w.m507b();
                C7608x.m501b(c7606w);
            }
            return str;
        }
    }

    /* renamed from: P */
    public String m629P() {
        return m630O(this.f30249b, C7106d.f29104a);
    }

    /* renamed from: Q */
    public String m628Q(long j) {
        return m630O(j, C7106d.f29104a);
    }

    /* renamed from: R */
    public final void m627R(long j) {
        this.f30249b = j;
    }

    /* renamed from: X */
    public final long m626X() {
        return this.f30249b;
    }

    /* renamed from: Y */
    public final C7589i m625Y() {
        if (m626X() <= ((long) SubsamplingScaleImageView.TILE_SIZE_AUTO)) {
            return m624Z((int) m626X());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + m626X()).toString());
    }

    /* renamed from: Z */
    public final C7589i m624Z(int i) {
        if (i == 0) {
            return C7589i.f30252a;
        }
        C7571c.m684b(m626X(), 0L, i);
        C7606w c7606w = this.f30248a;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            C7261l.m1865c(c7606w);
            int i5 = c7606w.f30287d;
            int i6 = c7606w.f30286c;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            c7606w = c7606w.f30290g;
        }
        byte[][] bArr = new byte[i4];
        int[] iArr = new int[i4 * 2];
        C7606w c7606w2 = this.f30248a;
        int i7 = 0;
        while (i2 < i) {
            C7261l.m1865c(c7606w2);
            bArr[i7] = c7606w2.f30285b;
            i2 += c7606w2.f30287d - c7606w2.f30286c;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = c7606w2.f30286c;
            c7606w2.f30288e = true;
            i7++;
            c7606w2 = c7606w2.f30290g;
        }
        return new C7609y(bArr, iArr);
    }

    @Override // p460i.AbstractC7588h
    /* renamed from: a */
    public C7589i mo526a(long j) {
        if (!(j >= 0 && j <= ((long) SubsamplingScaleImageView.TILE_SIZE_AUTO))) {
            throw new IllegalArgumentException(("byteCount: " + j).toString());
        } else if (m626X() < j) {
            throw new EOFException();
        } else {
            if (j < 4096) {
                return new C7589i(mo513t(j));
            }
            C7589i m624Z = m624Z((int) j);
            skip(j);
            return m624Z;
        }
    }

    /* renamed from: a0 */
    public final C7606w m623a0(int i) {
        boolean z = true;
        if (i < 1 || i > 8192) {
            z = false;
        }
        if (z) {
            C7606w c7606w = this.f30248a;
            if (c7606w != null) {
                C7261l.m1865c(c7606w);
                C7606w c7606w2 = c7606w.f30291h;
                C7261l.m1865c(c7606w2);
                return (c7606w2.f30287d + i > 8192 || !c7606w2.f30289f) ? c7606w2.m506c(C7608x.m500c()) : c7606w2;
            }
            C7606w m500c = C7608x.m500c();
            this.f30248a = m500c;
            m500c.f30291h = m500c;
            m500c.f30290g = m500c;
            return m500c;
        }
        throw new IllegalArgumentException("unexpected capacity".toString());
    }

    /* renamed from: b */
    public final void m622b() {
        skip(m626X());
    }

    @Override // p460i.AbstractC7587g
    /* renamed from: b0 */
    public C7584f mo531u(C7589i c7589i) {
        C7261l.m1863e(c7589i, "byteString");
        c7589i.mo489w(this, 0, c7589i.m597s());
        return this;
    }

    @Override // p460i.AbstractC7570b0
    /* renamed from: c */
    public long mo320c(C7584f c7584f, long j) {
        C7261l.m1863e(c7584f, "sink");
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        } else if (m626X() == 0) {
            return -1L;
        } else {
            if (j > m626X()) {
                j = m626X();
            }
            c7584f.mo484o(this, j);
            return j;
        }
    }

    @Override // p460i.AbstractC7587g
    /* renamed from: c0 */
    public C7584f write(byte[] bArr) {
        C7261l.m1863e(bArr, "source");
        return write(bArr, 0, bArr.length);
    }

    @Override // p460i.AbstractC7570b0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    /* renamed from: d */
    public C7584f clone() {
        return m642C();
    }

    @Override // p460i.AbstractC7587g
    /* renamed from: d0 */
    public C7584f write(byte[] bArr, int i, int i2) {
        C7261l.m1863e(bArr, "source");
        long j = i2;
        C7571c.m684b(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            C7606w m623a0 = m623a0(1);
            int min = Math.min(i3 - i, 8192 - m623a0.f30287d);
            int i4 = i + min;
            C7163g.m2033c(bArr, m623a0.f30285b, m623a0.f30287d, i, i4);
            m623a0.f30287d += min;
            i = i4;
        }
        m627R(m626X() + j);
        return this;
    }

    @Override // p460i.AbstractC7588h, p460i.AbstractC7587g
    /* renamed from: e */
    public C7584f mo523e() {
        return this;
    }

    @Override // p460i.AbstractC7587g
    /* renamed from: e0 */
    public C7584f writeByte(int i) {
        C7606w m623a0 = m623a0(1);
        byte[] bArr = m623a0.f30285b;
        int i2 = m623a0.f30287d;
        m623a0.f30287d = i2 + 1;
        bArr[i2] = (byte) i;
        m627R(m626X() + 1);
        return this;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof C7584f)) {
                return false;
            }
            C7584f c7584f = (C7584f) obj;
            if (m626X() != c7584f.m626X()) {
                return false;
            }
            if (m626X() != 0) {
                C7606w c7606w = this.f30248a;
                C7261l.m1865c(c7606w);
                C7606w c7606w2 = c7584f.f30248a;
                C7261l.m1865c(c7606w2);
                int i = c7606w.f30286c;
                int i2 = c7606w2.f30286c;
                long j = 0;
                while (j < m626X()) {
                    long min = Math.min(c7606w.f30287d - i, c7606w2.f30287d - i2);
                    long j2 = 0;
                    while (j2 < min) {
                        int i3 = i + 1;
                        int i4 = i2 + 1;
                        if (c7606w.f30285b[i] != c7606w2.f30285b[i2]) {
                            return false;
                        }
                        j2++;
                        i = i3;
                        i2 = i4;
                    }
                    if (i == c7606w.f30287d) {
                        c7606w = c7606w.f30290g;
                        C7261l.m1865c(c7606w);
                        i = c7606w.f30286c;
                    }
                    if (i2 == c7606w2.f30287d) {
                        c7606w2 = c7606w2.f30290g;
                        C7261l.m1865c(c7606w2);
                        i2 = c7606w2.f30286c;
                    }
                    j += min;
                }
            }
        }
        return true;
    }

    @Override // p460i.AbstractC7570b0
    /* renamed from: f */
    public C7572c0 mo522f() {
        return C7572c0.f30230a;
    }

    @Override // p460i.AbstractC7587g
    /* renamed from: f0 */
    public C7584f mo530x(long j) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0) {
            return writeByte(48);
        }
        boolean z = false;
        int i2 = 1;
        if (i < 0) {
            j = -j;
            if (j < 0) {
                return mo534m("-9223372036854775808");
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
        C7606w m623a0 = m623a0(i2);
        byte[] bArr = m623a0.f30285b;
        int i3 = m623a0.f30287d + i2;
        while (j != 0) {
            long j2 = 10;
            i3--;
            bArr[i3] = C7580a.m655a()[(int) (j % j2)];
            j /= j2;
        }
        if (z) {
            bArr[i3 - 1] = (byte) 45;
        }
        m623a0.f30287d += i2;
        m627R(m626X() + i2);
        return this;
    }

    @Override // p460i.AbstractC7587g, p460i.AbstractC7610z, java.io.Flushable
    public void flush() {
    }

    @Override // p460i.AbstractC7588h
    /* renamed from: g */
    public byte[] mo521g() {
        return mo513t(m626X());
    }

    @Override // p460i.AbstractC7587g
    /* renamed from: g0 */
    public C7584f mo532q(long j) {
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
        C7606w m623a0 = m623a0(i);
        byte[] bArr = m623a0.f30285b;
        int i2 = m623a0.f30287d;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = C7580a.m655a()[(int) (15 & j)];
            j >>>= 4;
        }
        m623a0.f30287d += i;
        m627R(m626X() + i);
        return this;
    }

    @Override // p460i.AbstractC7588h
    /* renamed from: h */
    public boolean mo520h() {
        return this.f30249b == 0;
    }

    @Override // p460i.AbstractC7587g
    /* renamed from: h0 */
    public C7584f writeInt(int i) {
        C7606w m623a0 = m623a0(4);
        byte[] bArr = m623a0.f30285b;
        int i2 = m623a0.f30287d;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i >>> 16) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i >>> 8) & 255);
        bArr[i5] = (byte) (i & 255);
        m623a0.f30287d = i5 + 1;
        m627R(m626X() + 4);
        return this;
    }

    public int hashCode() {
        C7606w c7606w = this.f30248a;
        if (c7606w != null) {
            int i = 1;
            do {
                int i2 = c7606w.f30287d;
                for (int i3 = c7606w.f30286c; i3 < i2; i3++) {
                    i = (i * 31) + c7606w.f30285b[i3];
                }
                c7606w = c7606w.f30290g;
                C7261l.m1865c(c7606w);
            } while (c7606w != this.f30248a);
            return i;
        }
        return 0;
    }

    @Override // p460i.AbstractC7587g
    /* renamed from: i0 */
    public C7584f writeShort(int i) {
        C7606w m623a0 = m623a0(2);
        byte[] bArr = m623a0.f30285b;
        int i2 = m623a0.f30287d;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i3] = (byte) (i & 255);
        m623a0.f30287d = i3 + 1;
        m627R(m626X() + 2);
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
    @Override // p460i.AbstractC7588h
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo519j() {
        C7606w c7606w;
        boolean z;
        long j = 0;
        if (m626X() != 0) {
            long j2 = -7;
            int i = 0;
            boolean z2 = false;
            boolean z3 = false;
            do {
                C7606w c7606w2 = this.f30248a;
                C7261l.m1865c(c7606w2);
                byte[] bArr = c7606w2.f30285b;
                int i2 = c7606w2.f30286c;
                int i3 = c7606w2.f30287d;
                while (i2 < i3) {
                    byte b = bArr[i2];
                    byte b2 = (byte) 48;
                    if (b >= b2 && b <= ((byte) 57)) {
                        int i4 = b2 - b;
                        int i5 = (j > (-922337203685477580L) ? 1 : (j == (-922337203685477580L) ? 0 : -1));
                        if (i5 >= 0) {
                            z = z3;
                            c7606w = c7606w2;
                            if (i5 != 0 || i4 >= j2) {
                                j = (j * 10) + i4;
                            }
                        }
                        C7584f writeByte = new C7584f().mo530x(j).writeByte(b);
                        if (!z2) {
                            writeByte.readByte();
                        }
                        throw new NumberFormatException("Number too large: " + writeByte.m629P());
                    }
                    z = z3;
                    c7606w = c7606w2;
                    if (b == ((byte) 45) && i == 0) {
                        j2--;
                        z2 = true;
                    } else if (i == 0) {
                        throw new NumberFormatException("Expected leading [0-9] or '-' character but was 0x" + C7571c.m681e(b));
                    } else {
                        z3 = true;
                        if (i2 != i3) {
                            this.f30248a = c7606w.m507b();
                            C7608x.m501b(c7606w);
                        } else {
                            c7606w.f30286c = i2;
                        }
                        if (!z3) {
                            break;
                        }
                    }
                    i2++;
                    i++;
                    z3 = z;
                    c7606w2 = c7606w;
                }
                c7606w = c7606w2;
                if (i2 != i3) {
                }
                if (!z3) {
                }
            } while (this.f30248a != null);
            m627R(m626X() - i);
            return z2 ? j : -j;
        }
        throw new EOFException();
    }

    /* renamed from: j0 */
    public C7584f m612j0(String str, int i, int i2, Charset charset) {
        C7261l.m1863e(str, "string");
        C7261l.m1863e(charset, "charset");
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
        } else if (C7261l.m1867a(charset, C7106d.f29104a)) {
            return m609m0(str, i, i2);
        } else {
            String substring = str.substring(i, i2);
            C7261l.m1864d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            Objects.requireNonNull(substring, "null cannot be cast to non-null type java.lang.String");
            byte[] bytes = substring.getBytes(charset);
            C7261l.m1864d(bytes, "(this as java.lang.String).getBytes(charset)");
            return write(bytes, 0, bytes.length);
        }
    }

    @Override // p460i.AbstractC7588h
    /* renamed from: k */
    public String mo518k(long j) {
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("limit < 0: " + j).toString());
        }
        long j2 = Long.MAX_VALUE;
        if (j != Long.MAX_VALUE) {
            j2 = j + 1;
        }
        byte b = (byte) 10;
        long m638G = m638G(b, 0L, j2);
        if (m638G != -1) {
            return C7580a.m654b(this, m638G);
        }
        if (j2 < m626X() && m639F(j2 - 1) == ((byte) 13) && m639F(j2) == b) {
            return C7580a.m654b(this, j2);
        }
        C7584f c7584f = new C7584f();
        m641D(c7584f, 0L, Math.min(32, m626X()));
        throw new EOFException("\\n not found: limit=" + Math.min(m626X(), j) + " content=" + c7584f.mo515r().mo495i() + (char) 8230);
    }

    /* renamed from: k0 */
    public C7584f m611k0(String str, Charset charset) {
        C7261l.m1863e(str, "string");
        C7261l.m1863e(charset, "charset");
        return m612j0(str, 0, str.length(), charset);
    }

    @Override // p460i.AbstractC7587g
    /* renamed from: l0 */
    public C7584f mo534m(String str) {
        C7261l.m1863e(str, "string");
        return m609m0(str, 0, str.length());
    }

    /* renamed from: m0 */
    public C7584f m609m0(String str, int i, int i2) {
        long m626X;
        long j;
        C7261l.m1863e(str, "string");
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
                C7606w m623a0 = m623a0(1);
                byte[] bArr = m623a0.f30285b;
                int i3 = m623a0.f30287d - i;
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
                int i5 = m623a0.f30287d;
                int i6 = (i3 + i4) - i5;
                m623a0.f30287d = i5 + i6;
                m627R(m626X() + i6);
                i = i4;
            } else {
                if (charAt < 2048) {
                    C7606w m623a02 = m623a0(2);
                    byte[] bArr2 = m623a02.f30285b;
                    int i7 = m623a02.f30287d;
                    bArr2[i7] = (byte) ((charAt >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((charAt & '?') | 128);
                    m623a02.f30287d = i7 + 2;
                    m626X = m626X();
                    j = 2;
                } else if (charAt < 55296 || charAt > 57343) {
                    C7606w m623a03 = m623a0(3);
                    byte[] bArr3 = m623a03.f30285b;
                    int i8 = m623a03.f30287d;
                    bArr3[i8] = (byte) ((charAt >> '\f') | 224);
                    bArr3[i8 + 1] = (byte) ((63 & (charAt >> 6)) | 128);
                    bArr3[i8 + 2] = (byte) ((charAt & '?') | 128);
                    m623a03.f30287d = i8 + 3;
                    m626X = m626X();
                    j = 3;
                } else {
                    int i9 = i + 1;
                    char charAt3 = i9 < i2 ? str.charAt(i9) : (char) 0;
                    if (charAt > 56319 || 56320 > charAt3 || 57343 < charAt3) {
                        writeByte(63);
                        i = i9;
                    } else {
                        int i10 = (((charAt & 1023) << 10) | (charAt3 & 1023)) + BufferedRandomAccessFile.BuffSz_;
                        C7606w m623a04 = m623a0(4);
                        byte[] bArr4 = m623a04.f30285b;
                        int i11 = m623a04.f30287d;
                        bArr4[i11] = (byte) ((i10 >> 18) | 240);
                        bArr4[i11 + 1] = (byte) (((i10 >> 12) & 63) | 128);
                        bArr4[i11 + 2] = (byte) (((i10 >> 6) & 63) | 128);
                        bArr4[i11 + 3] = (byte) ((i10 & 63) | 128);
                        m623a04.f30287d = i11 + 4;
                        m627R(m626X() + 4);
                        i += 2;
                    }
                }
                m627R(m626X + j);
                i++;
            }
        }
        return this;
    }

    @Override // p460i.AbstractC7588h
    /* renamed from: n */
    public String mo516n(Charset charset) {
        C7261l.m1863e(charset, "charset");
        return m630O(this.f30249b, charset);
    }

    /* renamed from: n0 */
    public C7584f m608n0(int i) {
        long m626X;
        long j;
        if (i < 128) {
            writeByte(i);
        } else {
            if (i < 2048) {
                C7606w m623a0 = m623a0(2);
                byte[] bArr = m623a0.f30285b;
                int i2 = m623a0.f30287d;
                bArr[i2] = (byte) ((i >> 6) | 192);
                bArr[i2 + 1] = (byte) ((i & 63) | 128);
                m623a0.f30287d = i2 + 2;
                m626X = m626X();
                j = 2;
            } else if (55296 <= i && 57343 >= i) {
                writeByte(63);
            } else if (i < 65536) {
                C7606w m623a02 = m623a0(3);
                byte[] bArr2 = m623a02.f30285b;
                int i3 = m623a02.f30287d;
                bArr2[i3] = (byte) ((i >> 12) | 224);
                bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | 128);
                bArr2[i3 + 2] = (byte) ((i & 63) | 128);
                m623a02.f30287d = i3 + 3;
                m626X = m626X();
                j = 3;
            } else if (i > 1114111) {
                throw new IllegalArgumentException("Unexpected code point: 0x" + C7571c.m680f(i));
            } else {
                C7606w m623a03 = m623a0(4);
                byte[] bArr3 = m623a03.f30285b;
                int i4 = m623a03.f30287d;
                bArr3[i4] = (byte) ((i >> 18) | 240);
                bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | 128);
                bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | 128);
                bArr3[i4 + 3] = (byte) ((i & 63) | 128);
                m623a03.f30287d = i4 + 4;
                m626X = m626X();
                j = 4;
            }
            m627R(m626X + j);
        }
        return this;
    }

    @Override // p460i.AbstractC7610z
    /* renamed from: o */
    public void mo484o(C7584f c7584f, long j) {
        C7606w c7606w;
        C7606w c7606w2;
        C7261l.m1863e(c7584f, "source");
        if (c7584f != this) {
            C7571c.m684b(c7584f.m626X(), 0L, j);
            while (j > 0) {
                C7606w c7606w3 = c7584f.f30248a;
                C7261l.m1865c(c7606w3);
                int i = c7606w3.f30287d;
                C7261l.m1865c(c7584f.f30248a);
                if (j < i - c7606w.f30286c) {
                    C7606w c7606w4 = this.f30248a;
                    if (c7606w4 != null) {
                        C7261l.m1865c(c7606w4);
                        c7606w2 = c7606w4.f30291h;
                    } else {
                        c7606w2 = null;
                    }
                    if (c7606w2 != null && c7606w2.f30289f) {
                        if ((c7606w2.f30287d + j) - (c7606w2.f30288e ? 0 : c7606w2.f30286c) <= 8192) {
                            C7606w c7606w5 = c7584f.f30248a;
                            C7261l.m1865c(c7606w5);
                            c7606w5.m503f(c7606w2, (int) j);
                            c7584f.m627R(c7584f.m626X() - j);
                            m627R(m626X() + j);
                            return;
                        }
                    }
                    C7606w c7606w6 = c7584f.f30248a;
                    C7261l.m1865c(c7606w6);
                    c7584f.f30248a = c7606w6.m504e((int) j);
                }
                C7606w c7606w7 = c7584f.f30248a;
                C7261l.m1865c(c7606w7);
                long j2 = c7606w7.f30287d - c7606w7.f30286c;
                c7584f.f30248a = c7606w7.m507b();
                C7606w c7606w8 = this.f30248a;
                if (c7606w8 == null) {
                    this.f30248a = c7606w7;
                    c7606w7.f30291h = c7606w7;
                    c7606w7.f30290g = c7606w7;
                } else {
                    C7261l.m1865c(c7606w8);
                    C7606w c7606w9 = c7606w8.f30291h;
                    C7261l.m1865c(c7606w9);
                    c7606w9.m506c(c7606w7).m508a();
                }
                c7584f.m627R(c7584f.m626X() - j2);
                m627R(m626X() + j2);
                j -= j2;
            }
            return;
        }
        throw new IllegalArgumentException("source == this".toString());
    }

    @Override // p460i.AbstractC7587g
    /* renamed from: p */
    public long mo533p(AbstractC7570b0 abstractC7570b0) {
        C7261l.m1863e(abstractC7570b0, "source");
        long j = 0;
        while (true) {
            long mo320c = abstractC7570b0.mo320c(this, 8192);
            if (mo320c == -1) {
                return j;
            }
            j += mo320c;
        }
    }

    @Override // p460i.AbstractC7588h
    /* renamed from: r */
    public C7589i mo515r() {
        return mo526a(m626X());
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        C7261l.m1863e(byteBuffer, "sink");
        C7606w c7606w = this.f30248a;
        if (c7606w != null) {
            int min = Math.min(byteBuffer.remaining(), c7606w.f30287d - c7606w.f30286c);
            byteBuffer.put(c7606w.f30285b, c7606w.f30286c, min);
            int i = c7606w.f30286c + min;
            c7606w.f30286c = i;
            this.f30249b -= min;
            if (i == c7606w.f30287d) {
                this.f30248a = c7606w.m507b();
                C7608x.m501b(c7606w);
            }
            return min;
        }
        return -1;
    }

    @Override // p460i.AbstractC7588h
    public byte readByte() {
        if (m626X() != 0) {
            C7606w c7606w = this.f30248a;
            C7261l.m1865c(c7606w);
            int i = c7606w.f30286c;
            int i2 = c7606w.f30287d;
            int i3 = i + 1;
            byte b = c7606w.f30285b[i];
            m627R(m626X() - 1);
            if (i3 == i2) {
                this.f30248a = c7606w.m507b();
                C7608x.m501b(c7606w);
            } else {
                c7606w.f30286c = i3;
            }
            return b;
        }
        throw new EOFException();
    }

    @Override // p460i.AbstractC7588h
    public int readInt() {
        if (m626X() >= 4) {
            C7606w c7606w = this.f30248a;
            C7261l.m1865c(c7606w);
            int i = c7606w.f30286c;
            int i2 = c7606w.f30287d;
            if (i2 - i < 4) {
                return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
            }
            byte[] bArr = c7606w.f30285b;
            int i3 = i + 1;
            int i4 = i3 + 1;
            int i5 = ((bArr[i] & 255) << 24) | ((bArr[i3] & 255) << 16);
            int i6 = i4 + 1;
            int i7 = i5 | ((bArr[i4] & 255) << 8);
            int i8 = i6 + 1;
            int i9 = i7 | (bArr[i6] & 255);
            m627R(m626X() - 4);
            if (i8 == i2) {
                this.f30248a = c7606w.m507b();
                C7608x.m501b(c7606w);
            } else {
                c7606w.f30286c = i8;
            }
            return i9;
        }
        throw new EOFException();
    }

    @Override // p460i.AbstractC7588h
    public short readShort() {
        if (m626X() >= 2) {
            C7606w c7606w = this.f30248a;
            C7261l.m1865c(c7606w);
            int i = c7606w.f30286c;
            int i2 = c7606w.f30287d;
            if (i2 - i < 2) {
                return (short) (((readByte() & 255) << 8) | (readByte() & 255));
            }
            byte[] bArr = c7606w.f30285b;
            int i3 = i + 1;
            int i4 = i3 + 1;
            int i5 = ((bArr[i] & 255) << 8) | (bArr[i3] & 255);
            m627R(m626X() - 2);
            if (i4 == i2) {
                this.f30248a = c7606w.m507b();
                C7608x.m501b(c7606w);
            } else {
                c7606w.f30286c = i4;
            }
            return (short) i5;
        }
        throw new EOFException();
    }

    @Override // p460i.AbstractC7588h
    /* renamed from: s */
    public String mo514s() {
        return mo518k(Long.MAX_VALUE);
    }

    @Override // p460i.AbstractC7588h
    public void skip(long j) {
        while (j > 0) {
            C7606w c7606w = this.f30248a;
            if (c7606w == null) {
                throw new EOFException();
            }
            int min = (int) Math.min(j, c7606w.f30287d - c7606w.f30286c);
            long j2 = min;
            m627R(m626X() - j2);
            j -= j2;
            int i = c7606w.f30286c + min;
            c7606w.f30286c = i;
            if (i == c7606w.f30287d) {
                this.f30248a = c7606w.m507b();
                C7608x.m501b(c7606w);
            }
        }
    }

    @Override // p460i.AbstractC7588h
    /* renamed from: t */
    public byte[] mo513t(long j) {
        if (!(j >= 0 && j <= ((long) SubsamplingScaleImageView.TILE_SIZE_AUTO))) {
            throw new IllegalArgumentException(("byteCount: " + j).toString());
        } else if (m626X() < j) {
            throw new EOFException();
        } else {
            byte[] bArr = new byte[(int) j];
            m633L(bArr);
            return bArr;
        }
    }

    public String toString() {
        return m625Y().toString();
    }

    @Override // p460i.AbstractC7588h
    /* renamed from: v */
    public long mo512v(AbstractC7610z abstractC7610z) {
        C7261l.m1863e(abstractC7610z, "sink");
        long m626X = m626X();
        if (m626X > 0) {
            abstractC7610z.mo484o(this, m626X);
        }
        return m626X;
    }

    @Override // p460i.AbstractC7588h
    /* renamed from: w */
    public void mo511w(long j) {
        if (this.f30249b >= j) {
            return;
        }
        throw new EOFException();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        C7261l.m1863e(byteBuffer, "source");
        int remaining = byteBuffer.remaining();
        int i = remaining;
        while (i > 0) {
            C7606w m623a0 = m623a0(1);
            int min = Math.min(i, 8192 - m623a0.f30287d);
            byteBuffer.get(m623a0.f30285b, m623a0.f30287d, min);
            i -= min;
            m623a0.f30287d += min;
        }
        this.f30249b += remaining;
        return remaining;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ae A[EDGE_INSN: B:38:0x00ae->B:36:0x00ae ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a6  */
    @Override // p460i.AbstractC7588h
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo510y() {
        int i;
        if (m626X() != 0) {
            int i2 = 0;
            long j = 0;
            boolean z = false;
            do {
                C7606w c7606w = this.f30248a;
                C7261l.m1865c(c7606w);
                byte[] bArr = c7606w.f30285b;
                int i3 = c7606w.f30286c;
                int i4 = c7606w.f30287d;
                while (i3 < i4) {
                    byte b = bArr[i3];
                    byte b2 = (byte) 48;
                    if (b < b2 || b > ((byte) 57)) {
                        byte b3 = (byte) 97;
                        if ((b >= b3 && b <= ((byte) 102)) || (b >= (b3 = (byte) 65) && b <= ((byte) 70))) {
                            i = (b - b3) + 10;
                        } else if (i2 == 0) {
                            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + C7571c.m681e(b));
                        } else {
                            z = true;
                            if (i3 != i4) {
                                this.f30248a = c7606w.m507b();
                                C7608x.m501b(c7606w);
                            } else {
                                c7606w.f30286c = i3;
                            }
                            if (!z) {
                                break;
                            }
                        }
                    } else {
                        i = b - b2;
                    }
                    if (((-1152921504606846976L) & j) != 0) {
                        C7584f writeByte = new C7584f().mo532q(j).writeByte(b);
                        throw new NumberFormatException("Number too large: " + writeByte.m629P());
                    }
                    j = (j << 4) | i;
                    i3++;
                    i2++;
                }
                if (i3 != i4) {
                }
                if (!z) {
                }
            } while (this.f30248a != null);
            m627R(m626X() - i2);
            return j;
        }
        throw new EOFException();
    }

    @Override // p460i.AbstractC7588h
    /* renamed from: z */
    public InputStream mo509z() {
        return new C7585a();
    }
}
