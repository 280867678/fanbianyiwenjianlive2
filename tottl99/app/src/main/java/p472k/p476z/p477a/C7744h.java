package p472k.p476z.p477a;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import p393d.p394a.AbstractC6878b;
import p393d.p394a.AbstractC6880d;
import p393d.p394a.AbstractC6881e;
import p393d.p394a.AbstractC6883g;
import p393d.p394a.AbstractC6888k;
import p393d.p394a.AbstractC6891l;
import p472k.AbstractC7660e;
import p472k.C7722t;
import p472k.C7723u;

/* renamed from: k.z.a.h */
/* loaded from: classes2.dex */
public final class C7744h extends AbstractC7660e.AbstractC7661a {
    @Nullable

    /* renamed from: a */
    private final AbstractC6888k f27799a;

    /* renamed from: b */
    private final boolean f27800b;

    private C7744h(@Nullable AbstractC6888k abstractC6888k, boolean z) {
        this.f27799a = abstractC6888k;
        this.f27800b = z;
    }

    /* renamed from: d */
    public static C7744h m32648d() {
        return new C7744h(null, false);
    }

    @Override // p472k.AbstractC7660e.AbstractC7661a
    @Nullable
    /* renamed from: a */
    public AbstractC7660e<?, ?> mo26290a(Type type, Annotation[] annotationArr, C7723u c7723u) {
        Type type2;
        boolean z;
        boolean z2;
        Class<?> m32435c = AbstractC7660e.AbstractC7661a.m32435c(type);
        if (m32435c == AbstractC6878b.class) {
            return new C7743g(Void.class, this.f27799a, this.f27800b, false, true, false, false, false, true);
        }
        boolean z3 = m32435c == AbstractC6880d.class;
        boolean z4 = m32435c == AbstractC6891l.class;
        boolean z5 = m32435c == AbstractC6881e.class;
        if (m32435c != AbstractC6883g.class && !z3 && !z4 && !z5) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            String str = !z3 ? !z4 ? z5 ? "Maybe" : "Observable" : "Single" : "Flowable";
            throw new IllegalStateException(str + " return type must be parameterized as " + str + "<Foo> or " + str + "<? extends Foo>");
        }
        Type m32434b = AbstractC7660e.AbstractC7661a.m32434b(0, (ParameterizedType) type);
        Class<?> m32435c2 = AbstractC7660e.AbstractC7661a.m32435c(m32434b);
        if (m32435c2 == C7722t.class) {
            if (!(m32434b instanceof ParameterizedType)) {
                throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
            }
            type2 = AbstractC7660e.AbstractC7661a.m32434b(0, (ParameterizedType) m32434b);
            z = false;
        } else if (m32435c2 != C7740e.class) {
            type2 = m32434b;
            z = false;
            z2 = true;
            return new C7743g(type2, this.f27799a, this.f27800b, z, z2, z3, z4, z5, false);
        } else if (!(m32434b instanceof ParameterizedType)) {
            throw new IllegalStateException("Result must be parameterized as Result<Foo> or Result<? extends Foo>");
        } else {
            type2 = AbstractC7660e.AbstractC7661a.m32434b(0, (ParameterizedType) m32434b);
            z = true;
        }
        z2 = false;
        return new C7743g(type2, this.f27799a, this.f27800b, z, z2, z3, z4, z5, false);
    }
}
