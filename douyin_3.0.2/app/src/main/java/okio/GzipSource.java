package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* renamed from: okio.k */
/* loaded from: classes2.dex */
public final class GzipSource implements AbstractC6539x {

    /* renamed from: a */
    private static final byte f33946a = 1;

    /* renamed from: b */
    private static final byte f33947b = 2;

    /* renamed from: c */
    private static final byte f33948c = 3;

    /* renamed from: d */
    private static final byte f33949d = 4;

    /* renamed from: e */
    private static final byte f33950e = 0;

    /* renamed from: f */
    private static final byte f33951f = 1;

    /* renamed from: g */
    private static final byte f33952g = 2;

    /* renamed from: h */
    private static final byte f33953h = 3;

    /* renamed from: j */
    private final BufferedSource f33955j;

    /* renamed from: k */
    private final Inflater f33956k;

    /* renamed from: l */
    private final InflaterSource f33957l;

    /* renamed from: i */
    private int f33954i = 0;

    /* renamed from: m */
    private final CRC32 f33958m = new CRC32();

    public GzipSource(AbstractC6539x xVar) {
        if (xVar != null) {
            this.f33956k = new Inflater(true);
            this.f33955j = Okio.m707a(xVar);
            this.f33957l = new InflaterSource(this.f33955j, this.f33956k);
            return;
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // okio.AbstractC6539x
    /* renamed from: a */
    public long mo613a(C6525c cVar, long j) throws IOException {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        } else if (i == 0) {
            return 0L;
        } else {
            if (this.f33954i == 0) {
                m735b();
                this.f33954i = 1;
            }
            if (this.f33954i == 1) {
                long j2 = cVar.f33925c;
                long a = this.f33957l.mo613a(cVar, j);
                if (a != -1) {
                    m736a(cVar, j2, a);
                    return a;
                }
                this.f33954i = 2;
            }
            if (this.f33954i == 2) {
                m734c();
                this.f33954i = 3;
                if (!this.f33955j.mo648g()) {
                    throw new IOException("gzip finished without exhausting source");
                }
            }
            return -1L;
        }
    }

    /* renamed from: b */
    private void m735b() throws IOException {
        this.f33955j.mo668a(10L);
        byte c = this.f33955j.mo653c().m771c(3L);
        boolean z = ((c >> 1) & 1) == 1;
        if (z) {
            m736a(this.f33955j.mo653c(), 0L, 10L);
        }
        m737a("ID1ID2", 8075, this.f33955j.mo643k());
        this.f33955j.mo645i(8L);
        if (((c >> 2) & 1) == 1) {
            this.f33955j.mo668a(2L);
            if (z) {
                m736a(this.f33955j.mo653c(), 0L, 2L);
            }
            long n = this.f33955j.mo653c().mo640n();
            this.f33955j.mo668a(n);
            if (z) {
                m736a(this.f33955j.mo653c(), 0L, n);
            }
            this.f33955j.mo645i(n);
        }
        if (((c >> 3) & 1) == 1) {
            long a = this.f33955j.mo671a((byte) 0);
            if (a != -1) {
                if (z) {
                    m736a(this.f33955j.mo653c(), 0L, a + 1);
                }
                this.f33955j.mo645i(a + 1);
            } else {
                throw new EOFException();
            }
        }
        if (((c >> 4) & 1) == 1) {
            long a2 = this.f33955j.mo671a((byte) 0);
            if (a2 != -1) {
                if (z) {
                    m736a(this.f33955j.mo653c(), 0L, a2 + 1);
                }
                this.f33955j.mo645i(a2 + 1);
            } else {
                throw new EOFException();
            }
        }
        if (z) {
            m737a("FHCRC", this.f33955j.mo640n(), (short) this.f33958m.getValue());
            this.f33958m.reset();
        }
    }

    /* renamed from: c */
    private void m734c() throws IOException {
        m737a("CRC", this.f33955j.mo639o(), (int) this.f33958m.getValue());
        m737a("ISIZE", this.f33955j.mo639o(), (int) this.f33956k.getBytesWritten());
    }

    @Override // okio.AbstractC6539x
    /* renamed from: a */
    public C6540y mo614a() {
        return this.f33955j.mo614a();
    }

    @Override // okio.AbstractC6539x, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f33957l.close();
    }

    /* renamed from: a */
    private void m736a(C6525c cVar, long j, long j2) {
        int i;
        C6538t tVar = cVar.f33924b;
        while (j >= tVar.f33997e - tVar.f33996d) {
            j -= tVar.f33997e - tVar.f33996d;
            tVar = tVar.f34000h;
        }
        while (j2 > 0) {
            int min = (int) Math.min(tVar.f33997e - i, j2);
            this.f33958m.update(tVar.f33995c, (int) (tVar.f33996d + j), min);
            j2 -= min;
            tVar = tVar.f34000h;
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
