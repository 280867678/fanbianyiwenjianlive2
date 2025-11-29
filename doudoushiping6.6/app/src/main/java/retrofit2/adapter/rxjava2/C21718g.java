package retrofit2.adapter.rxjava2;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18590z;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import retrofit2.AbstractC21753d;
import retrofit2.C21806r;
import retrofit2.C21807s;

/* renamed from: retrofit2.adapter.rxjava2.g */
/* loaded from: classes3.dex */
public final class C21718g extends AbstractC21753d.AbstractC21754a {
    @Nullable

    /* renamed from: a */
    private final AbstractC17743ah f67425a;

    /* renamed from: b */
    private final boolean f67426b;

    /* renamed from: a */
    public static C21718g m407a() {
        return new C21718g(null, false);
    }

    /* renamed from: b */
    public static C21718g m405b() {
        return new C21718g(null, true);
    }

    /* renamed from: a */
    public static C21718g m406a(AbstractC17743ah ahVar) {
        if (ahVar != null) {
            return new C21718g(ahVar, false);
        }
        throw new NullPointerException("scheduler == null");
    }

    private C21718g(@Nullable AbstractC17743ah ahVar, boolean z) {
        this.f67425a = ahVar;
        this.f67426b = z;
    }

    @Override // retrofit2.AbstractC21753d.AbstractC21754a
    /* renamed from: a */
    public AbstractC21753d<?, ?> mo369a(Type type, Annotation[] annotationArr, C21807s sVar) {
        boolean z;
        boolean z2;
        Type type2;
        Class<?> a = m373a(type);
        if (a == AbstractC17725a.class) {
            return new C21717f(Void.class, this.f67425a, this.f67426b, false, true, false, false, false, true);
        }
        boolean z3 = a == AbstractC18536j.class;
        boolean z4 = a == AbstractC17748ai.class;
        boolean z5 = a == AbstractC18571q.class;
        if (a != AbstractC18590z.class && !z3 && !z4 && !z5) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            String str = !z3 ? !z4 ? z5 ? "Maybe" : "Observable" : "Single" : "Flowable";
            throw new IllegalStateException(str + " return type must be parameterized as " + str + "<Foo> or " + str + "<? extends Foo>");
        }
        Type a2 = m374a(0, (ParameterizedType) type);
        Class<?> a3 = m373a(a2);
        if (a3 == C21806r.class) {
            if (a2 instanceof ParameterizedType) {
                type2 = m374a(0, (ParameterizedType) a2);
                z2 = false;
            } else {
                throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
            }
        } else if (a3 != C21714d.class) {
            type2 = a2;
            z2 = false;
            z = true;
            return new C21717f(type2, this.f67425a, this.f67426b, z2, z, z3, z4, z5, false);
        } else if (a2 instanceof ParameterizedType) {
            type2 = m374a(0, (ParameterizedType) a2);
            z2 = true;
        } else {
            throw new IllegalStateException("Result must be parameterized as Result<Foo> or Result<? extends Foo>");
        }
        z = false;
        return new C21717f(type2, this.f67425a, this.f67426b, z2, z, z3, z4, z5, false);
    }
}
