package com.umeng.analytics.pro;

import java.lang.reflect.InvocationTargetException;

/* renamed from: com.umeng.analytics.pro.ba */
/* loaded from: classes.dex */
public class C6500ba {
    /* renamed from: a */
    public static AbstractC6496az m3834a(Class<? extends AbstractC6496az> cls, int i) {
        try {
            return (AbstractC6496az) cls.getMethod("findByValue", Integer.TYPE).invoke(null, Integer.valueOf(i));
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }
}
