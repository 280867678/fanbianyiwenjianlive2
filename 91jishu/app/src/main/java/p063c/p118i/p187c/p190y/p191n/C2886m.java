package p063c.p118i.p187c.p190y.p191n;

import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import p063c.p118i.p187c.AbstractC2807v;
import p063c.p118i.p187c.C2783f;
import p063c.p118i.p187c.p188a0.C2768a;
import p063c.p118i.p187c.p188a0.C2771c;
import p063c.p118i.p187c.p190y.p191n.C2875i;
import p063c.p118i.p187c.p194z.C2930a;

/* renamed from: c.i.c.y.n.m */
/* loaded from: classes.dex */
final class C2886m<T> extends AbstractC2807v<T> {

    /* renamed from: a */
    private final C2783f f12377a;

    /* renamed from: b */
    private final AbstractC2807v<T> f12378b;

    /* renamed from: c */
    private final Type f12379c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2886m(C2783f c2783f, AbstractC2807v<T> abstractC2807v, Type type) {
        this.f12377a = c2783f;
        this.f12378b = abstractC2807v;
        this.f12379c = type;
    }

    /* renamed from: g */
    private Type m15850g(Type type, Object obj) {
        return obj != null ? (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class)) ? obj.getClass() : type : type;
    }

    @Override // p063c.p118i.p187c.AbstractC2807v
    /* renamed from: d */
    public T mo15787d(C2768a c2768a) {
        return this.f12378b.mo15787d(c2768a);
    }

    @Override // p063c.p118i.p187c.AbstractC2807v
    /* renamed from: f */
    public void mo15786f(C2771c c2771c, T t) {
        AbstractC2807v<T> abstractC2807v = this.f12378b;
        Type m15850g = m15850g(this.f12379c, t);
        if (m15850g != this.f12379c) {
            abstractC2807v = this.f12377a.m16041k(C2930a.m15772b(m15850g));
            if (abstractC2807v instanceof C2875i.C2877b) {
                AbstractC2807v<T> abstractC2807v2 = this.f12378b;
                if (!(abstractC2807v2 instanceof C2875i.C2877b)) {
                    abstractC2807v = abstractC2807v2;
                }
            }
        }
        abstractC2807v.mo15786f(c2771c, t);
    }
}
