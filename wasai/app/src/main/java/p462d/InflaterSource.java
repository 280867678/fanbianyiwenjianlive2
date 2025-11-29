package p462d;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* renamed from: d.k */
/* loaded from: classes2.dex */
public final class InflaterSource implements Source {

    /* renamed from: a */
    private final BufferedSource f26241a;

    /* renamed from: b */
    private final Inflater f26242b;

    /* renamed from: c */
    private int f26243c;

    /* renamed from: d */
    private boolean f26244d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public InflaterSource(BufferedSource eVar, Inflater inflater) {
        if (eVar == null) {
            throw new IllegalArgumentException("source == null");
        } else if (inflater != null) {
            this.f26241a = eVar;
            this.f26242b = inflater;
        } else {
            throw new IllegalArgumentException("inflater == null");
        }
    }

    @Override // p462d.Source
    /* renamed from: a */
    public long mo184a(Buffer cVar, long j) throws IOException {
        Segment f;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        } else if (this.f26244d) {
            throw new IllegalStateException("closed");
        } else if (i == 0) {
            return 0L;
        } else {
            while (true) {
                boolean a = m262a();
                try {
                    f = cVar.m292f(1);
                    int inflate = this.f26242b.inflate(f.f26258a, f.f26260c, 8192 - f.f26260c);
                    if (inflate <= 0) {
                        if (this.f26242b.finished() || this.f26242b.needsDictionary()) {
                            break;
                        } else if (a) {
                            throw new EOFException("source exhausted prematurely");
                        }
                    } else {
                        f.f26260c += inflate;
                        long j2 = inflate;
                        cVar.f26227b += j2;
                        return j2;
                    }
                } catch (DataFormatException e) {
                    throw new IOException(e);
                }
            }
            m261b();
            if (f.f26259b != f.f26260c) {
                return -1L;
            }
            cVar.f26226a = f.m206a();
            SegmentPool.m200a(f);
            return -1L;
        }
    }

    /* renamed from: a */
    public boolean m262a() throws IOException {
        if (!this.f26242b.needsInput()) {
            return false;
        }
        m261b();
        if (this.f26242b.getRemaining() != 0) {
            throw new IllegalStateException("?");
        } else if (this.f26241a.mo221d()) {
            return true;
        } else {
            Segment oVar = this.f26241a.mo224b().f26226a;
            this.f26243c = oVar.f26260c - oVar.f26259b;
            this.f26242b.setInput(oVar.f26258a, oVar.f26259b, this.f26243c);
            return false;
        }
    }

    /* renamed from: b */
    private void m261b() throws IOException {
        int i = this.f26243c;
        if (i != 0) {
            int remaining = i - this.f26242b.getRemaining();
            this.f26243c -= remaining;
            this.f26241a.mo213i(remaining);
        }
    }

    @Override // p462d.Source
    public Timeout timeout() {
        return this.f26241a.timeout();
    }

    @Override // p462d.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f26244d) {
            this.f26242b.end();
            this.f26244d = true;
            this.f26241a.close();
        }
    }
}
