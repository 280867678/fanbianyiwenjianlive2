package org.aspectj.lang;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* renamed from: org.aspectj.lang.a */
/* loaded from: classes.dex */
public class C20304a {

    /* renamed from: a */
    private static final Class[] f62648a = new Class[0];

    /* renamed from: b */
    private static final Class[] f62649b = {Object.class};

    /* renamed from: c */
    private static final Class[] f62650c = {Class.class};

    /* renamed from: d */
    private static final Object[] f62651d = new Object[0];

    /* renamed from: e */
    private static final String f62652e = "aspectOf";

    /* renamed from: f */
    private static final String f62653f = "hasAspect";

    /* renamed from: a */
    public static <T> T m7112a(Class<T> cls) throws NoAspectBoundException {
        try {
            return (T) m7104c(cls).invoke(null, f62651d);
        } catch (InvocationTargetException e) {
            throw new NoAspectBoundException(cls.getName(), e);
        } catch (Exception e2) {
            throw new NoAspectBoundException(cls.getName(), e2);
        }
    }

    /* renamed from: a */
    public static <T> T m7110a(Class<T> cls, Object obj) throws NoAspectBoundException {
        try {
            return (T) m7103d(cls).invoke(null, obj);
        } catch (InvocationTargetException e) {
            throw new NoAspectBoundException(cls.getName(), e);
        } catch (Exception e2) {
            throw new NoAspectBoundException(cls.getName(), e2);
        }
    }

    /* renamed from: a */
    public static <T> T m7111a(Class<T> cls, Class<?> cls2) throws NoAspectBoundException {
        try {
            return (T) m7102e(cls).invoke(null, cls2);
        } catch (InvocationTargetException e) {
            throw new NoAspectBoundException(cls.getName(), e);
        } catch (Exception e2) {
            throw new NoAspectBoundException(cls.getName(), e2);
        }
    }

    /* renamed from: b */
    public static boolean m7108b(Class<?> cls) throws NoAspectBoundException {
        try {
            return ((Boolean) m7101f(cls).invoke(null, f62651d)).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m7106b(Class<?> cls, Object obj) throws NoAspectBoundException {
        try {
            return ((Boolean) m7100g(cls).invoke(null, obj)).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m7107b(Class<?> cls, Class<?> cls2) throws NoAspectBoundException {
        try {
            return ((Boolean) m7099h(cls).invoke(null, cls2)).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: c */
    private static Method m7104c(Class<?> cls) throws NoSuchMethodException {
        return m7109a(cls.getDeclaredMethod(f62652e, f62648a), cls);
    }

    /* renamed from: d */
    private static Method m7103d(Class<?> cls) throws NoSuchMethodException {
        return m7109a(cls.getDeclaredMethod(f62652e, f62649b), cls);
    }

    /* renamed from: e */
    private static Method m7102e(Class<?> cls) throws NoSuchMethodException {
        return m7109a(cls.getDeclaredMethod(f62652e, f62650c), cls);
    }

    /* renamed from: a */
    private static Method m7109a(Method method, Class<?> cls) throws NoSuchMethodException {
        method.setAccessible(true);
        if (method.isAccessible() && Modifier.isPublic(method.getModifiers()) && Modifier.isStatic(method.getModifiers())) {
            return method;
        }
        throw new NoSuchMethodException(cls.getName() + ".aspectOf(..) is not accessible public static");
    }

    /* renamed from: f */
    private static Method m7101f(Class cls) throws NoSuchMethodException {
        return m7105b(cls.getDeclaredMethod(f62653f, f62648a), cls);
    }

    /* renamed from: g */
    private static Method m7100g(Class cls) throws NoSuchMethodException {
        return m7105b(cls.getDeclaredMethod(f62653f, f62649b), cls);
    }

    /* renamed from: h */
    private static Method m7099h(Class cls) throws NoSuchMethodException {
        return m7105b(cls.getDeclaredMethod(f62653f, f62650c), cls);
    }

    /* renamed from: b */
    private static Method m7105b(Method method, Class cls) throws NoSuchMethodException {
        method.setAccessible(true);
        if (method.isAccessible() && Modifier.isPublic(method.getModifiers()) && Modifier.isStatic(method.getModifiers())) {
            return method;
        }
        throw new NoSuchMethodException(cls.getName() + ".hasAspect(..) is not accessible public static");
    }
}
