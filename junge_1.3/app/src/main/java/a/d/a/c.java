package a.d.a;

import android.content.res.ColorStateList;

/* loaded from: classes.dex */
public class c implements f {
    @Override // a.d.a.f
    public float a(e eVar) {
        throw null;
    }

    @Override // a.d.a.f
    public float b(e eVar) {
        throw null;
    }

    @Override // a.d.a.f
    public float c(e eVar) {
        throw null;
    }

    @Override // a.d.a.f
    public float d(e eVar) {
        throw null;
    }

    @Override // a.d.a.f
    public void e(e eVar) {
        throw null;
    }

    @Override // a.d.a.f
    public ColorStateList f(e eVar) {
        throw null;
    }

    @Override // a.d.a.f
    public void g(e eVar, float f2) {
        throw null;
    }

    @Override // a.d.a.f
    public void h(e eVar, float f2) {
        throw null;
    }

    @Override // a.d.a.f
    public void i(e eVar) {
        throw null;
    }

    @Override // a.d.a.f
    public void j(e eVar, ColorStateList colorStateList) {
        throw null;
    }

    @Override // a.d.a.f
    public float k(e eVar) {
        throw null;
    }

    @Override // a.d.a.f
    public void l(e eVar, float f2) {
        g n = n(eVar);
        boolean a2 = eVar.a();
        boolean d2 = eVar.d();
        if (f2 != n.f545b || n.f546c != a2 || n.f547d != d2) {
            n.f545b = f2;
            n.f546c = a2;
            n.f547d = d2;
            n.b(null);
            throw null;
        } else if (!eVar.a()) {
            eVar.b(0, 0, 0, 0);
        } else {
            float f3 = n(eVar).f545b;
            float f4 = n(eVar).f544a;
            int ceil = (int) Math.ceil(h.a(f3, f4, eVar.d()));
            int ceil2 = (int) Math.ceil(h.b(f3, f4, eVar.d()));
            eVar.b(ceil, ceil2, ceil, ceil2);
        }
    }

    @Override // a.d.a.f
    public void m() {
    }

    public final g n(e eVar) {
        return (g) eVar.c();
    }
}
