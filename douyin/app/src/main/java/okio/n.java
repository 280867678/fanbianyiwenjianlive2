package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* compiled from: InflaterSource.java */
/* loaded from: classes2.dex */
public final class n implements x {
    private final e o0;
    private final Inflater p0;
    private int q0;
    private boolean r0;

    public n(x xVar, Inflater inflater) {
        this(o.a(xVar), inflater);
    }

    private void d() throws IOException {
        int i = this.q0;
        if (i != 0) {
            int remaining = i - this.p0.getRemaining();
            this.q0 -= remaining;
            this.o0.skip(remaining);
        }
    }

    @Override // okio.x
    public y a() {
        return this.o0.a();
    }

    public final boolean b() throws IOException {
        if (!this.p0.needsInput()) {
            return false;
        }
        d();
        if (this.p0.getRemaining() != 0) {
            throw new IllegalStateException("?");
        } else if (this.o0.h()) {
            return true;
        } else {
            t tVar = this.o0.c().o0;
            int i = tVar.f10585c;
            int i2 = tVar.f10584b;
            this.q0 = i - i2;
            this.p0.setInput(tVar.f10583a, i2, this.q0);
            return false;
        }
    }

    @Override // okio.x
    public long c(c cVar, long j) throws IOException {
        t e;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        } else if (this.r0) {
            throw new IllegalStateException("closed");
        } else if (i == 0) {
            return 0L;
        } else {
            while (true) {
                boolean b2 = b();
                try {
                    e = cVar.e(1);
                    int inflate = this.p0.inflate(e.f10583a, e.f10585c, (int) Math.min(j, 8192 - e.f10585c));
                    if (inflate <= 0) {
                        if (this.p0.finished() || this.p0.needsDictionary()) {
                            break;
                        } else if (b2) {
                            throw new EOFException("source exhausted prematurely");
                        }
                    } else {
                        e.f10585c += inflate;
                        long j2 = inflate;
                        cVar.p0 += j2;
                        return j2;
                    }
                } catch (DataFormatException e2) {
                    throw new IOException(e2);
                }
            }
            d();
            if (e.f10584b != e.f10585c) {
                return -1L;
            }
            cVar.o0 = e.b();
            u.a(e);
            return -1L;
        }
    }

    @Override // okio.x, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.r0) {
            this.p0.end();
            this.r0 = true;
            this.o0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(e eVar, Inflater inflater) {
        if (eVar == null) {
            throw new IllegalArgumentException("source == null");
        } else if (inflater != null) {
            this.o0 = eVar;
            this.p0 = inflater;
        } else {
            throw new IllegalArgumentException("inflater == null");
        }
    }
}
