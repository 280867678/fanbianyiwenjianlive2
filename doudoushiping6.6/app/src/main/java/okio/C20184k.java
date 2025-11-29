package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* renamed from: okio.k */
/* loaded from: classes.dex */
public final class C20184k implements AbstractC20204w {

    /* renamed from: a */
    private static final byte f62413a = 1;

    /* renamed from: b */
    private static final byte f62414b = 2;

    /* renamed from: c */
    private static final byte f62415c = 3;

    /* renamed from: d */
    private static final byte f62416d = 4;

    /* renamed from: e */
    private static final byte f62417e = 0;

    /* renamed from: f */
    private static final byte f62418f = 1;

    /* renamed from: g */
    private static final byte f62419g = 2;

    /* renamed from: h */
    private static final byte f62420h = 3;

    /* renamed from: j */
    private final AbstractC20178e f62422j;

    /* renamed from: k */
    private final Inflater f62423k;

    /* renamed from: l */
    private final C20187n f62424l;

    /* renamed from: i */
    private int f62421i = 0;

    /* renamed from: m */
    private final CRC32 f62425m = new CRC32();

    public C20184k(AbstractC20204w wVar) {
        if (wVar != null) {
            this.f62423k = new Inflater(true);
            this.f62422j = C20188o.m7401a(wVar);
            this.f62424l = new C20187n(this.f62422j, this.f62423k);
            return;
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // okio.AbstractC20204w
    /* renamed from: b */
    public long mo345b(C20173c cVar, long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        } else if (j == 0) {
            return 0L;
        } else {
            if (this.f62421i == 0) {
                m7431a();
                this.f62421i = 1;
            }
            if (this.f62421i == 1) {
                long j2 = cVar.f62393c;
                long b = this.f62424l.mo345b(cVar, j);
                if (b != -1) {
                    m7429a(cVar, j2, b);
                    return b;
                }
                this.f62421i = 2;
            }
            if (this.f62421i == 2) {
                m7428b();
                this.f62421i = 3;
                if (!this.f62422j.mo7343f()) {
                    throw new IOException("gzip finished without exhausting source");
                }
            }
            return -1L;
        }
    }

    /* renamed from: a */
    private void m7431a() throws IOException {
        this.f62422j.mo7362a(10L);
        byte c = this.f62422j.mo7351b().m7465c(3L);
        boolean z = ((c >> 1) & 1) == 1;
        if (z) {
            m7429a(this.f62422j.mo7351b(), 0L, 10L);
        }
        m7430a("ID1ID2", 8075, this.f62422j.mo7337j());
        this.f62422j.mo7338i(8L);
        if (((c >> 2) & 1) == 1) {
            this.f62422j.mo7362a(2L);
            if (z) {
                m7429a(this.f62422j.mo7351b(), 0L, 2L);
            }
            long m = this.f62422j.mo7351b().mo7334m();
            this.f62422j.mo7362a(m);
            if (z) {
                m7429a(this.f62422j.mo7351b(), 0L, m);
            }
            this.f62422j.mo7338i(m);
        }
        if (((c >> 3) & 1) == 1) {
            long a = this.f62422j.mo7365a((byte) 0);
            if (a != -1) {
                if (z) {
                    m7429a(this.f62422j.mo7351b(), 0L, a + 1);
                }
                this.f62422j.mo7338i(a + 1);
            } else {
                throw new EOFException();
            }
        }
        if (((c >> 4) & 1) == 1) {
            long a2 = this.f62422j.mo7365a((byte) 0);
            if (a2 != -1) {
                if (z) {
                    m7429a(this.f62422j.mo7351b(), 0L, a2 + 1);
                }
                this.f62422j.mo7338i(a2 + 1);
            } else {
                throw new EOFException();
            }
        }
        if (z) {
            m7430a("FHCRC", this.f62422j.mo7334m(), (short) this.f62425m.getValue());
            this.f62425m.reset();
        }
    }

    /* renamed from: b */
    private void m7428b() throws IOException {
        m7430a("CRC", this.f62422j.mo7333n(), (int) this.f62425m.getValue());
        m7430a("ISIZE", this.f62422j.mo7333n(), (int) this.f62423k.getBytesWritten());
    }

    @Override // okio.AbstractC20204w
    public C20205x timeout() {
        return this.f62422j.timeout();
    }

    @Override // okio.AbstractC20204w, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f62424l.close();
    }

    /* renamed from: a */
    private void m7429a(C20173c cVar, long j, long j2) {
        int i;
        C20201t tVar = cVar.f62392b;
        while (j >= tVar.f62464e - tVar.f62463d) {
            j -= tVar.f62464e - tVar.f62463d;
            tVar = tVar.f62467h;
        }
        while (j2 > 0) {
            int min = (int) Math.min(tVar.f62464e - i, j2);
            this.f62425m.update(tVar.f62462c, (int) (tVar.f62463d + j), min);
            j2 -= min;
            tVar = tVar.f62467h;
            j = 0;
        }
    }

    /* renamed from: a */
    private void m7430a(String str, int i, int i2) throws IOException {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }
}
