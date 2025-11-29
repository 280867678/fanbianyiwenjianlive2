package com.taobao.sophix.p380e;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: com.taobao.sophix.e.h */
/* loaded from: classes.dex */
public class C6384h {

    /* renamed from: a */
    public static Class f23575a = m27496a("android.app.ContextImpl");

    /* renamed from: b */
    public static Class f23576b = m27496a("android.app.ActivityThread");

    /* renamed from: a */
    private static Class m27496a(String str) {
        try {
            return Class.forName(str);
        } catch (Exception e) {
            C6380e.m27487b("ReflectUtil", "fail to reflect", e, new Object[0]);
            return null;
        }
    }

    /* renamed from: a */
    public static Constructor m27497a(Class cls, Class... clsArr) {
        Constructor declaredConstructor = cls.getDeclaredConstructor(clsArr);
        if (!declaredConstructor.isAccessible()) {
            declaredConstructor.setAccessible(true);
        }
        return declaredConstructor;
    }

    /* renamed from: a */
    public static Field m27498a(Class cls, String str) {
        Field declaredField = cls.getDeclaredField(str);
        if (!declaredField.isAccessible()) {
            declaredField.setAccessible(true);
        }
        return declaredField;
    }

    /* renamed from: a */
    public static Method m27499a(Class cls, String str, Class... clsArr) {
        Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
        if (!declaredMethod.isAccessible()) {
            declaredMethod.setAccessible(true);
        }
        return declaredMethod;
    }
}
