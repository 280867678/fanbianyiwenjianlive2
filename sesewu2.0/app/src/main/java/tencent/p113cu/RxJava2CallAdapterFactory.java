package tencent.p113cu;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import tencent.p081bu.CallAdapter;
import tencent.p081bu.Response;
import tencent.p081bu.Retrofit;
import tencent.p081bu.Utils;
import tencent.p578rr.AbstractC5237j;
import tencent.p578rr.Completable;
import tencent.p578rr.Flowable;
import tencent.p578rr.Maybe;
import tencent.p578rr.Observable;
import tencent.p578rr.Single;
import tencent.p583s1.outline;

/* renamed from: tencent.cu.g */
/* loaded from: classes.dex */
public final class RxJava2CallAdapterFactory extends CallAdapter.AbstractC1174a {
    public RxJava2CallAdapterFactory(@Nullable AbstractC5237j jVar, boolean z) {
    }

    /* renamed from: b */
    public static RxJava2CallAdapterFactory m9304b() {
        return new RxJava2CallAdapterFactory(null, false);
    }

    @Override // tencent.p081bu.CallAdapter.AbstractC1174a
    @Nullable
    /* renamed from: a */
    public CallAdapter<?, ?> mo9305a(Type type, Annotation[] annotationArr, Retrofit b0Var) {
        boolean z;
        boolean z2;
        Type type2;
        Class<?> f = Utils.m9596f(type);
        if (f == Completable.class) {
            return new RxJava2CallAdapter(Void.class, null, false, false, true, false, false, false, true);
        }
        boolean z3 = f == Flowable.class;
        boolean z4 = f == Single.class;
        boolean z5 = f == Maybe.class;
        if (f != Observable.class && !z3 && !z4 && !z5) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            String str = !z3 ? !z4 ? z5 ? "Maybe" : "Observable" : "Single" : "Flowable";
            StringBuilder X = outline.m3642X(str, " return type must be parameterized as ", str, "<Foo> or ", str);
            X.append("<? extends Foo>");
            throw new IllegalStateException(X.toString());
        }
        Type e = Utils.m9597e(0, (ParameterizedType) type);
        Class<?> f2 = Utils.m9596f(e);
        if (f2 == Response.class) {
            if (e instanceof ParameterizedType) {
                type2 = Utils.m9597e(0, (ParameterizedType) e);
                z2 = false;
                z = false;
            } else {
                throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
            }
        } else if (f2 != Result.class) {
            type2 = e;
            z = true;
            z2 = false;
        } else if (e instanceof ParameterizedType) {
            type2 = Utils.m9597e(0, (ParameterizedType) e);
            z2 = true;
            z = false;
        } else {
            throw new IllegalStateException("Result must be parameterized as Result<Foo> or Result<? extends Foo>");
        }
        return new RxJava2CallAdapter(type2, null, false, z2, z, z3, z4, z5, false);
    }
}
