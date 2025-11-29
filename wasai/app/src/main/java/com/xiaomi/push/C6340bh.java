package com.xiaomi.push;

import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.xiaomi.push.bh */
/* loaded from: classes2.dex */
public class C6340bh {

    /* renamed from: a */
    private static final Map<Class<?>, Class<?>> f24096a = new HashMap();

    /* renamed from: com.xiaomi.push.bh$a */
    /* loaded from: classes2.dex */
    public static class C6341a<T> {

        /* renamed from: a */
        public final Class<? extends T> f24097a;

        /* renamed from: a */
        public final T f24098a;
    }

    static {
        f24096a.put(Boolean.class, Boolean.TYPE);
        f24096a.put(Byte.class, Byte.TYPE);
        f24096a.put(Character.class, Character.TYPE);
        f24096a.put(Short.class, Short.TYPE);
        f24096a.put(Integer.class, Integer.TYPE);
        f24096a.put(Float.class, Float.TYPE);
        f24096a.put(Long.class, Long.TYPE);
        f24096a.put(Double.class, Double.TYPE);
        f24096a.put(Boolean.TYPE, Boolean.TYPE);
        f24096a.put(Byte.TYPE, Byte.TYPE);
        f24096a.put(Character.TYPE, Character.TYPE);
        f24096a.put(Short.TYPE, Short.TYPE);
        f24096a.put(Integer.TYPE, Integer.TYPE);
        f24096a.put(Float.TYPE, Float.TYPE);
        f24096a.put(Long.TYPE, Long.TYPE);
        f24096a.put(Double.TYPE, Double.TYPE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Class<? extends java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Class] */
    /* renamed from: a */
    public static <T> T m2555a(Class<? extends Object> cls, Object obj, String str) {
        Field field = null;
        while (field == null) {
            try {
                field = cls.getDeclaredField(str);
                field.setAccessible(true);
                continue;
            } catch (NoSuchFieldException unused) {
                cls = cls.getSuperclass();
                continue;
            }
            if (cls == 0) {
                throw new NoSuchFieldException();
            }
        }
        field.setAccessible(true);
        return (T) field.get(obj);
    }

    /* renamed from: a */
    public static <T> T m2554a(Class<? extends Object> cls, String str) {
        try {
            return (T) m2555a(cls, (Object) null, str);
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder();
            sb.append("Meet exception when call getStaticField '");
            sb.append(str);
            sb.append("' in ");
            sb.append(cls != null ? cls.getSimpleName() : "");
            sb.append(", ");
            sb.append(e);
            Log.w("JavaCalls", sb.toString());
            return null;
        }
    }

    /* renamed from: a */
    public static <T> T m2552a(Class<?> cls, String str, Object... objArr) {
        return (T) m2553a(cls, str, m2545a(objArr)).invoke(null, m2544a(objArr));
    }

    /* renamed from: a */
    public static <T> T m2551a(Object obj, String str) {
        try {
            return (T) m2555a((Class<? extends Object>) obj.getClass(), obj, str);
        } catch (Exception e) {
            Log.w("JavaCalls", "Meet exception when call getField '" + str + "' in " + obj + ", " + e);
            return null;
        }
    }

    /* renamed from: a */
    public static <T> T m2549a(Object obj, String str, Object... objArr) {
        try {
            return (T) m2541b(obj, str, objArr);
        } catch (Exception e) {
            Log.w("JavaCalls", "Meet exception when call Method '" + str + "' in " + obj + ", " + e);
            return null;
        }
    }

    /* renamed from: a */
    public static <T> T m2548a(String str, String str2) {
        try {
            return (T) m2555a((Class<? extends Object>) C6749t.m417a(null, str), (Object) null, str2);
        } catch (Exception e) {
            Log.w("JavaCalls", "Meet exception when call getStaticField '" + str2 + "' in " + str + ", " + e);
            return null;
        }
    }

    /* renamed from: a */
    public static <T> T m2547a(String str, String str2, Object... objArr) {
        try {
            return (T) m2552a(C6749t.m417a(null, str), str2, objArr);
        } catch (Exception e) {
            Log.w("JavaCalls", "Meet exception when call Method '" + str2 + "' in " + str + ", " + e);
            return null;
        }
    }

    /* renamed from: a */
    private static Method m2553a(Class<?> cls, String str, Class<?>... clsArr) {
        Method a = m2543a(cls.getDeclaredMethods(), str, clsArr);
        if (a != null) {
            a.setAccessible(true);
            return a;
        } else if (cls.getSuperclass() != null) {
            return m2553a((Class<?>) cls.getSuperclass(), str, clsArr);
        } else {
            throw new NoSuchMethodException();
        }
    }

    /* renamed from: a */
    private static Method m2543a(Method[] methodArr, String str, Class<?>[] clsArr) {
        if (str != null) {
            for (Method method : methodArr) {
                if (method.getName().equals(str) && m2546a(method.getParameterTypes(), clsArr)) {
                    return method;
                }
            }
            return null;
        }
        throw new NullPointerException("Method name must not be null.");
    }

    /* renamed from: a */
    public static void m2550a(Object obj, String str, Object obj2) {
        try {
            m2542b(obj, str, obj2);
        } catch (Exception e) {
            Log.w("JavaCalls", "Meet exception when call setField '" + str + "' in " + obj + ", " + e);
        }
    }

    /* renamed from: a */
    private static boolean m2546a(Class<?>[] clsArr, Class<?>[] clsArr2) {
        if (clsArr == null) {
            return clsArr2 == null || clsArr2.length == 0;
        }
        if (clsArr2 == null) {
            return clsArr.length == 0;
        }
        if (clsArr.length != clsArr2.length) {
            return false;
        }
        for (int i = 0; i < clsArr.length; i++) {
            if (!(clsArr2[i] == null || clsArr[i].isAssignableFrom(clsArr2[i]) || (f24096a.containsKey(clsArr[i]) && f24096a.get(clsArr[i]).equals(f24096a.get(clsArr2[i]))))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private static Class<?>[] m2545a(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return null;
        }
        Class<?>[] clsArr = new Class[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            if (obj == null || !(obj instanceof C6341a)) {
                clsArr[i] = obj == null ? null : obj.getClass();
            } else {
                clsArr[i] = ((C6341a) obj).f24097a;
            }
        }
        return clsArr;
    }

    /* renamed from: a */
    private static Object[] m2544a(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return null;
        }
        Object[] objArr2 = new Object[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            if (obj == null || !(obj instanceof C6341a)) {
                objArr2[i] = obj;
            } else {
                objArr2[i] = ((C6341a) obj).f24098a;
            }
        }
        return objArr2;
    }

    /* renamed from: b */
    public static <T> T m2541b(Object obj, String str, Object... objArr) {
        return (T) m2553a(obj.getClass(), str, m2545a(objArr)).invoke(obj, m2544a(objArr));
    }

    /* renamed from: b */
    public static void m2542b(Object obj, String str, Object obj2) {
        Class<?> cls = obj.getClass();
        Field field = null;
        while (field == null) {
            try {
                field = cls.getDeclaredField(str);
                continue;
            } catch (NoSuchFieldException unused) {
                cls = cls.getSuperclass();
                continue;
            }
            if (cls == null) {
                throw new NoSuchFieldException();
            }
        }
        field.setAccessible(true);
        field.set(obj, obj2);
    }
}
