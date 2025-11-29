package p462d;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: d.m */
/* loaded from: classes2.dex */
public final class RealBufferedSink implements BufferedSink {

    /* renamed from: a */
    public final Buffer f26251a = new Buffer();

    /* renamed from: b */
    public final Sink f26252b;

    /* renamed from: c */
    boolean f26253c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RealBufferedSink(Sink rVar) {
        if (rVar != null) {
            this.f26252b = rVar;
            return;
        }
        throw new NullPointerException("sink == null");
    }

    @Override // p462d.BufferedSink, p462d.BufferedSource
    /* renamed from: b */
    public Buffer mo224b() {
        return this.f26251a;
    }

    @Override // p462d.Sink
    public void write(Buffer cVar, long j) throws IOException {
        if (!this.f26253c) {
            this.f26251a.write(cVar, j);
            mo233x();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // p462d.BufferedSink
    /* renamed from: b */
    public BufferedSink mo244b(ByteString fVar) throws IOException {
        if (!this.f26253c) {
            this.f26251a.mo244b(fVar);
            return mo233x();
        }
        throw new IllegalStateException("closed");
    }

    @Override // p462d.BufferedSink
    /* renamed from: b */
    public BufferedSink mo243b(String str) throws IOException {
        if (!this.f26253c) {
            this.f26251a.mo243b(str);
            return mo233x();
        }
        throw new IllegalStateException("closed");
    }

    @Override // p462d.BufferedSink
    /* renamed from: c */
    public BufferedSink mo242c(byte[] bArr) throws IOException {
        if (!this.f26253c) {
            this.f26251a.mo242c(bArr);
            return mo233x();
        }
        throw new IllegalStateException("closed");
    }

    @Override // p462d.BufferedSink
    /* renamed from: c */
    public BufferedSink mo241c(byte[] bArr, int i, int i2) throws IOException {
        if (!this.f26253c) {
            this.f26251a.mo241c(bArr, i, i2);
            return mo233x();
        }
        throw new IllegalStateException("closed");
    }

    @Override // p462d.BufferedSink
    /* renamed from: a */
    public long mo246a(Source sVar) throws IOException {
        if (sVar != null) {
            long j = 0;
            while (true) {
                long a = sVar.mo184a(this.f26251a, 8192L);
                if (a == -1) {
                    return j;
                }
                j += a;
                mo233x();
            }
        } else {
            throw new IllegalArgumentException("source == null");
        }
    }

    @Override // p462d.BufferedSink
    /* renamed from: a */
    public BufferedSink mo245a(Source sVar, long j) throws IOException {
        while (j > 0) {
            long a = sVar.mo184a(this.f26251a, j);
            if (a != -1) {
                j -= a;
                mo233x();
            } else {
                throw new EOFException();
            }
        }
        return this;
    }

    @Override // p462d.BufferedSink
    /* renamed from: k */
    public BufferedSink mo237k(int i) throws IOException {
        if (!this.f26253c) {
            this.f26251a.mo237k(i);
            return mo233x();
        }
        throw new IllegalStateException("closed");
    }

    @Override // p462d.BufferedSink
    /* renamed from: j */
    public BufferedSink mo238j(int i) throws IOException {
        if (!this.f26253c) {
            this.f26251a.mo238j(i);
            return mo233x();
        }
        throw new IllegalStateException("closed");
    }

    @Override // p462d.BufferedSink
    /* renamed from: i */
    public BufferedSink mo239i(int i) throws IOException {
        if (!this.f26253c) {
            this.f26251a.mo239i(i);
            return mo233x();
        }
        throw new IllegalStateException("closed");
    }

    @Override // p462d.BufferedSink
    /* renamed from: h */
    public BufferedSink mo240h(int i) throws IOException {
        if (!this.f26253c) {
            this.f26251a.mo240h(i);
            return mo233x();
        }
        throw new IllegalStateException("closed");
    }

    @Override // p462d.BufferedSink
    /* renamed from: p */
    public BufferedSink mo234p(long j) throws IOException {
        if (!this.f26253c) {
            this.f26251a.mo234p(j);
            return mo233x();
        }
        throw new IllegalStateException("closed");
    }

    @Override // p462d.BufferedSink
    /* renamed from: o */
    public BufferedSink mo235o(long j) throws IOException {
        if (!this.f26253c) {
            this.f26251a.mo235o(j);
            return mo233x();
        }
        throw new IllegalStateException("closed");
    }

    @Override // p462d.BufferedSink
    /* renamed from: n */
    public BufferedSink mo236n(long j) throws IOException {
        if (!this.f26253c) {
            this.f26251a.mo236n(j);
            return mo233x();
        }
        throw new IllegalStateException("closed");
    }

    @Override // p462d.BufferedSink
    /* renamed from: x */
    public BufferedSink mo233x() throws IOException {
        if (!this.f26253c) {
            long f = this.f26251a.m293f();
            if (f > 0) {
                this.f26252b.write(this.f26251a, f);
            }
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // p462d.BufferedSink, p462d.Sink, java.io.Flushable
    public void flush() throws IOException {
        if (!this.f26253c) {
            if (this.f26251a.f26227b > 0) {
                Sink rVar = this.f26252b;
                Buffer cVar = this.f26251a;
                rVar.write(cVar, cVar.f26227b);
            }
            this.f26252b.flush();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // p462d.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f26253c) {
            Throwable th = null;
            try {
                if (this.f26251a.f26227b > 0) {
                    this.f26252b.write(this.f26251a, this.f26251a.f26227b);
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.f26252b.close();
            } catch (Throwable th3) {
                th = th3;
                if (th == null) {
                }
            }
            this.f26253c = true;
            if (th != null) {
                C6835u.m172a(th);
            }
        }
    }

    @Override // p462d.Sink
    public Timeout timeout() {
        return this.f26252b.timeout();
    }

    public String toString() {
        return "buffer(" + this.f26252b + ")";
    }
}
