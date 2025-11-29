package com.google.android.exoplayer2.util;

import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* renamed from: com.google.android.exoplayer2.util.e */
/* loaded from: classes3.dex */
public final class C1341e {
    public static final <VM> VM OooO00o(Object obj) {
        C1907tw.OooO0o0(obj, IconCompat.EXTRA_OBJ);
        Type genericSuperclass = obj.getClass().getGenericSuperclass();
        if (genericSuperclass != null) {
            return (VM) ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
    }
}
