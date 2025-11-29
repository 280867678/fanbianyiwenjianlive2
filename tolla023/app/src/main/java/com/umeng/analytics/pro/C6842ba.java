package com.umeng.analytics.pro;

import java.lang.reflect.InvocationTargetException;

/* renamed from: com.umeng.analytics.pro.ba */
/* loaded from: classes2.dex */
public class C6842ba {
    /* renamed from: a */
    public static AbstractC6838az m3963a(Class<? extends AbstractC6838az> cls, int i) {
        try {
            return (AbstractC6838az) cls.getMethod("findByValue", Integer.TYPE).invoke(null, Integer.valueOf(i));
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }
}
