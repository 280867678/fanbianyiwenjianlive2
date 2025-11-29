package b.b.a.c.c;

import b.b.a.a.a;
import b.b.a.a.c;
import b.b.a.c.b;
import b.b.a.l;
import b.b.a.u;
import b.b.a.w;
import java.util.HashMap;

/* loaded from: classes2.dex */
public abstract class m extends u implements j, a {
    public String h;
    public l j;
    public String n;
    public b.b.a.c.a.a o;
    public b i = new b();
    public a l = new k(this);
    public w.a m = new l(this);

    public m() {
        new HashMap();
    }

    public abstract b.b.a.c.a.a a(b bVar);

    @Override // b.b.a.q, b.b.a.p
    public void a(c cVar) {
        this.j.a(cVar);
    }

    public void a(Exception exc) {
        b(exc);
    }

    public abstract b.b.a.c.a.a b(b bVar);

    public void b(l lVar) {
        this.j = lVar;
        w wVar = new w();
        this.j.a(wVar);
        wVar.a(this.m);
        this.j.a(new a.C0004a());
    }

    @Override // b.b.a.p
    public void d() {
        this.j.d();
    }

    @Override // b.b.a.u, b.b.a.p
    public boolean f() {
        return this.j.f();
    }

    @Override // b.b.a.q, b.b.a.p
    public c g() {
        return this.j.g();
    }

    @Override // b.b.a.c.c.j
    public String getMethod() {
        return this.n;
    }

    @Override // b.b.a.c.c.j
    public b i() {
        return this.i;
    }

    public b.b.a.c.a.a k() {
        return this.o;
    }

    public String l() {
        return this.h;
    }

    public abstract void m();

    public void n() {
        System.out.println("not http!");
    }

    @Override // b.b.a.u, b.b.a.p
    public void pause() {
        this.j.pause();
    }

    public String toString() {
        b bVar = this.i;
        return bVar == null ? super.toString() : bVar.e(this.h);
    }
}
