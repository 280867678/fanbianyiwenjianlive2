package retrofit2;

import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* loaded from: classes3.dex */
public abstract class ServiceMethod<T> {
    /* renamed from: a */
    public static <T> ServiceMethod<T> m150a(Retrofit retrofit, Method method) {
        RequestFactory a = RequestFactory.m186a(retrofit, method);
        Type genericReturnType = method.getGenericReturnType();
        if (Utils.m129c(genericReturnType)) {
            throw Utils.m144a(method, "Method return type must not include a type variable or wildcard: %s", genericReturnType);
        } else if (genericReturnType != Void.TYPE) {
            return HttpServiceMethod.m247a(retrofit, method, a);
        } else {
            throw Utils.m144a(method, "Service methods cannot return void.", new Object[0]);
        }
    }

    /* renamed from: a */
    public abstract T mo149a(Object[] objArr);
}
