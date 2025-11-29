package com.google.android.exoplayer2.util;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;

/* loaded from: classes6.dex */
public interface ra0<F, T> {

    /* loaded from: classes6.dex */
    public static abstract class OooO00o {
        public static Type OooO00o(int i, ParameterizedType parameterizedType) {
            return ib0.OooO0oO(i, parameterizedType);
        }

        public static Class<?> OooO0O0(Type type) {
            return ib0.OooO0oo(type);
        }

        @Nullable
        public ra0<?, a60> OooO0OO(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, eb0 eb0Var) {
            return null;
        }

        @Nullable
        public ra0<c60, ?> OooO0Oo(Type type, Annotation[] annotationArr, eb0 eb0Var) {
            return null;
        }

        @Nullable
        public ra0<?, String> OooO0o0(Type type, Annotation[] annotationArr, eb0 eb0Var) {
            return null;
        }
    }

    @Nullable
    T OooO00o(F f) throws IOException;
}
