package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* renamed from: okio.n */
/* loaded from: classes2.dex */
public final class InflaterSource implements AbstractC7607x {

    /* renamed from: a */
    private final BufferedSource f37481a;

    /* renamed from: b */
    private final Inflater f37482b;

    /* renamed from: c */
    private int f37483c;

    /* renamed from: d */
    private boolean f37484d;

    public InflaterSource(AbstractC7607x xVar, Inflater inflater) {
        this(Okio.m707a(xVar), inflater);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public InflaterSource(BufferedSource eVar, Inflater inflater) {
        if (eVar == null) {
            throw new IllegalArgumentException("source == null");
        } else if (inflater != null) {
            this.f37481a = eVar;
            this.f37482b = inflater;
        } else {
            throw new IllegalArgumentException("inflater == null");
        }
    }

    @Override // okio.AbstractC7607x
    /* renamed from: a */
    public long mo613a(C7593c cVar, long j) throws IOException {
        C7606t g;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        } else if (this.f37484d) {
            throw new IllegalStateException("closed");
        } else if (i == 0) {
            return 0L;
        } else {
            while (true) {
                boolean b = m719b();
                try {
                    g = cVar.m761g(1);
                    int inflate = this.f37482b.inflate(g.f37513c, g.f37515e, (int) Math.min(j, 8192 - g.f37515e));
                    if (inflate <= 0) {
                        if (this.f37482b.finished() || this.f37482b.needsDictionary()) {
                            break;
                        } else if (b) {
                            throw new EOFException("source exhausted prematurely");
                        }
                    } else {
                        g.f37515e += inflate;
                        long j2 = inflate;
                        cVar.f37443c += j2;
                        return j2;
                    }
                } catch (DataFormatException e) {
                    throw new IOException(e);
                }
            }
            m718c();
            if (g.f37514d != g.f37515e) {
                return -1L;
            }
            cVar.f37442b = g.m624c();
            SegmentPool.m621a(g);
            return -1L;
        }
    }

    /* renamed from: b */
    public final boolean m719b() throws IOException {
        if (!this.f37482b.needsInput()) {
            return false;
        }
        m718c();
        if (this.f37482b.getRemaining() != 0) {
            throw new IllegalStateException("?");
        } else if (this.f37481a.mo648g()) {
            return true;
        } else {
            C7606t tVar = this.f37481a.mo653c().f37442b;
            this.f37483c = tVar.f37515e - tVar.f37514d;
            this.f37482b.setInput(tVar.f37513c, tVar.f37514d, this.f37483c);
            return false;
        }
    }

    /* renamed from: c */
    private void m718c() throws IOException {
        int i = this.f37483c;
        if (i != 0) {
            int remaining = i - this.f37482b.getRemaining();
            this.f37483c -= remaining;
            this.f37481a.mo645i(remaining);
        }
    }

    @Override // okio.AbstractC7607x
    /* renamed from: a */
    public C7608y mo614a() {
        return this.f37481a.mo614a();
    }

    @Override // okio.AbstractC7607x, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f37484d) {
            this.f37482b.end();
            this.f37484d = true;
            this.f37481a.close();
        }
    }
}
