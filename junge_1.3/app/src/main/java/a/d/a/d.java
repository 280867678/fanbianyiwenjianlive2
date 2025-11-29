package a.d.a;

import android.content.res.ColorStateList;
import android.graphics.RectF;

/* loaded from: classes.dex */
public class d implements f {

    /* renamed from: a  reason: collision with root package name */
    public final RectF f543a = new RectF();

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
        h n = n(eVar);
        float f2 = n.f553b;
        float f3 = 0;
        return (((n.f553b * 1.5f) + f3) * 2.0f) + (Math.max(f2, ((f2 * 1.5f) / 2.0f) + n.f552a + f3) * 2.0f);
    }

    @Override // a.d.a.f
    public float d(e eVar) {
        h n = n(eVar);
        float f2 = n.f553b;
        float f3 = 0;
        return ((n.f553b + f3) * 2.0f) + (Math.max(f2, (f2 / 2.0f) + n.f552a + f3) * 2.0f);
    }

    @Override // a.d.a.f
    public void e(e eVar) {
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
        throw null;
    }

    public final h n(e eVar) {
        return (h) eVar.c();
    }
}
