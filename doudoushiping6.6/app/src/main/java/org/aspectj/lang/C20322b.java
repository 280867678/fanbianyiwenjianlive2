package org.aspectj.lang;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* renamed from: org.aspectj.lang.b */
/* loaded from: classes.dex */
public class C20322b {

    /* renamed from: a */
    static Class f62654a = null;

    /* renamed from: b */
    static Class f62655b = null;

    /* renamed from: c */
    private static final Class[] f62656c = new Class[0];

    /* renamed from: d */
    private static final Class[] f62657d;

    /* renamed from: e */
    private static final Class[] f62658e;

    /* renamed from: f */
    private static final Object[] f62659f;

    /* renamed from: g */
    private static final String f62660g = "aspectOf";

    /* renamed from: h */
    private static final String f62661h = "hasAspect";

    static {
        Class[] clsArr = new Class[1];
        Class cls = f62654a;
        if (cls == null) {
            cls = m7066a("java.lang.Object");
            f62654a = cls;
        }
        clsArr[0] = cls;
        f62657d = clsArr;
        Class[] clsArr2 = new Class[1];
        Class cls2 = f62655b;
        if (cls2 == null) {
            cls2 = m7066a("java.lang.Class");
            f62655b = cls2;
        }
        clsArr2[0] = cls2;
        f62658e = clsArr2;
        f62659f = new Object[0];
    }

    /* renamed from: a */
    static Class m7066a(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    /* renamed from: a */
    public static Object m7069a(Class cls) throws NoAspectBoundException {
        try {
            return m7060c(cls).invoke(null, f62659f);
        } catch (InvocationTargetException e) {
            throw new NoAspectBoundException(cls.getName(), e);
        } catch (Exception e2) {
            throw new NoAspectBoundException(cls.getName(), e2);
        }
    }

    /* renamed from: a */
    public static Object m7067a(Class cls, Object obj) throws NoAspectBoundException {
        try {
            return m7059d(cls).invoke(null, obj);
        } catch (InvocationTargetException e) {
            throw new NoAspectBoundException(cls.getName(), e);
        } catch (Exception e2) {
            throw new NoAspectBoundException(cls.getName(), e2);
        }
    }

    /* renamed from: a */
    public static Object m7068a(Class cls, Class cls2) throws NoAspectBoundException {
        try {
            return m7058e(cls).invoke(null, cls2);
        } catch (InvocationTargetException e) {
            throw new NoAspectBoundException(cls.getName(), e);
        } catch (Exception e2) {
            throw new NoAspectBoundException(cls.getName(), e2);
        }
    }

    /* renamed from: b */
    public static boolean m7064b(Class cls) throws NoAspectBoundException {
        try {
            return ((Boolean) m7057f(cls).invoke(null, f62659f)).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m7062b(Class cls, Object obj) throws NoAspectBoundException {
        try {
            return ((Boolean) m7056g(cls).invoke(null, obj)).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m7063b(Class cls, Class cls2) throws NoAspectBoundException {
        try {
            return ((Boolean) m7055h(cls).invoke(null, cls2)).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: c */
    private static Method m7060c(Class cls) throws NoSuchMethodException {
        return m7065a(cls.getDeclaredMethod(f62660g, f62656c), cls);
    }

    /* renamed from: d */
    private static Method m7059d(Class cls) throws NoSuchMethodException {
        return m7065a(cls.getDeclaredMethod(f62660g, f62657d), cls);
    }

    /* renamed from: e */
    private static Method m7058e(Class cls) throws NoSuchMethodException {
        return m7065a(cls.getDeclaredMethod(f62660g, f62658e), cls);
    }

    /* renamed from: a */
    private static Method m7065a(Method method, Class cls) throws NoSuchMethodException {
        method.setAccessible(true);
        if (method.isAccessible() && Modifier.isPublic(method.getModifiers()) && Modifier.isStatic(method.getModifiers())) {
            return method;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(cls.getName());
        stringBuffer.append(".aspectOf(..) is not accessible public static");
        throw new NoSuchMethodException(stringBuffer.toString());
    }

    /* renamed from: f */
    private static Method m7057f(Class cls) throws NoSuchMethodException {
        return m7061b(cls.getDeclaredMethod(f62661h, f62656c), cls);
    }

    /* renamed from: g */
    private static Method m7056g(Class cls) throws NoSuchMethodException {
        return m7061b(cls.getDeclaredMethod(f62661h, f62657d), cls);
    }

    /* renamed from: h */
    private static Method m7055h(Class cls) throws NoSuchMethodException {
        return m7061b(cls.getDeclaredMethod(f62661h, f62658e), cls);
    }

    /* renamed from: b */
    private static Method m7061b(Method method, Class cls) throws NoSuchMethodException {
        method.setAccessible(true);
        if (method.isAccessible() && Modifier.isPublic(method.getModifiers()) && Modifier.isStatic(method.getModifiers())) {
            return method;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(cls.getName());
        stringBuffer.append(".hasAspect(..) is not accessible public static");
        throw new NoSuchMethodException(stringBuffer.toString());
    }
}
