package a.f.a.h;

import a.f.a.b;
import a.f.a.e;
import a.f.a.h.c;
import a.f.a.h.d;
import com.junge.algorithmAide.db.DaoMaster;

/* loaded from: classes.dex */
public class g extends d {
    public float i0 = -1.0f;
    public int j0 = -1;
    public int k0 = -1;
    public c l0 = this.t;
    public int m0 = 0;

    public g() {
        this.B.clear();
        this.B.add(this.l0);
        int length = this.A.length;
        for (int i = 0; i < length; i++) {
            this.A[i] = this.l0;
        }
    }

    @Override // a.f.a.h.d
    public void E(e eVar) {
        if (this.D != null) {
            int o = eVar.o(this.l0);
            if (this.m0 == 1) {
                this.I = o;
                this.J = 0;
                w(this.D.h());
                C(0);
                return;
            }
            this.I = 0;
            this.J = o;
            C(this.D.n());
            w(0);
        }
    }

    public void F(int i) {
        if (this.m0 != i) {
            this.m0 = i;
            this.B.clear();
            this.l0 = this.m0 == 1 ? this.s : this.t;
            this.B.add(this.l0);
            int length = this.A.length;
            for (int i2 = 0; i2 < length; i2++) {
                this.A[i2] = this.l0;
            }
        }
    }

    @Override // a.f.a.h.d
    public void a(e eVar) {
        d.a aVar = d.a.WRAP_CONTENT;
        e eVar2 = (e) this.D;
        if (eVar2 != null) {
            c f2 = eVar2.f(c.b.LEFT);
            c f3 = eVar2.f(c.b.RIGHT);
            d dVar = this.D;
            boolean z = true;
            z = dVar != null && dVar.C[0] == aVar;
            if (this.m0 == 0) {
                f2 = eVar2.f(c.b.TOP);
                f3 = eVar2.f(c.b.BOTTOM);
                d dVar2 = this.D;
                if (dVar2 == null || dVar2.C[1] != aVar) {
                    z = false;
                }
            }
            if (this.j0 != -1) {
                a.f.a.g l = eVar.l(this.l0);
                eVar.d(l, eVar.l(f2), this.j0, 6);
                if (z) {
                    eVar.f(eVar.l(f3), l, 0, 5);
                }
            } else if (this.k0 != -1) {
                a.f.a.g l2 = eVar.l(this.l0);
                a.f.a.g l3 = eVar.l(f3);
                eVar.d(l2, l3, -this.k0, 6);
                if (z) {
                    eVar.f(l2, eVar.l(f2), 0, 5);
                    eVar.f(l3, l2, 0, 5);
                }
            } else if (this.i0 != -1.0f) {
                a.f.a.g l4 = eVar.l(this.l0);
                a.f.a.g l5 = eVar.l(f2);
                a.f.a.g l6 = eVar.l(f3);
                float f4 = this.i0;
                b m = eVar.m();
                m.f616c.h(l4, -1.0f);
                m.f616c.h(l5, 1.0f - f4);
                m.f616c.h(l6, f4);
                eVar.c(m);
            }
        }
    }

    @Override // a.f.a.h.d
    public boolean b() {
        return true;
    }

    @Override // a.f.a.h.d
    public void c(int i) {
        int i2;
        j jVar;
        c cVar;
        j jVar2;
        c cVar2;
        j jVar3;
        int i3;
        c cVar3;
        d.a aVar = d.a.FIXED;
        d dVar = this.D;
        if (dVar != null) {
            if (this.m0 == 1) {
                this.t.f650a.f(1, dVar.t.f650a, 0);
                this.v.f650a.f(1, dVar.t.f650a, 0);
                int i4 = this.j0;
                if (i4 != -1) {
                    this.s.f650a.f(1, dVar.s.f650a, i4);
                    jVar2 = this.u.f650a;
                    cVar3 = dVar.s;
                    jVar3 = cVar3.f650a;
                    i3 = this.j0;
                } else {
                    int i5 = this.k0;
                    if (i5 != -1) {
                        this.s.f650a.f(1, dVar.u.f650a, -i5);
                        jVar2 = this.u.f650a;
                        cVar2 = dVar.u;
                        jVar3 = cVar2.f650a;
                        i3 = -this.k0;
                    } else if (this.i0 != -1.0f && dVar.i() == aVar) {
                        i2 = (int) (dVar.E * this.i0);
                        this.s.f650a.f(1, dVar.s.f650a, i2);
                        jVar = this.u.f650a;
                        cVar = dVar.s;
                        jVar.f(1, cVar.f650a, i2);
                        return;
                    } else {
                        return;
                    }
                }
            } else {
                this.s.f650a.f(1, dVar.s.f650a, 0);
                this.u.f650a.f(1, dVar.s.f650a, 0);
                int i6 = this.j0;
                if (i6 != -1) {
                    this.t.f650a.f(1, dVar.t.f650a, i6);
                    jVar2 = this.v.f650a;
                    cVar3 = dVar.t;
                    jVar3 = cVar3.f650a;
                    i3 = this.j0;
                } else {
                    int i7 = this.k0;
                    if (i7 != -1) {
                        this.t.f650a.f(1, dVar.v.f650a, -i7);
                        jVar2 = this.v.f650a;
                        cVar2 = dVar.v;
                        jVar3 = cVar2.f650a;
                        i3 = -this.k0;
                    } else if (this.i0 != -1.0f && dVar.m() == aVar) {
                        i2 = (int) (dVar.F * this.i0);
                        this.t.f650a.f(1, dVar.t.f650a, i2);
                        jVar = this.v.f650a;
                        cVar = dVar.t;
                        jVar.f(1, cVar.f650a, i2);
                        return;
                    } else {
                        return;
                    }
                }
            }
            jVar2.f(1, jVar3, i3);
        }
    }

    @Override // a.f.a.h.d
    public c f(c.b bVar) {
        switch (bVar.ordinal()) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
            case DaoMaster.SCHEMA_VERSION /* 1 */:
            case 3:
                if (this.m0 == 1) {
                    return this.l0;
                }
                break;
            case 2:
            case 4:
                if (this.m0 == 0) {
                    return this.l0;
                }
                break;
        }
        throw new AssertionError(bVar.name());
    }
}
