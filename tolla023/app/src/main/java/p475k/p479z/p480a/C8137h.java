package p475k.p479z.p480a;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import p397d.p398a.AbstractC7247b;
import p397d.p398a.AbstractC7249d;
import p397d.p398a.AbstractC7250e;
import p397d.p398a.AbstractC7252g;
import p397d.p398a.AbstractC7257k;
import p397d.p398a.AbstractC7260l;
import p475k.AbstractC8053e;
import p475k.C8115t;
import p475k.C8116u;

/* renamed from: k.z.a.h */
/* loaded from: classes2.dex */
public final class C8137h extends AbstractC8053e.AbstractC8054a {
    @Nullable

    /* renamed from: a */
    private final AbstractC7257k f31520a;

    /* renamed from: b */
    private final boolean f31521b;

    private C8137h(@Nullable AbstractC7257k abstractC7257k, boolean z) {
        this.f31520a = abstractC7257k;
        this.f31521b = z;
    }

    /* renamed from: d */
    public static C8137h m241d() {
        return new C8137h(null, false);
    }

    @Override // p475k.AbstractC8053e.AbstractC8054a
    @Nullable
    /* renamed from: a */
    public AbstractC8053e<?, ?> mo242a(Type type, Annotation[] annotationArr, C8116u c8116u) {
        Type type2;
        boolean z;
        boolean z2;
        Class<?> m394c = AbstractC8053e.AbstractC8054a.m394c(type);
        if (m394c == AbstractC7247b.class) {
            return new C8136g(Void.class, this.f31520a, this.f31521b, false, true, false, false, false, true);
        }
        boolean z3 = m394c == AbstractC7249d.class;
        boolean z4 = m394c == AbstractC7260l.class;
        boolean z5 = m394c == AbstractC7250e.class;
        if (m394c != AbstractC7252g.class && !z3 && !z4 && !z5) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            String str = !z3 ? !z4 ? z5 ? "Maybe" : "Observable" : "Single" : "Flowable";
            throw new IllegalStateException(str + " return type must be parameterized as " + str + "<Foo> or " + str + "<? extends Foo>");
        }
        Type m395b = AbstractC8053e.AbstractC8054a.m395b(0, (ParameterizedType) type);
        Class<?> m394c2 = AbstractC8053e.AbstractC8054a.m394c(m395b);
        if (m394c2 == C8115t.class) {
            if (!(m395b instanceof ParameterizedType)) {
                throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
            }
            type2 = AbstractC8053e.AbstractC8054a.m395b(0, (ParameterizedType) m395b);
            z = false;
        } else if (m394c2 != C8133e.class) {
            type2 = m395b;
            z = false;
            z2 = true;
            return new C8136g(type2, this.f31520a, this.f31521b, z, z2, z3, z4, z5, false);
        } else if (!(m395b instanceof ParameterizedType)) {
            throw new IllegalStateException("Result must be parameterized as Result<Foo> or Result<? extends Foo>");
        } else {
            type2 = AbstractC8053e.AbstractC8054a.m395b(0, (ParameterizedType) m395b);
            z = true;
        }
        z2 = false;
        return new C8136g(type2, this.f31520a, this.f31521b, z, z2, z3, z4, z5, false);
    }
}
