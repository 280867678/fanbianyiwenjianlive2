package okio;

import java.io.IOException;
import java.util.zip.Deflater;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* renamed from: okio.f */
/* loaded from: classes2.dex */
public final class DeflaterSink implements Sink {

    /* renamed from: a */
    private final BufferedSink f37453a;

    /* renamed from: b */
    private final Deflater f37454b;

    /* renamed from: c */
    private boolean f37455c;

    public DeflaterSink(Sink wVar, Deflater deflater) {
        this(Okio.m708a(wVar), deflater);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DeflaterSink(BufferedSink dVar, Deflater deflater) {
        if (dVar == null) {
            throw new IllegalArgumentException("source == null");
        } else if (deflater != null) {
            this.f37453a = dVar;
            this.f37454b = deflater;
        } else {
            throw new IllegalArgumentException("inflater == null");
        }
    }

    @Override // okio.Sink
    /* renamed from: a_ */
    public void mo615a_(C7593c cVar, long j) throws IOException {
        C7591aa.m811a(cVar.f37443c, 0L, j);
        while (j > 0) {
            C7606t tVar = cVar.f37442b;
            int min = (int) Math.min(j, tVar.f37515e - tVar.f37514d);
            this.f37454b.setInput(tVar.f37513c, tVar.f37514d, min);
            m747a(false);
            long j2 = min;
            cVar.f37443c -= j2;
            tVar.f37514d += min;
            if (tVar.f37514d == tVar.f37515e) {
                cVar.f37442b = tVar.m624c();
                SegmentPool.m621a(tVar);
            }
            j -= j2;
        }
    }

    @IgnoreJRERequirement
    /* renamed from: a */
    private void m747a(boolean z) throws IOException {
        C7606t g;
        int i;
        C7593c c = this.f37453a.mo653c();
        while (true) {
            g = c.m761g(1);
            if (z) {
                i = this.f37454b.deflate(g.f37513c, g.f37515e, 8192 - g.f37515e, 2);
            } else {
                i = this.f37454b.deflate(g.f37513c, g.f37515e, 8192 - g.f37515e);
            }
            if (i > 0) {
                g.f37515e += i;
                c.f37443c += i;
                this.f37453a.mo693I();
            } else if (this.f37454b.needsInput()) {
                break;
            }
        }
        if (g.f37514d == g.f37515e) {
            c.f37442b = g.m624c();
            SegmentPool.m621a(g);
        }
    }

    @Override // okio.Sink, java.io.Flushable
    public void flush() throws IOException {
        m747a(true);
        this.f37453a.flush();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m746b() throws IOException {
        this.f37454b.finish();
        m747a(false);
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f37455c) {
            Throwable th = null;
            try {
                m746b();
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.f37454b.end();
            } catch (Throwable th3) {
                th = th3;
                if (th == null) {
                }
            }
            try {
                this.f37453a.close();
            } catch (Throwable th4) {
                th = th4;
                if (th == null) {
                }
            }
            this.f37455c = true;
            if (th != null) {
                C7591aa.m810a(th);
            }
        }
    }

    @Override // okio.Sink
    /* renamed from: a */
    public C7608y mo616a() {
        return this.f37453a.mo616a();
    }

    public String toString() {
        return "DeflaterSink(" + this.f37453a + ")";
    }
}
