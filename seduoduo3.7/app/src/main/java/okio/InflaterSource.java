package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* loaded from: classes3.dex */
public final class InflaterSource implements Source {

    /* renamed from: a */
    public final BufferedSource f42208a;

    /* renamed from: b */
    public final Inflater f42209b;

    /* renamed from: c */
    public int f42210c;

    /* renamed from: d */
    public boolean f42211d;

    public InflaterSource(BufferedSource bufferedSource, Inflater inflater) {
        if (bufferedSource == null) {
            throw new IllegalArgumentException("source == null");
        } else if (inflater != null) {
            this.f42208a = bufferedSource;
            this.f42209b = inflater;
        } else {
            throw new IllegalArgumentException("inflater == null");
        }
    }

    /* renamed from: a */
    public final boolean m2509a() throws IOException {
        if (!this.f42209b.needsInput()) {
            return false;
        }
        m2508b();
        if (this.f42209b.getRemaining() != 0) {
            throw new IllegalStateException("?");
        } else if (this.f42208a.mo2461s()) {
            return true;
        } else {
            Segment segment = this.f42208a.mo2466k().f42174b;
            int i = segment.f42245c;
            int i2 = segment.f42244b;
            this.f42210c = i - i2;
            this.f42209b.setInput(segment.f42243a, i2, this.f42210c);
            return false;
        }
    }

    /* renamed from: b */
    public final void m2508b() throws IOException {
        int i = this.f42210c;
        if (i != 0) {
            int remaining = i - this.f42209b.getRemaining();
            this.f42210c -= remaining;
            this.f42208a.skip(remaining);
        }
    }

    @Override // okio.Source
    /* renamed from: c */
    public long mo225c(Buffer buffer, long j) throws IOException {
        Segment c;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        } else if (this.f42211d) {
            throw new IllegalStateException("closed");
        } else if (i == 0) {
            return 0L;
        } else {
            while (true) {
                boolean a = m2509a();
                try {
                    c = buffer.m2539c(1);
                    int inflate = this.f42209b.inflate(c.f42243a, c.f42245c, (int) Math.min(j, 8192 - c.f42245c));
                    if (inflate <= 0) {
                        if (this.f42209b.finished() || this.f42209b.needsDictionary()) {
                            break;
                        } else if (a) {
                            throw new EOFException("source exhausted prematurely");
                        }
                    } else {
                        c.f42245c += inflate;
                        long j2 = inflate;
                        buffer.f42175c += j2;
                        return j2;
                    }
                } catch (DataFormatException e) {
                    throw new IOException(e);
                }
            }
            m2508b();
            if (c.f42244b != c.f42245c) {
                return -1L;
            }
            buffer.f42174b = c.m2451b();
            SegmentPool.m2447a(c);
            return -1L;
        }
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f42211d) {
            this.f42209b.end();
            this.f42211d = true;
            this.f42208a.close();
        }
    }

    @Override // okio.Source
    /* renamed from: l */
    public Timeout mo2428l() {
        return this.f42208a.mo2428l();
    }
}
