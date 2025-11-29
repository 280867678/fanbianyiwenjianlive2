package okio;

import androidx.work.s;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.ts.p;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.text.Typography;

/* compiled from: Buffer.java */
/* loaded from: classes2.dex */
public final class c implements e, d, Cloneable, ByteChannel {
    private static final byte[] q0 = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    static final int r0 = 65533;
    @Nullable
    t o0;
    long p0;

    /* compiled from: Buffer.java */
    /* loaded from: classes2.dex */
    class a extends OutputStream {
        a() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }

        public String toString() {
            return c.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i) {
            c.this.writeByte((int) ((byte) i));
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
            c.this.write(bArr, i, i2);
        }
    }

    /* compiled from: Buffer.java */
    /* loaded from: classes2.dex */
    class b extends InputStream {
        b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(c.this.p0, 2147483647L);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.InputStream
        public int read() {
            c cVar = c.this;
            if (cVar.p0 > 0) {
                return cVar.readByte() & 255;
            }
            return -1;
        }

        public String toString() {
            return c.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            return c.this.read(bArr, i, i2);
        }
    }

    /* compiled from: Buffer.java */
    /* renamed from: okio.c$c  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0397c implements Closeable {
        public c o0;
        public boolean p0;
        private t q0;
        public byte[] s0;
        public long r0 = -1;
        public int t0 = -1;
        public int u0 = -1;

        public final int Q() {
            long j = this.r0;
            if (j == this.o0.p0) {
                throw new IllegalStateException();
            } else if (j == -1) {
                return n(0L);
            } else {
                return n(j + (this.u0 - this.t0));
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.o0 != null) {
                this.o0 = null;
                this.q0 = null;
                this.r0 = -1L;
                this.s0 = null;
                this.t0 = -1;
                this.u0 = -1;
                return;
            }
            throw new IllegalStateException("not attached to a buffer");
        }

        public final long h(int i) {
            if (i <= 0) {
                throw new IllegalArgumentException("minByteCount <= 0: " + i);
            } else if (i <= 8192) {
                c cVar = this.o0;
                if (cVar == null) {
                    throw new IllegalStateException("not attached to a buffer");
                } else if (this.p0) {
                    long j = cVar.p0;
                    t e = cVar.e(i);
                    int i2 = 8192 - e.f10585c;
                    e.f10585c = 8192;
                    long j2 = i2;
                    this.o0.p0 = j + j2;
                    this.q0 = e;
                    this.r0 = j;
                    this.s0 = e.f10583a;
                    this.t0 = 8192 - i2;
                    this.u0 = 8192;
                    return j2;
                } else {
                    throw new IllegalStateException("expandBuffer() only permitted for read/write buffers");
                }
            } else {
                throw new IllegalArgumentException("minByteCount > Segment.SIZE: " + i);
            }
        }

        public final long m(long j) {
            c cVar = this.o0;
            if (cVar == null) {
                throw new IllegalStateException("not attached to a buffer");
            } else if (this.p0) {
                long j2 = cVar.p0;
                int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
                if (i <= 0) {
                    if (j >= 0) {
                        long j3 = j2 - j;
                        while (true) {
                            if (j3 <= 0) {
                                break;
                            }
                            c cVar2 = this.o0;
                            t tVar = cVar2.o0.g;
                            int i2 = tVar.f10585c;
                            long j4 = i2 - tVar.f10584b;
                            if (j4 > j3) {
                                tVar.f10585c = (int) (i2 - j3);
                                break;
                            }
                            cVar2.o0 = tVar.b();
                            u.a(tVar);
                            j3 -= j4;
                        }
                        this.q0 = null;
                        this.r0 = j;
                        this.s0 = null;
                        this.t0 = -1;
                        this.u0 = -1;
                    } else {
                        throw new IllegalArgumentException("newSize < 0: " + j);
                    }
                } else if (i > 0) {
                    long j5 = j - j2;
                    boolean z = true;
                    while (j5 > 0) {
                        t e = this.o0.e(1);
                        int min = (int) Math.min(j5, 8192 - e.f10585c);
                        e.f10585c += min;
                        j5 -= min;
                        if (z) {
                            this.q0 = e;
                            this.r0 = j2;
                            this.s0 = e.f10583a;
                            int i3 = e.f10585c;
                            this.t0 = i3 - min;
                            this.u0 = i3;
                            z = false;
                        }
                    }
                }
                this.o0.p0 = j;
                return j2;
            } else {
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
            }
        }

        public final int n(long j) {
            int i = (j > (-1L) ? 1 : (j == (-1L) ? 0 : -1));
            if (i >= 0) {
                c cVar = this.o0;
                long j2 = cVar.p0;
                if (j <= j2) {
                    if (i == 0 || j == j2) {
                        this.q0 = null;
                        this.r0 = j;
                        this.s0 = null;
                        this.t0 = -1;
                        this.u0 = -1;
                        return -1;
                    }
                    long j3 = 0;
                    t tVar = cVar.o0;
                    tVar = this.q0;
                    if (tVar != null) {
                        long j4 = this.r0 - (this.t0 - tVar.f10584b);
                        if (j4 > j) {
                            j2 = j4;
                            tVar = tVar;
                            tVar = tVar;
                        } else {
                            j3 = j4;
                        }
                    } else {
                        tVar = tVar;
                    }
                    if (j2 - j > j - j3) {
                        while (true) {
                            int i2 = tVar.f10585c;
                            int i3 = tVar.f10584b;
                            if (j < (i2 - i3) + j3) {
                                break;
                            }
                            j3 += i2 - i3;
                            tVar = tVar.f;
                        }
                    } else {
                        j3 = j2;
                        while (j3 > j) {
                            tVar = tVar.g;
                            j3 -= tVar.f10585c - tVar.f10584b;
                        }
                    }
                    if (this.p0 && tVar.f10586d) {
                        t d2 = tVar.d();
                        c cVar2 = this.o0;
                        if (cVar2.o0 == tVar) {
                            cVar2.o0 = d2;
                        }
                        tVar = tVar.a(d2);
                        tVar.g.b();
                    }
                    this.q0 = tVar;
                    this.r0 = j;
                    this.s0 = tVar.f10583a;
                    this.t0 = tVar.f10584b + ((int) (j - j3));
                    this.u0 = tVar.f10585c;
                    return this.u0 - this.t0;
                }
            }
            throw new ArrayIndexOutOfBoundsException(String.format("offset=%s > size=%s", Long.valueOf(j), Long.valueOf(this.o0.p0)));
        }
    }

    public final ByteString A() {
        return b("MD5");
    }

    public final C0397c B() {
        return a(new C0397c());
    }

    public final C0397c C() {
        return b(new C0397c());
    }

    List<Integer> D() {
        if (this.o0 == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        t tVar = this.o0;
        arrayList.add(Integer.valueOf(tVar.f10585c - tVar.f10584b));
        t tVar2 = this.o0;
        while (true) {
            tVar2 = tVar2.f;
            if (tVar2 == this.o0) {
                return arrayList;
            }
            arrayList.add(Integer.valueOf(tVar2.f10585c - tVar2.f10584b));
        }
    }

    public final ByteString E() {
        return b("SHA-1");
    }

    public final ByteString F() {
        return b("SHA-256");
    }

    public final ByteString G() {
        return b("SHA-512");
    }

    public final long H() {
        return this.p0;
    }

    public final ByteString I() {
        long j = this.p0;
        if (j <= 2147483647L) {
            return d((int) j);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.p0);
    }

    @Override // okio.e, okio.d
    public c c() {
        return this;
    }

    @Override // okio.x, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // okio.e
    public String d(long j) throws EOFException {
        return a(j, a0.f10575a);
    }

    @Override // okio.d
    public d d() {
        return this;
    }

    @Override // okio.d
    public c e() {
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        long j = this.p0;
        if (j != cVar.p0) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        t tVar = this.o0;
        t tVar2 = cVar.o0;
        int i = tVar.f10584b;
        int i2 = tVar2.f10584b;
        while (j2 < this.p0) {
            long min = Math.min(tVar.f10585c - i, tVar2.f10585c - i2);
            int i3 = i2;
            int i4 = i;
            for (int i5 = 0; i5 < min; i5++) {
                i4++;
                i3++;
                if (tVar.f10583a[i4] != tVar2.f10583a[i3]) {
                    return false;
                }
            }
            if (i4 == tVar.f10585c) {
                tVar = tVar.f;
                i = tVar.f10584b;
            } else {
                i = i4;
            }
            if (i3 == tVar2.f10585c) {
                tVar2 = tVar2.f;
                i2 = tVar2.f10584b;
            } else {
                i2 = i3;
            }
            j2 += min;
        }
        return true;
    }

    @Override // okio.d
    public OutputStream f() {
        return new a();
    }

    @Override // okio.d, okio.w, java.io.Flushable
    public void flush() {
    }

    @Override // okio.e
    public boolean g(long j) {
        return this.p0 >= j;
    }

    @Override // okio.e
    public boolean h() {
        return this.p0 == 0;
    }

    public int hashCode() {
        t tVar = this.o0;
        if (tVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = tVar.f10585c;
            for (int i3 = tVar.f10584b; i3 < i2; i3++) {
                i = (i * 31) + tVar.f10583a[i3];
            }
            tVar = tVar.f;
        } while (tVar != this.o0);
        return i;
    }

    @Override // okio.e
    public void i(long j) throws EOFException {
        if (this.p0 < j) {
            throw new EOFException();
        }
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public final byte j(long j) {
        int i;
        a0.a(this.p0, j, 1L);
        long j2 = this.p0;
        if (j2 - j > j) {
            t tVar = this.o0;
            while (true) {
                int i2 = tVar.f10585c;
                int i3 = tVar.f10584b;
                long j3 = i2 - i3;
                if (j < j3) {
                    return tVar.f10583a[i3 + ((int) j)];
                }
                j -= j3;
                tVar = tVar.f;
            }
        } else {
            long j4 = j - j2;
            t tVar2 = this.o0;
            do {
                tVar2 = tVar2.g;
                int i4 = tVar2.f10585c;
                i = tVar2.f10584b;
                j4 += i4 - i;
            } while (j4 < 0);
            return tVar2.f10583a[i + ((int) j4)];
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String k(long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (j(j2) == 13) {
                String d2 = d(j2);
                skip(2L);
                return d2;
            }
        }
        String d3 = d(j);
        skip(1L);
        return d3;
    }

    @Override // okio.e
    public ByteString l() {
        return new ByteString(g());
    }

    @Override // okio.e
    public String m() throws EOFException {
        return f(Long.MAX_VALUE);
    }

    @Override // okio.e
    public int n() {
        return a0.a(readInt());
    }

    @Override // okio.e
    public String o() {
        try {
            return a(this.p0, a0.f10575a);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // okio.e
    public short p() {
        return a0.a(readShort());
    }

    @Override // okio.e
    public long q() {
        return a0.a(readLong());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a5 A[EDGE_INSN: B:42:0x00a5->B:38:0x00a5 ?: BREAK  , SYNTHETIC] */
    @Override // okio.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long r() {
        /*
            r15 = this;
            long r0 = r15.p0
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L_0x00ac
            r0 = 0
            r4 = r2
            r1 = 0
        L_0x000b:
            okio.t r6 = r15.o0
            byte[] r7 = r6.f10583a
            int r8 = r6.f10584b
            int r9 = r6.f10585c
        L_0x0013:
            if (r8 >= r9) goto L_0x0091
            r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L_0x0022
            r11 = 57
            if (r10 > r11) goto L_0x0022
            int r11 = r10 + (-48)
            goto L_0x003a
        L_0x0022:
            r11 = 97
            if (r10 < r11) goto L_0x002f
            r11 = 102(0x66, float:1.43E-43)
            if (r10 > r11) goto L_0x002f
            int r11 = r10 + (-97)
        L_0x002c:
            int r11 = r11 + 10
            goto L_0x003a
        L_0x002f:
            r11 = 65
            if (r10 < r11) goto L_0x0072
            r11 = 70
            if (r10 > r11) goto L_0x0072
            int r11 = r10 + (-65)
            goto L_0x002c
        L_0x003a:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r14 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r14 != 0) goto L_0x004a
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r1 = r1 + 1
            goto L_0x0013
        L_0x004a:
            okio.c r0 = new okio.c
            r0.<init>()
            okio.c r0 = r0.b(r4)
            okio.c r0 = r0.writeByte(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Number too large: "
            r2.append(r3)
            java.lang.String r0 = r0.o()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L_0x0072:
            if (r1 == 0) goto L_0x0076
            r0 = 1
            goto L_0x0091
        L_0x0076:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            r1.append(r2)
            java.lang.String r2 = java.lang.Integer.toHexString(r10)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x0091:
            if (r8 != r9) goto L_0x009d
            okio.t r7 = r6.b()
            r15.o0 = r7
            okio.u.a(r6)
            goto L_0x009f
        L_0x009d:
            r6.f10584b = r8
        L_0x009f:
            if (r0 != 0) goto L_0x00a5
            okio.t r6 = r15.o0
            if (r6 != 0) goto L_0x000b
        L_0x00a5:
            long r2 = r15.p0
            long r0 = (long) r1
            long r2 = r2 - r0
            r15.p0 = r2
            return r4
        L_0x00ac:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "size == 0"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.c.r():long");
    }

    @Override // okio.e
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // okio.e
    public byte readByte() {
        long j = this.p0;
        if (j != 0) {
            t tVar = this.o0;
            int i = tVar.f10584b;
            int i2 = tVar.f10585c;
            int i3 = i + 1;
            byte b2 = tVar.f10583a[i];
            this.p0 = j - 1;
            if (i3 == i2) {
                this.o0 = tVar.b();
                u.a(tVar);
            } else {
                tVar.f10584b = i3;
            }
            return b2;
        }
        throw new IllegalStateException("size == 0");
    }

    @Override // okio.e
    public void readFully(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int read = read(bArr, i, bArr.length - i);
            if (read != -1) {
                i += read;
            } else {
                throw new EOFException();
            }
        }
    }

    @Override // okio.e
    public int readInt() {
        long j = this.p0;
        if (j >= 4) {
            t tVar = this.o0;
            int i = tVar.f10584b;
            int i2 = tVar.f10585c;
            if (i2 - i < 4) {
                return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
            }
            byte[] bArr = tVar.f10583a;
            int i3 = i + 1;
            int i4 = i3 + 1;
            int i5 = ((bArr[i] & 255) << 24) | ((bArr[i3] & 255) << 16);
            int i6 = i4 + 1;
            int i7 = i5 | ((bArr[i4] & 255) << 8);
            int i8 = i6 + 1;
            int i9 = i7 | (bArr[i6] & 255);
            this.p0 = j - 4;
            if (i8 == i2) {
                this.o0 = tVar.b();
                u.a(tVar);
            } else {
                tVar.f10584b = i8;
            }
            return i9;
        }
        throw new IllegalStateException("size < 4: " + this.p0);
    }

    @Override // okio.e
    public long readLong() {
        long j = this.p0;
        if (j >= 8) {
            t tVar = this.o0;
            int i = tVar.f10584b;
            int i2 = tVar.f10585c;
            if (i2 - i < 8) {
                return ((readInt() & 4294967295L) << 32) | (4294967295L & readInt());
            }
            byte[] bArr = tVar.f10583a;
            int i3 = i + 1;
            int i4 = i3 + 1;
            long j2 = (bArr[i3] & 255) << 48;
            int i5 = i4 + 1;
            int i6 = i5 + 1;
            int i7 = i6 + 1;
            int i8 = i7 + 1;
            int i9 = i8 + 1;
            int i10 = i9 + 1;
            long j3 = j2 | ((bArr[i] & 255) << 56) | ((bArr[i4] & 255) << 40) | ((bArr[i5] & 255) << 32) | ((bArr[i6] & 255) << 24) | ((bArr[i7] & 255) << 16) | ((bArr[i8] & 255) << 8) | (bArr[i9] & 255);
            this.p0 = j - 8;
            if (i10 == i2) {
                this.o0 = tVar.b();
                u.a(tVar);
            } else {
                tVar.f10584b = i10;
            }
            return j3;
        }
        throw new IllegalStateException("size < 8: " + this.p0);
    }

    @Override // okio.e
    public short readShort() {
        long j = this.p0;
        if (j >= 2) {
            t tVar = this.o0;
            int i = tVar.f10584b;
            int i2 = tVar.f10585c;
            if (i2 - i < 2) {
                return (short) (((readByte() & 255) << 8) | (readByte() & 255));
            }
            byte[] bArr = tVar.f10583a;
            int i3 = i + 1;
            int i4 = i3 + 1;
            int i5 = ((bArr[i] & 255) << 8) | (bArr[i3] & 255);
            this.p0 = j - 2;
            if (i4 == i2) {
                this.o0 = tVar.b();
                u.a(tVar);
            } else {
                tVar.f10584b = i4;
            }
            return (short) i5;
        }
        throw new IllegalStateException("size < 2: " + this.p0);
    }

    @Override // okio.e
    public InputStream s() {
        return new b();
    }

    @Override // okio.e
    public void skip(long j) throws EOFException {
        t tVar;
        while (j > 0) {
            if (this.o0 != null) {
                int min = (int) Math.min(j, tVar.f10585c - tVar.f10584b);
                long j2 = min;
                this.p0 -= j2;
                j -= j2;
                t tVar2 = this.o0;
                tVar2.f10584b += min;
                if (tVar2.f10584b == tVar2.f10585c) {
                    this.o0 = tVar2.b();
                    u.a(tVar2);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    public String toString() {
        return I().toString();
    }

    public final void y() {
        try {
            skip(this.p0);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public final long z() {
        long j = this.p0;
        if (j == 0) {
            return 0L;
        }
        t tVar = this.o0.g;
        int i = tVar.f10585c;
        return (i >= 8192 || !tVar.e) ? j : j - (i - tVar.f10584b);
    }

    public c clone() {
        c cVar = new c();
        if (this.p0 == 0) {
            return cVar;
        }
        cVar.o0 = this.o0.c();
        t tVar = cVar.o0;
        tVar.g = tVar;
        tVar.f = tVar;
        t tVar2 = this.o0;
        while (true) {
            tVar2 = tVar2.f;
            if (tVar2 != this.o0) {
                cVar.o0.g.a(tVar2.c());
            } else {
                cVar.p0 = this.p0;
                return cVar;
            }
        }
    }

    public final ByteString d(ByteString byteString) {
        return a("HmacSHA1", byteString);
    }

    @Override // okio.e
    public ByteString e(long j) throws EOFException {
        return new ByteString(h(j));
    }

    @Override // okio.e
    public String f(long j) throws EOFException {
        if (j >= 0) {
            long j2 = Long.MAX_VALUE;
            if (j != Long.MAX_VALUE) {
                j2 = j + 1;
            }
            long a2 = a((byte) 10, 0L, j2);
            if (a2 != -1) {
                return k(a2);
            }
            if (j2 < H() && j(j2 - 1) == 13 && j(j2) == 10) {
                return k(j2);
            }
            c cVar = new c();
            a(cVar, 0L, Math.min(32L, H()));
            throw new EOFException("\\n not found: limit=" + Math.min(H(), j) + " content=" + cVar.l().hex() + Typography.ellipsis);
        }
        throw new IllegalArgumentException("limit < 0: " + j);
    }

    @Override // okio.e
    public byte[] g() {
        try {
            return h(this.p0);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // okio.e
    public byte[] h(long j) throws EOFException {
        a0.a(this.p0, 0L, j);
        if (j <= 2147483647L) {
            byte[] bArr = new byte[(int) j];
            readFully(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
    }

    @Override // okio.e
    @Nullable
    public String i() throws EOFException {
        long a2 = a((byte) 10);
        if (a2 != -1) {
            return k(a2);
        }
        long j = this.p0;
        if (j != 0) {
            return d(j);
        }
        return null;
    }

    @Override // okio.e
    public int read(byte[] bArr, int i, int i2) {
        a0.a(bArr.length, i, i2);
        t tVar = this.o0;
        if (tVar == null) {
            return -1;
        }
        int min = Math.min(i2, tVar.f10585c - tVar.f10584b);
        System.arraycopy(tVar.f10583a, tVar.f10584b, bArr, i, min);
        tVar.f10584b += min;
        this.p0 -= min;
        if (tVar.f10584b == tVar.f10585c) {
            this.o0 = tVar.b();
            u.a(tVar);
        }
        return min;
    }

    @Override // okio.d
    public c writeByte(int i) {
        t e = e(1);
        byte[] bArr = e.f10583a;
        int i2 = e.f10585c;
        e.f10585c = i2 + 1;
        bArr[i2] = (byte) i;
        this.p0++;
        return this;
    }

    @Override // okio.d
    public c writeInt(int i) {
        t e = e(4);
        byte[] bArr = e.f10583a;
        int i2 = e.f10585c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i >>> 16) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i >>> 8) & 255);
        bArr[i5] = (byte) (i & 255);
        e.f10585c = i5 + 1;
        this.p0 += 4;
        return this;
    }

    @Override // okio.d
    public c writeLong(long j) {
        t e = e(8);
        byte[] bArr = e.f10583a;
        int i = e.f10585c;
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
        e.f10585c = i8 + 1;
        this.p0 += 8;
        return this;
    }

    @Override // okio.d
    public c writeShort(int i) {
        t e = e(2);
        byte[] bArr = e.f10583a;
        int i2 = e.f10585c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i3] = (byte) (i & 255);
        e.f10585c = i3 + 1;
        this.p0 += 2;
        return this;
    }

    public final c b(OutputStream outputStream) throws IOException {
        return a(outputStream, this.p0);
    }

    @Override // okio.d
    public c c(int i) {
        return writeShort((int) a0.a((short) i));
    }

    public final ByteString d(int i) {
        if (i == 0) {
            return ByteString.EMPTY;
        }
        return new v(this, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public t e(int i) {
        if (i < 1 || i > 8192) {
            throw new IllegalArgumentException();
        }
        t tVar = this.o0;
        if (tVar == null) {
            this.o0 = u.a();
            t tVar2 = this.o0;
            tVar2.g = tVar2;
            tVar2.f = tVar2;
            return tVar2;
        }
        t tVar3 = tVar.g;
        return (tVar3.f10585c + i > 8192 || !tVar3.e) ? tVar3.a(u.a()) : tVar3;
    }

    @Override // okio.d
    public c write(byte[] bArr) {
        if (bArr != null) {
            return write(bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // okio.d
    public c b(int i) {
        return writeInt(a0.a(i));
    }

    @Override // okio.d
    public c c(long j) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0) {
            return writeByte(48);
        }
        boolean z = false;
        int i2 = 1;
        if (i < 0) {
            j = -j;
            if (j < 0) {
                return a("-9223372036854775808");
            }
            z = true;
        }
        if (j >= 100000000) {
            i2 = j < 1000000000000L ? j < 10000000000L ? j < C.h ? 9 : 10 : j < 100000000000L ? 11 : 12 : j < 1000000000000000L ? j < 10000000000000L ? 13 : j < 100000000000000L ? 14 : 15 : j < 100000000000000000L ? j < 10000000000000000L ? 16 : 17 : j < 1000000000000000000L ? 18 : 19;
        } else if (j >= s.f) {
            i2 = j < 1000000 ? j < 100000 ? 5 : 6 : j < 10000000 ? 7 : 8;
        } else if (j >= 100) {
            i2 = j < 1000 ? 3 : 4;
        } else if (j >= 10) {
            i2 = 2;
        }
        if (z) {
            i2++;
        }
        t e = e(i2);
        byte[] bArr = e.f10583a;
        int i3 = e.f10585c + i2;
        while (j != 0) {
            i3--;
            bArr[i3] = q0[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i3 - 1] = 45;
        }
        e.f10585c += i2;
        this.p0 += i2;
        return this;
    }

    @Override // okio.d
    public c b(long j) {
        if (j == 0) {
            return writeByte(48);
        }
        int numberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        t e = e(numberOfTrailingZeros);
        byte[] bArr = e.f10583a;
        int i = e.f10585c;
        for (int i2 = (i + numberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = q0[(int) (15 & j)];
            j >>>= 4;
        }
        e.f10585c += numberOfTrailingZeros;
        this.p0 += numberOfTrailingZeros;
        return this;
    }

    @Override // okio.d
    public c write(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            long j = i2;
            a0.a(bArr.length, i, j);
            int i3 = i2 + i;
            while (i < i3) {
                t e = e(1);
                int min = Math.min(i3 - i, 8192 - e.f10585c);
                System.arraycopy(bArr, i, e.f10583a, e.f10585c, min);
                i += min;
                e.f10585c += min;
            }
            this.p0 += j;
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // okio.e
    public int k() throws EOFException {
        int i;
        int i2;
        int i3;
        if (this.p0 != 0) {
            byte j = j(0L);
            if ((j & ByteCompanionObject.MIN_VALUE) == 0) {
                i3 = j & ByteCompanionObject.MAX_VALUE;
                i2 = 1;
                i = 0;
            } else if ((j & 224) == 192) {
                i3 = j & 31;
                i2 = 2;
                i = 128;
            } else if ((j & 240) == 224) {
                i3 = j & 15;
                i2 = 3;
                i = 2048;
            } else if ((j & 248) == 240) {
                i3 = j & 7;
                i2 = 4;
                i = 65536;
            } else {
                skip(1L);
                return r0;
            }
            long j2 = i2;
            if (this.p0 >= j2) {
                for (int i4 = 1; i4 < i2; i4++) {
                    long j3 = i4;
                    byte j4 = j(j3);
                    if ((j4 & 192) == 128) {
                        i3 = (i3 << 6) | (j4 & 63);
                    } else {
                        skip(j3);
                        return r0;
                    }
                }
                skip(j2);
                return i3 > 1114111 ? r0 : ((i3 < 55296 || i3 > 57343) && i3 >= i) ? i3 : r0;
            }
            throw new EOFException("size < " + i2 + ": " + this.p0 + " (to read code point prefixed 0x" + Integer.toHexString(j) + ")");
        }
        throw new EOFException();
    }

    public final c a(OutputStream outputStream) throws IOException {
        return a(outputStream, 0L, this.p0);
    }

    public final c a(OutputStream outputStream, long j, long j2) throws IOException {
        int i;
        if (outputStream != null) {
            a0.a(this.p0, j, j2);
            if (j2 == 0) {
                return this;
            }
            t tVar = this.o0;
            while (true) {
                int i2 = tVar.f10585c;
                int i3 = tVar.f10584b;
                if (j >= i2 - i3) {
                    j -= i2 - i3;
                    tVar = tVar.f;
                }
            }
            while (j2 > 0) {
                int min = (int) Math.min(tVar.f10585c - i, j2);
                outputStream.write(tVar.f10583a, (int) (tVar.f10584b + j), min);
                j2 -= min;
                tVar = tVar.f;
                j = 0;
            }
            return this;
        }
        throw new IllegalArgumentException("out == null");
    }

    public final ByteString e(ByteString byteString) {
        return a("HmacSHA256", byteString);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ac A[EDGE_INSN: B:43:0x00ac->B:37:0x00ac ?: BREAK  , SYNTHETIC] */
    @Override // okio.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long j() {
        /*
            r17 = this;
            r0 = r17
            long r1 = r0.p0
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L_0x00b7
            r5 = -7
            r7 = 0
            r8 = r5
            r5 = 0
            r6 = 0
        L_0x0010:
            okio.t r10 = r0.o0
            byte[] r11 = r10.f10583a
            int r12 = r10.f10584b
            int r13 = r10.f10585c
        L_0x0018:
            if (r12 >= r13) goto L_0x0098
            r15 = r11[r12]
            r14 = 48
            if (r15 < r14) goto L_0x006a
            r1 = 57
            if (r15 > r1) goto L_0x006a
            int r14 = r14 - r15
            r1 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            int r16 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r16 < 0) goto L_0x003d
            if (r16 != 0) goto L_0x0036
            long r1 = (long) r14
            int r16 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r16 >= 0) goto L_0x0036
            goto L_0x003d
        L_0x0036:
            r1 = 10
            long r3 = r3 * r1
            long r1 = (long) r14
            long r3 = r3 + r1
            goto L_0x0074
        L_0x003d:
            okio.c r1 = new okio.c
            r1.<init>()
            okio.c r1 = r1.c(r3)
            okio.c r1 = r1.writeByte(r15)
            if (r5 != 0) goto L_0x004f
            r1.readByte()
        L_0x004f:
            java.lang.NumberFormatException r2 = new java.lang.NumberFormatException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Number too large: "
            r3.append(r4)
            java.lang.String r1 = r1.o()
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2.<init>(r1)
            throw r2
        L_0x006a:
            r1 = 45
            if (r15 != r1) goto L_0x0079
            if (r7 != 0) goto L_0x0079
            r1 = 1
            long r8 = r8 - r1
            r5 = 1
        L_0x0074:
            int r12 = r12 + 1
            int r7 = r7 + 1
            goto L_0x0018
        L_0x0079:
            if (r7 == 0) goto L_0x007d
            r6 = 1
            goto L_0x0098
        L_0x007d:
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Expected leading [0-9] or '-' character but was 0x"
            r2.append(r3)
            java.lang.String r3 = java.lang.Integer.toHexString(r15)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x0098:
            if (r12 != r13) goto L_0x00a4
            okio.t r1 = r10.b()
            r0.o0 = r1
            okio.u.a(r10)
            goto L_0x00a6
        L_0x00a4:
            r10.f10584b = r12
        L_0x00a6:
            if (r6 != 0) goto L_0x00ac
            okio.t r1 = r0.o0
            if (r1 != 0) goto L_0x0010
        L_0x00ac:
            long r1 = r0.p0
            long r6 = (long) r7
            long r1 = r1 - r6
            r0.p0 = r1
            if (r5 == 0) goto L_0x00b5
            goto L_0x00b6
        L_0x00b5:
            long r3 = -r3
        L_0x00b6:
            return r3
        L_0x00b7:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "size == 0"
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.c.j():long");
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        t tVar = this.o0;
        if (tVar == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), tVar.f10585c - tVar.f10584b);
        byteBuffer.put(tVar.f10583a, tVar.f10584b, min);
        tVar.f10584b += min;
        this.p0 -= min;
        if (tVar.f10584b == tVar.f10585c) {
            this.o0 = tVar.b();
            u.a(tVar);
        }
        return min;
    }

    public final ByteString f(ByteString byteString) {
        return a("HmacSHA512", byteString);
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer != null) {
            int remaining = byteBuffer.remaining();
            int i = remaining;
            while (i > 0) {
                t e = e(1);
                int min = Math.min(i, 8192 - e.f10585c);
                byteBuffer.get(e.f10583a, e.f10585c, min);
                i -= min;
                e.f10585c += min;
            }
            this.p0 += remaining;
            return remaining;
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // okio.w
    public void b(c cVar, long j) {
        if (cVar == null) {
            throw new IllegalArgumentException("source == null");
        } else if (cVar != this) {
            a0.a(cVar.p0, 0L, j);
            while (j > 0) {
                t tVar = cVar.o0;
                if (j < tVar.f10585c - tVar.f10584b) {
                    t tVar2 = this.o0;
                    t tVar3 = tVar2 != null ? tVar2.g : null;
                    if (tVar3 != null && tVar3.e) {
                        if ((tVar3.f10585c + j) - (tVar3.f10586d ? 0 : tVar3.f10584b) <= 8192) {
                            cVar.o0.a(tVar3, (int) j);
                            cVar.p0 -= j;
                            this.p0 += j;
                            return;
                        }
                    }
                    cVar.o0 = cVar.o0.a((int) j);
                }
                t tVar4 = cVar.o0;
                long j2 = tVar4.f10585c - tVar4.f10584b;
                cVar.o0 = tVar4.b();
                t tVar5 = this.o0;
                if (tVar5 == null) {
                    this.o0 = tVar4;
                    t tVar6 = this.o0;
                    tVar6.g = tVar6;
                    tVar6.f = tVar6;
                } else {
                    tVar5.g.a(tVar4).a();
                }
                cVar.p0 -= j2;
                this.p0 += j2;
                j -= j2;
            }
        } else {
            throw new IllegalArgumentException("source == this");
        }
    }

    @Override // okio.x
    public long c(c cVar, long j) {
        if (cVar == null) {
            throw new IllegalArgumentException("sink == null");
        } else if (j >= 0) {
            long j2 = this.p0;
            if (j2 == 0) {
                return -1L;
            }
            if (j > j2) {
                j = j2;
            }
            cVar.b(this, j);
            return j;
        } else {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
    }

    public final c a(c cVar, long j, long j2) {
        if (cVar != null) {
            a0.a(this.p0, j, j2);
            if (j2 == 0) {
                return this;
            }
            cVar.p0 += j2;
            t tVar = this.o0;
            while (true) {
                int i = tVar.f10585c;
                int i2 = tVar.f10584b;
                if (j >= i - i2) {
                    j -= i - i2;
                    tVar = tVar.f;
                }
            }
            while (j2 > 0) {
                t c2 = tVar.c();
                c2.f10584b = (int) (c2.f10584b + j);
                c2.f10585c = Math.min(c2.f10584b + ((int) j2), c2.f10585c);
                t tVar2 = cVar.o0;
                if (tVar2 == null) {
                    c2.g = c2;
                    c2.f = c2;
                    cVar.o0 = c2;
                } else {
                    tVar2.g.a(c2);
                }
                j2 -= c2.f10585c - c2.f10584b;
                tVar = tVar.f;
                j = 0;
            }
            return this;
        }
        throw new IllegalArgumentException("out == null");
    }

    @Override // okio.e
    public long c(ByteString byteString) {
        return b(byteString, 0L);
    }

    public final c a(OutputStream outputStream, long j) throws IOException {
        if (outputStream != null) {
            a0.a(this.p0, 0L, j);
            t tVar = this.o0;
            while (j > 0) {
                int min = (int) Math.min(j, tVar.f10585c - tVar.f10584b);
                outputStream.write(tVar.f10583a, tVar.f10584b, min);
                tVar.f10584b += min;
                long j2 = min;
                this.p0 -= j2;
                j -= j2;
                if (tVar.f10584b == tVar.f10585c) {
                    t b2 = tVar.b();
                    this.o0 = b2;
                    u.a(tVar);
                    tVar = b2;
                }
            }
            return this;
        }
        throw new IllegalArgumentException("out == null");
    }

    @Override // okio.e
    public long b(ByteString byteString) throws IOException {
        return a(byteString, 0L);
    }

    @Override // okio.e
    public long b(ByteString byteString, long j) {
        int i;
        int i2;
        long j2 = 0;
        if (j >= 0) {
            t tVar = this.o0;
            if (tVar == null) {
                return -1L;
            }
            j2 = this.p0;
            if (j2 - j >= j) {
                while (true) {
                    j2 = (tVar.f10585c - tVar.f10584b) + j2;
                    if (j2 >= j) {
                        break;
                    }
                    tVar = tVar.f;
                }
            } else {
                while (j2 > j) {
                    tVar = tVar.g;
                    j2 -= tVar.f10585c - tVar.f10584b;
                }
            }
            if (byteString.size() == 2) {
                byte b2 = byteString.getByte(0);
                byte b3 = byteString.getByte(1);
                while (j2 < this.p0) {
                    byte[] bArr = tVar.f10583a;
                    i = (int) ((tVar.f10584b + j) - j2);
                    int i3 = tVar.f10585c;
                    while (i < i3) {
                        byte b4 = bArr[i];
                        if (b4 == b2 || b4 == b3) {
                            i2 = tVar.f10584b;
                            return (i - i2) + j2;
                        }
                        i++;
                    }
                    j = (tVar.f10585c - tVar.f10584b) + j2;
                    tVar = tVar.f;
                    j2 = j;
                }
                return -1L;
            }
            byte[] a2 = byteString.a();
            while (j2 < this.p0) {
                byte[] bArr2 = tVar.f10583a;
                i = (int) ((tVar.f10584b + j) - j2);
                int i4 = tVar.f10585c;
                while (i < i4) {
                    byte b5 = bArr2[i];
                    for (byte b6 : a2) {
                        if (b5 == b6) {
                            i2 = tVar.f10584b;
                            return (i - i2) + j2;
                        }
                    }
                    i++;
                }
                j = (tVar.f10585c - tVar.f10584b) + j2;
                tVar = tVar.f;
                j2 = j;
            }
            return -1L;
        }
        throw new IllegalArgumentException("fromIndex < 0");
    }

    public final c a(InputStream inputStream) throws IOException {
        a(inputStream, Long.MAX_VALUE, true);
        return this;
    }

    public final c a(InputStream inputStream, long j) throws IOException {
        if (j >= 0) {
            a(inputStream, j, false);
            return this;
        }
        throw new IllegalArgumentException("byteCount < 0: " + j);
    }

    private void a(InputStream inputStream, long j, boolean z) throws IOException {
        if (inputStream != null) {
            while (true) {
                if (j > 0 || z) {
                    t e = e(1);
                    int read = inputStream.read(e.f10583a, e.f10585c, (int) Math.min(j, 8192 - e.f10585c));
                    if (read != -1) {
                        e.f10585c += read;
                        long j2 = read;
                        this.p0 += j2;
                        j -= j2;
                    } else if (!z) {
                        throw new EOFException();
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        } else {
            throw new IllegalArgumentException("in == null");
        }
    }

    @Override // okio.e
    public int a(p pVar) {
        int a2 = a(pVar, false);
        if (a2 == -1) {
            return -1;
        }
        try {
            skip(pVar.o0[a2].size());
            return a2;
        } catch (EOFException unused) {
            throw new AssertionError();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0058, code lost:
        if (r19 == false) goto L_0x005b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005a, code lost:
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005b, code lost:
        return r10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int a(okio.p r18, boolean r19) {
        /*
            r17 = this;
            r0 = r18
            r1 = r17
            okio.t r2 = r1.o0
            r3 = -2
            if (r2 != 0) goto L_0x0013
            if (r19 == 0) goto L_0x000c
            return r3
        L_0x000c:
            okio.ByteString r2 = okio.ByteString.EMPTY
            int r0 = r0.indexOf(r2)
            return r0
        L_0x0013:
            byte[] r4 = r2.f10583a
            int r5 = r2.f10584b
            int r6 = r2.f10585c
            int[] r0 = r0.p0
            r7 = 0
            r8 = -1
            r9 = r5
            r11 = r6
            r10 = -1
            r5 = r2
            r6 = r4
            r4 = 0
        L_0x0023:
            int r12 = r4 + 1
            r4 = r0[r4]
            int r13 = r12 + 1
            r12 = r0[r12]
            if (r12 == r8) goto L_0x002e
            r10 = r12
        L_0x002e:
            if (r5 != 0) goto L_0x0031
            goto L_0x0058
        L_0x0031:
            r12 = 0
            if (r4 >= 0) goto L_0x006c
            int r4 = r4 * (-1)
            int r14 = r13 + r4
        L_0x0038:
            int r4 = r9 + 1
            r9 = r6[r9]
            r9 = r9 & 255(0xff, float:3.57E-43)
            int r15 = r13 + 1
            r13 = r0[r13]
            if (r9 == r13) goto L_0x0045
            return r10
        L_0x0045:
            if (r15 != r14) goto L_0x0049
            r9 = 1
            goto L_0x004a
        L_0x0049:
            r9 = 0
        L_0x004a:
            if (r4 != r11) goto L_0x0064
            okio.t r4 = r5.f
            int r5 = r4.f10584b
            byte[] r6 = r4.f10583a
            int r11 = r4.f10585c
            if (r4 != r2) goto L_0x005f
            if (r9 != 0) goto L_0x005c
        L_0x0058:
            if (r19 == 0) goto L_0x005b
            return r3
        L_0x005b:
            return r10
        L_0x005c:
            r4 = r5
            r5 = r12
            goto L_0x0064
        L_0x005f:
            r16 = r5
            r5 = r4
            r4 = r16
        L_0x0064:
            if (r9 == 0) goto L_0x0069
            r9 = r0[r15]
            goto L_0x0091
        L_0x0069:
            r9 = r4
            r13 = r15
            goto L_0x0038
        L_0x006c:
            int r14 = r9 + 1
            r9 = r6[r9]
            r9 = r9 & 255(0xff, float:3.57E-43)
            int r15 = r13 + r4
        L_0x0074:
            if (r13 != r15) goto L_0x0077
            return r10
        L_0x0077:
            r3 = r0[r13]
            if (r9 != r3) goto L_0x0099
            int r13 = r13 + r4
            r9 = r0[r13]
            if (r14 != r11) goto L_0x0090
            okio.t r3 = r5.f
            int r4 = r3.f10584b
            byte[] r5 = r3.f10583a
            int r6 = r3.f10585c
            r11 = r6
            r6 = r5
            if (r3 != r2) goto L_0x008e
            r5 = r12
            goto L_0x0091
        L_0x008e:
            r5 = r3
            goto L_0x0091
        L_0x0090:
            r4 = r14
        L_0x0091:
            if (r9 < 0) goto L_0x0094
            return r9
        L_0x0094:
            int r3 = -r9
            r9 = r4
            r4 = r3
            r3 = -2
            goto L_0x0023
        L_0x0099:
            int r13 = r13 + 1
            r3 = -2
            goto L_0x0074
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.c.a(okio.p, boolean):int");
    }

    private ByteString b(String str) {
        try {
            MessageDigest instance = MessageDigest.getInstance(str);
            if (this.o0 != null) {
                instance.update(this.o0.f10583a, this.o0.f10584b, this.o0.f10585c - this.o0.f10584b);
                t tVar = this.o0;
                while (true) {
                    tVar = tVar.f;
                    if (tVar == this.o0) {
                        break;
                    }
                    instance.update(tVar.f10583a, tVar.f10584b, tVar.f10585c - tVar.f10584b);
                }
            }
            return ByteString.of(instance.digest());
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    public final C0397c b(C0397c cVar) {
        if (cVar.o0 == null) {
            cVar.o0 = this;
            cVar.p0 = false;
            return cVar;
        }
        throw new IllegalStateException("already attached to a buffer");
    }

    @Override // okio.e
    public void a(c cVar, long j) throws EOFException {
        long j2 = this.p0;
        if (j2 >= j) {
            cVar.b(this, j);
        } else {
            cVar.b(this, j2);
            throw new EOFException();
        }
    }

    @Override // okio.e
    public long a(w wVar) throws IOException {
        long j = this.p0;
        if (j > 0) {
            wVar.b(this, j);
        }
        return j;
    }

    @Override // okio.e
    public String a(Charset charset) {
        try {
            return a(this.p0, charset);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // okio.e
    public String a(long j, Charset charset) throws EOFException {
        a0.a(this.p0, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        } else if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
        } else if (j == 0) {
            return "";
        } else {
            t tVar = this.o0;
            int i = tVar.f10584b;
            if (i + j > tVar.f10585c) {
                return new String(h(j), charset);
            }
            String str = new String(tVar.f10583a, i, (int) j, charset);
            tVar.f10584b = (int) (tVar.f10584b + j);
            this.p0 -= j;
            if (tVar.f10584b == tVar.f10585c) {
                this.o0 = tVar.b();
                u.a(tVar);
            }
            return str;
        }
    }

    @Override // okio.d
    public c a(ByteString byteString) {
        if (byteString != null) {
            byteString.a(this);
            return this;
        }
        throw new IllegalArgumentException("byteString == null");
    }

    @Override // okio.d
    public c a(String str) {
        return a(str, 0, str.length());
    }

    @Override // okio.d
    public c a(String str, int i, int i2) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        } else if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0: " + i);
        } else if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        } else if (i2 <= str.length()) {
            while (i < i2) {
                char charAt = str.charAt(i);
                if (charAt < 128) {
                    t e = e(1);
                    byte[] bArr = e.f10583a;
                    int i3 = e.f10585c - i;
                    int min = Math.min(i2, 8192 - i3);
                    int i4 = i + 1;
                    bArr[i + i3] = (byte) charAt;
                    while (i4 < min) {
                        char charAt2 = str.charAt(i4);
                        if (charAt2 >= 128) {
                            break;
                        }
                        i4++;
                        bArr[i4 + i3] = (byte) charAt2;
                    }
                    int i5 = e.f10585c;
                    int i6 = (i3 + i4) - i5;
                    e.f10585c = i5 + i6;
                    this.p0 += i6;
                    i = i4;
                } else {
                    if (charAt < 2048) {
                        writeByte((charAt >> 6) | p.u);
                        writeByte((charAt & '?') | 128);
                    } else if (charAt < 55296 || charAt > 57343) {
                        writeByte((charAt >> '\f') | 224);
                        writeByte(((charAt >> 6) & 63) | 128);
                        writeByte((charAt & '?') | 128);
                    } else {
                        int i7 = i + 1;
                        char charAt3 = i7 < i2 ? str.charAt(i7) : (char) 0;
                        if (charAt > 56319 || charAt3 < 56320 || charAt3 > 57343) {
                            writeByte(63);
                            i = i7;
                        } else {
                            int i8 = (((charAt & 10239) << 10) | (9215 & charAt3)) + 65536;
                            writeByte((i8 >> 18) | p.x);
                            writeByte(((i8 >> 12) & 63) | 128);
                            writeByte(((i8 >> 6) & 63) | 128);
                            writeByte((i8 & 63) | 128);
                            i += 2;
                        }
                    }
                    i++;
                }
            }
            return this;
        } else {
            throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
        }
    }

    @Override // okio.d
    public c a(int i) {
        if (i < 128) {
            writeByte(i);
        } else if (i < 2048) {
            writeByte((i >> 6) | p.u);
            writeByte((i & 63) | 128);
        } else if (i < 65536) {
            if (i < 55296 || i > 57343) {
                writeByte((i >> 12) | 224);
                writeByte(((i >> 6) & 63) | 128);
                writeByte((i & 63) | 128);
            } else {
                writeByte(63);
            }
        } else if (i <= 1114111) {
            writeByte((i >> 18) | p.x);
            writeByte(((i >> 12) & 63) | 128);
            writeByte(((i >> 6) & 63) | 128);
            writeByte((i & 63) | 128);
        } else {
            throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
        }
        return this;
    }

    @Override // okio.d
    public c a(String str, Charset charset) {
        return a(str, 0, str.length(), charset);
    }

    @Override // okio.d
    public c a(String str, int i, int i2, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        } else if (i < 0) {
            throw new IllegalAccessError("beginIndex < 0: " + i);
        } else if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        } else if (i2 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
        } else if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        } else if (charset.equals(a0.f10575a)) {
            return a(str, i, i2);
        } else {
            byte[] bytes = str.substring(i, i2).getBytes(charset);
            return write(bytes, 0, bytes.length);
        }
    }

    @Override // okio.d
    public long a(x xVar) throws IOException {
        if (xVar != null) {
            long j = 0;
            while (true) {
                long c2 = xVar.c(this, 8192L);
                if (c2 == -1) {
                    return j;
                }
                j += c2;
            }
        } else {
            throw new IllegalArgumentException("source == null");
        }
    }

    @Override // okio.d
    public d a(x xVar, long j) throws IOException {
        while (j > 0) {
            long c2 = xVar.c(this, j);
            if (c2 != -1) {
                j -= c2;
            } else {
                throw new EOFException();
            }
        }
        return this;
    }

    @Override // okio.d
    public c a(long j) {
        return writeLong(a0.a(j));
    }

    @Override // okio.e
    public long a(byte b2) {
        return a(b2, 0L, Long.MAX_VALUE);
    }

    @Override // okio.e
    public long a(byte b2, long j) {
        return a(b2, j, Long.MAX_VALUE);
    }

    @Override // okio.e
    public long a(byte b2, long j, long j2) {
        t tVar;
        long j3 = 0;
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.p0), Long.valueOf(j), Long.valueOf(j2)));
        }
        long j4 = this.p0;
        if (j2 <= j4) {
            j4 = j2;
        }
        if (j == j4 || (tVar = this.o0) == null) {
            return -1L;
        }
        j3 = this.p0;
        if (j3 - j >= j) {
            while (true) {
                j3 = (tVar.f10585c - tVar.f10584b) + j3;
                if (j3 >= j) {
                    break;
                }
                tVar = tVar.f;
            }
        } else {
            while (j3 > j) {
                tVar = tVar.g;
                j3 -= tVar.f10585c - tVar.f10584b;
            }
        }
        long j5 = j;
        while (j3 < j4) {
            byte[] bArr = tVar.f10583a;
            int min = (int) Math.min(tVar.f10585c, (tVar.f10584b + j4) - j3);
            for (int i = (int) ((tVar.f10584b + j5) - j3); i < min; i++) {
                if (bArr[i] == b2) {
                    return (i - tVar.f10584b) + j3;
                }
            }
            j5 = (tVar.f10585c - tVar.f10584b) + j3;
            tVar = tVar.f;
            j3 = j5;
        }
        return -1L;
    }

    @Override // okio.e
    public long a(ByteString byteString, long j) throws IOException {
        if (byteString.size() != 0) {
            long j2 = 0;
            if (j >= 0) {
                t tVar = this.o0;
                long j3 = -1;
                if (tVar == null) {
                    return -1L;
                }
                j2 = this.p0;
                if (j2 - j >= j) {
                    while (true) {
                        j2 = (tVar.f10585c - tVar.f10584b) + j2;
                        if (j2 >= j) {
                            break;
                        }
                        tVar = tVar.f;
                    }
                } else {
                    while (j2 > j) {
                        tVar = tVar.g;
                        j2 -= tVar.f10585c - tVar.f10584b;
                    }
                }
                byte b2 = byteString.getByte(0);
                int size = byteString.size();
                long j4 = 1 + (this.p0 - size);
                long j5 = j;
                while (j2 < j4) {
                    byte[] bArr = tVar.f10583a;
                    int min = (int) Math.min(tVar.f10585c, (tVar.f10584b + j4) - j2);
                    for (int i = (int) ((tVar.f10584b + j5) - j2); i < min; i++) {
                        if (bArr[i] == b2) {
                            bArr = bArr;
                            tVar = tVar;
                            if (a(tVar, i + 1, byteString, 1, size)) {
                                return (i - tVar.f10584b) + j2;
                            }
                        } else {
                            bArr = bArr;
                            tVar = tVar;
                        }
                    }
                    j5 = (tVar.f10585c - tVar.f10584b) + j2;
                    tVar = tVar.f;
                    j3 = -1;
                    j2 = j5;
                }
                return j3;
            }
            throw new IllegalArgumentException("fromIndex < 0");
        }
        throw new IllegalArgumentException("bytes is empty");
    }

    @Override // okio.e
    public boolean a(long j, ByteString byteString) {
        return a(j, byteString, 0, byteString.size());
    }

    @Override // okio.e
    public boolean a(long j, ByteString byteString, int i, int i2) {
        if (j < 0 || i < 0 || i2 < 0 || this.p0 - j < i2 || byteString.size() - i < i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (j(i3 + j) != byteString.getByte(i + i3)) {
                return false;
            }
        }
        return true;
    }

    private boolean a(t tVar, int i, ByteString byteString, int i2, int i3) {
        int i4 = tVar.f10585c;
        byte[] bArr = tVar.f10583a;
        while (i2 < i3) {
            if (i == i4) {
                tVar = tVar.f;
                byte[] bArr2 = tVar.f10583a;
                bArr = bArr2;
                i = tVar.f10584b;
                i4 = tVar.f10585c;
            }
            if (bArr[i] != byteString.getByte(i2)) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    @Override // okio.x
    public y a() {
        return y.f10590d;
    }

    private ByteString a(String str, ByteString byteString) {
        try {
            Mac instance = Mac.getInstance(str);
            instance.init(new SecretKeySpec(byteString.toByteArray(), str));
            if (this.o0 != null) {
                instance.update(this.o0.f10583a, this.o0.f10584b, this.o0.f10585c - this.o0.f10584b);
                t tVar = this.o0;
                while (true) {
                    tVar = tVar.f;
                    if (tVar == this.o0) {
                        break;
                    }
                    instance.update(tVar.f10583a, tVar.f10584b, tVar.f10585c - tVar.f10584b);
                }
            }
            return ByteString.of(instance.doFinal());
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    public final C0397c a(C0397c cVar) {
        if (cVar.o0 == null) {
            cVar.o0 = this;
            cVar.p0 = true;
            return cVar;
        }
        throw new IllegalStateException("already attached to a buffer");
    }
}
