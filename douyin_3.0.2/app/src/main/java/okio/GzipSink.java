package okio;

import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Deflater;

/* renamed from: okio.j */
/* loaded from: classes2.dex */
public final class GzipSink implements Sink {

    /* renamed from: a */
    private final BufferedSink f33941a;

    /* renamed from: b */
    private final Deflater f33942b;

    /* renamed from: c */
    private final DeflaterSink f33943c;

    /* renamed from: d */
    private boolean f33944d;

    /* renamed from: e */
    private final CRC32 f33945e = new CRC32();

    public GzipSink(Sink wVar) {
        if (wVar != null) {
            this.f33942b = new Deflater(-1, true);
            this.f33941a = Okio.m708a(wVar);
            this.f33943c = new DeflaterSink(this.f33941a, this.f33942b);
            m739c();
            return;
        }
        throw new IllegalArgumentException("sink == null");
    }

    @Override // okio.Sink
    /* renamed from: a_ */
    public void mo615a_(C6525c cVar, long j) throws IOException {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        } else if (i != 0) {
            m740b(cVar, j);
            this.f33943c.mo615a_(cVar, j);
        }
    }

    @Override // okio.Sink, java.io.Flushable
    public void flush() throws IOException {
        this.f33943c.flush();
    }

    @Override // okio.Sink
    /* renamed from: a */
    public C6540y mo616a() {
        return this.f33941a.mo616a();
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f33944d) {
            Throwable th = null;
            try {
                this.f33943c.m746b();
                m738d();
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.f33942b.end();
            } catch (Throwable th3) {
                th = th3;
                if (th == null) {
                }
            }
            try {
                this.f33941a.close();
            } catch (Throwable th4) {
                th = th4;
                if (th == null) {
                }
            }
            this.f33944d = true;
            if (th != null) {
                C6523aa.m810a(th);
            }
        }
    }

    /* renamed from: b */
    public final Deflater m741b() {
        return this.f33942b;
    }

    /* renamed from: c */
    private void m739c() {
        C6525c c = this.f33941a.mo653c();
        c.mo678l(8075);
        c.mo677m(8);
        c.mo677m(0);
        c.mo680j(0);
        c.mo677m(0);
        c.mo677m(0);
    }

    /* renamed from: d */
    private void m738d() throws IOException {
        this.f33941a.mo681i((int) this.f33945e.getValue());
        this.f33941a.mo681i((int) this.f33942b.getBytesRead());
    }

    /* renamed from: b */
    private void m740b(C6525c cVar, long j) {
        C6538t tVar = cVar.f33924b;
        while (j > 0) {
            int min = (int) Math.min(j, tVar.f33997e - tVar.f33996d);
            this.f33945e.update(tVar.f33995c, tVar.f33996d, min);
            j -= min;
            tVar = tVar.f34000h;
        }
    }
}
