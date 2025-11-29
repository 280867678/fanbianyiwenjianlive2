package p469k;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;

/* renamed from: k.e */
/* loaded from: classes2.dex */
public interface AbstractC7687e<R, T> {

    /* renamed from: k.e$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC7688a {
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: b */
        public static Type m363b(int i, ParameterizedType parameterizedType) {
            return C7756y.m238g(i, parameterizedType);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: c */
        public static Class<?> m362c(Type type) {
            return C7756y.m237h(type);
        }

        @Nullable
        /* renamed from: a */
        public abstract AbstractC7687e<?, ?> mo210a(Type type, Annotation[] annotationArr, C7750u c7750u);
    }

    /* renamed from: a */
    Type mo212a();

    /* renamed from: b */
    T mo211b(AbstractC7686d<R> abstractC7686d);
}
