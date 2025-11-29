package com.kuaishou.weapon.p0;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: com.kuaishou.weapon.p0.ʽٴ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0147 {
    /* renamed from: ʻ  reason: contains not printable characters */
    public static Object m1743(Class<?> cls, Object obj, String str) {
        Field declaredField = cls.getDeclaredField(str);
        declaredField.setAccessible(true);
        return declaredField.get(obj);
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static Object m1744(Class<?> cls, Object obj, String str, Object... objArr) {
        Class<?>[] clsArr;
        if (objArr != null) {
            clsArr = new Class[objArr.length];
            for (int i = 0; i < objArr.length; i++) {
                clsArr[i] = objArr[i].getClass();
            }
        } else {
            clsArr = null;
        }
        Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
        declaredMethod.setAccessible(true);
        return declaredMethod.invoke(obj, objArr);
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static Object m1745(String str, Object obj, String str2, Object... objArr) {
        return m1744(Class.forName(str), obj, str2, objArr);
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static Object m1746(String str, String str2) {
        return m1743(Class.forName(str), (Object) null, str2);
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static Method m1747(Class cls, String str, Object... objArr) {
        Class<?>[] clsArr;
        if (objArr != null) {
            try {
                clsArr = new Class[objArr.length];
                for (int i = 0; i < objArr.length; i++) {
                    clsArr[i] = objArr[i].getClass();
                }
            } catch (Exception unused) {
                return null;
            }
        } else {
            clsArr = null;
        }
        return cls.getDeclaredMethod(str, clsArr);
    }
}
