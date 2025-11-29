package okio;

import java.io.IOException;

/* loaded from: classes3.dex */
public final class PeekSource implements Source {

    /* renamed from: a */
    public final BufferedSource f42220a;

    /* renamed from: b */
    public final Buffer f42221b;

    /* renamed from: c */
    public Segment f42222c;

    /* renamed from: d */
    public int f42223d;

    /* renamed from: e */
    public boolean f42224e;

    /* renamed from: f */
    public long f42225f;

    @Override // okio.Source
    /* renamed from: c */
    public long mo225c(Buffer buffer, long j) throws IOException {
        Segment segment;
        Segment segment2;
        if (!this.f42224e) {
            Segment segment3 = this.f42222c;
            if (segment3 == null || (segment3 == (segment2 = this.f42221b.f42174b) && this.f42223d == segment2.f42244b)) {
                this.f42220a.mo2471c(this.f42225f + j);
                if (this.f42222c == null && (segment = this.f42221b.f42174b) != null) {
                    this.f42222c = segment;
                    this.f42223d = segment.f42244b;
                }
                long min = Math.min(j, this.f42221b.f42175c - this.f42225f);
                if (min <= 0) {
                    return -1L;
                }
                this.f42221b.m2544a(buffer, this.f42225f, min);
                this.f42225f += min;
                return min;
            }
            throw new IllegalStateException("Peek source is invalid because upstream source was used");
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f42224e = true;
    }

    @Override // okio.Source
    /* renamed from: l */
    public Timeout mo2428l() {
        return this.f42220a.mo2428l();
    }
}
