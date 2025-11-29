package com.kuaishou.weapon.p0;

import android.text.TextUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

/* renamed from: com.kuaishou.weapon.p0.ᐧᐧ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0207 {
    /* renamed from: ʻ  reason: contains not printable characters */
    private boolean m2223(String str) {
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        if (systemClassLoader != null) {
            try {
                systemClassLoader.loadClass(str).newInstance();
            } catch (ClassNotFoundException unused) {
                return false;
            } catch (IllegalAccessException | InstantiationException unused2) {
            }
        }
        return true;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public boolean m2224() {
        try {
            return Modifier.isNative(Throwable.class.getDeclaredMethod("getStackTrace", new Class[0]).getModifiers());
        } catch (NoSuchMethodException unused) {
            return false;
        }
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public String m2225() {
        try {
            return System.getProperty("vxp");
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public boolean m2226() {
        try {
            String str = System.getenv("CLASSPATH");
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return str.contains("XposedBridge");
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: ʾ  reason: contains not printable characters */
    public boolean m2227() {
        return m2223(C0209.f613);
    }

    /* renamed from: ʿ  reason: contains not printable characters */
    public boolean m2228() {
        try {
            throw new Exception("");
        } catch (Exception e) {
            for (StackTraceElement stackTraceElement : e.getStackTrace()) {
                if (stackTraceElement.getClassName().contains(C0209.f612)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* renamed from: ˆ  reason: contains not printable characters */
    public boolean m2229() {
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        if (systemClassLoader != null) {
            try {
                systemClassLoader.loadClass(C0209.f611).newInstance();
            } catch (ClassNotFoundException unused) {
                return false;
            } catch (IllegalAccessException | InstantiationException unused2) {
                return true;
            }
        }
        if (systemClassLoader != null) {
            try {
                systemClassLoader.loadClass(C0209.f612).newInstance();
            } catch (ClassNotFoundException unused3) {
                return false;
            } catch (IllegalAccessException | InstantiationException unused4) {
            }
        }
        return true;
    }

    /* renamed from: ˈ  reason: contains not printable characters */
    public boolean m2230() {
        try {
            Field declaredField = ClassLoader.getSystemClassLoader().loadClass(C0209.f612).getDeclaredField("disableHooks");
            declaredField.setAccessible(true);
            declaredField.set(null, Boolean.TRUE);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
