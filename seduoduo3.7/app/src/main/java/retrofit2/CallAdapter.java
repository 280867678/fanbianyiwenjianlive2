package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* loaded from: classes3.dex */
public interface CallAdapter<R, T> {

    /* loaded from: classes3.dex */
    public static abstract class Factory {
        /* renamed from: a */
        public static Type m258a(int i, ParameterizedType parameterizedType) {
            return Utils.m132b(i, parameterizedType);
        }

        /* renamed from: a */
        public abstract CallAdapter<?, ?> mo111a(Type type, Annotation[] annotationArr, Retrofit retrofit);

        /* renamed from: a */
        public static Class<?> m257a(Type type) {
            return Utils.m131b(type);
        }
    }

    /* renamed from: a */
    T mo113a(Call<R> call);

    /* renamed from: a */
    Type mo114a();
}
