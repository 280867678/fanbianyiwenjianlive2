package okio;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import javax.annotation.Nullable;
import kotlin.text.Typography;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RealBufferedSource.java */
/* loaded from: classes2.dex */
public final class s implements e {
    public final c o0 = new c();
    public final x p0;
    boolean q0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public s(x xVar) {
        if (xVar != null) {
            this.p0 = xVar;
            return;
        }
        throw new NullPointerException("source == null");
    }

    @Override // okio.e
    public int a(p pVar) throws IOException {
        if (!this.q0) {
            do {
                int a2 = this.o0.a(pVar, true);
                if (a2 == -1) {
                    return -1;
                }
                if (a2 != -2) {
                    this.o0.skip(pVar.o0[a2].size());
                    return a2;
                }
            } while (this.p0.c(this.o0, 8192L) != -1);
            return -1;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.e
    public long b(ByteString byteString) throws IOException {
        return a(byteString, 0L);
    }

    @Override // okio.e, okio.d
    public c c() {
        return this.o0;
    }

    @Override // okio.x, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.q0) {
            this.q0 = true;
            this.p0.close();
            this.o0.y();
        }
    }

    @Override // okio.e
    public String d(long j) throws IOException {
        i(j);
        return this.o0.d(j);
    }

    @Override // okio.e
    public ByteString e(long j) throws IOException {
        i(j);
        return this.o0.e(j);
    }

    @Override // okio.e
    public String f(long j) throws IOException {
        if (j >= 0) {
            long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
            long a2 = a((byte) 10, 0L, j2);
            if (a2 != -1) {
                return this.o0.k(a2);
            }
            if (j2 < Long.MAX_VALUE && g(j2) && this.o0.j(j2 - 1) == 13 && g(1 + j2) && this.o0.j(j2) == 10) {
                return this.o0.k(j2);
            }
            c cVar = new c();
            c cVar2 = this.o0;
            cVar2.a(cVar, 0L, Math.min(32L, cVar2.H()));
            throw new EOFException("\\n not found: limit=" + Math.min(this.o0.H(), j) + " content=" + cVar.l().hex() + Typography.ellipsis);
        }
        throw new IllegalArgumentException("limit < 0: " + j);
    }

