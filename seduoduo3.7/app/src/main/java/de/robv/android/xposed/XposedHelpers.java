package de.robv.android.xposed;

import dalvik.system.DexFile;
import de.robv.android.xposed.XC_MethodHook;
import external.org.apache.commons.lang3.ClassUtils;
import external.org.apache.commons.lang3.reflect.MemberUtils;
import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.ZipFile;

/* loaded from: classes2.dex */
public final class XposedHelpers {

    /* renamed from: a */
    public static final HashMap<String, Field> f35149a = new HashMap<>();

    /* renamed from: b */
    public static final HashMap<String, Method> f35150b = new HashMap<>();

    /* renamed from: c */
    public static final HashMap<String, Constructor<?>> f35151c = new HashMap<>();

    /* renamed from: d */
    public static final WeakHashMap<Object, HashMap<String, Object>> f35152d = new WeakHashMap<>();

    /* renamed from: e */
    public static final HashMap<String, ThreadLocal<AtomicInteger>> f35153e = new HashMap<>();

    /* renamed from: de.robv.android.xposed.XposedHelpers$1 */
    /* loaded from: classes2.dex */
    public final class C51361 extends ThreadLocal<AtomicInteger> {
        @Override // java.lang.ThreadLocal
        public AtomicInteger initialValue() {
            return new AtomicInteger();
        }
    }

    /* loaded from: classes2.dex */
    public static final class ClassNotFoundError extends Error {
        public ClassNotFoundError(Throwable th) {
            super(th);
        }

        public ClassNotFoundError(String str, Throwable th) {
            super(str, th);
        }
    }

    /* loaded from: classes2.dex */
    public static final class InvocationTargetError extends Error {
        public InvocationTargetError(Throwable th) {
            super(th);
        }
    }

    /* renamed from: a */
    public static Class<?> m6087a(String str, ClassLoader classLoader) {
        if (classLoader == null) {
            classLoader = XposedBridge.f35137a;
        }
        try {
            return ClassUtils.m6059a(classLoader, str, false);
        } catch (ClassNotFoundException e) {
            throw new ClassNotFoundError(e);
        }
    }

