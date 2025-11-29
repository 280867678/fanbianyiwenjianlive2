package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;

/* renamed from: retrofit2.d */
/* loaded from: classes3.dex */
public interface AbstractC21753d<R, T> {
    /* renamed from: a */
    T mo367a(AbstractC21751c<R> cVar);

    /* renamed from: a */
    Type mo368a();

    /* renamed from: retrofit2.d$a */
    /* loaded from: classes3.dex */
    public static abstract class AbstractC21754a {
        @Nullable
        /* renamed from: a */
        public abstract AbstractC21753d<?, ?> mo369a(Type type, Annotation[] annotationArr, C21807s sVar);

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public static Type m374a(int i, ParameterizedType parameterizedType) {
            return C21811u.m257a(i, parameterizedType);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public static Class<?> m373a(Type type) {
            return C21811u.m249a(type);
        }
    }
}
