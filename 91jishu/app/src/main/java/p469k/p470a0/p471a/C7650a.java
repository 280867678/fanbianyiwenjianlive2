package p469k.p470a0.p471a;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Objects;
import p063c.p118i.p187c.C2783f;
import p063c.p118i.p187c.p194z.C2930a;
import p446h.AbstractC7313d0;
import p446h.AbstractC7323f0;
import p469k.AbstractC7696h;
import p469k.C7750u;

/* renamed from: k.a0.a.a */
/* loaded from: classes2.dex */
public final class C7650a extends AbstractC7696h.AbstractC7697a {

    /* renamed from: a */
    private final C2783f f30421a;

    private C7650a(C2783f c2783f) {
        this.f30421a = c2783f;
    }

    /* renamed from: f */
    public static C7650a m372f(C2783f c2783f) {
        Objects.requireNonNull(c2783f, "gson == null");
        return new C7650a(c2783f);
    }

    @Override // p469k.AbstractC7696h.AbstractC7697a
    /* renamed from: c */
    public AbstractC7696h<?, AbstractC7313d0> mo357c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C7750u c7750u) {
        return new C7651b(this.f30421a, this.f30421a.m16041k(C2930a.m15772b(type)));
    }

    @Override // p469k.AbstractC7696h.AbstractC7697a
    /* renamed from: d */
    public AbstractC7696h<AbstractC7323f0, ?> mo319d(Type type, Annotation[] annotationArr, C7750u c7750u) {
        return new C7652c(this.f30421a, this.f30421a.m16041k(C2930a.m15772b(type)));
    }
}
