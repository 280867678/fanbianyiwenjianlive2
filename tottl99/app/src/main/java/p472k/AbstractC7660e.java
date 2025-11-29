package p472k;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;

/* renamed from: k.e */
/* loaded from: classes2.dex */
public interface AbstractC7660e<R, T> {

    /* renamed from: k.e$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC7661a {
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: b */
        public static Type m32434b(int i, ParameterizedType parameterizedType) {
            return C7729y.m32614g(i, parameterizedType);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: c */
        public static Class<?> m32435c(Type type) {
            return C7729y.m32615h(type);
        }

        @Nullable
        /* renamed from: a */
        public abstract AbstractC7660e<?, ?> mo26290a(Type type, Annotation[] annotationArr, C7723u c7723u);
    }

    /* renamed from: a */
    Type mo26288a();

    /* renamed from: b */
    T mo26289b(AbstractC7659d<R> abstractC7659d);
}
