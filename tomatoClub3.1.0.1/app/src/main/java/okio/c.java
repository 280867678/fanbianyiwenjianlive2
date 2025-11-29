package okio;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* compiled from: Buffer.java */
/* loaded from: classes2.dex */
public final class c implements e, d, Cloneable, ByteChannel {
    private static final byte[] c = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    o a;
    long b;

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
            return (int) Math.min(c.this.b, 2147483647L);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.InputStream
        public int read() {
            c cVar = c.this;
            if (cVar.b > 0) {
                return cVar.readByte() & 255;
            }
            return -1;
        }

        public String toString() {
            return c.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            return c.this.a(bArr, i, i2);
        }
    }

    /* compiled from: Buffer.java */
    /* renamed from: okio.c$c  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0186c implements Closeable {
        public c a;
        public boolean b;
        private o c;
        public byte[] e;
        public long d = -1;
        public int f = -1;
        public int g = -1;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.a != null) {
                this.a = null;
                this.c = null;
                this.d = -1L;
                this.e = null;
                this.f = -1;
                this.g = -1;
                return;
            }
            throw new IllegalStateException("not attached to a buffer");
        }

        public int i(long j) {
            o oVar;
            int i = (j > (-1L) ? 1 : (j == (-1L) ? 0 : -1));
            if (i >= 0) {
                c cVar = this.a;
                long j2 = cVar.b;
                if (j <= j2) {
                    if (i == 0 || j == j2) {
                        this.c = null;
                        this.d = j;
                        this.e = null;
                        this.f = -1;
                        this.g = -1;
                        return -1;
                    }
                    long j3 = 0;
                    o oVar2 = cVar.a;
                    o oVar3 = this.c;
                    if (oVar3 != null) {
                        long j4 = this.d - (this.f - oVar3.b);
                        if (j4 > j) {
                            j2 = j4;
                            oVar3 = oVar2;
                            oVar2 = oVar3;
                        } else {
                            j3 = j4;
                        }
                    } else {
                        oVar3 = oVar2;
                    }
                    if (j2 - j > j - j3) {
                        while (true) {
                            int i2 = oVar3.c;
                            int i3 = oVar3.b;
                            if (j < (i2 - i3) + j3) {
                                break;
                            }
                            j3 += i2 - i3;
                            oVar3 = oVar3.f;
                        }
                    } else {
                        oVar3 = oVar2;
                        j3 = j2;
                        while (j3 > j) {
                            oVar3 = oVar3.g;
                            j3 -= oVar3.c - oVar3.b;
                        }
                    }
                    if (!this.b || !oVar3.d) {
                        oVar = oVar3;
                    } else {
                        oVar = oVar3.d();
                        c cVar2 = this.a;
                        if (cVar2.a == oVar3) {
                            cVar2.a = oVar;
                        }
                        oVar3.a(oVar);
                        oVar.g.b();
                    }
                    this.c = oVar;
                    this.d = j;
                    this.e = oVar.a;
                    this.f = oVar.b + ((int) (j - j3));
                    this.g = oVar.c;
                    return this.g - this.f;
                }
            }
            throw new ArrayIndexOutOfBoundsException(String.format("offset=%s > size=%s", Long.valueOf(j), Long.valueOf(this.a.b)));
        }

        public int n() {
            long j = this.d;
            if (j == this.a.b) {
                throw new IllegalStateException();
            } else if (j == -1) {
                return i(0L);
            } else {
                return i(j + (this.g - this.f));
            }
        }
    }

    @Override // okio.e, okio.d
    public c a() {
        return this;
    }

    @Override // okio.d
    public d b() {
        return this;
    }

    @Override // okio.d
    public c c() {
        return this;
    }

    @Override // okio.r, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // okio.d
    public OutputStream d() {
        return new a();
    }

    @Override // okio.e
    public ByteString e(long j) throws EOFException {
        return new ByteString(g(j));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        long j = this.b;
        if (j != cVar.b) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        o oVar = this.a;
        o oVar2 = cVar.a;
        int i = oVar.b;
        int i2 = oVar2.b;
        while (j2 < this.b) {
            long min = Math.min(oVar.c - i, oVar2.c - i2);
            int i3 = i2;
            int i4 = i;
            for (int i5 = 0; i5 < min; i5++) {
                i4++;
                i3++;
                if (oVar.a[i4] != oVar2.a[i3]) {
                    return false;
                }
            }
            if (i4 == oVar.c) {
                oVar = oVar.f;
                i = oVar.b;
            } else {
                i = i4;
            }
            if (i3 == oVar2.c) {
                oVar2 = oVar2.f;
                i2 = oVar2.b;
            } else {
                i2 = i3;
            }
            j2 += min;
        }
        return true;
    }

    @Override // okio.e
    public boolean f() {
        return this.b == 0;
    }

    @Override // okio.d, okio.q, java.io.Flushable
    public void flush() {
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00aa A[EDGE_INSN: B:43:0x00aa->B:37:0x00aa ?: BREAK  , SYNTHETIC] */
    @Override // okio.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long g() {
        long j = 0;
        if (this.b != 0) {
            long j2 = -7;
            int i = 0;
            boolean z = false;
            boolean z2 = false;
            do {
                o oVar = this.a;
                byte[] bArr = oVar.a;
                int i2 = oVar.b;
                int i3 = oVar.c;
                while (i2 < i3) {
                    byte b2 = bArr[i2];
                    if (b2 >= 48 && b2 <= 57) {
                        int i4 = 48 - b2;
                        int i5 = (j > (-922337203685477580L) ? 1 : (j == (-922337203685477580L) ? 0 : -1));
                        if (i5 < 0 || (i5 == 0 && i4 < j2)) {
                            c cVar = new c();
                            cVar.c(j);
                            cVar.writeByte((int) b2);
                            if (!z) {
                                cVar.readByte();
                            }
                            throw new NumberFormatException("Number too large: " + cVar.q());
                        }
                        j = (j * 10) + i4;
                    } else if (b2 == 45 && i == 0) {
                        j2--;
                        z = true;
                    } else if (i != 0) {
                        z2 = true;
                        if (i2 != i3) {
                            this.a = oVar.b();
                            p.a(oVar);
                        } else {
                            oVar.b = i2;
                        }
                        if (!z2) {
                            break;
                        }
                    } else {
                        throw new NumberFormatException("Expected leading [0-9] or '-' character but was 0x" + Integer.toHexString(b2));
                    }
                    i2++;
                    i++;
                }
                if (i2 != i3) {
                }
                if (!z2) {
                }
            } while (this.a != null);
            this.b -= i;
            return z ? j : -j;
        }
        throw new IllegalStateException("size == 0");
    }

    @Override // okio.e
    public void h(long j) throws EOFException {
        if (this.b < j) {
            throw new EOFException();
        }
    }

    public int hashCode() {
        o oVar = this.a;
        if (oVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = oVar.c;
            for (int i3 = oVar.b; i3 < i2; i3++) {
                i = (i * 31) + oVar.a[i3];
            }
            oVar = oVar.f;
        } while (oVar != this.a);
        return i;
    }

    public byte i(long j) {
        int i;
        t.a(this.b, j, 1L);
        long j2 = this.b;
        if (j2 - j > j) {
            o oVar = this.a;
            while (true) {
                int i2 = oVar.c;
                int i3 = oVar.b;
                long j3 = i2 - i3;
                if (j < j3) {
                    return oVar.a[i3 + ((int) j)];
                }
                j -= j3;
                oVar = oVar.f;
            }
        } else {
            long j4 = j - j2;
            o oVar2 = this.a;
            do {
                oVar2 = oVar2.g;
                int i4 = oVar2.c;
                i = oVar2.b;
                j4 += i4 - i;
            } while (j4 < 0);
            return oVar2.a[i + ((int) j4)];
        }
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // okio.e
    public short j() {
        return t.a(readShort());
    }

    @Override // okio.e
    public long k() {
        return t.a(readLong());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a3 A[EDGE_INSN: B:42:0x00a3->B:38:0x00a3 ?: BREAK  , SYNTHETIC] */
    @Override // okio.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long l() {
        int i;
        int i2;
        if (this.b != 0) {
            boolean z = false;
            long j = 0;
            int i3 = 0;
            do {
                o oVar = this.a;
                byte[] bArr = oVar.a;
                int i4 = oVar.b;
                int i5 = oVar.c;
                while (i4 < i5) {
                    byte b2 = bArr[i4];
                    if (b2 < 48 || b2 > 57) {
                        if (b2 >= 97 && b2 <= 102) {
                            i2 = b2 - 97;
                        } else if (b2 >= 65 && b2 <= 70) {
                            i2 = b2 - 65;
                        } else if (i3 != 0) {
                            z = true;
                            if (i4 != i5) {
                                this.a = oVar.b();
                                p.a(oVar);
                            } else {
                                oVar.b = i4;
                            }
                            if (!z) {
                                break;
                            }
                        } else {
                            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + Integer.toHexString(b2));
                        }
                        i = i2 + 10;
                    } else {
                        i = b2 - 48;
                    }
                    if (((-1152921504606846976L) & j) == 0) {
                        j = (j << 4) | i;
                        i4++;
                        i3++;
                    } else {
                        c cVar = new c();
                        cVar.b(j);
                        cVar.writeByte((int) b2);
                        throw new NumberFormatException("Number too large: " + cVar.q());
                    }
                }
                if (i4 != i5) {
                }
                if (!z) {
                }
            } while (this.a != null);
            this.b -= i3;
            return j;
        }
        throw new IllegalStateException("size == 0");
    }

    @Override // okio.e
    public InputStream m() {
        return new b();
    }

    public void n() {
        try {
            skip(this.b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public long o() {
        long j = this.b;
        if (j == 0) {
            return 0L;
        }
        o oVar = this.a.g;
        int i = oVar.c;
        return (i >= 8192 || !oVar.e) ? j : j - (i - oVar.b);
    }

    public ByteString p() {
        return new ByteString(e());
    }

    public String q() {
        try {
            return a(this.b, t.a);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public long r() {
        return this.b;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        o oVar = this.a;
        if (oVar == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), oVar.c - oVar.b);
        byteBuffer.put(oVar.a, oVar.b, min);
        oVar.b += min;
        this.b -= min;
        if (oVar.b == oVar.c) {
            this.a = oVar.b();
            p.a(oVar);
        }
        return min;
    }

    @Override // okio.e
    public byte readByte() {
        long j = this.b;
        if (j != 0) {
            o oVar = this.a;
            int i = oVar.b;
            int i2 = oVar.c;
            int i3 = i + 1;
            byte b2 = oVar.a[i];
            this.b = j - 1;
            if (i3 == i2) {
                this.a = oVar.b();
                p.a(oVar);
            } else {
                oVar.b = i3;
            }
            return b2;
        }
        throw new IllegalStateException("size == 0");
    }

    @Override // okio.e
    public void readFully(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int a2 = a(bArr, i, bArr.length - i);
            if (a2 != -1) {
                i += a2;
            } else {
                throw new EOFException();
            }
        }
    }

    @Override // okio.e
    public int readInt() {
        long j = this.b;
        if (j >= 4) {
            o oVar = this.a;
            int i = oVar.b;
            int i2 = oVar.c;
            if (i2 - i < 4) {
                return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
            }
            byte[] bArr = oVar.a;
            int i3 = i + 1;
            int i4 = i3 + 1;
            int i5 = ((bArr[i] & 255) << 24) | ((bArr[i3] & 255) << 16);
            int i6 = i4 + 1;
            int i7 = i5 | ((bArr[i4] & 255) << 8);
            int i8 = i6 + 1;
            int i9 = i7 | (bArr[i6] & 255);
            this.b = j - 4;
            if (i8 == i2) {
                this.a = oVar.b();
                p.a(oVar);
            } else {
                oVar.b = i8;
            }
            return i9;
        }
        throw new IllegalStateException("size < 4: " + this.b);
    }

    @Override // okio.e
    public long readLong() {
        long j = this.b;
        if (j >= 8) {
            o oVar = this.a;
            int i = oVar.b;
            int i2 = oVar.c;
            if (i2 - i < 8) {
                return ((readInt() & 4294967295L) << 32) | (4294967295L & readInt());
            }
            byte[] bArr = oVar.a;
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
            this.b = j - 8;
            if (i10 == i2) {
                this.a = oVar.b();
                p.a(oVar);
            } else {
                oVar.b = i10;
            }
            return j3;
        }
        throw new IllegalStateException("size < 8: " + this.b);
    }

    @Override // okio.e
    public short readShort() {
        long j = this.b;
        if (j >= 2) {
            o oVar = this.a;
            int i = oVar.b;
            int i2 = oVar.c;
            if (i2 - i < 2) {
                return (short) (((readByte() & 255) << 8) | (readByte() & 255));
            }
            byte[] bArr = oVar.a;
            int i3 = i + 1;
            int i4 = i3 + 1;
            int i5 = ((bArr[i] & 255) << 8) | (bArr[i3] & 255);
            this.b = j - 2;
            if (i4 == i2) {
                this.a = oVar.b();
                p.a(oVar);
            } else {
                oVar.b = i4;
            }
            return (short) i5;
        }
        throw new IllegalStateException("size < 2: " + this.b);
    }

    @Override // okio.e
    public boolean request(long j) {
        return this.b >= j;
    }

    public ByteString s() {
        long j = this.b;
        if (j <= 2147483647L) {
            return b((int) j);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.b);
    }

    @Override // okio.e
    public void skip(long j) throws EOFException {
        o oVar;
        while (j > 0) {
            if (this.a != null) {
                int min = (int) Math.min(j, oVar.c - oVar.b);
                long j2 = min;
                this.b -= j2;
                j -= j2;
                o oVar2 = this.a;
                oVar2.b += min;
                if (oVar2.b == oVar2.c) {
                    this.a = oVar2.b();
                    p.a(oVar2);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    @Override // okio.r
    public s timeout() {
        return s.NONE;
    }

    public String toString() {
        return s().toString();
    }

    @Override // okio.d
    public c b(long j) {
        if (j == 0) {
            writeByte(48);
            return this;
        }
        int numberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        o c2 = c(numberOfTrailingZeros);
        byte[] bArr = c2.a;
        int i = c2.c;
        for (int i2 = (i + numberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = c[(int) (15 & j)];
            j >>>= 4;
        }
        c2.c += numberOfTrailingZeros;
        this.b += numberOfTrailingZeros;
        return this;
    }

    public c clone() {
        c cVar = new c();
        if (this.b == 0) {
            return cVar;
        }
        cVar.a = this.a.c();
        o oVar = cVar.a;
        oVar.g = oVar;
        oVar.f = oVar;
        o oVar2 = this.a;
        while (true) {
            oVar2 = oVar2.f;
            if (oVar2 != this.a) {
                cVar.a.g.a(oVar2.c());
            } else {
                cVar.b = this.b;
                return cVar;
            }
        }
    }

    @Override // okio.e
    public String d(long j) throws EOFException {
        return a(j, t.a);
    }

    @Override // okio.e
    public byte[] e() {
        try {
            return g(this.b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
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
                return j(a2);
            }
            if (j2 < r() && i(j2 - 1) == 13 && i(j2) == 10) {
                return j(j2);
            }
            c cVar = new c();
            a(cVar, 0L, Math.min(32L, r()));
            throw new EOFException("\\n not found: limit=" + Math.min(r(), j) + " content=" + cVar.p().hex() + (char) 8230);
        }
        throw new IllegalArgumentException("limit < 0: " + j);
    }

    @Override // okio.e
    public String h() throws EOFException {
        return f(Long.MAX_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String j(long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (i(j2) == 13) {
                String d = d(j2);
                skip(2L);
                return d;
            }
        }
        String d2 = d(j);
        skip(1L);
        return d2;
    }

    public c k(long j) {
        o c2 = c(8);
        byte[] bArr = c2.a;
        int i = c2.c;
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
        c2.c = i8 + 1;
        this.b += 8;
        return this;
    }

    @Override // okio.d
    public c writeByte(int i) {
        o c2 = c(1);
        byte[] bArr = c2.a;
        int i2 = c2.c;
        c2.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.b++;
        return this;
    }

    @Override // okio.d
    public c writeInt(int i) {
        o c2 = c(4);
        byte[] bArr = c2.a;
        int i2 = c2.c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i >>> 16) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i >>> 8) & 255);
        bArr[i5] = (byte) (i & 255);
        c2.c = i5 + 1;
        this.b += 4;
        return this;
    }

    @Override // okio.d
    public c writeShort(int i) {
        o c2 = c(2);
        byte[] bArr = c2.a;
        int i2 = c2.c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i3] = (byte) (i & 255);
        c2.c = i3 + 1;
        this.b += 2;
        return this;
    }

    @Override // okio.d
    public c c(long j) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0) {
            writeByte(48);
            return this;
        }
        boolean z = false;
        int i2 = 1;
        if (i < 0) {
            j = -j;
            if (j < 0) {
                a("-9223372036854775808");
                return this;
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
        o c2 = c(i2);
        byte[] bArr = c2.a;
        int i3 = c2.c + i2;
        while (j != 0) {
            i3--;
            bArr[i3] = c[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i3 - 1] = 45;
        }
        c2.c += i2;
        this.b += i2;
        return this;
    }

    public c d(int i) {
        if (i < 128) {
            writeByte(i);
        } else if (i < 2048) {
            writeByte((i >> 6) | 192);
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
            writeByte((i >> 18) | 240);
            writeByte(((i >> 12) & 63) | 128);
            writeByte(((i >> 6) & 63) | 128);
            writeByte((i & 63) | 128);
        } else {
            throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
        }
        return this;
    }

    @Override // okio.d
    public c write(byte[] bArr) {
        if (bArr != null) {
            write(bArr, 0, bArr.length);
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    public c a(OutputStream outputStream, long j, long j2) throws IOException {
        int i;
        if (outputStream != null) {
            t.a(this.b, j, j2);
            if (j2 == 0) {
                return this;
            }
            o oVar = this.a;
            while (true) {
                int i2 = oVar.c;
                int i3 = oVar.b;
                if (j >= i2 - i3) {
                    j -= i2 - i3;
                    oVar = oVar.f;
                }
            }
            while (j2 > 0) {
                int min = (int) Math.min(oVar.c - i, j2);
                outputStream.write(oVar.a, (int) (oVar.b + j), min);
                j2 -= min;
                oVar = oVar.f;
                j = 0;
            }
            return this;
        }
        throw new IllegalArgumentException("out == null");
    }

    @Override // okio.d
    public c write(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            long j = i2;
            t.a(bArr.length, i, j);
            int i3 = i2 + i;
            while (i < i3) {
                o c2 = c(1);
                int min = Math.min(i3 - i, 8192 - c2.c);
                System.arraycopy(bArr, i, c2.a, c2.c, min);
                i += min;
                c2.c += min;
            }
            this.b += j;
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // okio.r
    public long read(c cVar, long j) {
        if (cVar == null) {
            throw new IllegalArgumentException("sink == null");
        } else if (j >= 0) {
            long j2 = this.b;
            if (j2 == 0) {
                return -1L;
            }
            if (j > j2) {
                j = j2;
            }
            cVar.write(this, j);
            return j;
        } else {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
    }

    public ByteString b(int i) {
        if (i == 0) {
            return ByteString.EMPTY;
        }
        return new SegmentedByteString(this, i);
    }

    @Override // okio.e
    public int i() {
        return t.a(readInt());
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer != null) {
            int remaining = byteBuffer.remaining();
            int i = remaining;
            while (i > 0) {
                o c2 = c(1);
                int min = Math.min(i, 8192 - c2.c);
                byteBuffer.get(c2.a, c2.c, min);
                i -= min;
                c2.c += min;
            }
            this.b += remaining;
            return remaining;
        }
        throw new IllegalArgumentException("source == null");
    }

    public c a(c cVar, long j, long j2) {
        if (cVar != null) {
            t.a(this.b, j, j2);
            if (j2 == 0) {
                return this;
            }
            cVar.b += j2;
            o oVar = this.a;
            while (true) {
                int i = oVar.c;
                int i2 = oVar.b;
                if (j >= i - i2) {
                    j -= i - i2;
                    oVar = oVar.f;
                }
            }
            while (j2 > 0) {
                o c2 = oVar.c();
                c2.b = (int) (c2.b + j);
                c2.c = Math.min(c2.b + ((int) j2), c2.c);
                o oVar2 = cVar.a;
                if (oVar2 == null) {
                    c2.g = c2;
                    c2.f = c2;
                    cVar.a = c2;
                } else {
                    oVar2.g.a(c2);
                }
                j2 -= c2.c - c2.b;
                oVar = oVar.f;
                j = 0;
            }
            return this;
        }
        throw new IllegalArgumentException("out == null");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public o c(int i) {
        if (i < 1 || i > 8192) {
            throw new IllegalArgumentException();
        }
        o oVar = this.a;
        if (oVar == null) {
            this.a = p.a();
            o oVar2 = this.a;
            oVar2.g = oVar2;
            oVar2.f = oVar2;
            return oVar2;
        }
        o oVar3 = oVar.g;
        if (oVar3.c + i <= 8192 && oVar3.e) {
            return oVar3;
        }
        o a2 = p.a();
        oVar3.a(a2);
        return a2;
    }

    @Override // okio.e
    public byte[] g(long j) throws EOFException {
        t.a(this.b, 0L, j);
        if (j <= 2147483647L) {
            byte[] bArr = new byte[(int) j];
            readFully(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
    }

    @Override // okio.q
    public void write(c cVar, long j) {
        if (cVar == null) {
            throw new IllegalArgumentException("source == null");
        } else if (cVar != this) {
            t.a(cVar.b, 0L, j);
            while (j > 0) {
                o oVar = cVar.a;
                if (j < oVar.c - oVar.b) {
                    o oVar2 = this.a;
                    o oVar3 = oVar2 != null ? oVar2.g : null;
                    if (oVar3 != null && oVar3.e) {
                        if ((oVar3.c + j) - (oVar3.d ? 0 : oVar3.b) <= 8192) {
                            cVar.a.a(oVar3, (int) j);
                            cVar.b -= j;
                            this.b += j;
                            return;
                        }
                    }
                    cVar.a = cVar.a.a((int) j);
                }
                o oVar4 = cVar.a;
                long j2 = oVar4.c - oVar4.b;
                cVar.a = oVar4.b();
                o oVar5 = this.a;
                if (oVar5 == null) {
                    this.a = oVar4;
                    o oVar6 = this.a;
                    oVar6.g = oVar6;
                    oVar6.f = oVar6;
                } else {
                    oVar5.g.a(oVar4);
                    oVar4.a();
                }
                cVar.b -= j2;
                this.b += j2;
                j -= j2;
            }
        } else {
            throw new IllegalArgumentException("source == this");
        }
    }

    @Override // okio.e
    public void a(c cVar, long j) throws EOFException {
        long j2 = this.b;
        if (j2 >= j) {
            cVar.write(this, j);
        } else {
            cVar.write(this, j2);
            throw new EOFException();
        }
    }

    @Override // okio.e
    public long a(q qVar) throws IOException {
        long j = this.b;
        if (j > 0) {
            qVar.write(this, j);
        }
        return j;
    }

    @Override // okio.e
    public String a(Charset charset) {
        try {
            return a(this.b, charset);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public String a(long j, Charset charset) throws EOFException {
        t.a(this.b, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        } else if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
        } else if (j == 0) {
            return "";
        } else {
            o oVar = this.a;
            int i = oVar.b;
            if (i + j > oVar.c) {
                return new String(g(j), charset);
            }
            String str = new String(oVar.a, i, (int) j, charset);
            oVar.b = (int) (oVar.b + j);
            this.b -= j;
            if (oVar.b == oVar.c) {
                this.a = oVar.b();
                p.a(oVar);
            }
            return str;
        }
    }

    public int a(byte[] bArr, int i, int i2) {
        t.a(bArr.length, i, i2);
        o oVar = this.a;
        if (oVar == null) {
            return -1;
        }
        int min = Math.min(i2, oVar.c - oVar.b);
        System.arraycopy(oVar.a, oVar.b, bArr, i, min);
        oVar.b += min;
        this.b -= min;
        if (oVar.b == oVar.c) {
            this.a = oVar.b();
            p.a(oVar);
        }
        return min;
    }

    @Override // okio.d
    public c a(ByteString byteString) {
        if (byteString != null) {
            byteString.write(this);
            return this;
        }
        throw new IllegalArgumentException("byteString == null");
    }

    @Override // okio.d
    public c a(String str) {
        a(str, 0, str.length());
        return this;
    }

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
                    o c2 = c(1);
                    byte[] bArr = c2.a;
                    int i3 = c2.c - i;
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
                    int i5 = c2.c;
                    int i6 = (i3 + i4) - i5;
                    c2.c = i5 + i6;
                    this.b += i6;
                    i = i4;
                } else {
                    if (charAt < 2048) {
                        writeByte((charAt >> 6) | 192);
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
                            writeByte((i8 >> 18) | 240);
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

    public c a(String str, Charset charset) {
        a(str, 0, str.length(), charset);
        return this;
    }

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
        } else if (charset.equals(t.a)) {
            a(str, i, i2);
            return this;
        } else {
            byte[] bytes = str.substring(i, i2).getBytes(charset);
            write(bytes, 0, bytes.length);
            return this;
        }
    }

    @Override // okio.d
    public long a(r rVar) throws IOException {
        if (rVar != null) {
            long j = 0;
            while (true) {
                long read = rVar.read(this, 8192L);
                if (read == -1) {
                    return j;
                }
                j += read;
            }
        } else {
            throw new IllegalArgumentException("source == null");
        }
    }

    @Override // okio.d
    public c a(int i) {
        writeInt(t.a(i));
        return this;
    }

    @Override // okio.d
    public c a(long j) {
        k(t.a(j));
        return this;
    }

    @Override // okio.e
    public long a(byte b2) {
        return a(b2, 0L, Long.MAX_VALUE);
    }

    public long a(byte b2, long j, long j2) {
        o oVar;
        long j3 = 0;
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.b), Long.valueOf(j), Long.valueOf(j2)));
        }
        long j4 = this.b;
        if (j2 <= j4) {
            j4 = j2;
        }
        if (j == j4 || (oVar = this.a) == null) {
            return -1L;
        }
        long j5 = this.b;
        if (j5 - j >= j) {
            while (true) {
                j5 = j3;
                j3 = (oVar.c - oVar.b) + j5;
                if (j3 >= j) {
                    break;
                }
                oVar = oVar.f;
            }
        } else {
            while (j5 > j) {
                oVar = oVar.g;
                j5 -= oVar.c - oVar.b;
            }
        }
        long j6 = j;
        while (j5 < j4) {
            byte[] bArr = oVar.a;
            int min = (int) Math.min(oVar.c, (oVar.b + j4) - j5);
            for (int i = (int) ((oVar.b + j6) - j5); i < min; i++) {
                if (bArr[i] == b2) {
                    return (i - oVar.b) + j5;
                }
            }
            j6 = (oVar.c - oVar.b) + j5;
            oVar = oVar.f;
            j5 = j6;
        }
        return -1L;
    }

    @Override // okio.e
    public boolean a(long j, ByteString byteString) {
        return a(j, byteString, 0, byteString.size());
    }

    public boolean a(long j, ByteString byteString, int i, int i2) {
        if (j < 0 || i < 0 || i2 < 0 || this.b - j < i2 || byteString.size() - i < i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (i(i3 + j) != byteString.getByte(i + i3)) {
                return false;
            }
        }
        return true;
    }

    public C0186c a(C0186c cVar) {
        if (cVar.a == null) {
            cVar.a = this;
            cVar.b = true;
            return cVar;
        }
        throw new IllegalStateException("already attached to a buffer");
    }
}
