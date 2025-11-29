package p469k.p473z.p474a;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import p392d.p393a.AbstractC6905b;
import p392d.p393a.AbstractC6907d;
import p392d.p393a.AbstractC6908e;
import p392d.p393a.AbstractC6910g;
import p392d.p393a.AbstractC6915k;
import p392d.p393a.AbstractC6918l;
import p469k.AbstractC7687e;
import p469k.C7749t;
import p469k.C7750u;

/* renamed from: k.z.a.h */
/* loaded from: classes2.dex */
public final class C7771h extends AbstractC7687e.AbstractC7688a {
    @Nullable

    /* renamed from: a */
    private final AbstractC6915k f30648a;

    /* renamed from: b */
    private final boolean f30649b;

    private C7771h(@Nullable AbstractC6915k abstractC6915k, boolean z) {
        this.f30648a = abstractC6915k;
        this.f30649b = z;
    }

    /* renamed from: d */
    public static C7771h m209d() {
        return new C7771h(null, false);
    }

    @Override // p469k.AbstractC7687e.AbstractC7688a
    @Nullable
    /* renamed from: a */
    public AbstractC7687e<?, ?> mo210a(Type type, Annotation[] annotationArr, C7750u c7750u) {
        Type type2;
        boolean z;
        boolean z2;
        Class<?> m362c = AbstractC7687e.AbstractC7688a.m362c(type);
        if (m362c == AbstractC6905b.class) {
            return new C7770g(Void.class, this.f30648a, this.f30649b, false, true, false, false, false, true);
        }
        boolean z3 = m362c == AbstractC6907d.class;
        boolean z4 = m362c == AbstractC6918l.class;
        boolean z5 = m362c == AbstractC6908e.class;
        if (m362c != AbstractC6910g.class && !z3 && !z4 && !z5) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            String str = !z3 ? !z4 ? z5 ? "Maybe" : "Observable" : "Single" : "Flowable";
            throw new IllegalStateException(str + " return type must be parameterized as " + str + "<Foo> or " + str + "<? extends Foo>");
        }
        Type m363b = AbstractC7687e.AbstractC7688a.m363b(0, (ParameterizedType) type);
        Class<?> m362c2 = AbstractC7687e.AbstractC7688a.m362c(m363b);
        if (m362c2 == C7749t.class) {
            if (!(m363b instanceof ParameterizedType)) {
                throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
            }
            type2 = AbstractC7687e.AbstractC7688a.m363b(0, (ParameterizedType) m363b);
            z = false;
        } else if (m362c2 != C7767e.class) {
            type2 = m363b;
            z = false;
            z2 = true;
            return new C7770g(type2, this.f30648a, this.f30649b, z, z2, z3, z4, z5, false);
        } else if (!(m363b instanceof ParameterizedType)) {
            throw new IllegalStateException("Result must be parameterized as Result<Foo> or Result<? extends Foo>");
        } else {
            type2 = AbstractC7687e.AbstractC7688a.m363b(0, (ParameterizedType) m363b);
            z = true;
        }
        z2 = false;
        return new C7770g(type2, this.f30648a, this.f30649b, z, z2, z3, z4, z5, false);
    }
}
