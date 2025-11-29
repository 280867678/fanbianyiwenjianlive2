package com.uuzuche.lib_zxing.p434a;

import android.os.IBinder;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: com.uuzuche.lib_zxing.a.e */
/* loaded from: classes5.dex */
final class C16561e {

    /* renamed from: a */
    private static final String f52013a = "e";

    /* renamed from: b */
    private static final Object f52014b = m22358c();

    /* renamed from: c */
    private static final Method f52015c = m22363a(f52014b);

    static {
        if (f52014b == null) {
            Log.v(f52013a, "This device does supports control of a flashlight");
        } else {
            Log.v(f52013a, "This device does not support control of a flashlight");
        }
    }

    private C16561e() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m22365a() {
        m22360a(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m22359b() {
        m22360a(false);
    }

    /* renamed from: c */
    private static Object m22358c() {
        Method a;
        Object a2;
        Class<?> a3;
        Method a4;
        Class<?> a5 = m22362a("android.os.ServiceManager");
        if (a5 == null || (a = m22364a(a5, "getService", String.class)) == null || (a2 = m22361a(a, (Object) null, "hardware")) == null || (a3 = m22362a("android.os.IHardwareService$Stub")) == null || (a4 = m22364a(a3, "asInterface", IBinder.class)) == null) {
            return null;
        }
        return m22361a(a4, (Object) null, a2);
    }

    /* renamed from: a */
    private static Method m22363a(Object obj) {
        if (obj == null) {
            return null;
        }
        return m22364a(obj.getClass(), "setFlashlightEnabled", Boolean.TYPE);
    }

    /* renamed from: a */
    private static Class<?> m22362a(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (RuntimeException e) {
            String str2 = f52013a;
            Log.w(str2, "Unexpected error while finding class " + str, e);
            return null;
        }
    }

    /* renamed from: a */
    private static Method m22364a(Class<?> cls, String str, Class<?>... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (RuntimeException e) {
            String str2 = f52013a;
            Log.w(str2, "Unexpected error while finding method " + str, e);
            return null;
        }
    }

    /* renamed from: a */
    private static Object m22361a(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            String str = f52013a;
            Log.w(str, "Unexpected error while invoking " + method, e);
            return null;
        } catch (RuntimeException e2) {
            String str2 = f52013a;
            Log.w(str2, "Unexpected error while invoking " + method, e2);
            return null;
        } catch (InvocationTargetException e3) {
            String str3 = f52013a;
            Log.w(str3, "Unexpected error while invoking " + method, e3.getCause());
            return null;
        }
    }

    /* renamed from: a */
    private static void m22360a(boolean z) {
        Object obj = f52014b;
        if (obj != null) {
            m22361a(f52015c, obj, Boolean.valueOf(z));
        }
    }
}
