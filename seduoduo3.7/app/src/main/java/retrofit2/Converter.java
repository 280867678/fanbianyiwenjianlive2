package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* loaded from: classes3.dex */
public interface Converter<F, T> {

    /* loaded from: classes3.dex */
    public static abstract class Factory {
        /* renamed from: a */
        public static Type m256a(int i, ParameterizedType parameterizedType) {
            return Utils.m132b(i, parameterizedType);
        }

        /* renamed from: a */
        public Converter<ResponseBody, ?> mo108a(Type type, Annotation[] annotationArr, Retrofit retrofit) {
            return null;
        }

        /* renamed from: a */
        public Converter<?, RequestBody> mo107a(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
            return null;
        }

        /* renamed from: b */
        public Converter<?, String> m254b(Type type, Annotation[] annotationArr, Retrofit retrofit) {
            return null;
        }

        /* renamed from: a */
        public static Class<?> m255a(Type type) {
            return Utils.m131b(type);
        }
    }

    T convert(F f) throws IOException;
}
