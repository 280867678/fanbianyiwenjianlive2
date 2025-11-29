package okio;

import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: okio.r */
/* loaded from: classes.dex */
public final class C20197r implements AbstractC20177d {

    /* renamed from: a */
    public final C20173c f62452a = new C20173c();

    /* renamed from: b */
    public final AbstractC20203v f62453b;

    /* renamed from: c */
    boolean f62454c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20197r(AbstractC20203v vVar) {
        if (vVar != null) {
            this.f62453b = vVar;
            return;
        }
        throw new NullPointerException("sink == null");
    }

    @Override // okio.AbstractC20177d, okio.AbstractC20178e
    /* renamed from: b */
    public C20173c mo7351b() {
        return this.f62452a;
    }

    @Override // okio.AbstractC20203v
    public void write(C20173c cVar, long j) throws IOException {
        if (!this.f62454c) {
            this.f62452a.write(cVar, j);
            mo7387H();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.AbstractC20177d
    /* renamed from: g */
    public AbstractC20177d mo7376g(ByteString byteString) throws IOException {
        if (!this.f62454c) {
            this.f62452a.mo7376g(byteString);
            return mo7387H();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.AbstractC20177d
    /* renamed from: b */
    public AbstractC20177d mo7384b(String str) throws IOException {
        if (!this.f62454c) {
            this.f62452a.mo7384b(str);
            return mo7387H();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.AbstractC20177d
    /* renamed from: b */
    public AbstractC20177d mo7383b(String str, int i, int i2) throws IOException {
        if (!this.f62454c) {
            this.f62452a.mo7383b(str, i, i2);
            return mo7387H();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.AbstractC20177d
    /* renamed from: n */
    public AbstractC20177d mo7370n(int i) throws IOException {
        if (!this.f62454c) {
            this.f62452a.mo7370n(i);
            return mo7387H();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.AbstractC20177d
    /* renamed from: b */
    public AbstractC20177d mo7381b(String str, Charset charset) throws IOException {
        if (!this.f62454c) {
            this.f62452a.mo7381b(str, charset);
            return mo7387H();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.AbstractC20177d
    /* renamed from: b */
    public AbstractC20177d mo7382b(String str, int i, int i2, Charset charset) throws IOException {
        if (!this.f62454c) {
            this.f62452a.mo7382b(str, i, i2, charset);
            return mo7387H();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.AbstractC20177d
    /* renamed from: d */
    public AbstractC20177d mo7378d(byte[] bArr) throws IOException {
        if (!this.f62454c) {
            this.f62452a.mo7378d(bArr);
            return mo7387H();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.AbstractC20177d
    /* renamed from: c */
    public AbstractC20177d mo7379c(byte[] bArr, int i, int i2) throws IOException {
        if (!this.f62454c) {
            this.f62452a.mo7379c(bArr, i, i2);
            return mo7387H();
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (!this.f62454c) {
            int write = this.f62452a.write(byteBuffer);
            mo7387H();
            return write;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.AbstractC20177d
    /* renamed from: a */
    public long mo7386a(AbstractC20204w wVar) throws IOException {
        if (wVar != null) {
            long j = 0;
            while (true) {
                long b = wVar.mo345b(this.f62452a, 8192L);
                if (b == -1) {
                    return j;
                }
                j += b;
                mo7387H();
            }
        } else {
            throw new IllegalArgumentException("source == null");
        }
    }

    @Override // okio.AbstractC20177d
    /* renamed from: a */
    public AbstractC20177d mo7385a(AbstractC20204w wVar, long j) throws IOException {
        while (j > 0) {
            long b = wVar.mo345b(this.f62452a, j);
            if (b != -1) {
                j -= b;
                mo7387H();
            } else {
                throw new EOFException();
            }
        }
        return this;
    }

    @Override // okio.AbstractC20177d
    /* renamed from: m */
    public AbstractC20177d mo7371m(int i) throws IOException {
        if (!this.f62454c) {
            this.f62452a.mo7371m(i);
            return mo7387H();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.AbstractC20177d
    /* renamed from: l */
    public AbstractC20177d mo7372l(int i) throws IOException {
        if (!this.f62454c) {
            this.f62452a.mo7372l(i);
            return mo7387H();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.AbstractC20177d
    /* renamed from: k */
    public AbstractC20177d mo7373k(int i) throws IOException {
        if (!this.f62454c) {
            this.f62452a.mo7373k(i);
            return mo7387H();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.AbstractC20177d
    /* renamed from: j */
    public AbstractC20177d mo7374j(int i) throws IOException {
        if (!this.f62454c) {
            this.f62452a.mo7374j(i);
            return mo7387H();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.AbstractC20177d
    /* renamed from: i */
    public AbstractC20177d mo7375i(int i) throws IOException {
        if (!this.f62454c) {
            this.f62452a.mo7375i(i);
            return mo7387H();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.AbstractC20177d
    /* renamed from: q */
    public AbstractC20177d mo7366q(long j) throws IOException {
        if (!this.f62454c) {
            this.f62452a.mo7366q(j);
            return mo7387H();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.AbstractC20177d
    /* renamed from: p */
    public AbstractC20177d mo7367p(long j) throws IOException {
        if (!this.f62454c) {
            this.f62452a.mo7367p(j);
            return mo7387H();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.AbstractC20177d
    /* renamed from: o */
    public AbstractC20177d mo7368o(long j) throws IOException {
        if (!this.f62454c) {
            this.f62452a.mo7368o(j);
            return mo7387H();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.AbstractC20177d
    /* renamed from: n */
    public AbstractC20177d mo7369n(long j) throws IOException {
        if (!this.f62454c) {
            this.f62452a.mo7369n(j);
            return mo7387H();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.AbstractC20177d
    /* renamed from: H */
    public AbstractC20177d mo7387H() throws IOException {
        if (!this.f62454c) {
            long h = this.f62452a.m7453h();
            if (h > 0) {
                this.f62453b.write(this.f62452a, h);
            }
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.AbstractC20177d
    /* renamed from: e */
    public AbstractC20177d mo7377e() throws IOException {
        if (!this.f62454c) {
            long a = this.f62452a.m7488a();
            if (a > 0) {
                this.f62453b.write(this.f62452a, a);
            }
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.AbstractC20177d
    /* renamed from: c */
    public OutputStream mo7380c() {
        return new OutputStream() { // from class: okio.r.1
            @Override // java.io.OutputStream
            public void write(int i) throws IOException {
                if (!C20197r.this.f62454c) {
                    C20197r.this.f62452a.mo7371m((int) ((byte) i));
                    C20197r.this.mo7387H();
                    return;
                }
                throw new IOException("closed");
            }

            @Override // java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) throws IOException {
                if (!C20197r.this.f62454c) {
                    C20197r.this.f62452a.mo7379c(bArr, i, i2);
                    C20197r.this.mo7387H();
                    return;
                }
                throw new IOException("closed");
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public void flush() throws IOException {
                if (!C20197r.this.f62454c) {
                    C20197r.this.flush();
                }
            }

            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                C20197r.this.close();
            }

            public String toString() {
                return C20197r.this + ".outputStream()";
            }
        };
    }

    @Override // okio.AbstractC20177d, okio.AbstractC20203v, java.io.Flushable
    public void flush() throws IOException {
        if (!this.f62454c) {
            if (this.f62452a.f62393c > 0) {
                AbstractC20203v vVar = this.f62453b;
                C20173c cVar = this.f62452a;
                vVar.write(cVar, cVar.f62393c);
            }
            this.f62453b.flush();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f62454c;
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable, okio.AbstractC20203v
    public void close() throws IOException {
        if (!this.f62454c) {
            Throwable th = null;
            try {
                if (this.f62452a.f62393c > 0) {
                    this.f62453b.write(this.f62452a, this.f62452a.f62393c);
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.f62453b.close();
            } catch (Throwable th3) {
                th = th3;
                if (th == null) {
                }
            }
            this.f62454c = true;
            if (th != null) {
                C20208z.m7299a(th);
            }
        }
    }

    @Override // okio.AbstractC20203v
    public C20205x timeout() {
        return this.f62453b.timeout();
    }

    public String toString() {
        return "buffer(" + this.f62453b + ")";
    }
}
