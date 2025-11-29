package p469k;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import p446h.AbstractC7313d0;
import p446h.AbstractC7323f0;

/* renamed from: k.h */
/* loaded from: classes2.dex */
public interface AbstractC7696h<F, T> {

    /* renamed from: k.h$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC7697a {
        /* renamed from: a */
        public static Type m359a(int i, ParameterizedType parameterizedType) {
            return C7756y.m238g(i, parameterizedType);
        }

        /* renamed from: b */
        public static Class<?> m358b(Type type) {
            return C7756y.m237h(type);
        }

        @Nullable
        /* renamed from: c */
        public AbstractC7696h<?, AbstractC7313d0> mo357c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C7750u c7750u) {
            return null;
        }

        @Nullable
        /* renamed from: d */
        public AbstractC7696h<AbstractC7323f0, ?> mo319d(Type type, Annotation[] annotationArr, C7750u c7750u) {
            return null;
        }

        @Nullable
        /* renamed from: e */
        public AbstractC7696h<?, String> m356e(Type type, Annotation[] annotationArr, C7750u c7750u) {
            return null;
        }
    }

    @Nullable
    /* renamed from: a */
    T mo318a(F f);
}
