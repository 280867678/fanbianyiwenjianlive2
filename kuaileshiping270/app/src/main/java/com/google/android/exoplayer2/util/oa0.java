package com.google.android.exoplayer2.util;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;

/* loaded from: classes6.dex */
public interface oa0<R, T> {

    /* loaded from: classes6.dex */
    public static abstract class OooO00o {
        public static Type OooO0O0(int i, ParameterizedType parameterizedType) {
            return ib0.OooO0oO(i, parameterizedType);
        }

        public static Class<?> OooO0OO(Type type) {
            return ib0.OooO0oo(type);
        }

        @Nullable
        public abstract oa0<?, ?> OooO00o(Type type, Annotation[] annotationArr, eb0 eb0Var);
    }

    Type OooO00o();

    T OooO0O0(na0<R> na0Var);
}
