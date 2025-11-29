package com.taobao.sophix.p379e;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: com.taobao.sophix.e.h */
/* loaded from: classes.dex */
public class C6411h {

    /* renamed from: a */
    public static Class f25732a = m4605a("android.app.ContextImpl");

    /* renamed from: b */
    public static Class f25733b = m4605a("android.app.ActivityThread");

    /* renamed from: a */
    private static Class m4605a(String str) {
        try {
            return Class.forName(str);
        } catch (Exception e) {
            C6407e.m4616b("ReflectUtil", "fail to reflect", e, new Object[0]);
            return null;
        }
    }

    /* renamed from: a */
    public static Constructor m4606a(Class cls, Class... clsArr) {
        Constructor declaredConstructor = cls.getDeclaredConstructor(clsArr);
        if (!declaredConstructor.isAccessible()) {
            declaredConstructor.setAccessible(true);
        }
        return declaredConstructor;
    }

    /* renamed from: a */
    public static Field m4608a(Class cls, String str) {
        Field declaredField = cls.getDeclaredField(str);
        if (!declaredField.isAccessible()) {
            declaredField.setAccessible(true);
        }
        return declaredField;
    }

    /* renamed from: a */
    public static Method m4607a(Class cls, String str, Class... clsArr) {
        Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
        if (!declaredMethod.isAccessible()) {
            declaredMethod.setAccessible(true);
        }
        return declaredMethod;
    }
}
