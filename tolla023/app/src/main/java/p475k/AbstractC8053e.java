package p475k;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;

/* renamed from: k.e */
/* loaded from: classes2.dex */
public interface AbstractC8053e<R, T> {

    /* renamed from: k.e$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC8054a {
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: b */
        public static Type m395b(int i, ParameterizedType parameterizedType) {
            return C8122y.m270g(i, parameterizedType);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: c */
        public static Class<?> m394c(Type type) {
            return C8122y.m269h(type);
        }

        @Nullable
        /* renamed from: a */
        public abstract AbstractC8053e<?, ?> mo242a(Type type, Annotation[] annotationArr, C8116u c8116u);
    }

    /* renamed from: a */
    Type mo244a();

    /* renamed from: b */
    T mo243b(AbstractC8052d<R> abstractC8052d);
}
