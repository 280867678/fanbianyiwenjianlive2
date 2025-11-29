package okio;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public final class RealBufferedSink implements BufferedSink {

    /* renamed from: a */
    public final Buffer f42237a = new Buffer();

    /* renamed from: b */
    public final Sink f42238b;

    /* renamed from: c */
    public boolean f42239c;

    public RealBufferedSink(Sink sink) {
        if (sink != null) {
            this.f42238b = sink;
            return;
        }
        throw new NullPointerException("sink == null");
    }

    @Override // okio.BufferedSink
    /* renamed from: a */
    public BufferedSink mo2485a(ByteString byteString) throws IOException {
        if (!this.f42239c) {
            this.f42237a.mo2485a(byteString);
            return mo2478o();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.Sink
    /* renamed from: b */
    public void mo2430b(Buffer buffer, long j) throws IOException {
        if (!this.f42239c) {
            this.f42237a.mo2430b(buffer, j);
            mo2478o();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Throwable th;
        if (!this.f42239c) {
            try {
                if (this.f42237a.f42175c > 0) {
                    this.f42238b.mo2430b(this.f42237a, this.f42237a.f42175c);
                }
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.f42238b.close();
            } catch (Throwable th3) {
                th = th3;
                if (th == null) {
                }
            }
            this.f42239c = true;
            if (th != null) {
                Util.m2415a(th);
                throw null;
            }
        }
    }

    @Override // okio.BufferedSink
    /* renamed from: d */
    public BufferedSink mo2481d(long j) throws IOException {
        if (!this.f42239c) {
            this.f42237a.mo2481d(j);
            return mo2478o();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: e */
    public BufferedSink mo2480e(long j) throws IOException {
        if (!this.f42239c) {
            this.f42237a.mo2480e(j);
            return mo2478o();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink, okio.Sink, java.io.Flushable
    public void flush() throws IOException {
        if (!this.f42239c) {
            Buffer buffer = this.f42237a;
            long j = buffer.f42175c;
            if (j > 0) {
                this.f42238b.mo2430b(buffer, j);
            }
            this.f42238b.flush();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f42239c;
    }

    @Override // okio.BufferedSink
    /* renamed from: k */
    public Buffer mo2466k() {
        return this.f42237a;
    }

    @Override // okio.Sink
    /* renamed from: l */
    public Timeout mo2429l() {
        return this.f42238b.mo2429l();
    }

    @Override // okio.BufferedSink
    /* renamed from: n */
    public BufferedSink mo2479n() throws IOException {
        if (!this.f42239c) {
            long size = this.f42237a.size();
            if (size > 0) {
                this.f42238b.mo2430b(this.f42237a, size);
            }
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: o */
    public BufferedSink mo2478o() throws IOException {
        if (!this.f42239c) {
            long c = this.f42237a.m2540c();
            if (c > 0) {
                this.f42238b.mo2430b(this.f42237a, c);
            }
            return this;
        }
        throw new IllegalStateException("closed");
    }

    public String toString() {
        return "buffer(" + this.f42238b + ")";
    }

    @Override // okio.BufferedSink
    public BufferedSink write(byte[] bArr) throws IOException {
        if (!this.f42239c) {
            this.f42237a.write(bArr);
            return mo2478o();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    public BufferedSink writeByte(int i) throws IOException {
        if (!this.f42239c) {
            this.f42237a.writeByte(i);
            return mo2478o();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    public BufferedSink writeInt(int i) throws IOException {
        if (!this.f42239c) {
            this.f42237a.writeInt(i);
            return mo2478o();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    public BufferedSink writeShort(int i) throws IOException {
        if (!this.f42239c) {
            this.f42237a.writeShort(i);
            return mo2478o();
        }
        throw new IllegalStateException("closed");
    }

    /* renamed from: okio.RealBufferedSink$1 */
    /* loaded from: classes3.dex */
    public class C52701 extends OutputStream {
        public final /* synthetic */ RealBufferedSink this$0;

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.this$0.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            RealBufferedSink realBufferedSink = this.this$0;
            if (!realBufferedSink.f42239c) {
                realBufferedSink.flush();
            }
        }

        public String toString() {
            return this.this$0 + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
            RealBufferedSink realBufferedSink = this.this$0;
            if (!realBufferedSink.f42239c) {
                realBufferedSink.f42237a.writeByte((int) ((byte) i));
                this.this$0.mo2478o();
                return;
            }
            throw new IOException("closed");
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            RealBufferedSink realBufferedSink = this.this$0;
            if (!realBufferedSink.f42239c) {
                realBufferedSink.f42237a.write(bArr, i, i2);
                this.this$0.mo2478o();
                return;
            }
            throw new IOException("closed");
        }
    }

    @Override // okio.BufferedSink
    /* renamed from: a */
    public long mo2484a(Source source) throws IOException {
        if (source != null) {
            long j = 0;
            while (true) {
                long c = source.mo225c(this.f42237a, 8192L);
                if (c == -1) {
                    return j;
                }
                j += c;
                mo2478o();
            }
        } else {
            throw new IllegalArgumentException("source == null");
        }
    }

    @Override // okio.BufferedSink
    /* renamed from: b */
    public BufferedSink mo2482b(String str) throws IOException {
        if (!this.f42239c) {
            this.f42237a.mo2482b(str);
            return mo2478o();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    public BufferedSink write(byte[] bArr, int i, int i2) throws IOException {
        if (!this.f42239c) {
            this.f42237a.write(bArr, i, i2);
            return mo2478o();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSink
    /* renamed from: b */
    public BufferedSink mo2483b(int i) throws IOException {
        if (!this.f42239c) {
            this.f42237a.mo2483b(i);
            return mo2478o();
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (!this.f42239c) {
            int write = this.f42237a.write(byteBuffer);
            mo2478o();
            return write;
        }
        throw new IllegalStateException("closed");
    }
}
