package com.umeng.commonsdk.proguard;

import java.lang.reflect.InvocationTargetException;

/* renamed from: com.umeng.commonsdk.proguard.aw */
/* loaded from: classes5.dex */
public class C16052aw {
    /* renamed from: a */
    public static AbstractC16051av m24345a(Class<? extends AbstractC16051av> cls, int i) {
        try {
            return (AbstractC16051av) cls.getMethod("findByValue", Integer.TYPE).invoke(null, Integer.valueOf(i));
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }
}
