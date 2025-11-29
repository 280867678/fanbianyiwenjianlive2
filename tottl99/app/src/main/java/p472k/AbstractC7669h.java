package p472k;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import p448h.AbstractC7286d0;
import p448h.AbstractC7296f0;

/* renamed from: k.h */
/* loaded from: classes2.dex */
public interface AbstractC7669h<F, T> {

    /* renamed from: k.h$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC7670a {
        /* renamed from: a */
        public static Type m32451a(int i, ParameterizedType parameterizedType) {
            return C7729y.m32614g(i, parameterizedType);
        }

        /* renamed from: b */
        public static Class<?> m32452b(Type type) {
            return C7729y.m32615h(type);
        }

        @Nullable
        /* renamed from: c */
        public AbstractC7669h<?, AbstractC7286d0> mo21082c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C7723u c7723u) {
            return null;
        }

        @Nullable
        /* renamed from: d */
        public AbstractC7669h<AbstractC7296f0, ?> mo21083d(Type type, Annotation[] annotationArr, C7723u c7723u) {
            return null;
        }

        @Nullable
        /* renamed from: e */
        public AbstractC7669h<?, String> mo26296e(Type type, Annotation[] annotationArr, C7723u c7723u) {
            return null;
        }
    }

    @Nullable
    /* renamed from: a */
    T mo21084a(F f);
}
