package p466i;

import com.arialyy.aria.util.BufferedRandomAccessFile;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.Closeable;
import java.io.EOFException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Objects;
import p426f.p429c0.C7448d;
import p426f.p430s.C7505g;
import p426f.p440x.p442c.C7603l;
import p426f.p440x.p442c.C7613u;
import p466i.p467e0.C7946a;

/* renamed from: i.f */
/* loaded from: classes2.dex */
public final class C7949f implements AbstractC7954h, AbstractC7953g, Cloneable, ByteChannel {

    /* renamed from: a */
    public C7973x f31110a;

    /* renamed from: b */
    private long f31111b;

    /* renamed from: i.f$a */
    /* loaded from: classes2.dex */
    public static final class C7950a implements Closeable {

        /* renamed from: a */
        public C7949f f31112a;

        /* renamed from: b */
        public boolean f31113b;

        /* renamed from: c */
        private C7973x f31114c;

        /* renamed from: e */
        public byte[] f31116e;

        /* renamed from: d */
        public long f31115d = -1;

        /* renamed from: f */
        public int f31117f = -1;

        /* renamed from: g */
        public int f31118g = -1;

        /* renamed from: b */
        public final int m648b() {
            long j = this.f31115d;
            C7949f c7949f = this.f31112a;
            C7603l.m1982c(c7949f);
            if (j != c7949f.m666d0()) {
                long j2 = this.f31115d;
                return m646n(j2 == -1 ? 0L : j2 + (this.f31118g - this.f31117f));
            }
            throw new IllegalStateException("no more bytes".toString());
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f31112a != null) {
                this.f31112a = null;
                this.f31114c = null;
                this.f31115d = -1L;
                this.f31116e = null;
                this.f31117f = -1;
                this.f31118g = -1;
                return;
            }
            throw new IllegalStateException("not attached to a buffer".toString());
        }

        /* renamed from: d */
        public final long m647d(long j) {
            C7949f c7949f = this.f31112a;
            if (c7949f != null) {
                if (!this.f31113b) {
                    throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers".toString());
                }
                long m666d0 = c7949f.m666d0();
                int i = 1;
                int i2 = (j > m666d0 ? 1 : (j == m666d0 ? 0 : -1));
                if (i2 <= 0) {
                    if (!(j >= 0)) {
                        throw new IllegalArgumentException(("newSize < 0: " + j).toString());
                    }
                    long j2 = m666d0 - j;
                    while (true) {
                        if (j2 <= 0) {
                            break;
                        }
                        C7973x c7973x = c7949f.f31110a;
                        C7603l.m1982c(c7973x);
                        C7973x c7973x2 = c7973x.f31163h;
                        C7603l.m1982c(c7973x2);
                        int i3 = c7973x2.f31159d;
                        long j3 = i3 - c7973x2.f31158c;
                        if (j3 > j2) {
                            c7973x2.f31159d = i3 - ((int) j2);
                            break;
                        }
                        c7949f.f31110a = c7973x2.m538b();
                        C7975y.m531b(c7973x2);
                        j2 -= j3;
                    }
                    this.f31114c = null;
                    this.f31115d = j;
                    this.f31116e = null;
                    this.f31117f = -1;
                    this.f31118g = -1;
                } else if (i2 > 0) {
                    long j4 = j - m666d0;
                    boolean z = true;
                    while (j4 > 0) {
                        C7973x m663g0 = c7949f.m663g0(i);
                        int min = (int) Math.min(j4, 8192 - m663g0.f31159d);
                        int i4 = m663g0.f31159d + min;
                        m663g0.f31159d = i4;
                        j4 -= min;
                        if (z) {
                            this.f31114c = m663g0;
                            this.f31115d = m666d0;
                            this.f31116e = m663g0.f31157b;
                            this.f31117f = i4 - min;
                            this.f31118g = i4;
                            z = false;
                        }
                        i = 1;
                    }
                }
                c7949f.m668c0(j);
                return m666d0;
            }
            throw new IllegalStateException("not attached to a buffer".toString());
        }

