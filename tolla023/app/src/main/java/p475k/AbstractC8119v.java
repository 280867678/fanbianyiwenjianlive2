package p475k;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import javax.annotation.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: k.v */
/* loaded from: classes2.dex */
public abstract class AbstractC8119v<T> {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static <T> AbstractC8119v<T> m278b(C8116u c8116u, Method method) {
        C8113s m313b = C8113s.m313b(c8116u, method);
        Type genericReturnType = method.getGenericReturnType();
        if (!C8122y.m267j(genericReturnType)) {
            if (genericReturnType == Void.TYPE) {
                throw C8122y.m264m(method, "Service methods cannot return void.", new Object[0]);
            }
            return AbstractC8069k.m377f(c8116u, method, m313b);
        }
        throw C8122y.m264m(method, "Method return type must not include a type variable or wildcard: %s", genericReturnType);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: a */
    public abstract T mo279a(Object[] objArr);
}
