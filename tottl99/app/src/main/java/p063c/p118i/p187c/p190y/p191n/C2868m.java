package p063c.p118i.p187c.p190y.p191n;

import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import p063c.p118i.p187c.AbstractC2789v;
import p063c.p118i.p187c.C2765f;
import p063c.p118i.p187c.p188a0.C2750a;
import p063c.p118i.p187c.p188a0.C2753c;
import p063c.p118i.p187c.p190y.p191n.C2857i;
import p063c.p118i.p187c.p194z.C2912a;

/* renamed from: c.i.c.y.n.m */
/* loaded from: classes.dex */
final class C2868m<T> extends AbstractC2789v<T> {

    /* renamed from: a */
    private final C2765f f12371a;

    /* renamed from: b */
    private final AbstractC2789v<T> f12372b;

    /* renamed from: c */
    private final Type f12373c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2868m(C2765f c2765f, AbstractC2789v<T> abstractC2789v, Type type) {
        this.f12371a = c2765f;
        this.f12372b = abstractC2789v;
        this.f12373c = type;
    }

    /* renamed from: g */
    private Type m13787g(Type type, Object obj) {
        return obj != null ? (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class)) ? obj.getClass() : type : type;
    }

    @Override // p063c.p118i.p187c.AbstractC2789v
    /* renamed from: d */
    public T mo9816d(C2750a c2750a) {
        return this.f12372b.mo9816d(c2750a);
    }

    @Override // p063c.p118i.p187c.AbstractC2789v
    /* renamed from: f */
    public void mo9817f(C2753c c2753c, T t) {
        AbstractC2789v<T> abstractC2789v = this.f12372b;
        Type m13787g = m13787g(this.f12373c, t);
        if (m13787g != this.f12373c) {
            abstractC2789v = this.f12371a.mo9870k(C2912a.m13934b(m13787g));
            if (abstractC2789v instanceof C2857i.C2859b) {
                AbstractC2789v<T> abstractC2789v2 = this.f12372b;
                if (!(abstractC2789v2 instanceof C2857i.C2859b)) {
                    abstractC2789v = abstractC2789v2;
                }
            }
        }
        abstractC2789v.mo9817f(c2753c, t);
    }
}
