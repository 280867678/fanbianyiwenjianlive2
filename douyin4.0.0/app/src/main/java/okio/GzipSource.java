package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* renamed from: okio.k */
/* loaded from: classes2.dex */
public final class GzipSource implements AbstractC7607x {

    /* renamed from: a */
    private static final byte f37464a = 1;

    /* renamed from: b */
    private static final byte f37465b = 2;

    /* renamed from: c */
    private static final byte f37466c = 3;

    /* renamed from: d */
    private static final byte f37467d = 4;

    /* renamed from: e */
    private static final byte f37468e = 0;

    /* renamed from: f */
    private static final byte f37469f = 1;

    /* renamed from: g */
    private static final byte f37470g = 2;

    /* renamed from: h */
    private static final byte f37471h = 3;

    /* renamed from: j */
    private final BufferedSource f37473j;

    /* renamed from: k */
    private final Inflater f37474k;

    /* renamed from: l */
    private final InflaterSource f37475l;

    /* renamed from: i */
    private int f37472i = 0;

    /* renamed from: m */
    private final CRC32 f37476m = new CRC32();

    public GzipSource(AbstractC7607x xVar) {
        if (xVar != null) {
            this.f37474k = new Inflater(true);
            this.f37473j = Okio.m707a(xVar);
            this.f37475l = new InflaterSource(this.f37473j, this.f37474k);
            return;
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // okio.AbstractC7607x
    /* renamed from: a */
    public long mo613a(C7593c cVar, long j) throws IOException {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        } else if (i == 0) {
            return 0L;
        } else {
            if (this.f37472i == 0) {
                m735b();
                this.f37472i = 1;
            }
            if (this.f37472i == 1) {
                long j2 = cVar.f37443c;
                long a = this.f37475l.mo613a(cVar, j);
                if (a != -1) {
                    m736a(cVar, j2, a);
                    return a;
                }
                this.f37472i = 2;
            }
            if (this.f37472i == 2) {
                m734c();
                this.f37472i = 3;
                if (!this.f37473j.mo648g()) {
                    throw new IOException("gzip finished without exhausting source");
                }
            }
            return -1L;
        }
    }

    /* renamed from: b */
    private void m735b() throws IOException {
        this.f37473j.mo668a(10L);
        byte c = this.f37473j.mo653c().m771c(3L);
        boolean z = ((c >> 1) & 1) == 1;
        if (z) {
            m736a(this.f37473j.mo653c(), 0L, 10L);
        }
        m737a("ID1ID2", 8075, this.f37473j.mo643k());
        this.f37473j.mo645i(8L);
        if (((c >> 2) & 1) == 1) {
            this.f37473j.mo668a(2L);
            if (z) {
                m736a(this.f37473j.mo653c(), 0L, 2L);
            }
            long n = this.f37473j.mo653c().mo640n();
            this.f37473j.mo668a(n);
            if (z) {
                m736a(this.f37473j.mo653c(), 0L, n);
            }
            this.f37473j.mo645i(n);
        }
        if (((c >> 3) & 1) == 1) {
            long a = this.f37473j.mo671a((byte) 0);
            if (a != -1) {
                if (z) {
                    m736a(this.f37473j.mo653c(), 0L, a + 1);
                }
                this.f37473j.mo645i(a + 1);
            } else {
                throw new EOFException();
            }
        }
        if (((c >> 4) & 1) == 1) {
            long a2 = this.f37473j.mo671a((byte) 0);
            if (a2 != -1) {
                if (z) {
                    m736a(this.f37473j.mo653c(), 0L, a2 + 1);
                }
                this.f37473j.mo645i(a2 + 1);
            } else {
                throw new EOFException();
            }
        }
        if (z) {
            m737a("FHCRC", this.f37473j.mo640n(), (short) this.f37476m.getValue());
            this.f37476m.reset();
        }
    }

    /* renamed from: c */
    private void m734c() throws IOException {
        m737a("CRC", this.f37473j.mo639o(), (int) this.f37476m.getValue());
        m737a("ISIZE", this.f37473j.mo639o(), (int) this.f37474k.getBytesWritten());
    }

    @Override // okio.AbstractC7607x
    /* renamed from: a */
    public C7608y mo614a() {
        return this.f37473j.mo614a();
    }

    @Override // okio.AbstractC7607x, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f37475l.close();
    }

    /* renamed from: a */
    private void m736a(C7593c cVar, long j, long j2) {
        int i;
        C7606t tVar = cVar.f37442b;
        while (j >= tVar.f37515e - tVar.f37514d) {
            j -= tVar.f37515e - tVar.f37514d;
            tVar = tVar.f37518h;
        }
        while (j2 > 0) {
            int min = (int) Math.min(tVar.f37515e - i, j2);
            this.f37476m.update(tVar.f37513c, (int) (tVar.f37514d + j), min);
            j2 -= min;
            tVar = tVar.f37518h;
            j = 0;
        }
    }

    /* renamed from: a */
    private void m737a(String str, int i, int i2) throws IOException {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }
}
