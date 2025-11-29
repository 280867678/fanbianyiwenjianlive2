package p462d;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* renamed from: d.j */
/* loaded from: classes2.dex */
public final class GzipSource implements Source {

    /* renamed from: b */
    private final BufferedSource f26237b;

    /* renamed from: c */
    private final Inflater f26238c;

    /* renamed from: d */
    private final InflaterSource f26239d;

    /* renamed from: a */
    private int f26236a = 0;

    /* renamed from: e */
    private final CRC32 f26240e = new CRC32();

    public GzipSource(Source sVar) {
        if (sVar != null) {
            this.f26238c = new Inflater(true);
            this.f26237b = Okio.m259a(sVar);
            this.f26239d = new InflaterSource(this.f26237b, this.f26238c);
            return;
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // p462d.Source
    /* renamed from: a */
    public long mo184a(Buffer cVar, long j) throws IOException {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        } else if (i == 0) {
            return 0L;
        } else {
            if (this.f26236a == 0) {
                m266a();
                this.f26236a = 1;
            }
            if (this.f26236a == 1) {
                long j2 = cVar.f26227b;
                long a = this.f26239d.mo184a(cVar, j);
                if (a != -1) {
                    m265a(cVar, j2, a);
                    return a;
                }
                this.f26236a = 2;
            }
            if (this.f26236a == 2) {
                m263b();
                this.f26236a = 3;
                if (!this.f26237b.mo221d()) {
                    throw new IOException("gzip finished without exhausting source");
                }
            }
            return -1L;
        }
    }

    /* renamed from: a */
    private void m266a() throws IOException {
        this.f26237b.mo230a(10L);
        byte c = this.f26237b.mo224b().m297c(3L);
        boolean z = ((c >> 1) & 1) == 1;
        if (z) {
            m265a(this.f26237b.mo224b(), 0L, 10L);
        }
        m264a("ID1ID2", 8075, this.f26237b.mo216h());
        this.f26237b.mo213i(8L);
        if (((c >> 2) & 1) == 1) {
            this.f26237b.mo230a(2L);
            if (z) {
                m265a(this.f26237b.mo224b(), 0L, 2L);
            }
            long k = this.f26237b.mo224b().mo212k();
            this.f26237b.mo230a(k);
            if (z) {
                m265a(this.f26237b.mo224b(), 0L, k);
            }
            this.f26237b.mo213i(k);
        }
        if (((c >> 3) & 1) == 1) {
            long a = this.f26237b.mo232a((byte) 0);
            if (a != -1) {
                if (z) {
                    m265a(this.f26237b.mo224b(), 0L, a + 1);
                }
                this.f26237b.mo213i(a + 1);
            } else {
                throw new EOFException();
            }
        }
        if (((c >> 4) & 1) == 1) {
            long a2 = this.f26237b.mo232a((byte) 0);
            if (a2 != -1) {
                if (z) {
                    m265a(this.f26237b.mo224b(), 0L, a2 + 1);
                }
                this.f26237b.mo213i(a2 + 1);
            } else {
                throw new EOFException();
            }
        }
        if (z) {
            m264a("FHCRC", this.f26237b.mo212k(), (short) this.f26240e.getValue());
            this.f26240e.reset();
        }
    }

    /* renamed from: b */
    private void m263b() throws IOException {
        m264a("CRC", this.f26237b.mo211l(), (int) this.f26240e.getValue());
        m264a("ISIZE", this.f26237b.mo211l(), (int) this.f26238c.getBytesWritten());
    }

    @Override // p462d.Source
    public Timeout timeout() {
        return this.f26237b.timeout();
    }

    @Override // p462d.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f26239d.close();
    }

    /* renamed from: a */
    private void m265a(Buffer cVar, long j, long j2) {
        int i;
        Segment oVar = cVar.f26226a;
        while (j >= oVar.f26260c - oVar.f26259b) {
            j -= oVar.f26260c - oVar.f26259b;
            oVar = oVar.f26263f;
        }
        while (j2 > 0) {
            int min = (int) Math.min(oVar.f26260c - i, j2);
            this.f26240e.update(oVar.f26258a, (int) (oVar.f26259b + j), min);
            j2 -= min;
            oVar = oVar.f26263f;
            j = 0;
        }
    }

    /* renamed from: a */
    private void m264a(String str, int i, int i2) throws IOException {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }
}
