package p063c.p118i.p187c.p190y.p191n;

import p063c.p118i.p187c.AbstractC2776k;
import p063c.p118i.p187c.AbstractC2784s;
import p063c.p118i.p187c.AbstractC2789v;
import p063c.p118i.p187c.AbstractC2791w;
import p063c.p118i.p187c.C2765f;
import p063c.p118i.p187c.p189x.AbstractC2793b;
import p063c.p118i.p187c.p190y.C2802c;
import p063c.p118i.p187c.p194z.C2912a;

/* renamed from: c.i.c.y.n.d */
/* loaded from: classes.dex */
public final class C2847d implements AbstractC2791w {

    /* renamed from: a */
    private final C2802c f12321a;

    public C2847d(C2802c c2802c) {
        this.f12321a = c2802c;
    }

    @Override // p063c.p118i.p187c.AbstractC2791w
    /* renamed from: a */
    public <T> AbstractC2789v<T> mo9937a(C2765f c2765f, C2912a<T> c2912a) {
        AbstractC2793b abstractC2793b = (AbstractC2793b) c2912a.mo10110c().getAnnotation(AbstractC2793b.class);
        if (abstractC2793b == null) {
            return null;
        }
        return (AbstractC2789v<T>) mo10026b(this.f12321a, c2765f, c2912a, abstractC2793b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public AbstractC2789v<?> mo10026b(C2802c c2802c, C2765f c2765f, C2912a<?> c2912a, AbstractC2793b abstractC2793b) {
        AbstractC2789v<?> c2865l;
        Object mo9963a = c2802c.mo9961a(C2912a.m13933a(abstractC2793b.value())).mo9963a();
        if (mo9963a instanceof AbstractC2789v) {
            c2865l = (AbstractC2789v) mo9963a;
        } else if (mo9963a instanceof AbstractC2791w) {
            c2865l = ((AbstractC2791w) mo9963a).mo9937a(c2765f, c2912a);
        } else {
            boolean z = mo9963a instanceof AbstractC2784s;
            if (!z && !(mo9963a instanceof AbstractC2776k)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + mo9963a.getClass().getName() + " as a @JsonAdapter for " + c2912a.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            AbstractC2776k abstractC2776k = null;
            AbstractC2784s abstractC2784s = z ? (AbstractC2784s) mo9963a : null;
            if (mo9963a instanceof AbstractC2776k) {
                abstractC2776k = (AbstractC2776k) mo9963a;
            }
            c2865l = new C2865l<>(abstractC2784s, abstractC2776k, c2765f, c2912a, null);
        }
        return (c2865l == null || !abstractC2793b.nullSafe()) ? c2865l : c2865l.mo9935c();
    }
}