    @Override // okio.e
    public boolean g(long j) throws IOException {
        c cVar;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        } else if (!this.q0) {
            do {
                cVar = this.o0;
                if (cVar.p0 >= j) {
                    return true;
                }
            } while (this.p0.c(cVar, 8192L) != -1);
            return false;
        } else {
            throw new IllegalStateException("closed");
        }
    }

    @Override // okio.e
    public boolean h() throws IOException {
        if (!this.q0) {
            return this.o0.h() && this.p0.c(this.o0, 8192L) == -1;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.e
    public void i(long j) throws IOException {
        if (!g(j)) {
            throw new EOFException();
        }
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.q0;
    }

    @Override // okio.e
    public long j() throws IOException {
        byte j;
        i(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!g(i2)) {
                break;
            }
            j = this.o0.j(i);
            if ((j < 48 || j > 57) && !(i == 0 && j == 45)) {
                break;
            }
            i = i2;
        }
        if (i == 0) {
            throw new NumberFormatException(String.format("Expected leading [0-9] or '-' character but was %#x", Byte.valueOf(j)));
        }
        return this.o0.j();
    }

    @Override // okio.e
    public int k() throws IOException {
        i(1L);
        byte j = this.o0.j(0L);
        if ((j & 224) == 192) {
            i(2L);
        } else if ((j & 240) == 224) {
            i(3L);
        } else if ((j & 248) == 240) {
            i(4L);
        }
        return this.o0.k();
    }

    @Override // okio.e
    public ByteString l() throws IOException {
        this.o0.a(this.p0);
        return this.o0.l();
    }

    @Override // okio.e
    public String m() throws IOException {
        return f(Long.MAX_VALUE);
    }

    @Override // okio.e
    public int n() throws IOException {
        i(4L);
        return this.o0.n();
    }

    @Override // okio.e
    public String o() throws IOException {
        this.o0.a(this.p0);
        return this.o0.o();
    }

    @Override // okio.e
    public short p() throws IOException {
        i(2L);
        return this.o0.p();
    }

    @Override // okio.e
    public long q() throws IOException {
        i(8L);
        return this.o0.q();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
        if (r1 == 0) goto L_0x0035;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0049, code lost:
        throw new java.lang.NumberFormatException(java.lang.String.format("Expected leading [0-9a-fA-F] character but was %#x", java.lang.Byte.valueOf(r3)));
     */
    @Override // okio.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long r() throws java.io.IOException {
        /*
            r6 = this;
            r0 = 1
            r6.i(r0)
            r0 = 0
            r1 = 0
        L_0x0007:
            int r2 = r1 + 1
            long r3 = (long) r2
            boolean r3 = r6.g(r3)
            if (r3 == 0) goto L_0x004a
            okio.c r3 = r6.o0
            long r4 = (long) r1
            byte r3 = r3.j(r4)
            r4 = 48
            if (r3 < r4) goto L_0x001f
            r4 = 57
            if (r3 <= r4) goto L_0x0030
        L_0x001f:
            r4 = 97
            if (r3 < r4) goto L_0x0027
            r4 = 102(0x66, float:1.43E-43)
            if (r3 <= r4) goto L_0x0030
        L_0x0027:
            r4 = 65
            if (r3 < r4) goto L_0x0032
            r4 = 70
            if (r3 <= r4) goto L_0x0030
            goto L_0x0032
        L_0x0030:
            r1 = r2
            goto L_0x0007
        L_0x0032:
            if (r1 == 0) goto L_0x0035
            goto L_0x004a
        L_0x0035:
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.Byte r3 = java.lang.Byte.valueOf(r3)
            r2[r0] = r3
            java.lang.String r0 = "Expected leading [0-9a-fA-F] character but was %#x"
            java.lang.String r0 = java.lang.String.format(r0, r2)
            r1.<init>(r0)
            throw r1
        L_0x004a:
            okio.c r0 = r6.o0
            long r0 = r0.r()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.s.r():long");
    }

    @Override // okio.e
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // okio.e
    public byte readByte() throws IOException {
        i(1L);
        return this.o0.readByte();
    }

    @Override // okio.e
    public void readFully(byte[] bArr) throws IOException {
        try {
            i(bArr.length);
            this.o0.readFully(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (true) {
                c cVar = this.o0;
                long j = cVar.p0;
                if (j > 0) {
                    int read = cVar.read(bArr, i, (int) j);
                    if (read != -1) {
                        i += read;
                    } else {
                        throw new AssertionError();
                    }
                } else {
                    throw e;
                }
            }
        }
    }

    @Override // okio.e
    public int readInt() throws IOException {
        i(4L);
        return this.o0.readInt();
    }

    @Override // okio.e
    public long readLong() throws IOException {
        i(8L);
        return this.o0.readLong();
    }

    @Override // okio.e
    public short readShort() throws IOException {
        i(2L);
        return this.o0.readShort();
    }

    @Override // okio.e
    public InputStream s() {
        return new a();
    }

    @Override // okio.e
    public void skip(long j) throws IOException {
        if (!this.q0) {
            while (j > 0) {
                c cVar = this.o0;
                if (cVar.p0 == 0 && this.p0.c(cVar, 8192L) == -1) {
                    throw new EOFException();
                }
                long min = Math.min(j, this.o0.H());
                this.o0.skip(min);
                j -= min;
            }
            return;
        }
        throw new IllegalStateException("closed");
    }

    public String toString() {
        return "buffer(" + this.p0 + ")";
    }

    @Override // okio.e
    public long b(ByteString byteString, long j) throws IOException {
        if (!this.q0) {
            while (true) {
                long b2 = this.o0.b(byteString, j);
                if (b2 != -1) {
                    return b2;
                }
                c cVar = this.o0;
                long j2 = cVar.p0;
                if (this.p0.c(cVar, 8192L) == -1) {
                    return -1L;
                }
                j = Math.max(j, j2);
            }
        } else {
            throw new IllegalStateException("closed");
        }
    }

    @Override // okio.x
    public long c(c cVar, long j) throws IOException {
        if (cVar == null) {
            throw new IllegalArgumentException("sink == null");
        } else if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        } else if (!this.q0) {
            c cVar2 = this.o0;
            if (cVar2.p0 == 0 && this.p0.c(cVar2, 8192L) == -1) {
                return -1L;
            }
            return this.o0.c(cVar, Math.min(j, this.o0.p0));
        } else {
            throw new IllegalStateException("closed");
        }
    }

    @Override // okio.e
    @Nullable
    public String i() throws IOException {
        long a2 = a((byte) 10);
        if (a2 != -1) {
            return this.o0.k(a2);
        }
        long j = this.o0.p0;
        if (j != 0) {
            return d(j);
        }
        return null;
    }

    @Override // okio.e
    public int read(byte[] bArr, int i, int i2) throws IOException {
        long j = i2;
        a0.a(bArr.length, i, j);
        c cVar = this.o0;
        if (cVar.p0 == 0 && this.p0.c(cVar, 8192L) == -1) {
            return -1;
        }
        return this.o0.read(bArr, i, (int) Math.min(j, this.o0.p0));
    }

    @Override // okio.e
    public byte[] h(long j) throws IOException {
        i(j);
        return this.o0.h(j);
    }

    /* compiled from: RealBufferedSource.java */
    /* loaded from: classes2.dex */
    class a extends InputStream {
        a() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            s sVar = s.this;
            if (!sVar.q0) {
                return (int) Math.min(sVar.o0.p0, 2147483647L);
            }
            throw new IOException("closed");
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            s.this.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            s sVar = s.this;
            if (!sVar.q0) {
                c cVar = sVar.o0;
                if (cVar.p0 == 0 && sVar.p0.c(cVar, 8192L) == -1) {
                    return -1;
                }
                return s.this.o0.readByte() & 255;
            }
            throw new IOException("closed");
        }

        public String toString() {
            return s.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            if (!s.this.q0) {
                a0.a(bArr.length, i, i2);
                s sVar = s.this;
                c cVar = sVar.o0;
                if (cVar.p0 == 0 && sVar.p0.c(cVar, 8192L) == -1) {
                    return -1;
                }
                return s.this.o0.read(bArr, i, i2);
            }
            throw new IOException("closed");
        }
    }

    @Override // okio.e
    public byte[] g() throws IOException {
        this.o0.a(this.p0);
        return this.o0.g();
    }

    @Override // okio.e
    public void a(c cVar, long j) throws IOException {
        try {
            i(j);
            this.o0.a(cVar, j);
        } catch (EOFException e) {
            cVar.a((x) this.o0);
            throw e;
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        c cVar = this.o0;
        if (cVar.p0 == 0 && this.p0.c(cVar, 8192L) == -1) {
            return -1;
        }
        return this.o0.read(byteBuffer);
    }

    @Override // okio.e
    public long c(ByteString byteString) throws IOException {
        return b(byteString, 0L);
    }

    @Override // okio.e
    public long a(w wVar) throws IOException {
        if (wVar != null) {
            long j = 0;
            while (this.p0.c(this.o0, 8192L) != -1) {
                long z = this.o0.z();
                if (z > 0) {
                    j += z;
                    wVar.b(this.o0, z);
                }
            }
            if (this.o0.H() <= 0) {
                return j;
            }
            long H = j + this.o0.H();
            c cVar = this.o0;
            wVar.b(cVar, cVar.H());
            return H;
        }
        throw new IllegalArgumentException("sink == null");
    }

    @Override // okio.e
    public String a(Charset charset) throws IOException {
        if (charset != null) {
            this.o0.a(this.p0);
            return this.o0.a(charset);
        }
        throw new IllegalArgumentException("charset == null");
    }

    @Override // okio.e
    public String a(long j, Charset charset) throws IOException {
        i(j);
        if (charset != null) {
            return this.o0.a(j, charset);
        }
        throw new IllegalArgumentException("charset == null");
    }

    @Override // okio.e
    public long a(byte b2) throws IOException {
        return a(b2, 0L, Long.MAX_VALUE);
    }

    @Override // okio.e
    public long a(byte b2, long j) throws IOException {
        return a(b2, j, Long.MAX_VALUE);
    }

    @Override // okio.e
    public long a(byte b2, long j, long j2) throws IOException {
        if (this.q0) {
            throw new IllegalStateException("closed");
        } else if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("fromIndex=%s toIndex=%s", Long.valueOf(j), Long.valueOf(j2)));
        } else {
            while (j < j2) {
                long a2 = this.o0.a(b2, j, j2);
                if (a2 == -1) {
                    c cVar = this.o0;
                    long j3 = cVar.p0;
                    if (j3 >= j2 || this.p0.c(cVar, 8192L) == -1) {
                        break;
                    }
                    j = Math.max(j, j3);
                } else {
                    return a2;
                }
            }
            return -1L;
        }
    }

    @Override // okio.e
    public long a(ByteString byteString, long j) throws IOException {
        if (!this.q0) {
            while (true) {
                long a2 = this.o0.a(byteString, j);
                if (a2 != -1) {
                    return a2;
                }
                c cVar = this.o0;
                long j2 = cVar.p0;
                if (this.p0.c(cVar, 8192L) == -1) {
                    return -1L;
                }
                j = Math.max(j, (j2 - byteString.size()) + 1);
            }
        } else {
            throw new IllegalStateException("closed");
        }
    }

    @Override // okio.e
    public boolean a(long j, ByteString byteString) throws IOException {
        return a(j, byteString, 0, byteString.size());
    }

    @Override // okio.e
    public boolean a(long j, ByteString byteString, int i, int i2) throws IOException {
        if (this.q0) {
            throw new IllegalStateException("closed");
        } else if (j < 0 || i < 0 || i2 < 0 || byteString.size() - i < i2) {
            return false;
        } else {
            for (int i3 = 0; i3 < i2; i3++) {
                long j2 = i3 + j;
                if (!(g(1 + j2) && this.o0.j(j2) == byteString.getByte(i + i3))) {
                    return false;
                }
            }
            return true;
        }
    }

    @Override // okio.x
    public y a() {
        return this.p0.a();
    }
}
