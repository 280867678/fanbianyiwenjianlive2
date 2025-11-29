package okio;

import java.io.IOException;
import java.util.zip.Deflater;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* renamed from: okio.f */
/* loaded from: classes2.dex */
public final class DeflaterSink implements Sink {

    /* renamed from: a */
    private final BufferedSink f33935a;

    /* renamed from: b */
    private final Deflater f33936b;

    /* renamed from: c */
    private boolean f33937c;

    public DeflaterSink(Sink wVar, Deflater deflater) {
        this(Okio.m708a(wVar), deflater);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DeflaterSink(BufferedSink dVar, Deflater deflater) {
        if (dVar == null) {
            throw new IllegalArgumentException("source == null");
        } else if (deflater != null) {
            this.f33935a = dVar;
            this.f33936b = deflater;
        } else {
            throw new IllegalArgumentException("inflater == null");
        }
    }

    @Override // okio.Sink
    /* renamed from: a_ */
    public void mo615a_(C6525c cVar, long j) throws IOException {
        C6523aa.m811a(cVar.f33925c, 0L, j);
        while (j > 0) {
            C6538t tVar = cVar.f33924b;
            int min = (int) Math.min(j, tVar.f33997e - tVar.f33996d);
            this.f33936b.setInput(tVar.f33995c, tVar.f33996d, min);
            m747a(false);
            long j2 = min;
            cVar.f33925c -= j2;
            tVar.f33996d += min;
            if (tVar.f33996d == tVar.f33997e) {
                cVar.f33924b = tVar.m624c();
                SegmentPool.m621a(tVar);
            }
            j -= j2;
        }
    }

    @IgnoreJRERequirement
    /* renamed from: a */
    private void m747a(boolean z) throws IOException {
        C6538t g;
        int i;
        C6525c c = this.f33935a.mo653c();
        while (true) {
            g = c.m761g(1);
            if (z) {
                i = this.f33936b.deflate(g.f33995c, g.f33997e, 8192 - g.f33997e, 2);
            } else {
                i = this.f33936b.deflate(g.f33995c, g.f33997e, 8192 - g.f33997e);
            }
            if (i > 0) {
                g.f33997e += i;
                c.f33925c += i;
                this.f33935a.mo693I();
            } else if (this.f33936b.needsInput()) {
                break;
            }
        }
        if (g.f33996d == g.f33997e) {
            c.f33924b = g.m624c();
            SegmentPool.m621a(g);
        }
    }

    @Override // okio.Sink, java.io.Flushable
    public void flush() throws IOException {
        m747a(true);
        this.f33935a.flush();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m746b() throws IOException {
        this.f33936b.finish();
        m747a(false);
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f33937c) {
            Throwable th = null;
            try {
                m746b();
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.f33936b.end();
            } catch (Throwable th3) {
                th = th3;
                if (th == null) {
                }
            }
            try {
                this.f33935a.close();
            } catch (Throwable th4) {
                th = th4;
                if (th == null) {
                }
            }
            this.f33937c = true;
            if (th != null) {
                C6523aa.m810a(th);
            }
        }
    }

    @Override // okio.Sink
    /* renamed from: a */
    public C6540y mo616a() {
        return this.f33935a.mo616a();
    }

    public String toString() {
        return "DeflaterSink(" + this.f33935a + ")";
    }
}
