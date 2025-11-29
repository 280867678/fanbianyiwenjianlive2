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
    public final C6525c f33985a = new C6525c();

    /* renamed from: b */
    public final Sink f33986b;

    /* renamed from: c */
    boolean f33987c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RealBufferedSink(Sink wVar) {
        if (wVar != null) {
            this.f33986b = wVar;
            return;
        }
        throw new NullPointerException("sink == null");
    }

    @Override // okio.BufferedSink, okio.BufferedSource
    /* renamed from: c */
    public C6525c mo653c() {
        return this.f33985a;
    }

    @Override // okio.Sink
    /* renamed from: a_ */
    public void mo615a_(C6525c cVar, long j) throws IOException {
        if (!this.f33987c) {
            this.f33985a.mo615a_(cVar, j);
            mo693I();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: g */
    public BufferedSink mo682g(ByteString byteString) throws IOException {
        if (!this.f33987c) {
            this.f33985a.mo682g(byteString);
            return mo693I();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: b */
    public BufferedSink mo690b(String str) throws IOException {
        if (!this.f33987c) {
            this.f33985a.mo690b(str);
            return mo693I();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: b */
    public BufferedSink mo689b(String str, int i, int i2) throws IOException {
        if (!this.f33987c) {
            this.f33985a.mo689b(str, i, i2);
            return mo693I();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: n */
    public BufferedSink mo676n(int i) throws IOException {
        if (!this.f33987c) {
            this.f33985a.mo676n(i);
            return mo693I();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: b */
    public BufferedSink mo687b(String str, Charset charset) throws IOException {
        if (!this.f33987c) {
            this.f33985a.mo687b(str, charset);
            return mo693I();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: b */
    public BufferedSink mo688b(String str, int i, int i2, Charset charset) throws IOException {
        if (!this.f33987c) {
            this.f33985a.mo688b(str, i, i2, charset);
            return mo693I();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: d */
    public BufferedSink mo684d(byte[] bArr) throws IOException {
        if (!this.f33987c) {
            this.f33985a.mo684d(bArr);
            return mo693I();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: c */
    public BufferedSink mo686c(byte[] bArr, int i, int i2) throws IOException {
        if (!this.f33987c) {
            this.f33985a.mo686c(bArr, i, i2);
            return mo693I();
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (!this.f33987c) {
            int write = this.f33985a.write(byteBuffer);
            mo693I();
            return write;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: a */
    public long mo692a(AbstractC6539x xVar) throws IOException {
        if (xVar != null) {
            long j = 0;
            while (true) {
                long a = xVar.mo613a(this.f33985a, 8192L);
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
    public BufferedSink mo691a(AbstractC6539x xVar, long j) throws IOException {
        while (j > 0) {
            long a = xVar.mo613a(this.f33985a, j);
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
        if (!this.f33987c) {
            this.f33985a.mo677m(i);
            return mo693I();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: l */
    public BufferedSink mo678l(int i) throws IOException {
        if (!this.f33987c) {
            this.f33985a.mo678l(i);
            return mo693I();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: k */
    public BufferedSink mo679k(int i) throws IOException {
        if (!this.f33987c) {
            this.f33985a.mo679k(i);
            return mo693I();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: j */
    public BufferedSink mo680j(int i) throws IOException {
        if (!this.f33987c) {
            this.f33985a.mo680j(i);
            return mo693I();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: i */
    public BufferedSink mo681i(int i) throws IOException {
        if (!this.f33987c) {
            this.f33985a.mo681i(i);
            return mo693I();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: q */
    public BufferedSink mo672q(long j) throws IOException {
        if (!this.f33987c) {
            this.f33985a.mo672q(j);
            return mo693I();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: p */
    public BufferedSink mo673p(long j) throws IOException {
        if (!this.f33987c) {
            this.f33985a.mo673p(j);
            return mo693I();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: o */
    public BufferedSink mo674o(long j) throws IOException {
        if (!this.f33987c) {
            this.f33985a.mo674o(j);
            return mo693I();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: n */
    public BufferedSink mo675n(long j) throws IOException {
        if (!this.f33987c) {
            this.f33985a.mo675n(j);
            return mo693I();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: I */
    public BufferedSink mo693I() throws IOException {
        if (!this.f33987c) {
            long i = this.f33985a.m758i();
            if (i > 0) {
                this.f33986b.mo615a_(this.f33985a, i);
            }
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: f */
    public BufferedSink mo683f() throws IOException {
        if (!this.f33987c) {
            long b = this.f33985a.m777b();
            if (b > 0) {
                this.f33986b.mo615a_(this.f33985a, b);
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
                if (!RealBufferedSink.this.f33987c) {
                    RealBufferedSink.this.f33985a.mo677m((int) ((byte) i));
                    RealBufferedSink.this.mo693I();
                    return;
                }
                throw new IOException("closed");
            }

            @Override // java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) throws IOException {
                if (!RealBufferedSink.this.f33987c) {
                    RealBufferedSink.this.f33985a.mo686c(bArr, i, i2);
                    RealBufferedSink.this.mo693I();
                    return;
                }
                throw new IOException("closed");
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public void flush() throws IOException {
                if (!RealBufferedSink.this.f33987c) {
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
        if (!this.f33987c) {
            if (this.f33985a.f33925c > 0) {
                Sink wVar = this.f33986b;
                C6525c cVar = this.f33985a;
                wVar.mo615a_(cVar, cVar.f33925c);
            }
            this.f33986b.flush();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f33987c;
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable, okio.Sink
    public void close() throws IOException {
        if (!this.f33987c) {
            Throwable th = null;
            try {
                if (this.f33985a.f33925c > 0) {
                    this.f33986b.mo615a_(this.f33985a, this.f33985a.f33925c);
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.f33986b.close();
            } catch (Throwable th3) {
                th = th3;
                if (th == null) {
                }
            }
            this.f33987c = true;
            if (th != null) {
                C6523aa.m810a(th);
            }
        }
    }

    @Override // okio.Sink
    /* renamed from: a */
    public C6540y mo616a() {
        return this.f33986b.mo616a();
    }

    public String toString() {
        return "buffer(" + this.f33986b + ")";
    }
}
