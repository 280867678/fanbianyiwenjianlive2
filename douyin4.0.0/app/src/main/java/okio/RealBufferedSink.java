package okio;

import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: okio.r */
/* loaded from: classes2.dex */
public final class RealBufferedSink implements BufferedSink {

    /* renamed from: a */
    public final C7593c f37503a = new C7593c();

    /* renamed from: b */
    public final Sink f37504b;

    /* renamed from: c */
    boolean f37505c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RealBufferedSink(Sink wVar) {
        if (wVar != null) {
            this.f37504b = wVar;
            return;
        }
        throw new NullPointerException("sink == null");
    }

    @Override // okio.BufferedSink, okio.BufferedSource
    /* renamed from: c */
    public C7593c mo653c() {
        return this.f37503a;
    }

    @Override // okio.Sink
    /* renamed from: a_ */
    public void mo615a_(C7593c cVar, long j) throws IOException {
        if (!this.f37505c) {
            this.f37503a.mo615a_(cVar, j);
            mo693I();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: g */
    public BufferedSink mo682g(ByteString byteString) throws IOException {
        if (!this.f37505c) {
            this.f37503a.mo682g(byteString);
            return mo693I();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: b */
    public BufferedSink mo690b(String str) throws IOException {
        if (!this.f37505c) {
            this.f37503a.mo690b(str);
            return mo693I();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: b */
    public BufferedSink mo689b(String str, int i, int i2) throws IOException {
        if (!this.f37505c) {
            this.f37503a.mo689b(str, i, i2);
            return mo693I();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: n */
    public BufferedSink mo676n(int i) throws IOException {
        if (!this.f37505c) {
            this.f37503a.mo676n(i);
            return mo693I();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: b */
    public BufferedSink mo687b(String str, Charset charset) throws IOException {
        if (!this.f37505c) {
            this.f37503a.mo687b(str, charset);
            return mo693I();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: b */
    public BufferedSink mo688b(String str, int i, int i2, Charset charset) throws IOException {
        if (!this.f37505c) {
            this.f37503a.mo688b(str, i, i2, charset);
            return mo693I();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: d */
    public BufferedSink mo684d(byte[] bArr) throws IOException {
        if (!this.f37505c) {
            this.f37503a.mo684d(bArr);
            return mo693I();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: c */
    public BufferedSink mo686c(byte[] bArr, int i, int i2) throws IOException {
        if (!this.f37505c) {
            this.f37503a.mo686c(bArr, i, i2);
            return mo693I();
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (!this.f37505c) {
            int write = this.f37503a.write(byteBuffer);
            mo693I();
            return write;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: a */
    public long mo692a(AbstractC7607x xVar) throws IOException {
        if (xVar != null) {
            long j = 0;
            while (true) {
                long a = xVar.mo613a(this.f37503a, 8192L);
                if (a == -1) {
                    return j;
                }
                j += a;
                mo693I();
            }
        } else {
            throw new IllegalArgumentException("source == null");
        }
    }

    @Override // okio.BufferedSink
    /* renamed from: a */
    public BufferedSink mo691a(AbstractC7607x xVar, long j) throws IOException {
        while (j > 0) {
            long a = xVar.mo613a(this.f37503a, j);
            if (a != -1) {
                j -= a;
                mo693I();
            } else {
                throw new EOFException();
            }
        }
        return this;
    }

    @Override // okio.BufferedSink
    /* renamed from: m */
    public BufferedSink mo677m(int i) throws IOException {
        if (!this.f37505c) {
            this.f37503a.mo677m(i);
            return mo693I();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: l */
    public BufferedSink mo678l(int i) throws IOException {
        if (!this.f37505c) {
            this.f37503a.mo678l(i);
            return mo693I();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: k */
    public BufferedSink mo679k(int i) throws IOException {
        if (!this.f37505c) {
            this.f37503a.mo679k(i);
            return mo693I();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: j */
    public BufferedSink mo680j(int i) throws IOException {
        if (!this.f37505c) {
            this.f37503a.mo680j(i);
            return mo693I();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: i */
    public BufferedSink mo681i(int i) throws IOException {
        if (!this.f37505c) {
            this.f37503a.mo681i(i);
            return mo693I();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: q */
    public BufferedSink mo672q(long j) throws IOException {
        if (!this.f37505c) {
            this.f37503a.mo672q(j);
            return mo693I();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: p */
    public BufferedSink mo673p(long j) throws IOException {
        if (!this.f37505c) {
            this.f37503a.mo673p(j);
            return mo693I();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: o */
    public BufferedSink mo674o(long j) throws IOException {
        if (!this.f37505c) {
            this.f37503a.mo674o(j);
            return mo693I();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: n */
    public BufferedSink mo675n(long j) throws IOException {
        if (!this.f37505c) {
            this.f37503a.mo675n(j);
            return mo693I();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: I */
    public BufferedSink mo693I() throws IOException {
        if (!this.f37505c) {
            long i = this.f37503a.m758i();
            if (i > 0) {
                this.f37504b.mo615a_(this.f37503a, i);
            }
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: f */
    public BufferedSink mo683f() throws IOException {
        if (!this.f37505c) {
            long b = this.f37503a.m777b();
            if (b > 0) {
                this.f37504b.mo615a_(this.f37503a, b);
            }
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: d */
    public OutputStream mo685d() {
        return new OutputStream() { // from class: okio.r.1
            @Override // java.io.OutputStream
            public void write(int i) throws IOException {
                if (!RealBufferedSink.this.f37505c) {
                    RealBufferedSink.this.f37503a.mo677m((int) ((byte) i));
                    RealBufferedSink.this.mo693I();
                    return;
                }
                throw new IOException("closed");
            }

            @Override // java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) throws IOException {
                if (!RealBufferedSink.this.f37505c) {
                    RealBufferedSink.this.f37503a.mo686c(bArr, i, i2);
                    RealBufferedSink.this.mo693I();
                    return;
                }
                throw new IOException("closed");
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public void flush() throws IOException {
                if (!RealBufferedSink.this.f37505c) {
                    RealBufferedSink.this.flush();
                }
            }

            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                RealBufferedSink.this.close();
            }

            public String toString() {
                return RealBufferedSink.this + ".outputStream()";
            }
        };
    }

    @Override // okio.BufferedSink, okio.Sink, java.io.Flushable
    public void flush() throws IOException {
        if (!this.f37505c) {
            if (this.f37503a.f37443c > 0) {
                Sink wVar = this.f37504b;
                C7593c cVar = this.f37503a;
                wVar.mo615a_(cVar, cVar.f37443c);
            }
            this.f37504b.flush();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f37505c;
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable, okio.Sink
    public void close() throws IOException {
        if (!this.f37505c) {
            Throwable th = null;
            try {
                if (this.f37503a.f37443c > 0) {
                    this.f37504b.mo615a_(this.f37503a, this.f37503a.f37443c);
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.f37504b.close();
            } catch (Throwable th3) {
                th = th3;
                if (th == null) {
                }
            }
            this.f37505c = true;
            if (th != null) {
                C7591aa.m810a(th);
            }
        }
    }

    @Override // okio.Sink
    /* renamed from: a */
    public C7608y mo616a() {
        return this.f37504b.mo616a();
    }

    public String toString() {
        return "buffer(" + this.f37504b + ")";
    }
}
