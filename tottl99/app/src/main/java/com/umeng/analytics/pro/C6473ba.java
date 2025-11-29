package com.umeng.analytics.pro;

import java.lang.reflect.InvocationTargetException;

/* renamed from: com.umeng.analytics.pro.ba */
/* loaded from: classes.dex */
public class C6473ba {
    /* renamed from: a */
    public static AbstractC6469az m28309a(Class<? extends AbstractC6469az> cls, int i) {
        try {
            return (AbstractC6469az) cls.getMethod("findByValue", Integer.TYPE).invoke(null, Integer.valueOf(i));
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }
}
