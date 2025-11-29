package e.t.a.i.o0;

import f.a.a;
import f.a.f;
import f.a.i;
import f.a.m;
import f.a.s;
import f.a.t;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import retrofit2.CallAdapter;
import retrofit2.Response;
import retrofit2.Retrofit;

/* compiled from: RxJava2CallAdapterFactory.java */
/* loaded from: classes2.dex */
public final class g extends CallAdapter.Factory {

    /* renamed from: a  reason: collision with root package name */
    public final s f14063a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f14064b;

    public g(s sVar, boolean z) {
        this.f14063a = sVar;
        this.f14064b = z;
    }

    public static g a() {
        return new g(null, false);
    }

    @Override // retrofit2.CallAdapter.Factory
    public CallAdapter<?, ?> get(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        boolean z;
        boolean z2;
        Type type2;
        Class<?> rawType = CallAdapter.Factory.getRawType(type);
        if (rawType == a.class) {
            return new f(Void.class, this.f14063a, this.f14064b, false, true, false, false, false, true);
        }
        boolean z3 = rawType == f.class;
        boolean z4 = rawType == t.class;
        boolean z5 = rawType == i.class;
        if (rawType != m.class && !z3 && !z4 && !z5) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            String str = !z3 ? !z4 ? z5 ? "Maybe" : "Observable" : "Single" : "Flowable";
            throw new IllegalStateException(str + " return type must be parameterized as " + str + "<Foo> or " + str + "<? extends Foo>");
        }
        Type parameterUpperBound = CallAdapter.Factory.getParameterUpperBound(0, (ParameterizedType) type);
        Class<?> rawType2 = CallAdapter.Factory.getRawType(parameterUpperBound);
        if (rawType2 == Response.class) {
            if (parameterUpperBound instanceof ParameterizedType) {
                type2 = CallAdapter.Factory.getParameterUpperBound(0, (ParameterizedType) parameterUpperBound);
                z2 = false;
            } else {
                throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
            }
        } else if (rawType2 != d.class) {
            type2 = parameterUpperBound;
            z2 = false;
            z = true;
            return new f(type2, this.f14063a, this.f14064b, z2, z, z3, z4, z5, false);
        } else if (parameterUpperBound instanceof ParameterizedType) {
            type2 = CallAdapter.Factory.getParameterUpperBound(0, (ParameterizedType) parameterUpperBound);
            z2 = true;
        } else {
            throw new IllegalStateException("Result must be parameterized as Result<Foo> or Result<? extends Foo>");
        }
        z = false;
        return new f(type2, this.f14063a, this.f14064b, z2, z, z3, z4, z5, false);
    }
}
