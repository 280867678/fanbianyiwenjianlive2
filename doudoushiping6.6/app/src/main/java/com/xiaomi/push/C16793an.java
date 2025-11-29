package com.xiaomi.push;

import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.xiaomi.push.an */
/* loaded from: classes3.dex */
public class C16793an {

    /* renamed from: a */
    private static final Map<Class<?>, Class<?>> f52757a = new HashMap();

    /* renamed from: com.xiaomi.push.an$a */
    /* loaded from: classes3.dex */
    public static class C16794a<T> {

        /* renamed from: a */
        public final Class<? extends T> f52758a;

        /* renamed from: b */
        public final T f52759b;
    }

    static {
        f52757a.put(Boolean.class, Boolean.TYPE);
        f52757a.put(Byte.class, Byte.TYPE);
        f52757a.put(Character.class, Character.TYPE);
        f52757a.put(Short.class, Short.TYPE);
        f52757a.put(Integer.class, Integer.TYPE);
        f52757a.put(Float.class, Float.TYPE);
        f52757a.put(Long.class, Long.TYPE);
        f52757a.put(Double.class, Double.TYPE);
        f52757a.put(Boolean.TYPE, Boolean.TYPE);
        f52757a.put(Byte.TYPE, Byte.TYPE);
        f52757a.put(Character.TYPE, Character.TYPE);
        f52757a.put(Short.TYPE, Short.TYPE);
        f52757a.put(Integer.TYPE, Integer.TYPE);
        f52757a.put(Float.TYPE, Float.TYPE);
        f52757a.put(Long.TYPE, Long.TYPE);
        f52757a.put(Double.TYPE, Double.TYPE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Class<? extends java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Class] */
    /* renamed from: a */
    public static <T> T m21388a(Class<? extends Object> cls, Object obj, String str) {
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
    public static <T> T m21387a(Class<? extends Object> cls, String str) {
        try {
            return (T) m21388a(cls, (Object) null, str);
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
    public static <T> T m21385a(Class<?> cls, String str, Object... objArr) {
        return (T) m21386a(cls, str, m21378a(objArr)).invoke(null, m21374b(objArr));
    }

    /* renamed from: a */
    public static <T> T m21384a(Object obj, String str) {
        try {
            return (T) m21388a((Class<? extends Object>) obj.getClass(), obj, str);
        } catch (Exception e) {
            Log.w("JavaCalls", "Meet exception when call getField '" + str + "' in " + obj + ", " + e);
            return null;
        }
    }

    /* renamed from: a */
    public static <T> T m21382a(Object obj, String str, Object... objArr) {
        try {
            return (T) m21375b(obj, str, objArr);
        } catch (Exception e) {
            Log.w("JavaCalls", "Meet exception when call Method '" + str + "' in " + obj + ", " + e);
            return null;
        }
    }

    /* renamed from: a */
    public static <T> T m21381a(String str, String str2) {
        try {
            return (T) m21388a((Class<? extends Object>) C17076je.m19647a(null, str), (Object) null, str2);
        } catch (Exception e) {
            Log.w("JavaCalls", "Meet exception when call getStaticField '" + str2 + "' in " + str + ", " + e);
            return null;
        }
    }

    /* renamed from: a */
    public static <T> T m21380a(String str, String str2, Object... objArr) {
        try {
            return (T) m21385a(C17076je.m19647a(null, str), str2, objArr);
        } catch (Exception e) {
            Log.w("JavaCalls", "Meet exception when call Method '" + str2 + "' in " + str + ", " + e);
            return null;
        }
    }

    /* renamed from: a */
    private static Method m21386a(Class<?> cls, String str, Class<?>... clsArr) {
        Method a = m21377a(cls.getDeclaredMethods(), str, clsArr);
        if (a != null) {
            a.setAccessible(true);
            return a;
        } else if (cls.getSuperclass() != null) {
            return m21386a((Class<?>) cls.getSuperclass(), str, clsArr);
        } else {
            throw new NoSuchMethodException();
        }
    }

    /* renamed from: a */
    private static Method m21377a(Method[] methodArr, String str, Class<?>[] clsArr) {
        if (str != null) {
            for (Method method : methodArr) {
                if (method.getName().equals(str) && m21379a(method.getParameterTypes(), clsArr)) {
                    return method;
                }
            }
            return null;
        }
        throw new NullPointerException("Method name must not be null.");
    }

    /* renamed from: a */
    public static void m21383a(Object obj, String str, Object obj2) {
        try {
            m21376b(obj, str, obj2);
        } catch (Exception e) {
            Log.w("JavaCalls", "Meet exception when call setField '" + str + "' in " + obj + ", " + e);
        }
    }

    /* renamed from: a */
    private static boolean m21379a(Class<?>[] clsArr, Class<?>[] clsArr2) {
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
            if (!(clsArr2[i] == null || clsArr[i].isAssignableFrom(clsArr2[i]) || (f52757a.containsKey(clsArr[i]) && f52757a.get(clsArr[i]).equals(f52757a.get(clsArr2[i]))))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private static Class<?>[] m21378a(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return null;
        }
        Class<?>[] clsArr = new Class[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            if (obj == null || !(obj instanceof C16794a)) {
                clsArr[i] = obj == null ? null : obj.getClass();
            } else {
                clsArr[i] = ((C16794a) obj).f52758a;
            }
        }
        return clsArr;
    }

    /* renamed from: b */
    public static <T> T m21375b(Object obj, String str, Object... objArr) {
        return (T) m21386a(obj.getClass(), str, m21378a(objArr)).invoke(obj, m21374b(objArr));
    }

    /* renamed from: b */
    public static void m21376b(Object obj, String str, Object obj2) {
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

    /* renamed from: b */
    private static Object[] m21374b(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return null;
        }
        Object[] objArr2 = new Object[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            if (obj == null || !(obj instanceof C16794a)) {
                objArr2[i] = obj;
            } else {
                objArr2[i] = ((C16794a) obj).f52759b;
            }
        }
        return objArr2;
    }
}
