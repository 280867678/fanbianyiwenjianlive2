package com.taobao.sophix.p384e;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: com.taobao.sophix.e.h */
/* loaded from: classes.dex */
public class C6753h {

    /* renamed from: a */
    public static Class f26490a = m4734a("android.app.ContextImpl");

    /* renamed from: b */
    public static Class f26491b = m4734a("android.app.ActivityThread");

    /* renamed from: a */
    private static Class m4734a(String str) {
        try {
            return Class.forName(str);
        } catch (Exception e) {
            C6749e.m4745b("ReflectUtil", "fail to reflect", e, new Object[0]);
            return null;
        }
    }

    /* renamed from: a */
    public static Constructor m4735a(Class cls, Class... clsArr) {
        Constructor declaredConstructor = cls.getDeclaredConstructor(clsArr);
        if (!declaredConstructor.isAccessible()) {
            declaredConstructor.setAccessible(true);
        }
        return declaredConstructor;
    }

    /* renamed from: a */
    public static Field m4737a(Class cls, String str) {
        Field declaredField = cls.getDeclaredField(str);
        if (!declaredField.isAccessible()) {
            declaredField.setAccessible(true);
        }
        return declaredField;
    }

    /* renamed from: a */
    public static Method m4736a(Class cls, String str, Class... clsArr) {
        Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
        if (!declaredMethod.isAccessible()) {
            declaredMethod.setAccessible(true);
        }
        return declaredMethod;
    }
}
