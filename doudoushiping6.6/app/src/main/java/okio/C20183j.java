package okio;

import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Deflater;

/* renamed from: okio.j */
/* loaded from: classes.dex */
public final class C20183j implements AbstractC20203v {

    /* renamed from: a */
    private final AbstractC20177d f62408a;

    /* renamed from: b */
    private final Deflater f62409b;

    /* renamed from: c */
    private final C20179f f62410c;

    /* renamed from: d */
    private boolean f62411d;

    /* renamed from: e */
    private final CRC32 f62412e = new CRC32();

    public C20183j(AbstractC20203v vVar) {
        if (vVar != null) {
            this.f62409b = new Deflater(-1, true);
            this.f62408a = C20188o.m7402a(vVar);
            this.f62410c = new C20179f(this.f62408a, this.f62409b);
            m7433b();
            return;
        }
        throw new IllegalArgumentException("sink == null");
    }

    @Override // okio.AbstractC20203v
    public void write(C20173c cVar, long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        } else if (j != 0) {
            m7434a(cVar, j);
            this.f62410c.write(cVar, j);
        }
    }

    @Override // okio.AbstractC20203v, java.io.Flushable
    public void flush() throws IOException {
        this.f62410c.flush();
    }

    @Override // okio.AbstractC20203v
    public C20205x timeout() {
        return this.f62408a.timeout();
    }

    @Override // okio.AbstractC20203v, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f62411d) {
            Throwable th = null;
            try {
                this.f62410c.m7440a();
                m7432c();
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.f62409b.end();
            } catch (Throwable th3) {
                th = th3;
                if (th == null) {
                }
            }
            try {
                this.f62408a.close();
            } catch (Throwable th4) {
                th = th4;
                if (th == null) {
                }
            }
            this.f62411d = true;
            if (th != null) {
                C20208z.m7299a(th);
            }
        }
    }

    /* renamed from: a */
    public final Deflater m7435a() {
        return this.f62409b;
    }

    /* renamed from: b */
    private void m7433b() {
        C20173c b = this.f62408a.mo7351b();
        b.mo7372l(8075);
        b.mo7371m(8);
        b.mo7371m(0);
        b.mo7374j(0);
        b.mo7371m(0);
        b.mo7371m(0);
    }

    /* renamed from: c */
    private void m7432c() throws IOException {
        this.f62408a.mo7375i((int) this.f62412e.getValue());
        this.f62408a.mo7375i((int) this.f62409b.getBytesRead());
    }

    /* renamed from: a */
    private void m7434a(C20173c cVar, long j) {
        C20201t tVar = cVar.f62392b;
        while (j > 0) {
            int min = (int) Math.min(j, tVar.f62464e - tVar.f62463d);
            this.f62412e.update(tVar.f62462c, tVar.f62463d, min);
            j -= min;
            tVar = tVar.f62467h;
        }
    }
}
