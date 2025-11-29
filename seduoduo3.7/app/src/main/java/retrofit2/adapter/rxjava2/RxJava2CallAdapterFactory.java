package retrofit2.adapter.rxjava2;

import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import retrofit2.CallAdapter;
import retrofit2.Response;
import retrofit2.Retrofit;

/* loaded from: classes3.dex */
public final class RxJava2CallAdapterFactory extends CallAdapter.Factory {

    /* renamed from: a */
    public final Scheduler f44646a;

    /* renamed from: b */
    public final boolean f44647b;

    public RxJava2CallAdapterFactory(Scheduler scheduler, boolean z) {
        this.f44646a = scheduler;
        this.f44647b = z;
    }

    /* renamed from: a */
    public static RxJava2CallAdapterFactory m112a() {
        return new RxJava2CallAdapterFactory(null, false);
    }

    @Override // retrofit2.CallAdapter.Factory
    /* renamed from: a */
    public CallAdapter<?, ?> mo111a(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        boolean z;
        boolean z2;
        Type type2;
        Class<?> a = CallAdapter.Factory.m257a(type);
        if (a == Completable.class) {
            return new RxJava2CallAdapter(Void.class, this.f44646a, this.f44647b, false, true, false, false, false, true);
        }
        boolean z3 = a == Flowable.class;
        boolean z4 = a == Single.class;
        boolean z5 = a == Maybe.class;
        if (a != Observable.class && !z3 && !z4 && !z5) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            String str = !z3 ? !z4 ? z5 ? "Maybe" : "Observable" : "Single" : "Flowable";
            throw new IllegalStateException(str + " return type must be parameterized as " + str + "<Foo> or " + str + "<? extends Foo>");
        }
        Type a2 = CallAdapter.Factory.m258a(0, (ParameterizedType) type);
        Class<?> a3 = CallAdapter.Factory.m257a(a2);
        if (a3 == Response.class) {
            if (a2 instanceof ParameterizedType) {
                type2 = CallAdapter.Factory.m258a(0, (ParameterizedType) a2);
                z2 = false;
            } else {
                throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
            }
        } else if (a3 != Result.class) {
            type2 = a2;
            z2 = false;
            z = true;
            return new RxJava2CallAdapter(type2, this.f44646a, this.f44647b, z2, z, z3, z4, z5, false);
        } else if (a2 instanceof ParameterizedType) {
            type2 = CallAdapter.Factory.m258a(0, (ParameterizedType) a2);
            z2 = true;
        } else {
            throw new IllegalStateException("Result must be parameterized as Result<Foo> or Result<? extends Foo>");
        }
        z = false;
        return new RxJava2CallAdapter(type2, this.f44646a, this.f44647b, z2, z, z3, z4, z5, false);
    }
}
