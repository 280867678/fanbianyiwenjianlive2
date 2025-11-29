package f;

import b.a.a.a.a;
import java.io.IOException;

/* loaded from: classes.dex */
public final class d implements y {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ b f3433b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ y f3434c;

    public d(b bVar, y yVar) {
        this.f3433b = bVar;
        this.f3434c = yVar;
    }

    @Override // f.y
    public z b() {
        return this.f3433b;
    }

    @Override // f.y, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        b bVar = this.f3433b;
        bVar.h();
        try {
            this.f3434c.close();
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

    @Override // f.y
    public long g(e eVar, long j) {
        d.j.b.d.d(eVar, "sink");
        b bVar = this.f3433b;
        bVar.h();
        try {
            long g2 = this.f3434c.g(eVar, j);
            if (!bVar.i()) {
                return g2;
            }
            throw bVar.j(null);
        } catch (IOException e2) {
            if (!bVar.i()) {
                throw e2;
            }
            throw bVar.j(e2);
        } finally {
            bVar.i();
        }
    }

    public String toString() {
        StringBuilder i = a.i("AsyncTimeout.source(");
        i.append(this.f3434c);
        i.append(')');
        return i.toString();
    }
}
