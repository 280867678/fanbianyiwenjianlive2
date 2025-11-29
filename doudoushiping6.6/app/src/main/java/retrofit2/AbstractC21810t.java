package retrofit2;

import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: retrofit2.t */
/* loaded from: classes.dex */
public abstract class AbstractC21810t<T> {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract T mo258a(Object[] objArr);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T> AbstractC21810t<T> m259a(C21807s sVar, Method method) {
        C21804q a = C21804q.m311a(sVar, method);
        Type genericReturnType = method.getGenericReturnType();
        if (C21811u.m237d(genericReturnType)) {
            throw C21811u.m252a(method, "Method return type must not include a type variable or wildcard: %s", genericReturnType);
        } else if (genericReturnType != Void.TYPE) {
            return C21773j.m362a(sVar, method, a);
        } else {
            throw C21811u.m252a(method, "Service methods cannot return void.", new Object[0]);
        }
    }
}
