package okio;

import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Deflater;

/* compiled from: GzipSink.java */
/* loaded from: classes2.dex */
public final class j implements w {
    private final d o0;
    private final Deflater p0;
    private final f q0;
    private boolean r0;
    private final CRC32 s0 = new CRC32();

    public j(w wVar) {
        if (wVar != null) {
            this.p0 = new Deflater(-1, true);
            this.o0 = o.a(wVar);
            this.q0 = new f(this.o0, this.p0);
            h();
            return;
        }
        throw new IllegalArgumentException("sink == null");
    }

    private void g() throws IOException {
        this.o0.b((int) this.s0.getValue());
        this.o0.b((int) this.p0.getBytesRead());
    }

    private void h() {
        c c2 = this.o0.c();
        c2.writeShort(8075);
        c2.writeByte(8);
        c2.writeByte(0);
        c2.writeInt(0);
        c2.writeByte(0);
        c2.writeByte(0);
    }

    @Override // okio.w
    public y a() {
        return this.o0.a();
    }

    @Override // okio.w
    public void b(c cVar, long j) throws IOException {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        } else if (i != 0) {
            a(cVar, j);
            this.q0.b(cVar, j);
        }
    }

    @Override // okio.w, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.r0) {
            Throwable th = null;
            try {
                this.q0.b();
                g();
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.p0.end();
            } catch (Throwable th3) {
                th = th3;
                if (th == null) {
                }
            }
            try {
                this.o0.close();
            } catch (Throwable th4) {
                th = th4;
                if (th == null) {
                }
            }
            this.r0 = true;
            if (th != null) {
                a0.a(th);
            }
        }
    }

    @Override // okio.w, java.io.Flushable
    public void flush() throws IOException {
        this.q0.flush();
    }

    private void a(c cVar, long j) {
        t tVar = cVar.o0;
        while (j > 0) {
            int min = (int) Math.min(j, tVar.f10585c - tVar.f10584b);
            this.s0.update(tVar.f10583a, tVar.f10584b, min);
            j -= min;
            tVar = tVar.f;
        }
    }

    public final Deflater b() {
        return this.p0;
    }
}
