package p063c.p120j.p189c.p192y.p193n;

import p063c.p120j.p189c.AbstractC2818k;
import p063c.p120j.p189c.AbstractC2826s;
import p063c.p120j.p189c.AbstractC2831v;
import p063c.p120j.p189c.AbstractC2833w;
import p063c.p120j.p189c.C2807f;
import p063c.p120j.p189c.p191x.AbstractC2835b;
import p063c.p120j.p189c.p192y.C2844c;
import p063c.p120j.p189c.p196z.C2954a;

/* renamed from: c.j.c.y.n.d */
/* loaded from: classes.dex */
public final class C2889d implements AbstractC2833w {

    /* renamed from: a */
    private final C2844c f12355a;

    public C2889d(C2844c c2844c) {
        this.f12355a = c2844c;
    }

    @Override // p063c.p120j.p189c.AbstractC2833w
    /* renamed from: a */
    public <T> AbstractC2831v<T> mo16790a(C2807f c2807f, C2954a<T> c2954a) {
        AbstractC2835b abstractC2835b = (AbstractC2835b) c2954a.m16778c().getAnnotation(AbstractC2835b.class);
        if (abstractC2835b == null) {
            return null;
        }
        return (AbstractC2831v<T>) m16910b(this.f12355a, c2807f, c2954a, abstractC2835b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public AbstractC2831v<?> m16910b(C2844c c2844c, C2807f c2807f, C2954a<?> c2954a, AbstractC2835b abstractC2835b) {
        AbstractC2831v<?> c2907l;
        Object mo16928a = c2844c.m16966a(C2954a.m16780a(abstractC2835b.value())).mo16928a();
        if (mo16928a instanceof AbstractC2831v) {
            c2907l = (AbstractC2831v) mo16928a;
        } else if (mo16928a instanceof AbstractC2833w) {
            c2907l = ((AbstractC2833w) mo16928a).mo16790a(c2807f, c2954a);
        } else {
            boolean z = mo16928a instanceof AbstractC2826s;
            if (!z && !(mo16928a instanceof AbstractC2818k)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + mo16928a.getClass().getName() + " as a @JsonAdapter for " + c2954a.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            AbstractC2818k abstractC2818k = null;
            AbstractC2826s abstractC2826s = z ? (AbstractC2826s) mo16928a : null;
            if (mo16928a instanceof AbstractC2818k) {
                abstractC2818k = (AbstractC2818k) mo16928a;
            }
            c2907l = new C2907l<>(abstractC2826s, abstractC2818k, c2807f, c2954a, null);
        }
        return (c2907l == null || !abstractC2835b.nullSafe()) ? c2907l : c2907l.m16991c();
    }
}
