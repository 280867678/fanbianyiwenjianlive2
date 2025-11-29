package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* renamed from: okio.n */
/* loaded from: classes2.dex */
public final class InflaterSource implements AbstractC6539x {

    /* renamed from: a */
    private final BufferedSource f33963a;

    /* renamed from: b */
    private final Inflater f33964b;

    /* renamed from: c */
    private int f33965c;

    /* renamed from: d */
    private boolean f33966d;

    public InflaterSource(AbstractC6539x xVar, Inflater inflater) {
        this(Okio.m707a(xVar), inflater);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public InflaterSource(BufferedSource eVar, Inflater inflater) {
        if (eVar == null) {
            throw new IllegalArgumentException("source == null");
        } else if (inflater != null) {
            this.f33963a = eVar;
            this.f33964b = inflater;
        } else {
            throw new IllegalArgumentException("inflater == null");
        }
    }

    @Override // okio.AbstractC6539x
    /* renamed from: a */
    public long mo613a(C6525c cVar, long j) throws IOException {
        C6538t g;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        } else if (this.f33966d) {
            throw new IllegalStateException("closed");
        } else if (i == 0) {
            return 0L;
        } else {
            while (true) {
                boolean b = m719b();
                try {
                    g = cVar.m761g(1);
                    int inflate = this.f33964b.inflate(g.f33995c, g.f33997e, (int) Math.min(j, 8192 - g.f33997e));
                    if (inflate <= 0) {
                        if (this.f33964b.finished() || this.f33964b.needsDictionary()) {
                            break;
                        } else if (b) {
                            throw new EOFException("source exhausted prematurely");
                        }
                    } else {
                        g.f33997e += inflate;
                        long j2 = inflate;
                        cVar.f33925c += j2;
                        return j2;
                    }
                } catch (DataFormatException e) {
                    throw new IOException(e);
                }
            }
            m718c();
            if (g.f33996d != g.f33997e) {
                return -1L;
            }
            cVar.f33924b = g.m624c();
            SegmentPool.m621a(g);
            return -1L;
        }
    }

    /* renamed from: b */
    public final boolean m719b() throws IOException {
        if (!this.f33964b.needsInput()) {
            return false;
        }
        m718c();
        if (this.f33964b.getRemaining() != 0) {
            throw new IllegalStateException("?");
        } else if (this.f33963a.mo648g()) {
            return true;
        } else {
            C6538t tVar = this.f33963a.mo653c().f33924b;
            this.f33965c = tVar.f33997e - tVar.f33996d;
            this.f33964b.setInput(tVar.f33995c, tVar.f33996d, this.f33965c);
            return false;
        }
    }

    /* renamed from: c */
    private void m718c() throws IOException {
        int i = this.f33965c;
        if (i != 0) {
            int remaining = i - this.f33964b.getRemaining();
            this.f33965c -= remaining;
            this.f33963a.mo645i(remaining);
        }
    }

    @Override // okio.AbstractC6539x
    /* renamed from: a */
    public C6540y mo614a() {
        return this.f33963a.mo614a();
    }

    @Override // okio.AbstractC6539x, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f33966d) {
            this.f33964b.end();
            this.f33966d = true;
            this.f33963a.close();
        }
    }
}
