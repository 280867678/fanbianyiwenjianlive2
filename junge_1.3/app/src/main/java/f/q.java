package f;

import b.b.a.a.a;
import d.j.b.d;
import java.io.OutputStream;

/* loaded from: classes.dex */
public final class q implements w {

    /* renamed from: b  reason: collision with root package name */
    public final OutputStream f3460b;

    /* renamed from: c  reason: collision with root package name */
    public final z f3461c;

    public q(OutputStream outputStream, z zVar) {
        d.d(outputStream, "out");
        d.d(zVar, "timeout");
        this.f3460b = outputStream;
        this.f3461c = zVar;
    }

    @Override // f.w
    public z b() {
        return this.f3461c;
    }

    @Override // f.w, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f3460b.close();
    }

    @Override // f.w
    public void d(e eVar, long j) {
        d.d(eVar, "source");
        a.i(eVar.f3436c, 0L, j);
        while (j > 0) {
            this.f3461c.f();
            t tVar = eVar.f3435b;
            d.b(tVar);
            int min = (int) Math.min(j, tVar.f3470c - tVar.f3469b);
            this.f3460b.write(tVar.f3468a, tVar.f3469b, min);
            int i = tVar.f3469b + min;
            tVar.f3469b = i;
            long j2 = min;
            j -= j2;
            eVar.f3436c -= j2;
            if (i == tVar.f3470c) {
                eVar.f3435b = tVar.a();
                u.a(tVar);
            }
        }
    }

    @Override // f.w, java.io.Flushable
    public void flush() {
        this.f3460b.flush();
    }

    public String toString() {
        StringBuilder i = b.a.a.a.a.i("sink(");
        i.append(this.f3460b);
        i.append(')');
        return i.toString();
    }
}
