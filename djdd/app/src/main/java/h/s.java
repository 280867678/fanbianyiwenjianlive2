package h;

import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RealBufferedSink.java */
/* loaded from: classes.dex */
public final class s implements d {

    /* renamed from: a  reason: collision with root package name */
    public final c f12531a = new c();

    /* renamed from: b  reason: collision with root package name */
    public final x f12532b;

    /* renamed from: c  reason: collision with root package name */
    boolean f12533c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public s(x xVar) {
        if (xVar != null) {
            this.f12532b = xVar;
            return;
        }
        throw new NullPointerException("sink == null");
    }

    @Override // h.x
    public z U() {
        return this.f12532b.U();
    }

    @Override // h.d
    public c a() {
        return this.f12531a;
    }

    @Override // h.x
    public void b(c cVar, long j2) throws IOException {
        if (!this.f12533c) {
            this.f12531a.b(cVar, j2);
            c();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // h.d
    public d c(int i2) throws IOException {
        if (!this.f12533c) {
            this.f12531a.c(i2);
            return c();
        }
        throw new IllegalStateException("closed");
    }

    @Override // h.x, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f12533c) {
            Throwable th = null;
            try {
                if (this.f12531a.f12468b > 0) {
                    this.f12532b.b(this.f12531a, this.f12531a.f12468b);
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.f12532b.close();
            } catch (Throwable th3) {
                th = th3;
                if (th == null) {
                }
            }
            this.f12533c = true;
            if (th != null) {
                b0.a(th);
            }
        }
    }

    @Override // h.d
    public OutputStream d() {
        return new a();
    }

    @Override // h.d, h.x, java.io.Flushable
    public void flush() throws IOException {
        if (!this.f12533c) {
            c cVar = this.f12531a;
            long j2 = cVar.f12468b;
            if (j2 > 0) {
                this.f12532b.b(cVar, j2);
            }
            this.f12532b.flush();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f12533c;
    }

    public String toString() {
        return "buffer(" + this.f12532b + ")";
    }

    @Override // h.d
    public d write(byte[] bArr) throws IOException {
        if (!this.f12533c) {
            this.f12531a.write(bArr);
            return c();
        }
        throw new IllegalStateException("closed");
    }

    @Override // h.d
    public d writeByte(int i2) throws IOException {
        if (!this.f12533c) {
            this.f12531a.writeByte(i2);
            return c();
        }
        throw new IllegalStateException("closed");
    }

    @Override // h.d
    public d writeInt(int i2) throws IOException {
        if (!this.f12533c) {
            this.f12531a.writeInt(i2);
            return c();
        }
        throw new IllegalStateException("closed");
    }

    @Override // h.d
    public d writeLong(long j2) throws IOException {
        if (!this.f12533c) {
            this.f12531a.writeLong(j2);
            return c();
        }
        throw new IllegalStateException("closed");
    }

    @Override // h.d
    public d writeShort(int i2) throws IOException {
        if (!this.f12533c) {
            this.f12531a.writeShort(i2);
            return c();
        }
        throw new IllegalStateException("closed");
    }

    @Override // h.d
    public d a(f fVar) throws IOException {
        if (!this.f12533c) {
            this.f12531a.a(fVar);
            return c();
        }
        throw new IllegalStateException("closed");
    }

    /* compiled from: RealBufferedSink.java */
    /* loaded from: classes.dex */
    class a extends OutputStream {
        a() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            s.this.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            s sVar = s.this;
            if (!sVar.f12533c) {
                sVar.flush();
            }
        }

        public String toString() {
            return s.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i2) throws IOException {
            s sVar = s.this;
            if (!sVar.f12533c) {
                sVar.f12531a.writeByte((int) ((byte) i2));
                s.this.c();
                return;
            }
            throw new IOException("closed");
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i2, int i3) throws IOException {
            s sVar = s.this;
            if (!sVar.f12533c) {
                sVar.f12531a.write(bArr, i2, i3);
                s.this.c();
                return;
            }
            throw new IOException("closed");
        }
    }

    @Override // h.d
    public d b(int i2) throws IOException {
        if (!this.f12533c) {
            this.f12531a.b(i2);
            return c();
        }
        throw new IllegalStateException("closed");
    }

    @Override // h.d
    public d c(long j2) throws IOException {
        if (!this.f12533c) {
            this.f12531a.c(j2);
            return c();
        }
        throw new IllegalStateException("closed");
    }

    @Override // h.d
    public d write(byte[] bArr, int i2, int i3) throws IOException {
        if (!this.f12533c) {
            this.f12531a.write(bArr, i2, i3);
            return c();
        }
        throw new IllegalStateException("closed");
    }

    @Override // h.d
    public d a(String str) throws IOException {
        if (!this.f12533c) {
            this.f12531a.a(str);
            return c();
        }
        throw new IllegalStateException("closed");
    }

    @Override // h.d
    public d b(long j2) throws IOException {
        if (!this.f12533c) {
            this.f12531a.b(j2);
            return c();
        }
        throw new IllegalStateException("closed");
    }

    @Override // h.d
    public d c() throws IOException {
        if (!this.f12533c) {
            long s = this.f12531a.s();
            if (s > 0) {
                this.f12532b.b(this.f12531a, s);
            }
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (!this.f12533c) {
            int write = this.f12531a.write(byteBuffer);
            c();
            return write;
        }
        throw new IllegalStateException("closed");
    }

    @Override // h.d
    public d a(String str, int i2, int i3) throws IOException {
        if (!this.f12533c) {
            this.f12531a.a(str, i2, i3);
            return c();
        }
        throw new IllegalStateException("closed");
    }

    @Override // h.d
    public d b() throws IOException {
        if (!this.f12533c) {
            long A = this.f12531a.A();
            if (A > 0) {
                this.f12532b.b(this.f12531a, A);
            }
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // h.d
    public d a(int i2) throws IOException {
        if (!this.f12533c) {
            this.f12531a.a(i2);
            return c();
        }
        throw new IllegalStateException("closed");
    }

    @Override // h.d
    public d a(String str, Charset charset) throws IOException {
        if (!this.f12533c) {
            this.f12531a.a(str, charset);
            return c();
        }
        throw new IllegalStateException("closed");
    }

    @Override // h.d
    public d a(String str, int i2, int i3, Charset charset) throws IOException {
        if (!this.f12533c) {
            this.f12531a.a(str, i2, i3, charset);
            return c();
        }
        throw new IllegalStateException("closed");
    }

    @Override // h.d
    public long a(y yVar) throws IOException {
        if (yVar != null) {
            long j2 = 0;
            while (true) {
                long c2 = yVar.c(this.f12531a, 8192L);
                if (c2 == -1) {
                    return j2;
                }
                j2 += c2;
                c();
            }
        } else {
            throw new IllegalArgumentException("source == null");
        }
    }

    @Override // h.d
    public d a(y yVar, long j2) throws IOException {
        while (j2 > 0) {
            long c2 = yVar.c(this.f12531a, j2);
            if (c2 != -1) {
                j2 -= c2;
                c();
            } else {
                throw new EOFException();
            }
        }
        return this;
    }

    @Override // h.d
    public d a(long j2) throws IOException {
        if (!this.f12533c) {
            this.f12531a.a(j2);
            return c();
        }
        throw new IllegalStateException("closed");
    }
}
