package p063c.p118i.p187c.p190y.p191n;

import p063c.p118i.p187c.AbstractC2794k;
import p063c.p118i.p187c.AbstractC2802s;
import p063c.p118i.p187c.AbstractC2807v;
import p063c.p118i.p187c.AbstractC2809w;
import p063c.p118i.p187c.C2783f;
import p063c.p118i.p187c.p189x.AbstractC2811b;
import p063c.p118i.p187c.p190y.C2820c;
import p063c.p118i.p187c.p194z.C2930a;

/* renamed from: c.i.c.y.n.d */
/* loaded from: classes.dex */
public final class C2865d implements AbstractC2809w {

    /* renamed from: a */
    private final C2820c f12327a;

    public C2865d(C2820c c2820c) {
        this.f12327a = c2820c;
    }

    @Override // p063c.p118i.p187c.AbstractC2809w
    /* renamed from: a */
    public <T> AbstractC2807v<T> mo15783a(C2783f c2783f, C2930a<T> c2930a) {
        AbstractC2811b abstractC2811b = (AbstractC2811b) c2930a.m15771c().getAnnotation(AbstractC2811b.class);
        if (abstractC2811b == null) {
            return null;
        }
        return (AbstractC2807v<T>) m15903b(this.f12327a, c2783f, c2930a, abstractC2811b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public AbstractC2807v<?> m15903b(C2820c c2820c, C2783f c2783f, C2930a<?> c2930a, AbstractC2811b abstractC2811b) {
        AbstractC2807v<?> c2883l;
        Object mo15921a = c2820c.m15959a(C2930a.m15773a(abstractC2811b.value())).mo15921a();
        if (mo15921a instanceof AbstractC2807v) {
            c2883l = (AbstractC2807v) mo15921a;
        } else if (mo15921a instanceof AbstractC2809w) {
            c2883l = ((AbstractC2809w) mo15921a).mo15783a(c2783f, c2930a);
        } else {
            boolean z = mo15921a instanceof AbstractC2802s;
            if (!z && !(mo15921a instanceof AbstractC2794k)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + mo15921a.getClass().getName() + " as a @JsonAdapter for " + c2930a.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            AbstractC2794k abstractC2794k = null;
            AbstractC2802s abstractC2802s = z ? (AbstractC2802s) mo15921a : null;
            if (mo15921a instanceof AbstractC2794k) {
                abstractC2794k = (AbstractC2794k) mo15921a;
            }
            c2883l = new C2883l<>(abstractC2802s, abstractC2794k, c2783f, c2930a, null);
        }
        return (c2883l == null || !abstractC2811b.nullSafe()) ? c2883l : c2883l.m15984c();
    }
}
