package p472k;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import javax.annotation.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: k.v */
/* loaded from: classes2.dex */
public abstract class AbstractC7726v<T> {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static <T> AbstractC7726v<T> m32605b(C7723u c7723u, Method method) {
        C7720s m32570b = C7720s.m32570b(c7723u, method);
        Type genericReturnType = method.getGenericReturnType();
        if (!C7729y.m32617j(genericReturnType)) {
            if (genericReturnType == Void.TYPE) {
                throw C7729y.m32620m(method, "Service methods cannot return void.", new Object[0]);
            }
            return AbstractC7676k.m32476f(c7723u, method, m32570b);
        }
        throw C7729y.m32620m(method, "Method return type must not include a type variable or wildcard: %s", genericReturnType);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: a */
    public abstract T mo26303a(Object[] objArr);
}
