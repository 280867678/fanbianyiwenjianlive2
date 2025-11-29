package okio;

import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Deflater;

/* renamed from: okio.j */
/* loaded from: classes2.dex */
public final class GzipSink implements Sink {

    /* renamed from: a */
    private final BufferedSink f37459a;

    /* renamed from: b */
    private final Deflater f37460b;

    /* renamed from: c */
    private final DeflaterSink f37461c;

    /* renamed from: d */
    private boolean f37462d;

    /* renamed from: e */
    private final CRC32 f37463e = new CRC32();

    public GzipSink(Sink wVar) {
        if (wVar != null) {
            this.f37460b = new Deflater(-1, true);
            this.f37459a = Okio.m708a(wVar);
            this.f37461c = new DeflaterSink(this.f37459a, this.f37460b);
            m739c();
            return;
        }
        throw new IllegalArgumentException("sink == null");
    }

    @Override // okio.Sink
    /* renamed from: a_ */
    public void mo615a_(C7593c cVar, long j) throws IOException {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        } else if (i != 0) {
            m740b(cVar, j);
            this.f37461c.mo615a_(cVar, j);
        }
    }

    @Override // okio.Sink, java.io.Flushable
    public void flush() throws IOException {
        this.f37461c.flush();
    }

    @Override // okio.Sink
    /* renamed from: a */
    public C7608y mo616a() {
        return this.f37459a.mo616a();
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f37462d) {
            Throwable th = null;
            try {
                this.f37461c.m746b();
                m738d();
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.f37460b.end();
            } catch (Throwable th3) {
                th = th3;
                if (th == null) {
                }
            }
            try {
                this.f37459a.close();
            } catch (Throwable th4) {
                th = th4;
                if (th == null) {
                }
            }
            this.f37462d = true;
            if (th != null) {
                C7591aa.m810a(th);
            }
        }
    }

    /* renamed from: b */
    public final Deflater m741b() {
        return this.f37460b;
    }

    /* renamed from: c */
    private void m739c() {
        C7593c c = this.f37459a.mo653c();
        c.mo678l(8075);
        c.mo677m(8);
        c.mo677m(0);
        c.mo680j(0);
        c.mo677m(0);
        c.mo677m(0);
    }

    /* renamed from: d */
    private void m738d() throws IOException {
        this.f37459a.mo681i((int) this.f37463e.getValue());
        this.f37459a.mo681i((int) this.f37460b.getBytesRead());
    }

    /* renamed from: b */
    private void m740b(C7593c cVar, long j) {
        C7606t tVar = cVar.f37442b;
        while (j > 0) {
            int min = (int) Math.min(j, tVar.f37515e - tVar.f37514d);
            this.f37463e.update(tVar.f37513c, tVar.f37514d, min);
            j -= min;
            tVar = tVar.f37518h;
        }
    }
}
