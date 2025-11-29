package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* loaded from: classes3.dex */
public final class GzipSource implements Source {

    /* renamed from: b */
    public final BufferedSource f42200b;

    /* renamed from: c */
    public final Inflater f42201c;

    /* renamed from: d */
    public final InflaterSource f42202d;

    /* renamed from: a */
    public int f42199a = 0;

    /* renamed from: e */
    public final CRC32 f42203e = new CRC32();

    public GzipSource(Source source) {
        if (source != null) {
            this.f42201c = new Inflater(true);
            this.f42200b = Okio.m2498a(source);
            this.f42202d = new InflaterSource(this.f42200b, this.f42201c);
            return;
        }
        throw new IllegalArgumentException("source == null");
    }

    /* renamed from: a */
    public final void m2513a() throws IOException {
        this.f42200b.mo2468h(10L);
        byte a = this.f42200b.mo2466k().m2550a(3L);
        boolean z = ((a >> 1) & 1) == 1;
        if (z) {
            m2511a(this.f42200b.mo2466k(), 0L, 10L);
        }
        m2512a("ID1ID2", 8075, this.f42200b.readShort());
        this.f42200b.skip(8L);
        if (((a >> 2) & 1) == 1) {
            this.f42200b.mo2468h(2L);
            if (z) {
                m2511a(this.f42200b.mo2466k(), 0L, 2L);
            }
            long q = this.f42200b.mo2466k().mo2463q();
            this.f42200b.mo2468h(q);
            if (z) {
                m2511a(this.f42200b.mo2466k(), 0L, q);
            }
            this.f42200b.skip(q);
        }
        if (((a >> 3) & 1) == 1) {
            long a2 = this.f42200b.mo2477a((byte) 0);
            if (a2 != -1) {
                if (z) {
                    m2511a(this.f42200b.mo2466k(), 0L, a2 + 1);
                }
                this.f42200b.skip(a2 + 1);
            } else {
                throw new EOFException();
            }
        }
        if (((a >> 4) & 1) == 1) {
            long a3 = this.f42200b.mo2477a((byte) 0);
            if (a3 != -1) {
                if (z) {
                    m2511a(this.f42200b.mo2466k(), 0L, a3 + 1);
                }
                this.f42200b.skip(a3 + 1);
            } else {
                throw new EOFException();
            }
        }
        if (z) {
            m2512a("FHCRC", this.f42200b.mo2463q(), (short) this.f42203e.getValue());
            this.f42203e.reset();
        }
    }

    /* renamed from: b */
    public final void m2510b() throws IOException {
        m2512a("CRC", this.f42200b.mo2459u(), (int) this.f42203e.getValue());
        m2512a("ISIZE", this.f42200b.mo2459u(), (int) this.f42201c.getBytesWritten());
    }

    @Override // okio.Source
    /* renamed from: c */
    public long mo225c(Buffer buffer, long j) throws IOException {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        } else if (i == 0) {
            return 0L;
        } else {
            if (this.f42199a == 0) {
                m2513a();
                this.f42199a = 1;
            }
            if (this.f42199a == 1) {
                long j2 = buffer.f42175c;
                long c = this.f42202d.mo225c(buffer, j);
                if (c != -1) {
                    m2511a(buffer, j2, c);
                    return c;
                }
                this.f42199a = 2;
            }
            if (this.f42199a == 2) {
                m2510b();
                this.f42199a = 3;
                if (!this.f42200b.mo2461s()) {
                    throw new IOException("gzip finished without exhausting source");
                }
            }
            return -1L;
        }
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f42202d.close();
    }

    @Override // okio.Source
    /* renamed from: l */
    public Timeout mo2428l() {
        return this.f42200b.mo2428l();
    }

    /* renamed from: a */
    public final void m2511a(Buffer buffer, long j, long j2) {
        int i;
        Segment segment = buffer.f42174b;
        while (true) {
            int i2 = segment.f42245c;
            int i3 = segment.f42244b;
            if (j >= i2 - i3) {
                j -= i2 - i3;
                segment = segment.f42248f;
            }
        }
        while (j2 > 0) {
            int min = (int) Math.min(segment.f42245c - i, j2);
            this.f42203e.update(segment.f42243a, (int) (segment.f42244b + j), min);
            j2 -= min;
            segment = segment.f42248f;
            j = 0;
        }
    }

    /* renamed from: a */
    public final void m2512a(String str, int i, int i2) throws IOException {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }
}
