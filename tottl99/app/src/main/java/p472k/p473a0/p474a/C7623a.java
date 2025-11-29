package p472k.p473a0.p474a;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Objects;
import p063c.p118i.p187c.C2765f;
import p063c.p118i.p187c.p194z.C2912a;
import p448h.AbstractC7286d0;
import p448h.AbstractC7296f0;
import p472k.AbstractC7669h;
import p472k.C7723u;

/* renamed from: k.a0.a.a */
/* loaded from: classes2.dex */
public final class C7623a extends AbstractC7669h.AbstractC7670a {

    /* renamed from: a */
    private final C2765f f27572a;

    private C7623a(C2765f c2765f) {
        this.f27572a = c2765f;
    }

    /* renamed from: f */
    public static C7623a m32406f(C2765f c2765f) {
        Objects.requireNonNull(c2765f, "gson == null");
        return new C7623a(c2765f);
    }

    @Override // p472k.AbstractC7669h.AbstractC7670a
    /* renamed from: c */
    public AbstractC7669h<?, AbstractC7286d0> mo21082c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C7723u c7723u) {
        return new C7624b(this.f27572a, this.f27572a.mo9870k(C2912a.m13934b(type)));
    }

    @Override // p472k.AbstractC7669h.AbstractC7670a
    /* renamed from: d */
    public AbstractC7669h<AbstractC7296f0, ?> mo21083d(Type type, Annotation[] annotationArr, C7723u c7723u) {
        return new C7625c(this.f27572a, this.f27572a.mo9870k(C2912a.m13934b(type)));
    }
}
