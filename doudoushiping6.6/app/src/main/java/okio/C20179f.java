package okio;

import java.io.IOException;
import java.util.zip.Deflater;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* renamed from: okio.f */
/* loaded from: classes.dex */
public final class C20179f implements AbstractC20203v {

    /* renamed from: a */
    private final AbstractC20177d f62403a;

    /* renamed from: b */
    private final Deflater f62404b;

    /* renamed from: c */
    private boolean f62405c;

    public C20179f(AbstractC20203v vVar, Deflater deflater) {
        this(C20188o.m7402a(vVar), deflater);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20179f(AbstractC20177d dVar, Deflater deflater) {
        if (dVar == null) {
            throw new IllegalArgumentException("source == null");
        } else if (deflater != null) {
            this.f62403a = dVar;
            this.f62404b = deflater;
        } else {
            throw new IllegalArgumentException("inflater == null");
        }
    }

    @Override // okio.AbstractC20203v
    public void write(C20173c cVar, long j) throws IOException {
        C20208z.m7300a(cVar.f62393c, 0L, j);
        while (j > 0) {
            C20201t tVar = cVar.f62392b;
            int min = (int) Math.min(j, tVar.f62464e - tVar.f62463d);
            this.f62404b.setInput(tVar.f62462c, tVar.f62463d, min);
            m7439a(false);
            long j2 = min;
            cVar.f62393c -= j2;
            tVar.f62463d += min;
            if (tVar.f62463d == tVar.f62464e) {
                cVar.f62392b = tVar.m7318c();
                C20202u.m7315a(tVar);
            }
            j -= j2;
        }
    }

    @IgnoreJRERequirement
    /* renamed from: a */
    private void m7439a(boolean z) throws IOException {
        C20201t g;
        int i;
        C20173c b = this.f62403a.mo7351b();
        while (true) {
            g = b.m7455g(1);
            if (z) {
                i = this.f62404b.deflate(g.f62462c, g.f62464e, 8192 - g.f62464e, 2);
            } else {
                i = this.f62404b.deflate(g.f62462c, g.f62464e, 8192 - g.f62464e);
            }
            if (i > 0) {
                g.f62464e += i;
                b.f62393c += i;
                this.f62403a.mo7387H();
            } else if (this.f62404b.needsInput()) {
                break;
            }
        }
        if (g.f62463d == g.f62464e) {
            b.f62392b = g.m7318c();
            C20202u.m7315a(g);
        }
    }

    @Override // okio.AbstractC20203v, java.io.Flushable
    public void flush() throws IOException {
        m7439a(true);
        this.f62403a.flush();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m7440a() throws IOException {
        this.f62404b.finish();
        m7439a(false);
    }

    @Override // okio.AbstractC20203v, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f62405c) {
            Throwable th = null;
            try {
                m7440a();
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.f62404b.end();
            } catch (Throwable th3) {
                th = th3;
                if (th == null) {
                }
            }
            try {
                this.f62403a.close();
            } catch (Throwable th4) {
                th = th4;
                if (th == null) {
                }
            }
            this.f62405c = true;
            if (th != null) {
                C20208z.m7299a(th);
            }
        }
    }

    @Override // okio.AbstractC20203v
    public C20205x timeout() {
        return this.f62403a.timeout();
    }

    public String toString() {
        return "DeflaterSink(" + this.f62403a + ")";
    }
}
