package com.google.android.exoplayer2.util;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import javax.annotation.Nullable;

/* loaded from: classes6.dex */
public abstract class fb0<T> {
    public static <T> fb0<T> OooO0O0(eb0 eb0Var, Method method) {
        cb0 OooO0O0 = cb0.OooO0O0(eb0Var, method);
        Type genericReturnType = method.getGenericReturnType();
        if (ib0.OooOO0(genericReturnType)) {
            throw ib0.OooOOO0(method, "Method return type must not include a type variable or wildcard: %s", genericReturnType);
        } else if (genericReturnType != Void.TYPE) {
            return ua0.OooO0o(eb0Var, method, OooO0O0);
        } else {
            throw ib0.OooOOO0(method, "Service methods cannot return void.", new Object[0]);
        }
    }

    @Nullable
    public abstract T OooO00o(Object[] objArr);
}
