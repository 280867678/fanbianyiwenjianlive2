package h;

import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Deflater;

/* compiled from: GzipSink.java */
/* loaded from: classes.dex */
public final class k implements x {

    /* renamed from: a  reason: collision with root package name */
    private final d f12489a;

    /* renamed from: b  reason: collision with root package name */
    private final Deflater f12490b;

    /* renamed from: c  reason: collision with root package name */
    private final g f12491c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f12492d;

    /* renamed from: e  reason: collision with root package name */
    private final CRC32 f12493e = new CRC32();

    public k(x xVar) {
        if (xVar != null) {
            this.f12490b = new Deflater(-1, true);
            this.f12489a = p.a(xVar);
            this.f12491c = new g(this.f12489a, this.f12490b);
            g();
            return;
        }
        throw new IllegalArgumentException("sink == null");
    }

    private void a(c cVar, long j2) {
        u uVar = cVar.f12467a;
        while (j2 > 0) {
            int min = (int) Math.min(j2, uVar.f12543c - uVar.f12542b);
            this.f12493e.update(uVar.f12541a, uVar.f12542b, min);
            j2 -= min;
            uVar = uVar.f12546f;
        }
    }

    private void f() throws IOException {
        this.f12489a.b((int) this.f12493e.getValue());
        this.f12489a.b((int) this.f12490b.getBytesRead());
    }

    private void g() {
        c a2 = this.f12489a.a();
        a2.writeShort(8075);
        a2.writeByte(8);
        a2.writeByte(0);
        a2.writeInt(0);
        a2.writeByte(0);
        a2.writeByte(0);
    }

    @Override // h.x
    public z U() {
        return this.f12489a.U();
    }

    @Override // h.x
    public void b(c cVar, long j2) throws IOException {
        if (j2 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j2);
        } else if (j2 != 0) {
            a(cVar, j2);
            this.f12491c.b(cVar, j2);
        }
    }

    @Override // h.x, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f12492d) {
            Throwable th = null;
            try {
                this.f12491c.e();
                f();
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.f12490b.end();
            } catch (Throwable th3) {
                th = th3;
                if (th == null) {
                }
            }
            try {
                this.f12489a.close();
            } catch (Throwable th4) {
                th = th4;
                if (th == null) {
                }
            }
            this.f12492d = true;
            if (th != null) {
                b0.a(th);
            }
        }
    }

    public final Deflater e() {
        return this.f12490b;
    }

    @Override // h.x, java.io.Flushable
    public void flush() throws IOException {
        this.f12491c.flush();
    }
}
