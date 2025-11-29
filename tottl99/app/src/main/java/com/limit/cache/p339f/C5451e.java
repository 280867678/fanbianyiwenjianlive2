package com.limit.cache.p339f;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Objects;
import p063c.p118i.p187c.C2765f;
import p063c.p118i.p187c.p194z.C2912a;
import p448h.AbstractC7286d0;
import p448h.AbstractC7296f0;
import p472k.AbstractC7669h;
import p472k.C7723u;

/* renamed from: com.limit.cache.f.e */
/* loaded from: classes.dex */
public final class C5451e extends AbstractC7669h.AbstractC7670a {

    /* renamed from: a */
    private final C2765f f20955a;

    private C5451e(C2765f c2765f) {
        this.f20955a = c2765f;
    }

    /* renamed from: f */
    public static C5451e m24284f() {
        return m24285g(new C2765f());
    }

    /* renamed from: g */
    public static C5451e m24285g(C2765f c2765f) {
        Objects.requireNonNull(c2765f, "gson == null");
        return new C5451e(c2765f);
    }

    @Override // p472k.AbstractC7669h.AbstractC7670a
    /* renamed from: c */
    public AbstractC7669h<?, AbstractC7286d0> mo21082c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C7723u c7723u) {
        return new C5453g(this.f20955a, this.f20955a.mo9870k(C2912a.m13934b(type)));
    }

    @Override // p472k.AbstractC7669h.AbstractC7670a
    /* renamed from: d */
    public AbstractC7669h<AbstractC7296f0, ?> mo21083d(Type type, Annotation[] annotationArr, C7723u c7723u) {
        return new C5452f(this.f20955a, this.f20955a.mo9870k(C2912a.m13934b(type)));
    }
}
