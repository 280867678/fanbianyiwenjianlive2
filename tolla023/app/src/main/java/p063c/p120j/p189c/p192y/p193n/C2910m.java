package p063c.p120j.p189c.p192y.p193n;

import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import p063c.p120j.p189c.AbstractC2831v;
import p063c.p120j.p189c.C2807f;
import p063c.p120j.p189c.p190a0.C2792a;
import p063c.p120j.p189c.p190a0.C2795c;
import p063c.p120j.p189c.p192y.p193n.C2899i;
import p063c.p120j.p189c.p196z.C2954a;

/* renamed from: c.j.c.y.n.m */
/* loaded from: classes.dex */
final class C2910m<T> extends AbstractC2831v<T> {

    /* renamed from: a */
    private final C2807f f12405a;

    /* renamed from: b */
    private final AbstractC2831v<T> f12406b;

    /* renamed from: c */
    private final Type f12407c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2910m(C2807f c2807f, AbstractC2831v<T> abstractC2831v, Type type) {
        this.f12405a = c2807f;
        this.f12406b = abstractC2831v;
        this.f12407c = type;
    }

    /* renamed from: g */
    private Type m16857g(Type type, Object obj) {
        return obj != null ? (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class)) ? obj.getClass() : type : type;
    }

    @Override // p063c.p120j.p189c.AbstractC2831v
    /* renamed from: d */
    public T mo16794d(C2792a c2792a) {
        return this.f12406b.mo16794d(c2792a);
    }

    @Override // p063c.p120j.p189c.AbstractC2831v
    /* renamed from: f */
    public void mo16793f(C2795c c2795c, T t) {
        AbstractC2831v<T> abstractC2831v = this.f12406b;
        Type m16857g = m16857g(this.f12407c, t);
        if (m16857g != this.f12407c) {
            abstractC2831v = this.f12405a.m17048k(C2954a.m16779b(m16857g));
            if (abstractC2831v instanceof C2899i.C2901b) {
                AbstractC2831v<T> abstractC2831v2 = this.f12406b;
                if (!(abstractC2831v2 instanceof C2899i.C2901b)) {
                    abstractC2831v = abstractC2831v2;
                }
            }
        }
        abstractC2831v.mo16793f(c2795c, t);
    }
}
