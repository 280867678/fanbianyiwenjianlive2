package com.limit.cache.p338f;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Objects;
import p063c.p118i.p187c.C2783f;
import p063c.p118i.p187c.p194z.C2930a;
import p446h.AbstractC7313d0;
import p446h.AbstractC7323f0;
import p469k.AbstractC7696h;
import p469k.C7750u;

/* renamed from: com.limit.cache.f.e */
/* loaded from: classes.dex */
public final class C5477e extends AbstractC7696h.AbstractC7697a {

    /* renamed from: a */
    private final C2783f f23107a;

    private C5477e(C2783f c2783f) {
        this.f23107a = c2783f;
    }

    /* renamed from: f */
    public static C5477e m7108f() {
        return m7107g(new C2783f());
    }

    /* renamed from: g */
    public static C5477e m7107g(C2783f c2783f) {
        Objects.requireNonNull(c2783f, "gson == null");
        return new C5477e(c2783f);
    }

    @Override // p469k.AbstractC7696h.AbstractC7697a
    /* renamed from: c */
    public AbstractC7696h<?, AbstractC7313d0> mo357c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C7750u c7750u) {
        return new C5479g(this.f23107a, this.f23107a.m16041k(C2930a.m15772b(type)));
    }

    @Override // p469k.AbstractC7696h.AbstractC7697a
    /* renamed from: d */
    public AbstractC7696h<AbstractC7323f0, ?> mo319d(Type type, Annotation[] annotationArr, C7750u c7750u) {
        return new C5478f(this.f23107a, this.f23107a.m16041k(C2930a.m15772b(type)));
    }
}
