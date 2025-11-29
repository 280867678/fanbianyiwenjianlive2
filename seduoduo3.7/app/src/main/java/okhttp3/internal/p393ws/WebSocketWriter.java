package okhttp3.internal.p393ws;

import java.io.IOException;
import java.util.Random;
import okio.Buffer;
import okio.BufferedSink;
import okio.ByteString;
import okio.Sink;
import okio.Timeout;

/* renamed from: okhttp3.internal.ws.WebSocketWriter */
/* loaded from: classes3.dex */
public final class WebSocketWriter {

    /* renamed from: a */
    public final boolean f42140a;

    /* renamed from: b */
    public final Random f42141b;

    /* renamed from: c */
    public final BufferedSink f42142c;

    /* renamed from: d */
    public final Buffer f42143d;

    /* renamed from: e */
    public boolean f42144e;

    /* renamed from: f */
    public final Buffer f42145f = new Buffer();

    /* renamed from: g */
    public final FrameSink f42146g = new FrameSink();

    /* renamed from: h */
    public boolean f42147h;

    /* renamed from: i */
    public final byte[] f42148i;

    /* renamed from: j */
    public final Buffer.UnsafeCursor f42149j;

    /* renamed from: okhttp3.internal.ws.WebSocketWriter$FrameSink */
    /* loaded from: classes3.dex */
    final class FrameSink implements Sink {

        /* renamed from: a */
        public int f42150a;

        /* renamed from: b */
        public long f42151b;

        /* renamed from: c */
        public boolean f42152c;

        /* renamed from: d */
        public boolean f42153d;

        public FrameSink() {
        }

        @Override // okio.Sink
        /* renamed from: b */
        public void mo2430b(Buffer buffer, long j) throws IOException {
            if (!this.f42153d) {
                WebSocketWriter.this.f42145f.mo2430b(buffer, j);
                boolean z = this.f42152c && this.f42151b != -1 && WebSocketWriter.this.f42145f.size() > this.f42151b - 8192;
                long c = WebSocketWriter.this.f42145f.m2540c();
                if (c > 0 && !z) {
                    WebSocketWriter.this.m2573a(this.f42150a, c, this.f42152c, false);
                    this.f42152c = false;
                    return;
                }
                return;
            }
            throw new IOException("closed");
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f42153d) {
                WebSocketWriter webSocketWriter = WebSocketWriter.this;
                webSocketWriter.m2573a(this.f42150a, webSocketWriter.f42145f.size(), this.f42152c, true);
                this.f42153d = true;
                WebSocketWriter.this.f42147h = false;
                return;
            }
            throw new IOException("closed");
        }

        @Override // okio.Sink, java.io.Flushable
        public void flush() throws IOException {
            if (!this.f42153d) {
                WebSocketWriter webSocketWriter = WebSocketWriter.this;
                webSocketWriter.m2573a(this.f42150a, webSocketWriter.f42145f.size(), this.f42152c, false);
                this.f42152c = false;
                return;
            }
            throw new IOException("closed");
        }

        @Override // okio.Sink
        /* renamed from: l */
        public Timeout mo2429l() {
            return WebSocketWriter.this.f42142c.mo2429l();
        }
    }

    public WebSocketWriter(boolean z, BufferedSink bufferedSink, Random random) {
        if (bufferedSink == null) {
            throw new NullPointerException("sink == null");
        } else if (random != null) {
            this.f42140a = z;
            this.f42142c = bufferedSink;
            this.f42143d = bufferedSink.mo2466k();
            this.f42141b = random;
            Buffer.UnsafeCursor unsafeCursor = null;
            this.f42148i = z ? new byte[4] : null;
            this.f42149j = z ? new Buffer.UnsafeCursor() : unsafeCursor;
        } else {
            throw new NullPointerException("random == null");
        }
    }

    /* renamed from: a */
    public void m2571a(ByteString byteString) throws IOException {
        m2572a(9, byteString);
    }

    /* renamed from: a */
    public final void m2572a(int i, ByteString byteString) throws IOException {
        if (!this.f42144e) {
            int h = byteString.mo2435h();
            if (h <= 125) {
                this.f42143d.writeByte(i | 128);
                if (this.f42140a) {
                    this.f42143d.writeByte(h | 128);
                    this.f42141b.nextBytes(this.f42148i);
                    this.f42143d.write(this.f42148i);
                    if (h > 0) {
                        long size = this.f42143d.size();
                        this.f42143d.mo2485a(byteString);
                        this.f42143d.m2545a(this.f42149j);
                        this.f42149j.m2530a(size);
                        WebSocketProtocol.m2585a(this.f42149j, this.f42148i);
                        this.f42149j.close();
                    }
                } else {
                    this.f42143d.writeByte(h);
                    this.f42143d.mo2485a(byteString);
                }
                this.f42142c.flush();
                return;
            }
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        throw new IOException("closed");
    }

    /* renamed from: a */
    public void m2573a(int i, long j, boolean z, boolean z2) throws IOException {
        if (!this.f42144e) {
            int i2 = 0;
            if (!z) {
                i = 0;
            }
            if (z2) {
                i |= 128;
            }
            this.f42143d.writeByte(i);
            if (this.f42140a) {
                i2 = 128;
            }
            if (j <= 125) {
                this.f42143d.writeByte(((int) j) | i2);
            } else if (j <= 65535) {
                this.f42143d.writeByte(i2 | 126);
                this.f42143d.writeShort((int) j);
            } else {
                this.f42143d.writeByte(i2 | 127);
                this.f42143d.m2532k(j);
            }
            if (this.f42140a) {
                this.f42141b.nextBytes(this.f42148i);
                this.f42143d.write(this.f42148i);
                if (j > 0) {
                    long size = this.f42143d.size();
                    this.f42143d.mo2430b(this.f42145f, j);
                    this.f42143d.m2545a(this.f42149j);
                    this.f42149j.m2530a(size);
                    WebSocketProtocol.m2585a(this.f42149j, this.f42148i);
                    this.f42149j.close();
                }
            } else {
                this.f42143d.mo2430b(this.f42145f, j);
            }
            this.f42142c.mo2479n();
            return;
        }
        throw new IOException("closed");
    }
}