        /* renamed from: n */
        public final int m646n(long j) {
            C7973x c7973x;
            C7949f c7949f = this.f31112a;
            if (c7949f != null) {
                if (j < -1 || j > c7949f.m666d0()) {
                    C7613u c7613u = C7613u.f29964a;
                    String format = String.format("offset=%s > size=%s", Arrays.copyOf(new Object[]{Long.valueOf(j), Long.valueOf(c7949f.m666d0())}, 2));
                    C7603l.m1981d(format, "java.lang.String.format(format, *args)");
                    throw new ArrayIndexOutOfBoundsException(format);
                } else if (j == -1 || j == c7949f.m666d0()) {
                    this.f31114c = null;
                    this.f31115d = j;
                    this.f31116e = null;
                    this.f31117f = -1;
                    this.f31118g = -1;
                    return -1;
                } else {
                    long j2 = 0;
                    long m666d0 = c7949f.m666d0();
                    C7973x c7973x2 = c7949f.f31110a;
                    C7973x c7973x3 = this.f31114c;
                    if (c7973x3 != null) {
                        long j3 = this.f31115d;
                        int i = this.f31117f;
                        C7603l.m1982c(c7973x3);
                        long j4 = j3 - (i - c7973x3.f31158c);
                        if (j4 > j) {
                            c7973x = c7973x2;
                            c7973x2 = this.f31114c;
                            m666d0 = j4;
                        } else {
                            c7973x = this.f31114c;
                            j2 = j4;
                        }
                    } else {
                        c7973x = c7973x2;
                    }
                    if (m666d0 - j > j - j2) {
                        while (true) {
                            C7603l.m1982c(c7973x);
                            int i2 = c7973x.f31159d;
                            int i3 = c7973x.f31158c;
                            if (j < (i2 - i3) + j2) {
                                break;
                            }
                            j2 += i2 - i3;
                            c7973x = c7973x.f31162g;
                        }
                    } else {
                        while (m666d0 > j) {
                            C7603l.m1982c(c7973x2);
                            c7973x2 = c7973x2.f31163h;
                            C7603l.m1982c(c7973x2);
                            m666d0 -= c7973x2.f31159d - c7973x2.f31158c;
                        }
                        j2 = m666d0;
                        c7973x = c7973x2;
                    }
                    if (this.f31113b) {
                        C7603l.m1982c(c7973x);
                        if (c7973x.f31160e) {
                            C7973x m534f = c7973x.m534f();
                            if (c7949f.f31110a == c7973x) {
                                c7949f.f31110a = m534f;
                            }
                            c7973x = c7973x.m537c(m534f);
                            C7973x c7973x4 = c7973x.f31163h;
                            C7603l.m1982c(c7973x4);
                            c7973x4.m538b();
                        }
                    }
                    this.f31114c = c7973x;
                    this.f31115d = j;
                    C7603l.m1982c(c7973x);
                    this.f31116e = c7973x.f31157b;
                    int i4 = c7973x.f31158c + ((int) (j - j2));
                    this.f31117f = i4;
                    int i5 = c7973x.f31159d;
                    this.f31118g = i5;
                    return i5 - i4;
                }
            }
            throw new IllegalStateException("not attached to a buffer".toString());
        }
    }

    /* renamed from: i.f$b */
    /* loaded from: classes2.dex */
    public static final class C7951b extends InputStream {
        C7951b() {
            C7949f.this = r1;
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(C7949f.this.m666d0(), (long) SubsamplingScaleImageView.TILE_SIZE_AUTO);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.InputStream
        public int read() {
            if (C7949f.this.m666d0() > 0) {
                return C7949f.this.readByte() & 255;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            C7603l.m1980e(bArr, "sink");
            return C7949f.this.m677P(bArr, i, i2);
        }

        public String toString() {
            return C7949f.this + ".inputStream()";
        }
    }

    /* renamed from: i.f$c */
    /* loaded from: classes2.dex */
    public static final class C7952c extends OutputStream {
        C7952c() {
            C7949f.this = r1;
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }

        public String toString() {
            return C7949f.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i) {
            C7949f.this.writeByte(i);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
            C7603l.m1980e(bArr, "data");
            C7949f.this.write(bArr, i, i2);
        }
    }

    /* renamed from: R */
    public static /* synthetic */ C7950a m675R(C7949f c7949f, C7950a c7950a, int i, Object obj) {
        if ((i & 1) != 0) {
            c7950a = new C7950a();
        }
        return c7949f.m676Q(c7950a);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ae A[EDGE_INSN: B:38:0x00ae->B:36:0x00ae ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a6  */
    @Override // p466i.AbstractC7954h
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo561A() {
        int i;
        if (m666d0() != 0) {
            int i2 = 0;
            long j = 0;
            boolean z = false;
            do {
                C7973x c7973x = this.f31110a;
                C7603l.m1982c(c7973x);
                byte[] bArr = c7973x.f31157b;
                int i3 = c7973x.f31158c;
                int i4 = c7973x.f31159d;
                while (i3 < i4) {
                    byte b = bArr[i3];
                    byte b2 = (byte) 48;
                    if (b < b2 || b > ((byte) 57)) {
                        byte b3 = (byte) 97;
                        if ((b >= b3 && b <= ((byte) 102)) || (b >= (b3 = (byte) 65) && b <= ((byte) 70))) {
                            i = (b - b3) + 10;
                        } else if (i2 == 0) {
                            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + C7935c.m726e(b));
                        } else {
                            z = true;
                            if (i3 != i4) {
                                this.f31110a = c7973x.m538b();
                                C7975y.m531b(c7973x);
                            } else {
                                c7973x.f31158c = i3;
                            }
                            if (!z) {
                                break;
                            }
                        }
                    } else {
                        i = b - b2;
                    }
                    if (((-1152921504606846976L) & j) != 0) {
                        C7949f writeByte = new C7949f().mo564s(j).writeByte(b);
                        throw new NumberFormatException("Number too large: " + writeByte.m671a0());
                    }
                    j = (j << 4) | i;
                    i3++;
                    i2++;
                }
                if (i3 != i4) {
                }
                if (!z) {
                }
            } while (this.f31110a != null);
            m668c0(m666d0() - i2);
            return j;
        }
        throw new EOFException();
    }

    @Override // p466i.AbstractC7954h
    /* renamed from: B */
    public InputStream mo560B() {
        return new C7951b();
    }

    @Override // p466i.AbstractC7954h
    /* renamed from: C */
    public int mo559C(C7967t c7967t) {
        C7603l.m1980e(c7967t, "options");
        int m698d = C7946a.m698d(this, c7967t, false, 2, null);
        if (m698d == -1) {
            return -1;
        }
        skip(c7967t.m578e()[m698d].m635s());
        return m698d;
    }

    /* renamed from: D */
    public final long m689D() {
        long m666d0 = m666d0();
        if (m666d0 == 0) {
            return 0L;
        }
        C7973x c7973x = this.f31110a;
        C7603l.m1982c(c7973x);
        C7973x c7973x2 = c7973x.f31163h;
        C7603l.m1982c(c7973x2);
        int i = c7973x2.f31159d;
        if (i < 8192 && c7973x2.f31161f) {
            m666d0 -= i - c7973x2.f31158c;
        }
        return m666d0;
    }

    /* renamed from: E */
    public final C7949f m688E() {
        C7949f c7949f = new C7949f();
        if (m666d0() != 0) {
            C7973x c7973x = this.f31110a;
            C7603l.m1982c(c7973x);
            C7973x m536d = c7973x.m536d();
            c7949f.f31110a = m536d;
            m536d.f31163h = m536d;
            m536d.f31162g = m536d;
            for (C7973x c7973x2 = c7973x.f31162g; c7973x2 != c7973x; c7973x2 = c7973x2.f31162g) {
                C7973x c7973x3 = m536d.f31163h;
                C7603l.m1982c(c7973x3);
                C7603l.m1982c(c7973x2);
                c7973x3.m537c(c7973x2.m536d());
            }
            c7949f.m668c0(m666d0());
        }
        return c7949f;
    }

    /* renamed from: F */
    public final C7949f m687F(C7949f c7949f, long j, long j2) {
        C7603l.m1980e(c7949f, "out");
        C7935c.m729b(m666d0(), j, j2);
        if (j2 != 0) {
            c7949f.m668c0(c7949f.m666d0() + j2);
            C7973x c7973x = this.f31110a;
            while (true) {
                C7603l.m1982c(c7973x);
                int i = c7973x.f31159d;
                int i2 = c7973x.f31158c;
                if (j >= i - i2) {
                    j -= i - i2;
                    c7973x = c7973x.f31162g;
                }
            }
            while (j2 > 0) {
                C7603l.m1982c(c7973x);
                C7973x m536d = c7973x.m536d();
                int i3 = m536d.f31158c + ((int) j);
                m536d.f31158c = i3;
                m536d.f31159d = Math.min(i3 + ((int) j2), m536d.f31159d);
                C7973x c7973x2 = c7949f.f31110a;
                if (c7973x2 == null) {
                    m536d.f31163h = m536d;
                    m536d.f31162g = m536d;
                    c7949f.f31110a = m536d;
                } else {
                    C7603l.m1982c(c7973x2);
                    C7973x c7973x3 = c7973x2.f31163h;
                    C7603l.m1982c(c7973x3);
                    c7973x3.m537c(m536d);
                }
                j2 -= m536d.f31159d - m536d.f31158c;
                c7973x = c7973x.f31162g;
                j = 0;
            }
        }
        return this;
    }

    @Override // p466i.AbstractC7953g
    /* renamed from: G */
    public C7949f mo569g() {
        return this;
    }

    @Override // p466i.AbstractC7953g
    /* renamed from: H */
    public C7949f mo568k() {
        return this;
    }

    /* renamed from: I */
    public final byte m684I(long j) {
        C7935c.m729b(m666d0(), j, 1L);
        C7973x c7973x = this.f31110a;
        if (c7973x == null) {
            C7603l.m1982c(null);
            throw null;
        } else if (m666d0() - j < j) {
            long m666d0 = m666d0();
            while (m666d0 > j) {
                c7973x = c7973x.f31163h;
                C7603l.m1982c(c7973x);
                m666d0 -= c7973x.f31159d - c7973x.f31158c;
            }
            C7603l.m1982c(c7973x);
            return c7973x.f31157b[(int) ((c7973x.f31158c + j) - m666d0)];
        } else {
            long j2 = 0;
            while (true) {
                long j3 = (c7973x.f31159d - c7973x.f31158c) + j2;
                if (j3 > j) {
                    C7603l.m1982c(c7973x);
                    return c7973x.f31157b[(int) ((c7973x.f31158c + j) - j2)];
                }
                c7973x = c7973x.f31162g;
                C7603l.m1982c(c7973x);
                j2 = j3;
            }
        }
    }

    /* renamed from: J */
    public long m683J(byte b, long j, long j2) {
        C7973x c7973x;
        int i;
        long j3 = 0;
        if (!(0 <= j && j2 >= j)) {
            throw new IllegalArgumentException(("size=" + m666d0() + " fromIndex=" + j + " toIndex=" + j2).toString());
        }
        if (j2 > m666d0()) {
            j2 = m666d0();
        }
        if (j == j2 || (c7973x = this.f31110a) == null) {
            return -1L;
        }
        if (m666d0() - j < j) {
            j3 = m666d0();
            while (j3 > j) {
                c7973x = c7973x.f31163h;
                C7603l.m1982c(c7973x);
                j3 -= c7973x.f31159d - c7973x.f31158c;
            }
            while (j3 < j2) {
                byte[] bArr = c7973x.f31157b;
                int min = (int) Math.min(c7973x.f31159d, (c7973x.f31158c + j2) - j3);
                i = (int) ((c7973x.f31158c + j) - j3);
                while (i < min) {
                    if (bArr[i] != b) {
                        i++;
                    }
                }
                j3 += c7973x.f31159d - c7973x.f31158c;
                c7973x = c7973x.f31162g;
                C7603l.m1982c(c7973x);
                j = j3;
            }
            return -1L;
        }
        while (true) {
            long j4 = (c7973x.f31159d - c7973x.f31158c) + j3;
            if (j4 > j) {
                break;
            }
            c7973x = c7973x.f31162g;
            C7603l.m1982c(c7973x);
            j3 = j4;
        }
        while (j3 < j2) {
            byte[] bArr2 = c7973x.f31157b;
            int min2 = (int) Math.min(c7973x.f31159d, (c7973x.f31158c + j2) - j3);
            i = (int) ((c7973x.f31158c + j) - j3);
            while (i < min2) {
                if (bArr2[i] != b) {
                    i++;
                }
            }
            j3 += c7973x.f31159d - c7973x.f31158c;
            c7973x = c7973x.f31162g;
            C7603l.m1982c(c7973x);
            j = j3;
        }
        return -1L;
        return (i - c7973x.f31158c) + j3;
    }

    /* renamed from: K */
    public long m682K(C7955i c7955i) {
        C7603l.m1980e(c7955i, "targetBytes");
        return m681L(c7955i, 0L);
    }

    /* renamed from: L */
    public long m681L(C7955i c7955i, long j) {
        int i;
        C7603l.m1980e(c7955i, "targetBytes");
        long j2 = 0;
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j).toString());
        }
        C7973x c7973x = this.f31110a;
        if (c7973x == null) {
            return -1L;
        }
        if (m666d0() - j < j) {
            j2 = m666d0();
            while (j2 > j) {
                c7973x = c7973x.f31163h;
                C7603l.m1982c(c7973x);
                j2 -= c7973x.f31159d - c7973x.f31158c;
            }
            if (c7955i.m635s() == 2) {
                byte m644d = c7955i.m644d(0);
                byte m644d2 = c7955i.m644d(1);
                while (j2 < m666d0()) {
                    byte[] bArr = c7973x.f31157b;
                    i = (int) ((c7973x.f31158c + j) - j2);
                    int i2 = c7973x.f31159d;
                    while (i < i2) {
                        byte b = bArr[i];
                        if (b != m644d && b != m644d2) {
                            i++;
                        }
                    }
                    j2 += c7973x.f31159d - c7973x.f31158c;
                    c7973x = c7973x.f31162g;
                    C7603l.m1982c(c7973x);
                    j = j2;
                }
                return -1L;
            }
            byte[] mo524j = c7955i.mo524j();
            while (j2 < m666d0()) {
                byte[] bArr2 = c7973x.f31157b;
                i = (int) ((c7973x.f31158c + j) - j2);
                int i3 = c7973x.f31159d;
                while (i < i3) {
                    byte b2 = bArr2[i];
                    for (byte b3 : mo524j) {
                        if (b2 != b3) {
                        }
                    }
                    i++;
                }
                j2 += c7973x.f31159d - c7973x.f31158c;
                c7973x = c7973x.f31162g;
                C7603l.m1982c(c7973x);
                j = j2;
            }
            return -1L;
        }
        while (true) {
            long j3 = (c7973x.f31159d - c7973x.f31158c) + j2;
            if (j3 > j) {
                break;
            }
            c7973x = c7973x.f31162g;
            C7603l.m1982c(c7973x);
            j2 = j3;
        }
        if (c7955i.m635s() == 2) {
            byte m644d3 = c7955i.m644d(0);
            byte m644d4 = c7955i.m644d(1);
            while (j2 < m666d0()) {
                byte[] bArr3 = c7973x.f31157b;
                i = (int) ((c7973x.f31158c + j) - j2);
                int i4 = c7973x.f31159d;
                while (i < i4) {
                    byte b4 = bArr3[i];
                    if (b4 != m644d3 && b4 != m644d4) {
                        i++;
                    }
                }
                j2 += c7973x.f31159d - c7973x.f31158c;
                c7973x = c7973x.f31162g;
                C7603l.m1982c(c7973x);
                j = j2;
            }
            return -1L;
        }
        byte[] mo524j2 = c7955i.mo524j();
        while (j2 < m666d0()) {
            byte[] bArr4 = c7973x.f31157b;
            i = (int) ((c7973x.f31158c + j) - j2);
            int i5 = c7973x.f31159d;
            while (i < i5) {
                byte b5 = bArr4[i];
                for (byte b6 : mo524j2) {
                    if (b5 != b6) {
                    }
                }
                i++;
            }
            j2 += c7973x.f31159d - c7973x.f31158c;
            c7973x = c7973x.f31162g;
            C7603l.m1982c(c7973x);
            j = j2;
        }
        return -1L;
        return (i - c7973x.f31158c) + j2;
    }

    /* renamed from: M */
    public OutputStream m680M() {
        return new C7952c();
    }

    /* renamed from: N */
    public boolean m679N(long j, C7955i c7955i) {
        C7603l.m1980e(c7955i, "bytes");
        return m678O(j, c7955i, 0, c7955i.m635s());
    }

    /* renamed from: O */
    public boolean m678O(long j, C7955i c7955i, int i, int i2) {
        C7603l.m1980e(c7955i, "bytes");
        if (j < 0 || i < 0 || i2 < 0 || m666d0() - j < i2 || c7955i.m635s() - i < i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (m684I(i3 + j) != c7955i.m644d(i + i3)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: P */
    public int m677P(byte[] bArr, int i, int i2) {
        C7603l.m1980e(bArr, "sink");
        C7935c.m729b(bArr.length, i, i2);
        C7973x c7973x = this.f31110a;
        if (c7973x != null) {
            int min = Math.min(i2, c7973x.f31159d - c7973x.f31158c);
            byte[] bArr2 = c7973x.f31157b;
            int i3 = c7973x.f31158c;
            C7505g.m2157c(bArr2, bArr, i, i3, i3 + min);
            c7973x.f31158c += min;
            m668c0(m666d0() - min);
            if (c7973x.f31158c != c7973x.f31159d) {
                return min;
            }
            this.f31110a = c7973x.m538b();
            C7975y.m531b(c7973x);
            return min;
        }
        return -1;
    }

    /* renamed from: Q */
    public final C7950a m676Q(C7950a c7950a) {
        C7603l.m1980e(c7950a, "unsafeCursor");
        if (c7950a.f31112a == null) {
            c7950a.f31112a = this;
            c7950a.f31113b = true;
            return c7950a;
        }
        throw new IllegalStateException("already attached to a buffer".toString());
    }

    /* renamed from: X */
    public int m674X() {
        return C7935c.m728c(readInt());
    }

    /* renamed from: Y */
    public short m673Y() {
        return C7935c.m727d(readShort());
    }

    /* renamed from: Z */
    public String m672Z(long j, Charset charset) {
        C7603l.m1980e(charset, "charset");
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (!(i >= 0 && j <= ((long) SubsamplingScaleImageView.TILE_SIZE_AUTO))) {
            throw new IllegalArgumentException(("byteCount: " + j).toString());
        } else if (this.f31111b < j) {
            throw new EOFException();
        } else {
            if (i == 0) {
                return "";
            }
            C7973x c7973x = this.f31110a;
            C7603l.m1982c(c7973x);
            int i2 = c7973x.f31158c;
            if (i2 + j > c7973x.f31159d) {
                return new String(mo542v(j), charset);
            }
            int i3 = (int) j;
            String str = new String(c7973x.f31157b, i2, i3, charset);
            int i4 = c7973x.f31158c + i3;
            c7973x.f31158c = i4;
            this.f31111b -= j;
            if (i4 == c7973x.f31159d) {
                this.f31110a = c7973x.m538b();
                C7975y.m531b(c7973x);
            }
            return str;
        }
    }

    @Override // p466i.AbstractC7954h
    /* renamed from: a */
    public C7955i mo556a(long j) {
        if (!(j >= 0 && j <= ((long) SubsamplingScaleImageView.TILE_SIZE_AUTO))) {
            throw new IllegalArgumentException(("byteCount: " + j).toString());
        } else if (m666d0() < j) {
            throw new EOFException();
        } else {
            if (j < 4096) {
                return new C7955i(mo542v(j));
            }
            C7955i m664f0 = m664f0((int) j);
            skip(j);
            return m664f0;
        }
    }

    /* renamed from: a0 */
    public String m671a0() {
        return m672Z(this.f31111b, C7448d.f29862a);
    }

    /* renamed from: b */
    public final void m670b() {
        skip(m666d0());
    }

    /* renamed from: b0 */
    public String m669b0(long j) {
        return m672Z(j, C7448d.f29862a);
    }

    @Override // p466i.AbstractC7936c0
    /* renamed from: c */
    public long mo352c(C7949f c7949f, long j) {
        C7603l.m1980e(c7949f, "sink");
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        } else if (m666d0() == 0) {
            return -1L;
        } else {
            if (j > m666d0()) {
                j = m666d0();
            }
            c7949f.mo566q(this, j);
            return j;
        }
    }

    /* renamed from: c0 */
    public final void m668c0(long j) {
        this.f31111b = j;
    }

    @Override // p466i.AbstractC7936c0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    /* renamed from: d */
    public C7949f clone() {
        return m688E();
    }

    /* renamed from: d0 */
    public final long m666d0() {
        return this.f31111b;
    }

    @Override // p466i.AbstractC7954h, p466i.AbstractC7953g
    /* renamed from: e */
    public C7949f mo553e() {
        return this;
    }

    /* renamed from: e0 */
    public final C7955i m665e0() {
        if (m666d0() <= ((long) SubsamplingScaleImageView.TILE_SIZE_AUTO)) {
            return m664f0((int) m666d0());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + m666d0()).toString());
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof C7949f)) {
                return false;
            }
            C7949f c7949f = (C7949f) obj;
            if (m666d0() != c7949f.m666d0()) {
                return false;
            }
            if (m666d0() != 0) {
                C7973x c7973x = this.f31110a;
                C7603l.m1982c(c7973x);
                C7973x c7973x2 = c7949f.f31110a;
                C7603l.m1982c(c7973x2);
                int i = c7973x.f31158c;
                int i2 = c7973x2.f31158c;
                long j = 0;
                while (j < m666d0()) {
                    long min = Math.min(c7973x.f31159d - i, c7973x2.f31159d - i2);
                    long j2 = 0;
                    while (j2 < min) {
                        int i3 = i + 1;
                        int i4 = i2 + 1;
                        if (c7973x.f31157b[i] != c7973x2.f31157b[i2]) {
                            return false;
                        }
                        j2++;
                        i = i3;
                        i2 = i4;
                    }
                    if (i == c7973x.f31159d) {
                        c7973x = c7973x.f31162g;
                        C7603l.m1982c(c7973x);
                        i = c7973x.f31158c;
                    }
                    if (i2 == c7973x2.f31159d) {
                        c7973x2 = c7973x2.f31162g;
                        C7603l.m1982c(c7973x2);
                        i2 = c7973x2.f31158c;
                    }
                    j += min;
                }
            }
        }
        return true;
    }

    @Override // p466i.AbstractC7936c0
    /* renamed from: f */
    public C7942d0 mo552f() {
        return C7942d0.f31103a;
    }

    /* renamed from: f0 */
    public final C7955i m664f0(int i) {
        if (i == 0) {
            return C7955i.f31121a;
        }
        C7935c.m729b(m666d0(), 0L, i);
        C7973x c7973x = this.f31110a;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            C7603l.m1982c(c7973x);
            int i5 = c7973x.f31159d;
            int i6 = c7973x.f31158c;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            c7973x = c7973x.f31162g;
        }
        byte[][] bArr = new byte[i4];
        int[] iArr = new int[i4 * 2];
        C7973x c7973x2 = this.f31110a;
        int i7 = 0;
        while (i2 < i) {
            C7603l.m1982c(c7973x2);
            bArr[i7] = c7973x2.f31157b;
            i2 += c7973x2.f31159d - c7973x2.f31158c;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = c7973x2.f31158c;
            c7973x2.f31160e = true;
            i7++;
            c7973x2 = c7973x2.f31162g;
        }
        return new C7976z(bArr, iArr);
    }

    @Override // p466i.AbstractC7953g, p466i.AbstractC7932a0, java.io.Flushable
    public void flush() {
    }

    /* renamed from: g0 */
    public final C7973x m663g0(int i) {
        boolean z = true;
        if (i < 1 || i > 8192) {
            z = false;
        }
        if (z) {
            C7973x c7973x = this.f31110a;
            if (c7973x != null) {
                C7603l.m1982c(c7973x);
                C7973x c7973x2 = c7973x.f31163h;
                C7603l.m1982c(c7973x2);
                return (c7973x2.f31159d + i > 8192 || !c7973x2.f31161f) ? c7973x2.m537c(C7975y.m530c()) : c7973x2;
            }
            C7973x m530c = C7975y.m530c();
            this.f31110a = m530c;
            m530c.f31163h = m530c;
            m530c.f31162g = m530c;
            return m530c;
        }
        throw new IllegalArgumentException("unexpected capacity".toString());
    }

    @Override // p466i.AbstractC7954h
    /* renamed from: h */
    public byte[] mo551h() {
        return mo542v(m666d0());
    }

    @Override // p466i.AbstractC7953g
    /* renamed from: h0 */
    public C7949f mo563w(C7955i c7955i) {
        C7603l.m1980e(c7955i, "byteString");
        c7955i.mo519w(this, 0, c7955i.m635s());
        return this;
    }

    public int hashCode() {
        C7973x c7973x = this.f31110a;
        if (c7973x != null) {
            int i = 1;
            do {
                int i2 = c7973x.f31159d;
                for (int i3 = c7973x.f31158c; i3 < i2; i3++) {
                    i = (i * 31) + c7973x.f31157b[i3];
                }
                c7973x = c7973x.f31162g;
                C7603l.m1982c(c7973x);
            } while (c7973x != this.f31110a);
            return i;
        }
        return 0;
    }

    @Override // p466i.AbstractC7954h
    /* renamed from: i */
    public boolean mo550i() {
        return this.f31111b == 0;
    }

    @Override // p466i.AbstractC7953g
    /* renamed from: i0 */
    public C7949f write(byte[] bArr) {
        C7603l.m1980e(bArr, "source");
        return write(bArr, 0, bArr.length);
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // p466i.AbstractC7954h
    /* renamed from: j */
    public void mo549j(C7949f c7949f, long j) {
        C7603l.m1980e(c7949f, "sink");
        if (m666d0() >= j) {
            c7949f.mo566q(this, j);
        } else {
            c7949f.mo566q(this, m666d0());
            throw new EOFException();
        }
    }

    @Override // p466i.AbstractC7953g
    /* renamed from: j0 */
    public C7949f write(byte[] bArr, int i, int i2) {
        C7603l.m1980e(bArr, "source");
        long j = i2;
        C7935c.m729b(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            C7973x m663g0 = m663g0(1);
            int min = Math.min(i3 - i, 8192 - m663g0.f31159d);
            int i4 = i + min;
            C7505g.m2157c(bArr, m663g0.f31157b, m663g0.f31159d, i, i4);
            m663g0.f31159d += min;
            i = i4;
        }
        m668c0(m666d0() + j);
        return this;
    }

    @Override // p466i.AbstractC7953g
    /* renamed from: k0 */
    public C7949f writeByte(int i) {
        C7973x m663g0 = m663g0(1);
        byte[] bArr = m663g0.f31157b;
        int i2 = m663g0.f31159d;
        m663g0.f31159d = i2 + 1;
        bArr[i2] = (byte) i;
        m668c0(m666d0() + 1);
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c2 A[EDGE_INSN: B:47:0x00c2->B:42:0x00c2 ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b8  */
    @Override // p466i.AbstractC7954h
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo548l() {
        C7973x c7973x;
        boolean z;
        long j = 0;
        if (m666d0() != 0) {
            long j2 = -7;
            int i = 0;
            boolean z2 = false;
            boolean z3 = false;
            do {
                C7973x c7973x2 = this.f31110a;
                C7603l.m1982c(c7973x2);
                byte[] bArr = c7973x2.f31157b;
                int i2 = c7973x2.f31158c;
                int i3 = c7973x2.f31159d;
                while (i2 < i3) {
                    byte b = bArr[i2];
                    byte b2 = (byte) 48;
                    if (b >= b2 && b <= ((byte) 57)) {
                        int i4 = b2 - b;
                        int i5 = (j > (-922337203685477580L) ? 1 : (j == (-922337203685477580L) ? 0 : -1));
                        if (i5 >= 0) {
                            z = z3;
                            c7973x = c7973x2;
                            if (i5 != 0 || i4 >= j2) {
                                j = (j * 10) + i4;
                            }
                        }
                        C7949f writeByte = new C7949f().mo562z(j).writeByte(b);
                        if (!z2) {
                            writeByte.readByte();
                        }
                        throw new NumberFormatException("Number too large: " + writeByte.m671a0());
                    }
                    z = z3;
                    c7973x = c7973x2;
                    if (b == ((byte) 45) && i == 0) {
                        j2--;
                        z2 = true;
                    } else if (i == 0) {
                        throw new NumberFormatException("Expected leading [0-9] or '-' character but was 0x" + C7935c.m726e(b));
                    } else {
                        z3 = true;
                        if (i2 != i3) {
                            this.f31110a = c7973x.m538b();
                            C7975y.m531b(c7973x);
                        } else {
                            c7973x.f31158c = i2;
                        }
                        if (!z3) {
                            break;
                        }
                    }
                    i2++;
                    i++;
                    z3 = z;
                    c7973x2 = c7973x;
                }
                c7973x = c7973x2;
                if (i2 != i3) {
                }
                if (!z3) {
                }
            } while (this.f31110a != null);
            m668c0(m666d0() - i);
            return z2 ? j : -j;
        }
        throw new EOFException();
    }

    @Override // p466i.AbstractC7953g
    /* renamed from: l0 */
    public C7949f mo562z(long j) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0) {
            return writeByte(48);
        }
        boolean z = false;
        int i2 = 1;
        if (i < 0) {
            j = -j;
            if (j < 0) {
                return mo567o("-9223372036854775808");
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
        C7973x m663g0 = m663g0(i2);
        byte[] bArr = m663g0.f31157b;
        int i3 = m663g0.f31159d + i2;
        while (j != 0) {
            long j2 = 10;
            i3--;
            bArr[i3] = C7946a.m701a()[(int) (j % j2)];
            j /= j2;
        }
        if (z) {
            bArr[i3 - 1] = (byte) 45;
        }
        m663g0.f31159d += i2;
        m668c0(m666d0() + i2);
        return this;
    }

    @Override // p466i.AbstractC7954h
    /* renamed from: m */
    public String mo547m(long j) {
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("limit < 0: " + j).toString());
        }
        long j2 = Long.MAX_VALUE;
        if (j != Long.MAX_VALUE) {
            j2 = j + 1;
        }
        byte b = (byte) 10;
        long m683J = m683J(b, 0L, j2);
        if (m683J != -1) {
            return C7946a.m700b(this, m683J);
        }
        if (j2 < m666d0() && m684I(j2 - 1) == ((byte) 13) && m684I(j2) == b) {
            return C7946a.m700b(this, j2);
        }
        C7949f c7949f = new C7949f();
        m687F(c7949f, 0L, Math.min(32, m666d0()));
        throw new EOFException("\\n not found: limit=" + Math.min(m666d0(), j) + " content=" + c7949f.mo544t().mo525i() + (char) 8230);
    }

    @Override // p466i.AbstractC7953g
    /* renamed from: m0 */
    public C7949f mo564s(long j) {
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
        C7973x m663g0 = m663g0(i);
        byte[] bArr = m663g0.f31157b;
        int i2 = m663g0.f31159d;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = C7946a.m701a()[(int) (15 & j)];
            j >>>= 4;
        }
        m663g0.f31159d += i;
        m668c0(m666d0() + i);
        return this;
    }

    @Override // p466i.AbstractC7953g
    /* renamed from: n0 */
    public C7949f writeInt(int i) {
        C7973x m663g0 = m663g0(4);
        byte[] bArr = m663g0.f31157b;
        int i2 = m663g0.f31159d;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i >>> 16) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i >>> 8) & 255);
        bArr[i5] = (byte) (i & 255);
        m663g0.f31159d = i5 + 1;
        m668c0(m666d0() + 4);
        return this;
    }

    /* renamed from: o0 */
    public C7949f m655o0(long j) {
        C7973x m663g0 = m663g0(8);
        byte[] bArr = m663g0.f31157b;
        int i = m663g0.f31159d;
        int i2 = i + 1;
        bArr[i] = (byte) ((j >>> 56) & 255);
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((j >>> 48) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((j >>> 40) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((j >>> 32) & 255);
        int i6 = i5 + 1;
        bArr[i5] = (byte) ((j >>> 24) & 255);
        int i7 = i6 + 1;
        bArr[i6] = (byte) ((j >>> 16) & 255);
        int i8 = i7 + 1;
        bArr[i7] = (byte) ((j >>> 8) & 255);
        bArr[i8] = (byte) (j & 255);
        m663g0.f31159d = i8 + 1;
        m668c0(m666d0() + 8);
        return this;
    }

    @Override // p466i.AbstractC7954h
    /* renamed from: p */
    public String mo545p(Charset charset) {
        C7603l.m1980e(charset, "charset");
        return m672Z(this.f31111b, charset);
    }

    @Override // p466i.AbstractC7953g
    /* renamed from: p0 */
    public C7949f writeShort(int i) {
        C7973x m663g0 = m663g0(2);
        byte[] bArr = m663g0.f31157b;
        int i2 = m663g0.f31159d;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i3] = (byte) (i & 255);
        m663g0.f31159d = i3 + 1;
        m668c0(m666d0() + 2);
        return this;
    }

    @Override // p466i.AbstractC7932a0
    /* renamed from: q */
    public void mo566q(C7949f c7949f, long j) {
        C7973x c7973x;
        C7973x c7973x2;
        C7603l.m1980e(c7949f, "source");
        if (c7949f != this) {
            C7935c.m729b(c7949f.m666d0(), 0L, j);
            while (j > 0) {
                C7973x c7973x3 = c7949f.f31110a;
                C7603l.m1982c(c7973x3);
                int i = c7973x3.f31159d;
                C7603l.m1982c(c7949f.f31110a);
                if (j < i - c7973x.f31158c) {
                    C7973x c7973x4 = this.f31110a;
                    if (c7973x4 != null) {
                        C7603l.m1982c(c7973x4);
                        c7973x2 = c7973x4.f31163h;
                    } else {
                        c7973x2 = null;
                    }
                    if (c7973x2 != null && c7973x2.f31161f) {
                        if ((c7973x2.f31159d + j) - (c7973x2.f31160e ? 0 : c7973x2.f31158c) <= 8192) {
                            C7973x c7973x5 = c7949f.f31110a;
                            C7603l.m1982c(c7973x5);
                            c7973x5.m533g(c7973x2, (int) j);
                            c7949f.m668c0(c7949f.m666d0() - j);
                            m668c0(m666d0() + j);
                            return;
                        }
                    }
                    C7973x c7973x6 = c7949f.f31110a;
                    C7603l.m1982c(c7973x6);
                    c7949f.f31110a = c7973x6.m535e((int) j);
                }
                C7973x c7973x7 = c7949f.f31110a;
                C7603l.m1982c(c7973x7);
                long j2 = c7973x7.f31159d - c7973x7.f31158c;
                c7949f.f31110a = c7973x7.m538b();
                C7973x c7973x8 = this.f31110a;
                if (c7973x8 == null) {
                    this.f31110a = c7973x7;
                    c7973x7.f31163h = c7973x7;
                    c7973x7.f31162g = c7973x7;
                } else {
                    C7603l.m1982c(c7973x8);
                    C7973x c7973x9 = c7973x8.f31163h;
                    C7603l.m1982c(c7973x9);
                    c7973x9.m537c(c7973x7).m539a();
                }
                c7949f.m668c0(c7949f.m666d0() - j2);
                m668c0(m666d0() + j2);
                j -= j2;
            }
            return;
        }
        throw new IllegalArgumentException("source == this".toString());
    }

    /* renamed from: q0 */
    public C7949f m653q0(String str, int i, int i2, Charset charset) {
        C7603l.m1980e(str, "string");
        C7603l.m1980e(charset, "charset");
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
        } else if (C7603l.m1984a(charset, C7448d.f29862a)) {
            return m650t0(str, i, i2);
        } else {
            String substring = str.substring(i, i2);
            C7603l.m1981d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            Objects.requireNonNull(substring, "null cannot be cast to non-null type java.lang.String");
            byte[] bytes = substring.getBytes(charset);
            C7603l.m1981d(bytes, "(this as java.lang.String).getBytes(charset)");
            return write(bytes, 0, bytes.length);
        }
    }

    @Override // p466i.AbstractC7953g
    /* renamed from: r */
    public long mo565r(AbstractC7936c0 abstractC7936c0) {
        C7603l.m1980e(abstractC7936c0, "source");
        long j = 0;
        while (true) {
            long mo352c = abstractC7936c0.mo352c(this, 8192);
            if (mo352c == -1) {
                return j;
            }
            j += mo352c;
        }
    }

    /* renamed from: r0 */
    public C7949f m652r0(String str, Charset charset) {
        C7603l.m1980e(str, "string");
        C7603l.m1980e(charset, "charset");
        return m653q0(str, 0, str.length(), charset);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        C7603l.m1980e(byteBuffer, "sink");
        C7973x c7973x = this.f31110a;
        if (c7973x != null) {
            int min = Math.min(byteBuffer.remaining(), c7973x.f31159d - c7973x.f31158c);
            byteBuffer.put(c7973x.f31157b, c7973x.f31158c, min);
            int i = c7973x.f31158c + min;
            c7973x.f31158c = i;
            this.f31111b -= min;
            if (i == c7973x.f31159d) {
                this.f31110a = c7973x.m538b();
                C7975y.m531b(c7973x);
            }
            return min;
        }
        return -1;
    }

    @Override // p466i.AbstractC7954h
    public byte readByte() {
        if (m666d0() != 0) {
            C7973x c7973x = this.f31110a;
            C7603l.m1982c(c7973x);
            int i = c7973x.f31158c;
            int i2 = c7973x.f31159d;
            int i3 = i + 1;
            byte b = c7973x.f31157b[i];
            m668c0(m666d0() - 1);
            if (i3 == i2) {
                this.f31110a = c7973x.m538b();
                C7975y.m531b(c7973x);
            } else {
                c7973x.f31158c = i3;
            }
            return b;
        }
        throw new EOFException();
    }

    @Override // p466i.AbstractC7954h
    public void readFully(byte[] bArr) {
        C7603l.m1980e(bArr, "sink");
        int i = 0;
        while (i < bArr.length) {
            int m677P = m677P(bArr, i, bArr.length - i);
            if (m677P == -1) {
                throw new EOFException();
            }
            i += m677P;
        }
    }

    @Override // p466i.AbstractC7954h
    public int readInt() {
        if (m666d0() >= 4) {
            C7973x c7973x = this.f31110a;
            C7603l.m1982c(c7973x);
            int i = c7973x.f31158c;
            int i2 = c7973x.f31159d;
            if (i2 - i < 4) {
                return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
            }
            byte[] bArr = c7973x.f31157b;
            int i3 = i + 1;
            int i4 = i3 + 1;
            int i5 = ((bArr[i] & 255) << 24) | ((bArr[i3] & 255) << 16);
            int i6 = i4 + 1;
            int i7 = i5 | ((bArr[i4] & 255) << 8);
            int i8 = i6 + 1;
            int i9 = i7 | (bArr[i6] & 255);
            m668c0(m666d0() - 4);
            if (i8 == i2) {
                this.f31110a = c7973x.m538b();
                C7975y.m531b(c7973x);
            } else {
                c7973x.f31158c = i8;
            }
            return i9;
        }
        throw new EOFException();
    }

    @Override // p466i.AbstractC7954h
    public long readLong() {
        if (m666d0() >= 8) {
            C7973x c7973x = this.f31110a;
            C7603l.m1982c(c7973x);
            int i = c7973x.f31158c;
            int i2 = c7973x.f31159d;
            if (i2 - i < 8) {
                return ((readInt() & 4294967295L) << 32) | (4294967295L & readInt());
            }
            byte[] bArr = c7973x.f31157b;
            int i3 = i + 1;
            int i4 = i3 + 1;
            int i5 = i4 + 1;
            long j = ((bArr[i] & 255) << 56) | ((bArr[i3] & 255) << 48) | ((bArr[i4] & 255) << 40);
            int i6 = i5 + 1;
            long j2 = ((bArr[i5] & 255) << 32) | j;
            int i7 = i6 + 1;
            int i8 = i7 + 1;
            long j3 = j2 | ((bArr[i6] & 255) << 24) | ((bArr[i7] & 255) << 16);
            int i9 = i8 + 1;
            int i10 = i9 + 1;
            long j4 = j3 | ((bArr[i8] & 255) << 8) | (bArr[i9] & 255);
            m668c0(m666d0() - 8);
            if (i10 == i2) {
                this.f31110a = c7973x.m538b();
                C7975y.m531b(c7973x);
            } else {
                c7973x.f31158c = i10;
            }
            return j4;
        }
        throw new EOFException();
    }

    @Override // p466i.AbstractC7954h
    public short readShort() {
        if (m666d0() >= 2) {
            C7973x c7973x = this.f31110a;
            C7603l.m1982c(c7973x);
            int i = c7973x.f31158c;
            int i2 = c7973x.f31159d;
            if (i2 - i < 2) {
                return (short) (((readByte() & 255) << 8) | (readByte() & 255));
            }
            byte[] bArr = c7973x.f31157b;
            int i3 = i + 1;
            int i4 = i3 + 1;
            int i5 = ((bArr[i] & 255) << 8) | (bArr[i3] & 255);
            m668c0(m666d0() - 2);
            if (i4 == i2) {
                this.f31110a = c7973x.m538b();
                C7975y.m531b(c7973x);
            } else {
                c7973x.f31158c = i4;
            }
            return (short) i5;
        }
        throw new EOFException();
    }

    @Override // p466i.AbstractC7953g
    /* renamed from: s0 */
    public C7949f mo567o(String str) {
        C7603l.m1980e(str, "string");
        return m650t0(str, 0, str.length());
    }

    @Override // p466i.AbstractC7954h
    public void skip(long j) {
        while (j > 0) {
            C7973x c7973x = this.f31110a;
            if (c7973x == null) {
                throw new EOFException();
            }
            int min = (int) Math.min(j, c7973x.f31159d - c7973x.f31158c);
            long j2 = min;
            m668c0(m666d0() - j2);
            j -= j2;
            int i = c7973x.f31158c + min;
            c7973x.f31158c = i;
            if (i == c7973x.f31159d) {
                this.f31110a = c7973x.m538b();
                C7975y.m531b(c7973x);
            }
        }
    }

    @Override // p466i.AbstractC7954h
    /* renamed from: t */
    public C7955i mo544t() {
        return mo556a(m666d0());
    }

    /* renamed from: t0 */
    public C7949f m650t0(String str, int i, int i2) {
        long m666d0;
        long j;
        C7603l.m1980e(str, "string");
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
                C7973x m663g0 = m663g0(1);
                byte[] bArr = m663g0.f31157b;
                int i3 = m663g0.f31159d - i;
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
                int i5 = m663g0.f31159d;
                int i6 = (i3 + i4) - i5;
                m663g0.f31159d = i5 + i6;
                m668c0(m666d0() + i6);
                i = i4;
            } else {
                if (charAt < 2048) {
                    C7973x m663g02 = m663g0(2);
                    byte[] bArr2 = m663g02.f31157b;
                    int i7 = m663g02.f31159d;
                    bArr2[i7] = (byte) ((charAt >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((charAt & '?') | 128);
                    m663g02.f31159d = i7 + 2;
                    m666d0 = m666d0();
                    j = 2;
                } else if (charAt < 55296 || charAt > 57343) {
                    C7973x m663g03 = m663g0(3);
                    byte[] bArr3 = m663g03.f31157b;
                    int i8 = m663g03.f31159d;
                    bArr3[i8] = (byte) ((charAt >> '\f') | 224);
                    bArr3[i8 + 1] = (byte) ((63 & (charAt >> 6)) | 128);
                    bArr3[i8 + 2] = (byte) ((charAt & '?') | 128);
                    m663g03.f31159d = i8 + 3;
                    m666d0 = m666d0();
                    j = 3;
                } else {
                    int i9 = i + 1;
                    char charAt3 = i9 < i2 ? str.charAt(i9) : (char) 0;
                    if (charAt > 56319 || 56320 > charAt3 || 57343 < charAt3) {
                        writeByte(63);
                        i = i9;
                    } else {
                        int i10 = (((charAt & 1023) << 10) | (charAt3 & 1023)) + BufferedRandomAccessFile.BuffSz_;
                        C7973x m663g04 = m663g0(4);
                        byte[] bArr4 = m663g04.f31157b;
                        int i11 = m663g04.f31159d;
                        bArr4[i11] = (byte) ((i10 >> 18) | 240);
                        bArr4[i11 + 1] = (byte) (((i10 >> 12) & 63) | 128);
                        bArr4[i11 + 2] = (byte) (((i10 >> 6) & 63) | 128);
                        bArr4[i11 + 3] = (byte) ((i10 & 63) | 128);
                        m663g04.f31159d = i11 + 4;
                        m668c0(m666d0() + 4);
                        i += 2;
                    }
                }
                m668c0(m666d0 + j);
                i++;
            }
        }
        return this;
    }

    public String toString() {
        return m665e0().toString();
    }

    @Override // p466i.AbstractC7954h
    /* renamed from: u */
    public String mo543u() {
        return mo547m(Long.MAX_VALUE);
    }

    /* renamed from: u0 */
    public C7949f m649u0(int i) {
        long m666d0;
        long j;
        if (i < 128) {
            writeByte(i);
        } else {
            if (i < 2048) {
                C7973x m663g0 = m663g0(2);
                byte[] bArr = m663g0.f31157b;
                int i2 = m663g0.f31159d;
                bArr[i2] = (byte) ((i >> 6) | 192);
                bArr[i2 + 1] = (byte) ((i & 63) | 128);
                m663g0.f31159d = i2 + 2;
                m666d0 = m666d0();
                j = 2;
            } else if (55296 <= i && 57343 >= i) {
                writeByte(63);
            } else if (i < 65536) {
                C7973x m663g02 = m663g0(3);
                byte[] bArr2 = m663g02.f31157b;
                int i3 = m663g02.f31159d;
                bArr2[i3] = (byte) ((i >> 12) | 224);
                bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | 128);
                bArr2[i3 + 2] = (byte) ((i & 63) | 128);
                m663g02.f31159d = i3 + 3;
                m666d0 = m666d0();
                j = 3;
            } else if (i > 1114111) {
                throw new IllegalArgumentException("Unexpected code point: 0x" + C7935c.m725f(i));
            } else {
                C7973x m663g03 = m663g0(4);
                byte[] bArr3 = m663g03.f31157b;
                int i4 = m663g03.f31159d;
                bArr3[i4] = (byte) ((i >> 18) | 240);
                bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | 128);
                bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | 128);
                bArr3[i4 + 3] = (byte) ((i & 63) | 128);
                m663g03.f31159d = i4 + 4;
                m666d0 = m666d0();
                j = 4;
            }
            m668c0(m666d0 + j);
        }
        return this;
    }

    @Override // p466i.AbstractC7954h
    /* renamed from: v */
    public byte[] mo542v(long j) {
        if (!(j >= 0 && j <= ((long) SubsamplingScaleImageView.TILE_SIZE_AUTO))) {
            throw new IllegalArgumentException(("byteCount: " + j).toString());
        } else if (m666d0() < j) {
            throw new EOFException();
        } else {
            byte[] bArr = new byte[(int) j];
            readFully(bArr);
            return bArr;
        }
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        C7603l.m1980e(byteBuffer, "source");
        int remaining = byteBuffer.remaining();
        int i = remaining;
        while (i > 0) {
            C7973x m663g0 = m663g0(1);
            int min = Math.min(i, 8192 - m663g0.f31159d);
            byteBuffer.get(m663g0.f31157b, m663g0.f31159d, min);
            i -= min;
            m663g0.f31159d += min;
        }
        this.f31111b += remaining;
        return remaining;
    }

    @Override // p466i.AbstractC7954h
    /* renamed from: x */
    public long mo541x(AbstractC7932a0 abstractC7932a0) {
        C7603l.m1980e(abstractC7932a0, "sink");
        long m666d0 = m666d0();
        if (m666d0 > 0) {
            abstractC7932a0.mo566q(this, m666d0);
        }
        return m666d0;
    }

    @Override // p466i.AbstractC7954h
    /* renamed from: y */
    public void mo540y(long j) {
        if (this.f31111b >= j) {
            return;
        }
        throw new EOFException();
    }
}
