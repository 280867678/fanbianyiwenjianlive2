package p475k.p476a0.p477a;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Objects;
import p063c.p120j.p189c.C2807f;
import p063c.p120j.p189c.p196z.C2954a;
import p451h.AbstractC7656d0;
import p451h.AbstractC7666f0;
import p475k.AbstractC8062h;
import p475k.C8116u;

/* renamed from: k.a0.a.a */
/* loaded from: classes2.dex */
public final class C8016a extends AbstractC8062h.AbstractC8063a {

    /* renamed from: a */
    private final C2807f f31293a;

    private C8016a(C2807f c2807f) {
        this.f31293a = c2807f;
    }

    /* renamed from: f */
    public static C8016a m404f(C2807f c2807f) {
        Objects.requireNonNull(c2807f, "gson == null");
        return new C8016a(c2807f);
    }

    @Override // p475k.AbstractC8062h.AbstractC8063a
    /* renamed from: c */
    public AbstractC8062h<?, AbstractC7656d0> mo389c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C8116u c8116u) {
        return new C8017b(this.f31293a, this.f31293a.m17048k(C2954a.m16779b(type)));
    }

    @Override // p475k.AbstractC8062h.AbstractC8063a
    /* renamed from: d */
    public AbstractC8062h<AbstractC7666f0, ?> mo351d(Type type, Annotation[] annotationArr, C8116u c8116u) {
        return new C8018c(this.f31293a, this.f31293a.m17048k(C2954a.m16779b(type)));
    }
}
