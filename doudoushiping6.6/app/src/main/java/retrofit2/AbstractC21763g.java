package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import okhttp3.AbstractC19973ac;
import okhttp3.AbstractC19979ae;

/* renamed from: retrofit2.g */
/* loaded from: classes3.dex */
public interface AbstractC21763g<F, T> {
    @Nullable
    T convert(F f) throws IOException;

    /* renamed from: retrofit2.g$a */
    /* loaded from: classes3.dex */
    public static abstract class AbstractC21764a {
        @Nullable
        public AbstractC21763g<?, AbstractC19973ac> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C21807s sVar) {
            return null;
        }

        @Nullable
        public AbstractC21763g<AbstractC19979ae, ?> responseBodyConverter(Type type, Annotation[] annotationArr, C21807s sVar) {
            return null;
        }

        @Nullable
        public AbstractC21763g<?, String> stringConverter(Type type, Annotation[] annotationArr, C21807s sVar) {
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public static Type getParameterUpperBound(int i, ParameterizedType parameterizedType) {
            return C21811u.m257a(i, parameterizedType);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public static Class<?> getRawType(Type type) {
            return C21811u.m249a(type);
        }
    }
}
