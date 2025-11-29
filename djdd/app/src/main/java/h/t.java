package h;

import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import javax.annotation.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RealBufferedSource.java */
/* loaded from: classes.dex */
public final class t implements e {

    /* renamed from: a  reason: collision with root package name */
    public final c f12535a = new c();

    /* renamed from: b  reason: collision with root package name */
    public final y f12536b;

    /* renamed from: c  reason: collision with root package name */
    boolean f12537c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public t(y yVar) {
        if (yVar != null) {
            this.f12536b = yVar;
            return;
        }
        throw new NullPointerException("source == null");
    }

    @Override // h.y
    public z U() {
        return this.f12536b.U();
    }

    @Override // h.e, h.d
    public c a() {
        return this.f12535a;
    }

    @Override // h.e
    public long b(f fVar) throws IOException {
        return a(fVar, 0L);
    }

    @Override // h.y
    public long c(c cVar, long j2) throws IOException {
        if (cVar == null) {
            throw new IllegalArgumentException("sink == null");
        } else if (j2 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j2);
        } else if (!this.f12537c) {
            c cVar2 = this.f12535a;
            if (cVar2.f12468b == 0 && this.f12536b.c(cVar2, 8192L) == -1) {
                return -1L;
            }
            return this.f12535a.c(cVar, Math.min(j2, this.f12535a.f12468b));
        } else {
            throw new IllegalStateException("closed");
        }
    }

    @Override // h.y, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f12537c) {
            this.f12537c = true;
            this.f12536b.close();
            this.f12535a.r();
        }
    }

    @Override // h.e
    public String d(long j2) throws IOException {
        i(j2);
        return this.f12535a.d(j2);
    }

    @Override // h.e
    public f e(long j2) throws IOException {
        i(j2);
        return this.f12535a.e(j2);
    }

    @Override // h.e
    public boolean f() throws IOException {
        if (!this.f12537c) {
            return this.f12535a.f() && this.f12536b.c(this.f12535a, 8192L) == -1;
        }
        throw new IllegalStateException("closed");
    }

    @Override // h.e
    public boolean g(long j2) throws IOException {
        c cVar;
        if (j2 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j2);
        } else if (!this.f12537c) {
            do {
                cVar = this.f12535a;
                if (cVar.f12468b >= j2) {
                    return true;
                }
            } while (this.f12536b.c(cVar, 8192L) != -1);
            return false;
        } else {
            throw new IllegalStateException("closed");
        }
    }

    @Override // h.e
    public byte[] h(long j2) throws IOException {
        i(j2);
        return this.f12535a.h(j2);
    }

    @Override // h.e
    public void i(long j2) throws IOException {
        if (!g(j2)) {
            throw new EOFException();
        }
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f12537c;
    }

    @Override // h.e
    public f j() throws IOException {
        this.f12535a.a(this.f12536b);
        return this.f12535a.j();
    }

    @Override // h.e
    public String k() throws IOException {
        return f(Long.MAX_VALUE);
    }

    @Override // h.e
    public int l() throws IOException {
        i(4L);
        return this.f12535a.l();
    }

    @Override // h.e
    public String m() throws IOException {
        this.f12535a.a(this.f12536b);
        return this.f12535a.m();
    }

    @Override // h.e
    public short n() throws IOException {
        i(2L);
        return this.f12535a.n();
    }

    @Override // h.e
    public long o() throws IOException {
        i(8L);
        return this.f12535a.o();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
        if (r1 == 0) goto L_0x0035;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0049, code lost:
        throw new java.lang.NumberFormatException(java.lang.String.format("Expected leading [0-9a-fA-F] character but was %#x", java.lang.Byte.valueOf(r3)));
     */
    @Override // h.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long p() throws java.io.IOException {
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
            h.c r3 = r6.f12535a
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
            h.c r0 = r6.f12535a
            long r0 = r0.p()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: h.t.p():long");
    }

    @Override // h.e
    public InputStream q() {
        return new a();
    }

    @Override // h.e
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // h.e
    public byte readByte() throws IOException {
        i(1L);
        return this.f12535a.readByte();
    }

    @Override // h.e
    public void readFully(byte[] bArr) throws IOException {
        try {
            i(bArr.length);
            this.f12535a.readFully(bArr);
        } catch (EOFException e2) {
            int i2 = 0;
            while (true) {
                c cVar = this.f12535a;
                long j2 = cVar.f12468b;
                if (j2 > 0) {
                    int read = cVar.read(bArr, i2, (int) j2);
                    if (read != -1) {
                        i2 += read;
                    } else {
                        throw new AssertionError();
                    }
                } else {
                    throw e2;
                }
            }
        }
    }

    @Override // h.e
    public int readInt() throws IOException {
        i(4L);
        return this.f12535a.readInt();
    }

    @Override // h.e
    public long readLong() throws IOException {
        i(8L);
        return this.f12535a.readLong();
    }

    @Override // h.e
    public short readShort() throws IOException {
        i(2L);
        return this.f12535a.readShort();
    }

    @Override // h.e
    public void skip(long j2) throws IOException {
        if (!this.f12537c) {
            while (j2 > 0) {
                c cVar = this.f12535a;
                if (cVar.f12468b == 0 && this.f12536b.c(cVar, 8192L) == -1) {
                    throw new EOFException();
                }
                long min = Math.min(j2, this.f12535a.A());
                this.f12535a.skip(min);
                j2 -= min;
            }
            return;
        }
        throw new IllegalStateException("closed");
    }

    public String toString() {
        return "buffer(" + this.f12536b + ")";
    }

    @Override // h.e
    public int a(q qVar) throws IOException {
        if (!this.f12537c) {
            do {
                int a2 = this.f12535a.a(qVar, true);
                if (a2 == -1) {
                    return -1;
                }
                if (a2 != -2) {
                    this.f12535a.skip(qVar.f12519a[a2].j());
                    return a2;
                }
            } while (this.f12536b.c(this.f12535a, 8192L) != -1);
            return -1;
        }
        throw new IllegalStateException("closed");
    }

    @Override // h.e
    public long b(f fVar, long j2) throws IOException {
        if (!this.f12537c) {
            while (true) {
                long b2 = this.f12535a.b(fVar, j2);
                if (b2 != -1) {
                    return b2;
                }
                c cVar = this.f12535a;
                long j3 = cVar.f12468b;
                if (this.f12536b.c(cVar, 8192L) == -1) {
                    return -1L;
                }
                j2 = Math.max(j2, j3);
            }
        } else {
            throw new IllegalStateException("closed");
        }
    }

    @Override // h.e
    public int i() throws IOException {
        i(1L);
        byte j2 = this.f12535a.j(0L);
        if ((j2 & 224) == 192) {
            i(2L);
        } else if ((j2 & 240) == 224) {
            i(3L);
        } else if ((j2 & 248) == 240) {
            i(4L);
        }
        return this.f12535a.i();
    }

    @Override // h.e
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        long j2 = i3;
        b0.a(bArr.length, i2, j2);
        c cVar = this.f12535a;
        if (cVar.f12468b == 0 && this.f12536b.c(cVar, 8192L) == -1) {
            return -1;
        }
        return this.f12535a.read(bArr, i2, (int) Math.min(j2, this.f12535a.f12468b));
    }

    @Override // h.e
    public byte[] e() throws IOException {
        this.f12535a.a(this.f12536b);
        return this.f12535a.e();
    }

    @Override // h.e
    public long h() throws IOException {
        byte j2;
        i(1L);
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            if (!g(i3)) {
                break;
            }
            j2 = this.f12535a.j(i2);
            if ((j2 < 48 || j2 > 57) && !(i2 == 0 && j2 == 45)) {
                break;
            }
            i2 = i3;
        }
        if (i2 == 0) {
            throw new NumberFormatException(String.format("Expected leading [0-9] or '-' character but was %#x", Byte.valueOf(j2)));
        }
        return this.f12535a.h();
    }

    @Override // h.e
    public String f(long j2) throws IOException {
        if (j2 >= 0) {
            long j3 = j2 == Long.MAX_VALUE ? Long.MAX_VALUE : j2 + 1;
            long a2 = a((byte) 10, 0L, j3);
            if (a2 != -1) {
                return this.f12535a.k(a2);
            }
            if (j3 < Long.MAX_VALUE && g(j3) && this.f12535a.j(j3 - 1) == 13 && g(1 + j3) && this.f12535a.j(j3) == 10) {
                return this.f12535a.k(j3);
            }
            c cVar = new c();
            c cVar2 = this.f12535a;
            cVar2.a(cVar, 0L, Math.min(32L, cVar2.A()));
            throw new EOFException("\\n not found: limit=" + Math.min(this.f12535a.A(), j2) + " content=" + cVar.j().d() + (char) 8230);
        }
        throw new IllegalArgumentException("limit < 0: " + j2);
    }

    /* compiled from: RealBufferedSource.java */
    /* loaded from: classes.dex */
    class a extends InputStream {
        a() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            t tVar = t.this;
            if (!tVar.f12537c) {
                return (int) Math.min(tVar.f12535a.f12468b, 2147483647L);
            }
            throw new IOException("closed");
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            t.this.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            t tVar = t.this;
            if (!tVar.f12537c) {
                c cVar = tVar.f12535a;
                if (cVar.f12468b == 0 && tVar.f12536b.c(cVar, 8192L) == -1) {
                    return -1;
                }
                return t.this.f12535a.readByte() & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT;
            }
            throw new IOException("closed");
        }

        public String toString() {
            return t.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i2, int i3) throws IOException {
            if (!t.this.f12537c) {
                b0.a(bArr.length, i2, i3);
                t tVar = t.this;
                c cVar = tVar.f12535a;
                if (cVar.f12468b == 0 && tVar.f12536b.c(cVar, 8192L) == -1) {
                    return -1;
                }
                return t.this.f12535a.read(bArr, i2, i3);
            }
            throw new IOException("closed");
        }
    }

    @Override // h.e
    @Nullable
    public String g() throws IOException {
        long a2 = a((byte) 10);
        if (a2 != -1) {
            return this.f12535a.k(a2);
        }
        long j2 = this.f12535a.f12468b;
        if (j2 != 0) {
            return d(j2);
        }
        return null;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        c cVar = this.f12535a;
        if (cVar.f12468b == 0 && this.f12536b.c(cVar, 8192L) == -1) {
            return -1;
        }
        return this.f12535a.read(byteBuffer);
    }

    @Override // h.e
    public void a(c cVar, long j2) throws IOException {
        try {
            i(j2);
            this.f12535a.a(cVar, j2);
        } catch (EOFException e2) {
            cVar.a((y) this.f12535a);
            throw e2;
        }
    }

    @Override // h.e
    public long c(f fVar) throws IOException {
        return b(fVar, 0L);
    }

    @Override // h.e
    public long a(x xVar) throws IOException {
        if (xVar != null) {
            long j2 = 0;
            while (this.f12536b.c(this.f12535a, 8192L) != -1) {
                long s = this.f12535a.s();
                if (s > 0) {
                    j2 += s;
                    xVar.b(this.f12535a, s);
                }
            }
            if (this.f12535a.A() <= 0) {
                return j2;
            }
            long A = j2 + this.f12535a.A();
            c cVar = this.f12535a;
            xVar.b(cVar, cVar.A());
            return A;
        }
        throw new IllegalArgumentException("sink == null");
    }

    @Override // h.e
    public String a(Charset charset) throws IOException {
        if (charset != null) {
            this.f12535a.a(this.f12536b);
            return this.f12535a.a(charset);
        }
        throw new IllegalArgumentException("charset == null");
    }

    @Override // h.e
    public String a(long j2, Charset charset) throws IOException {
        i(j2);
        if (charset != null) {
            return this.f12535a.a(j2, charset);
        }
        throw new IllegalArgumentException("charset == null");
    }

    @Override // h.e
    public long a(byte b2) throws IOException {
        return a(b2, 0L, Long.MAX_VALUE);
    }

    @Override // h.e
    public long a(byte b2, long j2) throws IOException {
        return a(b2, j2, Long.MAX_VALUE);
    }

    @Override // h.e
    public long a(byte b2, long j2, long j3) throws IOException {
        if (this.f12537c) {
            throw new IllegalStateException("closed");
        } else if (j2 < 0 || j3 < j2) {
            throw new IllegalArgumentException(String.format("fromIndex=%s toIndex=%s", Long.valueOf(j2), Long.valueOf(j3)));
        } else {
            while (j2 < j3) {
                long a2 = this.f12535a.a(b2, j2, j3);
                if (a2 == -1) {
                    c cVar = this.f12535a;
                    long j4 = cVar.f12468b;
                    if (j4 >= j3 || this.f12536b.c(cVar, 8192L) == -1) {
                        break;
                    }
                    j2 = Math.max(j2, j4);
                } else {
                    return a2;
                }
            }
            return -1L;
        }
    }

    @Override // h.e
    public long a(f fVar, long j2) throws IOException {
        if (!this.f12537c) {
            while (true) {
                long a2 = this.f12535a.a(fVar, j2);
                if (a2 != -1) {
                    return a2;
                }
                c cVar = this.f12535a;
                long j3 = cVar.f12468b;
                if (this.f12536b.c(cVar, 8192L) == -1) {
                    return -1L;
                }
                j2 = Math.max(j2, (j3 - fVar.j()) + 1);
            }
        } else {
            throw new IllegalStateException("closed");
        }
    }

    @Override // h.e
    public boolean a(long j2, f fVar) throws IOException {
        return a(j2, fVar, 0, fVar.j());
    }

    @Override // h.e
    public boolean a(long j2, f fVar, int i2, int i3) throws IOException {
        if (this.f12537c) {
            throw new IllegalStateException("closed");
        } else if (j2 < 0 || i2 < 0 || i3 < 0 || fVar.j() - i2 < i3) {
            return false;
        } else {
            for (int i4 = 0; i4 < i3; i4++) {
                long j3 = i4 + j2;
                if (!(g(1 + j3) && this.f12535a.j(j3) == fVar.a(i2 + i4))) {
                    return false;
                }
            }
            return true;
        }
    }
}
