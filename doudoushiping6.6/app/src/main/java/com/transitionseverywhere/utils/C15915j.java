package com.transitionseverywhere.utils;

import android.text.TextUtils;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: com.transitionseverywhere.utils.j */
/* loaded from: classes5.dex */
public class C15915j {

    /* renamed from: a */
    private static final String f49437a = "j";

    /* renamed from: b */
    private static final Object[] f49438b = new Object[0];

    /* renamed from: c */
    private static final Object[] f49439c = new Object[1];

    /* renamed from: d */
    private static final Object[] f49440d = new Object[2];

    /* renamed from: e */
    private static final Object[] f49441e = new Object[3];

    /* renamed from: f */
    private static final Object[] f49442f = new Object[4];

    private C15915j() {
    }

    /* renamed from: a */
    public static Class<?> m24839a(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static Method m24848a(Class<?> cls, String str, Class<?>... clsArr) {
        if (cls != null && !TextUtils.isEmpty(str)) {
            try {
                return cls.getMethod(str, clsArr);
            } catch (NoSuchMethodException | SecurityException unused) {
            }
        }
        return null;
    }

    /* renamed from: b */
    public static Method m24838b(Class<?> cls, String str, Class<?>... clsArr) {
        if (cls != null && !TextUtils.isEmpty(str)) {
            try {
                Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (NoSuchMethodException | SecurityException unused) {
            }
        }
        return null;
    }

    /* renamed from: a */
    public static Object m24841a(Object obj, Object obj2, Method method, Object... objArr) {
        if (method == null) {
            return obj2;
        }
        try {
            return method.invoke(obj, objArr);
        } catch (Exception e) {
            Log.e(f49437a, "Exception in invoke", e);
            return obj2;
        }
    }

    /* renamed from: a */
    public static Field m24849a(Class<?> cls, String str) {
        if (cls != null && !TextUtils.isEmpty(str)) {
            try {
                Field declaredField = cls.getDeclaredField(str);
                declaredField.setAccessible(true);
                return declaredField;
            } catch (NoSuchFieldException e) {
                e.printStackTrace();
            } catch (SecurityException e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: a */
    public static void m24840a(Object obj, Field field, Object obj2) {
        if (field != null) {
            try {
                field.set(obj, obj2);
            } catch (Exception e) {
                Log.e(f49437a, "Exception in setFieldValue", e);
            }
        }
    }

    /* renamed from: a */
    public static Object m24847a(Object obj, Object obj2, Field field) {
        if (field == null) {
            return obj2;
        }
        try {
            return field.get(obj);
        } catch (Exception e) {
            Log.e(f49437a, "Exception in getFieldValue", e);
            return obj2;
        }
    }

    /* renamed from: a */
    public static Object m24846a(Object obj, Object obj2, Method method) {
        return m24841a(obj, obj2, method, f49438b);
    }

    /* renamed from: a */
    public static Object m24845a(Object obj, Object obj2, Method method, Object obj3) {
        Object[] objArr = f49439c;
        objArr[0] = obj3;
        Object a = m24841a(obj, obj2, method, objArr);
        f49439c[0] = null;
        return a;
    }

    /* renamed from: a */
    public static Object m24844a(Object obj, Object obj2, Method method, Object obj3, Object obj4) {
        Object[] objArr = f49440d;
        objArr[0] = obj3;
        objArr[1] = obj4;
        Object a = m24841a(obj, obj2, method, objArr);
        Object[] objArr2 = f49440d;
        objArr2[0] = null;
        objArr2[1] = null;
        return a;
    }

    /* renamed from: a */
    public static Object m24843a(Object obj, Object obj2, Method method, Object obj3, Object obj4, Object obj5) {
        Object[] objArr = f49441e;
        objArr[0] = obj3;
        objArr[1] = obj4;
        objArr[2] = obj5;
        Object a = m24841a(obj, obj2, method, objArr);
        Object[] objArr2 = f49441e;
        objArr2[0] = null;
        objArr2[1] = null;
        objArr2[2] = null;
        return a;
    }

    /* renamed from: a */
    public static Object m24842a(Object obj, Object obj2, Method method, Object obj3, Object obj4, Object obj5, Object obj6) {
        Object[] objArr = f49442f;
        objArr[0] = obj3;
        objArr[1] = obj4;
        objArr[2] = obj5;
        objArr[3] = obj6;
        Object a = m24841a(obj, obj2, method, objArr);
        Object[] objArr2 = f49442f;
        objArr2[0] = null;
        objArr2[1] = null;
        objArr2[2] = null;
        objArr2[3] = null;
        return a;
    }
}
