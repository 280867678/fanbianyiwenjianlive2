package p469k;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import javax.annotation.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: k.v */
/* loaded from: classes2.dex */
public abstract class AbstractC7753v<T> {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static <T> AbstractC7753v<T> m246b(C7750u c7750u, Method method) {
        C7747s m281b = C7747s.m281b(c7750u, method);
        Type genericReturnType = method.getGenericReturnType();
        if (!C7756y.m235j(genericReturnType)) {
            if (genericReturnType == Void.TYPE) {
                throw C7756y.m232m(method, "Service methods cannot return void.", new Object[0]);
            }
            return AbstractC7703k.m345f(c7750u, method, m281b);
        }
        throw C7756y.m232m(method, "Method return type must not include a type variable or wildcard: %s", genericReturnType);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: a */
    public abstract T mo247a(Object[] objArr);
}
