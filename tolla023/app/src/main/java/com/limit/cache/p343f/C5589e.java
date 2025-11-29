package com.limit.cache.p343f;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Objects;
import p063c.p120j.p189c.C2807f;
import p063c.p120j.p189c.p196z.C2954a;
import p451h.AbstractC7656d0;
import p451h.AbstractC7666f0;
import p475k.AbstractC8062h;
import p475k.C8116u;

/* renamed from: com.limit.cache.f.e */
/* loaded from: classes.dex */
public final class C5589e extends AbstractC8062h.AbstractC8063a {

    /* renamed from: a */
    private final C2807f f23411a;

    private C5589e(C2807f c2807f) {
        this.f23411a = c2807f;
    }

    /* renamed from: f */
    public static C5589e m7846f() {
        return m7845g(new C2807f());
    }

    /* renamed from: g */
    public static C5589e m7845g(C2807f c2807f) {
        Objects.requireNonNull(c2807f, "gson == null");
        return new C5589e(c2807f);
    }

    @Override // p475k.AbstractC8062h.AbstractC8063a
    /* renamed from: c */
    public AbstractC8062h<?, AbstractC7656d0> mo389c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C8116u c8116u) {
        return new C5591g(this.f23411a, this.f23411a.m17048k(C2954a.m16779b(type)));
    }

    @Override // p475k.AbstractC8062h.AbstractC8063a
    /* renamed from: d */
    public AbstractC8062h<AbstractC7666f0, ?> mo351d(Type type, Annotation[] annotationArr, C8116u c8116u) {
        return new C5590f(this.f23411a, this.f23411a.m17048k(C2954a.m16779b(type)));
    }
}