    /* renamed from: b */
    public static Field m6081b(Class<?> cls, String str) {
        try {
            return m6098a(cls, str);
        } catch (NoSuchFieldError unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static Field m6074c(Class<?> cls, String str) throws NoSuchFieldException {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            while (true) {
                cls = cls.getSuperclass();
                if (cls == null || cls.equals(Object.class)) {
                    break;
                }
                try {
                    return cls.getDeclaredField(str);
                } catch (NoSuchFieldException unused) {
                }
            }
            throw e;
        }
    }

    /* renamed from: d */
    public static Object m6070d(Class<?> cls, String str) {
        try {
            return m6098a(cls, str).get(null);
        } catch (IllegalAccessException e) {
            XposedBridge.m6106a(e);
            throw new IllegalAccessError(e.getMessage());
        } catch (IllegalArgumentException e2) {
            throw e2;
        }
    }

    /* renamed from: b */
    public static XC_MethodHook.Unhook m6079b(Class<?> cls, String str, Object... objArr) {
        if (objArr.length == 0 || !(objArr[objArr.length - 1] instanceof XC_MethodHook)) {
            throw new IllegalArgumentException("no callback defined");
        }
        return XposedBridge.m6105a(m6080b(cls, str, m6092a(cls.getClassLoader(), objArr)), (XC_MethodHook) objArr[objArr.length - 1]);
    }

    /* renamed from: a */
    public static Field m6098a(Class<?> cls, String str) {
        String str2 = cls.getName() + '#' + str;
        if (f35149a.containsKey(str2)) {
            Field field = f35149a.get(str2);
            if (field != null) {
                return field;
            }
            throw new NoSuchFieldError(str2);
        }
        try {
            Field c = m6074c(cls, str);
            c.setAccessible(true);
            f35149a.put(str2, c);
            return c;
        } catch (NoSuchFieldException unused) {
            f35149a.put(str2, null);
            throw new NoSuchFieldError(str2);
        }
    }

    /* renamed from: c */
    public static Method m6071c(String str, ClassLoader classLoader, String str2, Object... objArr) {
        try {
            return m6075b(str, classLoader, str2, objArr);
        } catch (ClassNotFoundError | NoSuchMethodError unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static Method m6075b(String str, ClassLoader classLoader, String str2, Object... objArr) {
        return m6080b(m6087a(str, classLoader), str2, m6092a(classLoader, objArr));
    }

    /* renamed from: c */
    public static Method m6073c(Class<?> cls, String str, Object... objArr) {
        return m6096a(cls, str, m6082a(objArr));
    }

    /* renamed from: b */
    public static Method m6080b(Class<?> cls, String str, Class<?>... clsArr) {
        String str2 = cls.getName() + '#' + str + m6083a(clsArr) + "#exact";
        if (f35150b.containsKey(str2)) {
            Method method = f35150b.get(str2);
            if (method != null) {
                return method;
            }
            throw new NoSuchMethodError(str2);
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
            declaredMethod.setAccessible(true);
            f35150b.put(str2, declaredMethod);
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            f35150b.put(str2, null);
            throw new NoSuchMethodError(str2);
        }
    }

    /* renamed from: c */
    public static Object m6072c(Class<?> cls, Object... objArr) {
        try {
            return m6077b(cls, objArr).newInstance(objArr);
        } catch (IllegalAccessException e) {
            XposedBridge.m6106a(e);
            throw new IllegalAccessError(e.getMessage());
        } catch (IllegalArgumentException e2) {
            throw e2;
        } catch (InstantiationException e3) {
            throw new InstantiationError(e3.getMessage());
        } catch (InvocationTargetException e4) {
            throw new InvocationTargetError(e4.getCause());
        }
    }

    /* renamed from: a */
    public static XC_MethodHook.Unhook m6086a(String str, ClassLoader classLoader, String str2, Object... objArr) {
        return m6079b(m6087a(str, classLoader), str2, objArr);
    }

    /* renamed from: a */
    public static Method m6096a(Class<?> cls, String str, Class<?>... clsArr) {
        Method[] declaredMethods;
        Method method;
        String str2 = cls.getName() + '#' + str + m6083a(clsArr) + "#bestmatch";
        if (f35150b.containsKey(str2)) {
            Method method2 = f35150b.get(str2);
            if (method2 != null) {
                return method2;
            }
            throw new NoSuchMethodError(str2);
        }
        try {
            Method b = m6080b(cls, str, clsArr);
            f35150b.put(str2, b);
            return b;
        } catch (NoSuchMethodError unused) {
            Method method3 = null;
            boolean z = true;
            while (true) {
                method = method3;
                for (Method method4 : cls.getDeclaredMethods()) {
                    if ((z || !Modifier.isPrivate(method4.getModifiers())) && method4.getName().equals(str) && ClassUtils.m6056a(clsArr, method4.getParameterTypes(), true) && (method == null || MemberUtils.m5946a(method4.getParameterTypes(), method.getParameterTypes(), clsArr) < 0)) {
                        method = method4;
                    }
                }
                cls = cls.getSuperclass();
                if (cls == null) {
                    break;
                }
                method3 = method;
                z = false;
            }
            if (method != null) {
                method.setAccessible(true);
                f35150b.put(str2, method);
                return method;
            }
            NoSuchMethodError noSuchMethodError = new NoSuchMethodError(str2);
            f35150b.put(str2, null);
            throw noSuchMethodError;
        }
    }

    /* renamed from: b */
    public static Constructor<?> m6078b(Class<?> cls, Class<?>... clsArr) {
        String str = cls.getName() + m6083a(clsArr) + "#exact";
        if (f35151c.containsKey(str)) {
            Constructor<?> constructor = f35151c.get(str);
            if (constructor != null) {
                return constructor;
            }
            throw new NoSuchMethodError(str);
        }
        try {
            Constructor<?> declaredConstructor = cls.getDeclaredConstructor(clsArr);
            declaredConstructor.setAccessible(true);
            f35151c.put(str, declaredConstructor);
            return declaredConstructor;
        } catch (NoSuchMethodException unused) {
            f35151c.put(str, null);
            throw new NoSuchMethodError(str);
        }
    }

    /* renamed from: b */
    public static Constructor<?> m6077b(Class<?> cls, Object... objArr) {
        return m6094a(cls, m6082a(objArr));
    }

    /* renamed from: b */
    public static Object m6076b(Object obj, String str) {
        try {
            return m6098a(obj.getClass(), str).get(obj);
        } catch (IllegalAccessException e) {
            XposedBridge.m6106a(e);
            throw new IllegalAccessError(e.getMessage());
        } catch (IllegalArgumentException e2) {
            throw e2;
        }
    }

    /* renamed from: a */
    public static Class<?>[] m6082a(Object... objArr) {
        Class<?>[] clsArr = new Class[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            clsArr[i] = objArr[i] != null ? objArr[i].getClass() : null;
        }
        return clsArr;
    }

    /* renamed from: a */
    public static Class<?>[] m6092a(ClassLoader classLoader, Object[] objArr) {
        Class<?>[] clsArr = null;
        for (int length = objArr.length - 1; length >= 0; length--) {
            Object obj = objArr[length];
            if (obj != null) {
                if (!(obj instanceof XC_MethodHook)) {
                    if (clsArr == null) {
                        clsArr = new Class[length + 1];
                    }
                    if (obj instanceof Class) {
                        clsArr[length] = (Class) obj;
                    } else if (obj instanceof String) {
                        clsArr[length] = m6087a((String) obj, classLoader);
                    } else {
                        throw new ClassNotFoundError("parameter type must either be specified as Class or String", null);
                    }
                }
            } else {
                throw new ClassNotFoundError("parameter type must not be null", null);
            }
        }
        return clsArr == null ? new Class[0] : clsArr;
    }

    /* renamed from: a */
    public static String m6083a(Class<?>... clsArr) {
        StringBuilder sb = new StringBuilder("(");
        boolean z = true;
        for (Class<?> cls : clsArr) {
            if (z) {
                z = false;
            } else {
                sb.append(",");
            }
            if (cls != null) {
                sb.append(cls.getCanonicalName());
            } else {
                sb.append("null");
            }
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: a */
    public static XC_MethodHook.Unhook m6093a(Class<?> cls, Object... objArr) {
        if (objArr.length == 0 || !(objArr[objArr.length - 1] instanceof XC_MethodHook)) {
            throw new IllegalArgumentException("no callback defined");
        }
        return XposedBridge.m6105a(m6078b(cls, m6092a(cls.getClassLoader(), objArr)), (XC_MethodHook) objArr[objArr.length - 1]);
    }

    /* renamed from: a */
    public static XC_MethodHook.Unhook m6085a(String str, ClassLoader classLoader, Object... objArr) {
        return m6093a(m6087a(str, classLoader), objArr);
    }

    /* renamed from: a */
    public static Constructor<?> m6094a(Class<?> cls, Class<?>... clsArr) {
        Constructor<?>[] declaredConstructors;
        String str = cls.getName() + m6083a(clsArr) + "#bestmatch";
        if (f35151c.containsKey(str)) {
            Constructor<?> constructor = f35151c.get(str);
            if (constructor != null) {
                return constructor;
            }
            throw new NoSuchMethodError(str);
        }
        try {
            Constructor<?> b = m6078b(cls, clsArr);
            f35151c.put(str, b);
            return b;
        } catch (NoSuchMethodError unused) {
            Constructor<?> constructor2 = null;
            for (Constructor<?> constructor3 : cls.getDeclaredConstructors()) {
                if (ClassUtils.m6056a(clsArr, constructor3.getParameterTypes(), true) && (constructor2 == null || MemberUtils.m5946a(constructor3.getParameterTypes(), constructor2.getParameterTypes(), clsArr) < 0)) {
                    constructor2 = constructor3;
                }
            }
            if (constructor2 != null) {
                constructor2.setAccessible(true);
                f35151c.put(str, constructor2);
                return constructor2;
            }
            NoSuchMethodError noSuchMethodError = new NoSuchMethodError(str);
            f35151c.put(str, null);
            throw noSuchMethodError;
        }
    }

    /* renamed from: a */
    public static void m6089a(Object obj, String str, Object obj2) {
        try {
            m6098a(obj.getClass(), str).set(obj, obj2);
        } catch (IllegalAccessException e) {
            XposedBridge.m6106a(e);
            throw new IllegalAccessError(e.getMessage());
        } catch (IllegalArgumentException e2) {
            throw e2;
        }
    }

    /* renamed from: a */
    public static void m6090a(Object obj, String str, float f) {
        try {
            m6098a(obj.getClass(), str).setFloat(obj, f);
        } catch (IllegalAccessException e) {
            XposedBridge.m6106a(e);
            throw new IllegalAccessError(e.getMessage());
        } catch (IllegalArgumentException e2) {
            throw e2;
        }
    }

    /* renamed from: a */
    public static int m6091a(Object obj, String str) {
        try {
            return m6098a(obj.getClass(), str).getInt(obj);
        } catch (IllegalAccessException e) {
            XposedBridge.m6106a(e);
            throw new IllegalAccessError(e.getMessage());
        } catch (IllegalArgumentException e2) {
            throw e2;
        }
    }

    /* renamed from: a */
    public static void m6097a(Class<?> cls, String str, Object obj) {
        try {
            m6098a(cls, str).set(null, obj);
        } catch (IllegalAccessException e) {
            XposedBridge.m6106a(e);
            throw new IllegalAccessError(e.getMessage());
        } catch (IllegalArgumentException e2) {
            throw e2;
        }
    }

    /* renamed from: a */
    public static Object m6088a(Object obj, String str, Object... objArr) {
        try {
            return m6073c(obj.getClass(), str, objArr).invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            XposedBridge.m6106a(e);
            throw new IllegalAccessError(e.getMessage());
        } catch (IllegalArgumentException e2) {
            throw e2;
        } catch (InvocationTargetException e3) {
            throw new InvocationTargetError(e3.getCause());
        }
    }

    /* renamed from: a */
    public static Object m6095a(Class<?> cls, String str, Object... objArr) {
        try {
            return m6073c(cls, str, objArr).invoke(null, objArr);
        } catch (IllegalAccessException e) {
            XposedBridge.m6106a(e);
            throw new IllegalAccessError(e.getMessage());
        } catch (IllegalArgumentException e2) {
            throw e2;
        } catch (InvocationTargetException e3) {
            throw new InvocationTargetError(e3.getCause());
        }
    }

    /* renamed from: a */
    public static void m6099a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m6100a(DexFile dexFile) {
        if (dexFile != null) {
            try {
                dexFile.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m6084a(ZipFile zipFile) {
        if (zipFile != null) {
            try {
                zipFile.close();
            } catch (IOException unused) {
            }
        }
    }
}
