package com.umeng.commonsdk.proguard;

import java.lang.reflect.InvocationTargetException;

/* renamed from: com.umeng.commonsdk.proguard.n */
/* loaded from: classes.dex */
public class TEnumHelper {
    /* renamed from: a */
    public static TEnum m10533a(Class<? extends TEnum> cls, int i) {
        try {
            return (TEnum) cls.getMethod("findByValue", Integer.TYPE).invoke(null, Integer.valueOf(i));
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }
}
