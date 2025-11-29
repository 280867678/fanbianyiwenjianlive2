package a.f.a.h;

import a.f.a.e;
import a.f.a.g;
import a.f.a.h.c;
import b.a.a.a.a;

/* loaded from: classes.dex */
public class j extends l {

    /* renamed from: c  reason: collision with root package name */
    public c f687c;

    /* renamed from: d  reason: collision with root package name */
    public j f688d;

    /* renamed from: e  reason: collision with root package name */
    public float f689e;

    /* renamed from: f  reason: collision with root package name */
    public j f690f;

    /* renamed from: g  reason: collision with root package name */
    public float f691g;
    public j i;
    public int h = 0;
    public k j = null;
    public int k = 1;
    public k l = null;
    public int m = 1;

    public j(c cVar) {
        this.f687c = cVar;
    }

    @Override // a.f.a.h.l
    public void d() {
        int i;
        j jVar;
        j jVar2;
        j jVar3;
        j jVar4;
        j jVar5;
        j jVar6;
        c cVar;
        float f2;
        float f3;
        j jVar7;
        float f4;
        boolean z = true;
        if (this.f694b != 1 && (i = this.h) != 4) {
            k kVar = this.j;
            if (kVar != null) {
                if (kVar.f694b == 1) {
                    this.f689e = this.k * kVar.f692c;
                } else {
                    return;
                }
            }
            k kVar2 = this.l;
            if (kVar2 != null) {
                if (kVar2.f694b == 1) {
                    float f5 = kVar2.f692c;
                } else {
                    return;
                }
            }
            if (i == 1 && ((jVar7 = this.f688d) == null || jVar7.f694b == 1)) {
                if (jVar7 == null) {
                    this.f690f = this;
                    f4 = this.f689e;
                } else {
                    this.f690f = jVar7.f690f;
                    f4 = jVar7.f691g + this.f689e;
                }
                this.f691g = f4;
                a();
                return;
            }
            if (i == 2 && (jVar4 = this.f688d) != null && jVar4.f694b == 1 && (jVar5 = this.i) != null && (jVar6 = jVar5.f688d) != null && jVar6.f694b == 1) {
                this.f690f = jVar4.f690f;
                jVar5.f690f = jVar6.f690f;
                c.b bVar = this.f687c.f652c;
                c.b bVar2 = c.b.RIGHT;
                int i2 = 0;
                if (!(bVar == bVar2 || bVar == c.b.BOTTOM)) {
                    z = false;
                }
                float f6 = z ? jVar4.f691g - jVar6.f691g : jVar6.f691g - jVar4.f691g;
                if (bVar == c.b.LEFT || bVar == bVar2) {
                    f2 = f6 - cVar.f651b.n();
                    f3 = this.f687c.f651b.V;
                } else {
                    f2 = f6 - cVar.f651b.h();
                    f3 = this.f687c.f651b.W;
                }
                i2 = this.f687c.b();
                int b2 = this.i.f687c.b();
                c cVar2 = this.f687c.f653d;
                j jVar8 = this.i;
                if (cVar2 == jVar8.f687c.f653d) {
                    f3 = 0.5f;
                    b2 = 0;
                }
                float f7 = i2;
                float f8 = b2;
                float f9 = (f2 - f7) - f8;
                if (z) {
                    jVar8.f691g = (f9 * f3) + jVar8.f688d.f691g + f8;
                    this.f691g = (this.f688d.f691g - f7) - ((1.0f - f3) * f9);
                } else {
                    this.f691g = (f9 * f3) + this.f688d.f691g + f7;
                    jVar8.f691g = (jVar8.f688d.f691g - f8) - ((1.0f - f3) * f9);
                }
            } else if (i == 3 && (jVar = this.f688d) != null && jVar.f694b == 1 && (jVar2 = this.i) != null && (jVar3 = jVar2.f688d) != null && jVar3.f694b == 1) {
                this.f690f = jVar.f690f;
                jVar2.f690f = jVar3.f690f;
                this.f691g = jVar.f691g + this.f689e;
                jVar2.f691g = jVar3.f691g + jVar2.f689e;
            } else if (i == 5) {
                this.f687c.f651b.u();
                return;
            } else {
                return;
            }
            a();
            this.i.a();
        }
    }

    public void e(e eVar) {
        g gVar = this.f687c.i;
        j jVar = this.f690f;
        if (jVar == null) {
            eVar.e(gVar, (int) (this.f691g + 0.5f));
        } else {
            eVar.d(gVar, eVar.l(jVar.f687c), (int) (this.f691g + 0.5f), 6);
        }
    }

    public void f(int i, j jVar, int i2) {
        this.h = i;
        this.f688d = jVar;
        this.f689e = i2;
        jVar.f693a.add(this);
    }

    public void g(j jVar, int i) {
        this.f688d = jVar;
        this.f689e = i;
        jVar.f693a.add(this);
    }

    public void h(j jVar, int i, k kVar) {
        this.f688d = jVar;
        jVar.f693a.add(this);
        this.j = kVar;
        this.k = i;
        kVar.f693a.add(this);
    }

    public void i() {
        this.f694b = 0;
        this.f693a.clear();
        this.f688d = null;
        this.f689e = 0.0f;
        this.j = null;
        this.k = 1;
        this.l = null;
        this.m = 1;
        this.f690f = null;
        this.f691g = 0.0f;
        this.i = null;
        this.h = 0;
    }

    public void j(j jVar, float f2) {
        int i = this.f694b;
        if (i == 0 || !(this.f690f == jVar || this.f691g == f2)) {
            this.f690f = jVar;
            this.f691g = f2;
            if (i == 1) {
                b();
            }
            a();
        }
    }

    public String k(int i) {
        return i == 1 ? "DIRECT" : i == 2 ? "CENTER" : i == 3 ? "MATCH" : i == 4 ? "CHAIN" : i == 5 ? "BARRIER" : "UNCONNECTED";
    }

    public String toString() {
        String str;
        StringBuilder sb;
        if (this.f694b != 1) {
            sb = a.i("{ ");
            sb.append(this.f687c);
            str = " UNRESOLVED} type: ";
        } else if (this.f690f == this) {
            sb = a.i("[");
            sb.append(this.f687c);
            sb.append(", RESOLVED: ");
            sb.append(this.f691g);
            str = "]  type: ";
        } else {
            sb = a.i("[");
            sb.append(this.f687c);
            sb.append(", RESOLVED: ");
            sb.append(this.f690f);
            sb.append(":");
            sb.append(this.f691g);
            str = "] type: ";
        }
        sb.append(str);
        sb.append(k(this.h));
        return sb.toString();
    }
}
