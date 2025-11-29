package okio;

import java.io.IOException;
import java.util.zip.Deflater;

/* loaded from: classes3.dex */
public final class DeflaterSink implements Sink {

    /* renamed from: a */
    public final BufferedSink f42188a;

    /* renamed from: b */
    public final Deflater f42189b;

    /* renamed from: c */
    public boolean f42190c;

    /* renamed from: a */
    public final void m2519a(boolean z) throws IOException {
        Segment c;
        int i;
        Buffer k = this.f42188a.mo2466k();
        while (true) {
            c = k.m2539c(1);
            if (z) {
                Deflater deflater = this.f42189b;
                byte[] bArr = c.f42243a;
                int i2 = c.f42245c;
                i = deflater.deflate(bArr, i2, 8192 - i2, 2);
            } else {
                Deflater deflater2 = this.f42189b;
                byte[] bArr2 = c.f42243a;
                int i3 = c.f42245c;
                i = deflater2.deflate(bArr2, i3, 8192 - i3);
            }
            if (i > 0) {
                c.f42245c += i;
                k.f42175c += i;
                this.f42188a.mo2478o();
            } else if (this.f42189b.needsInput()) {
                break;
            }
        }
        if (c.f42244b == c.f42245c) {
            k.f42174b = c.m2451b();
            SegmentPool.m2447a(c);
        }
    }

    @Override // okio.Sink
    /* renamed from: b */
    public void mo2430b(Buffer buffer, long j) throws IOException {
        Util.m2416a(buffer.f42175c, 0L, j);
        while (j > 0) {
            Segment segment = buffer.f42174b;
            int min = (int) Math.min(j, segment.f42245c - segment.f42244b);
            this.f42189b.setInput(segment.f42243a, segment.f42244b, min);
            m2519a(false);
            long j2 = min;
            buffer.f42175c -= j2;
            segment.f42244b += min;
            if (segment.f42244b == segment.f42245c) {
                buffer.f42174b = segment.m2451b();
                SegmentPool.m2447a(segment);
            }
            j -= j2;
        }
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Throwable th;
        if (!this.f42190c) {
            try {
                m2520a();
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.f42189b.end();
            } catch (Throwable th3) {
                th = th3;
                if (th == null) {
                }
            }
            try {
                this.f42188a.close();
            } catch (Throwable th4) {
                th = th4;
                if (th == null) {
                }
            }
            this.f42190c = true;
            if (th != null) {
                Util.m2415a(th);
                throw null;
            }
        }
    }

    @Override // okio.Sink, java.io.Flushable
    public void flush() throws IOException {
        m2519a(true);
        this.f42188a.flush();
    }

    @Override // okio.Sink
    /* renamed from: l */
    public Timeout mo2429l() {
        return this.f42188a.mo2429l();
    }

    public String toString() {
        return "DeflaterSink(" + this.f42188a + ")";
    }

    /* renamed from: a */
    public void m2520a() throws IOException {
        this.f42189b.finish();
        m2519a(false);
    }
}
