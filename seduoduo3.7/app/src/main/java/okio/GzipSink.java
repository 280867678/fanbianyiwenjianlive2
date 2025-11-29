package okio;

import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Deflater;

/* loaded from: classes3.dex */
public final class GzipSink implements Sink {

    /* renamed from: a */
    public final BufferedSink f42194a;

    /* renamed from: b */
    public final Deflater f42195b;

    /* renamed from: c */
    public final DeflaterSink f42196c;

    /* renamed from: d */
    public boolean f42197d;

    /* renamed from: e */
    public final CRC32 f42198e;

    /* renamed from: a */
    public final void m2515a() throws IOException {
        this.f42194a.mo2483b((int) this.f42198e.getValue());
        this.f42194a.mo2483b((int) this.f42195b.getBytesRead());
    }

    @Override // okio.Sink
    /* renamed from: b */
    public void mo2430b(Buffer buffer, long j) throws IOException {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        } else if (i != 0) {
            m2514a(buffer, j);
            this.f42196c.mo2430b(buffer, j);
        }
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Throwable th;
        if (!this.f42197d) {
            try {
                this.f42196c.m2520a();
                m2515a();
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.f42195b.end();
            } catch (Throwable th3) {
                th = th3;
                if (th == null) {
                }
            }
            try {
                this.f42194a.close();
            } catch (Throwable th4) {
                th = th4;
                if (th == null) {
                }
            }
            this.f42197d = true;
            if (th != null) {
                Util.m2415a(th);
                throw null;
            }
        }
    }

    @Override // okio.Sink, java.io.Flushable
    public void flush() throws IOException {
        this.f42196c.flush();
    }

    @Override // okio.Sink
    /* renamed from: l */
    public Timeout mo2429l() {
        return this.f42194a.mo2429l();
    }

    /* renamed from: a */
    public final void m2514a(Buffer buffer, long j) {
        Segment segment = buffer.f42174b;
        while (j > 0) {
            int min = (int) Math.min(j, segment.f42245c - segment.f42244b);
            this.f42198e.update(segment.f42243a, segment.f42244b, min);
            j -= min;
            segment = segment.f42248f;
        }
    }
}
