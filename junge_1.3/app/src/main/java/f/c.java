package f;

import b.b.a.a.a;
import d.j.b.d;
import java.io.IOException;

/* loaded from: classes.dex */
public final class c implements w {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ b f3431b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ w f3432c;

    public c(b bVar, w wVar) {
        this.f3431b = bVar;
        this.f3432c = wVar;
    }

    @Override // f.w
    public z b() {
        return this.f3431b;
    }

    @Override // f.w, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        b bVar = this.f3431b;
        bVar.h();
        try {
            this.f3432c.close();
            if (bVar.i()) {
                throw bVar.j(null);
            }
        } catch (IOException e2) {
            if (bVar.i()) {
                throw bVar.j(e2);
            }
        } finally {
            bVar.i();
        }
    }

    @Override // f.w
    public void d(e eVar, long j) {
        d.d(eVar, "source");
        a.i(eVar.f3436c, 0L, j);
        while (true) {
            long j2 = 0;
            if (j > 0) {
                t tVar = eVar.f3435b;
                while (true) {
                    d.b(tVar);
                    if (j2 >= 65536) {
                        break;
                    }
                    j2 += tVar.f3470c - tVar.f3469b;
                    if (j2 >= j) {
                        j2 = j;
                        break;
                    }
                    tVar = tVar.f3473f;
                }
                b bVar = this.f3431b;
                bVar.h();
                try {
                    this.f3432c.d(eVar, j2);
                    if (!bVar.i()) {
                        j -= j2;
                    } else {
                        throw bVar.j(null);
                    }
                } catch (IOException e2) {
                    if (bVar.i()) {
                        throw bVar.j(e2);
                    }
                    throw e2;
                } finally {
                    bVar.i();
                }
            } else {
                return;
            }
        }
    }

    @Override // f.w, java.io.Flushable
    public void flush() {
        b bVar = this.f3431b;
        bVar.h();
        try {
            this.f3432c.flush();
            if (bVar.i()) {
                throw bVar.j(null);
            }
        } catch (IOException e2) {
            if (bVar.i()) {
                throw bVar.j(e2);
            }
        } finally {
            bVar.i();
        }
    }

    public String toString() {
        StringBuilder i = b.a.a.a.a.i("AsyncTimeout.sink(");
        i.append(this.f3432c);
        i.append(')');
        return i.toString();
    }
}
