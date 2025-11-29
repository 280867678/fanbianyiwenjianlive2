package p475k;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import p451h.AbstractC7656d0;
import p451h.AbstractC7666f0;

/* renamed from: k.h */
/* loaded from: classes2.dex */
public interface AbstractC8062h<F, T> {

    /* renamed from: k.h$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC8063a {
        /* renamed from: a */
        public static Type m391a(int i, ParameterizedType parameterizedType) {
            return C8122y.m270g(i, parameterizedType);
        }

        /* renamed from: b */
        public static Class<?> m390b(Type type) {
            return C8122y.m269h(type);
        }

        @Nullable
        /* renamed from: c */
        public AbstractC8062h<?, AbstractC7656d0> mo389c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C8116u c8116u) {
            return null;
        }

        @Nullable
        /* renamed from: d */
        public AbstractC8062h<AbstractC7666f0, ?> mo351d(Type type, Annotation[] annotationArr, C8116u c8116u) {
            return null;
        }

        @Nullable
        /* renamed from: e */
        public AbstractC8062h<?, String> m388e(Type type, Annotation[] annotationArr, C8116u c8116u) {
            return null;
        }
    }

    @Nullable
    /* renamed from: a */
    T mo350a(F f);
}
