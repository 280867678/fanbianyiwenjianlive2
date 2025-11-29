package okio;

import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RealBufferedSink.java */
/* loaded from: classes2.dex */
public final class r implements d {
    public final c o0 = new c();
    public final w p0;
    boolean q0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r(w wVar) {
        if (wVar != null) {
            this.p0 = wVar;
            return;
        }
        throw new NullPointerException("sink == null");
    }

    @Override // okio.d
    public d a(ByteString byteString) throws IOException {
        if (!this.q0) {
            this.o0.a(byteString);
            return e();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.w
    public void b(c cVar, long j) throws IOException {
        if (!this.q0) {
            this.o0.b(cVar, j);
            e();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.d
    public c c() {
        return this.o0;
    }

    @Override // okio.w, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.q0) {
            Throwable th = null;
            try {
                if (this.o0.p0 > 0) {
                    this.p0.b(this.o0, this.o0.p0);
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.p0.close();
            } catch (Throwable th3) {
                th = th3;
                if (th == null) {
                }
            }
            this.q0 = true;
            if (th != null) {
                a0.a(th);
            }
        }
    }

    @Override // okio.d
    public d d() throws IOException {
        if (!this.q0) {
            long H = this.o0.H();
            if (H > 0) {
                this.p0.b(this.o0, H);
            }
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.d
    public d e() throws IOException {
        if (!this.q0) {
            long z = this.o0.z();
            if (z > 0) {
                this.p0.b(this.o0, z);
            }
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.d
    public OutputStream f() {
        return new a();
    }

    @Override // okio.d, okio.w, java.io.Flushable
    public void flush() throws IOException {
        if (!this.q0) {
            c cVar = this.o0;
            long j = cVar.p0;
            if (j > 0) {
                this.p0.b(cVar, j);
            }
            this.p0.flush();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.q0;
    }

    public String toString() {
        return "buffer(" + this.p0 + ")";
    }

    @Override // okio.d
    public d write(byte[] bArr) throws IOException {
        if (!this.q0) {
            this.o0.write(bArr);
            return e();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.d
    public d writeByte(int i) throws IOException {
        if (!this.q0) {
            this.o0.writeByte(i);
            return e();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.d
    public d writeInt(int i) throws IOException {
        if (!this.q0) {
            this.o0.writeInt(i);
            return e();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.d
    public d writeLong(long j) throws IOException {
        if (!this.q0) {
            this.o0.writeLong(j);
            return e();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.d
    public d writeShort(int i) throws IOException {
        if (!this.q0) {
            this.o0.writeShort(i);
            return e();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.d
    public d c(int i) throws IOException {
        if (!this.q0) {
            this.o0.c(i);
            return e();
        }
        throw new IllegalStateException("closed");
    }

    /* compiled from: RealBufferedSink.java */
    /* loaded from: classes2.dex */
    class a extends OutputStream {
        a() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            r.this.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            r rVar = r.this;
            if (!rVar.q0) {
                rVar.flush();
            }
        }

        public String toString() {
            return r.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
            r rVar = r.this;
            if (!rVar.q0) {
                rVar.o0.writeByte((int) ((byte) i));
                r.this.e();
                return;
            }
            throw new IOException("closed");
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            r rVar = r.this;
            if (!rVar.q0) {
                rVar.o0.write(bArr, i, i2);
                r.this.e();
                return;
            }
            throw new IOException("closed");
        }
    }

    @Override // okio.d
    public d a(String str) throws IOException {
        if (!this.q0) {
            this.o0.a(str);
            return e();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.d
    public d b(int i) throws IOException {
        if (!this.q0) {
            this.o0.b(i);
            return e();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.d
    public d write(byte[] bArr, int i, int i2) throws IOException {
        if (!this.q0) {
            this.o0.write(bArr, i, i2);
            return e();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.d
    public d c(long j) throws IOException {
        if (!this.q0) {
            this.o0.c(j);
            return e();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.d
    public d a(String str, int i, int i2) throws IOException {
        if (!this.q0) {
            this.o0.a(str, i, i2);
            return e();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.d
    public d b(long j) throws IOException {
        if (!this.q0) {
            this.o0.b(j);
            return e();
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (!this.q0) {
            int write = this.o0.write(byteBuffer);
            e();
            return write;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.d
    public d a(int i) throws IOException {
        if (!this.q0) {
            this.o0.a(i);
            return e();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.d
    public d a(String str, Charset charset) throws IOException {
        if (!this.q0) {
            this.o0.a(str, charset);
            return e();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.d
    public d a(String str, int i, int i2, Charset charset) throws IOException {
        if (!this.q0) {
            this.o0.a(str, i, i2, charset);
            return e();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.d
    public long a(x xVar) throws IOException {
        if (xVar != null) {
            long j = 0;
            while (true) {
                long c2 = xVar.c(this.o0, 8192L);
                if (c2 == -1) {
                    return j;
                }
                j += c2;
                e();
            }
        } else {
            throw new IllegalArgumentException("source == null");
        }
    }

    @Override // okio.d
    public d a(x xVar, long j) throws IOException {
        while (j > 0) {
            long c2 = xVar.c(this.o0, j);
            if (c2 != -1) {
                j -= c2;
                e();
            } else {
                throw new EOFException();
            }
        }
        return this;
    }

    @Override // okio.d
    public d a(long j) throws IOException {
        if (!this.q0) {
            this.o0.a(j);
            return e();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.w
    public y a() {
        return this.p0.a();
    }
}
