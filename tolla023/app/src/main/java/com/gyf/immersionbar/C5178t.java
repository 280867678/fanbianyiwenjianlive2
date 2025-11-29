package com.gyf.immersionbar;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: com.gyf.immersionbar.t */
/* loaded from: classes.dex */
class C5178t {

    /* renamed from: a */
    private static Method f19955a;

    /* renamed from: b */
    private static Method f19956b;

    /* renamed from: c */
    private static Field f19957c;

    /* renamed from: d */
    private static int f19958d;

    static {
        try {
            f19955a = Activity.class.getMethod("setStatusBarDarkIcon", Integer.TYPE);
        } catch (NoSuchMethodException unused) {
        }
        try {
            f19956b = Activity.class.getMethod("setStatusBarDarkIcon", Boolean.TYPE);
        } catch (NoSuchMethodException unused2) {
        }
        try {
            f19957c = WindowManager.LayoutParams.class.getField("statusBarColor");
        } catch (NoSuchFieldException unused3) {
        }
        try {
            f19958d = View.class.getField("SYSTEM_UI_FLAG_LIGHT_STATUS_BAR").getInt(null);
        } catch (IllegalAccessException | NoSuchFieldException unused4) {
        }
    }

    /* renamed from: a */
    private static boolean m9243a(WindowManager.LayoutParams layoutParams, String str, boolean z) {
        try {
            Field declaredField = layoutParams.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            int i = declaredField.getInt(layoutParams);
            Field declaredField2 = layoutParams.getClass().getDeclaredField("meizuFlags");
            declaredField2.setAccessible(true);
            int i2 = declaredField2.getInt(layoutParams);
            int i3 = z ? i | i2 : (~i) & i2;
            if (i2 == i3) {
                return false;
            }
            declaredField2.setInt(layoutParams, i3);
            return true;
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return false;
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
            return false;
        } catch (NoSuchFieldException e3) {
            e3.printStackTrace();
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    static boolean m9242b(int i, int i2) {
        return m9233k(i) < i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SuppressLint({"PrivateApi"})
    /* renamed from: c */
    public static void m9241c(Window window, String str, boolean z) {
        if (window != null) {
            Class<?> cls = window.getClass();
            try {
                Class<?> cls2 = Class.forName("android.view.MiuiWindowManager$LayoutParams");
                int i = cls2.getField(str).getInt(cls2);
                Class<?> cls3 = Integer.TYPE;
                Method method = cls.getMethod("setExtraFlags", cls3, cls3);
                if (z) {
                    method.invoke(window, Integer.valueOf(i), Integer.valueOf(i));
                } else {
                    method.invoke(window, 0, Integer.valueOf(i));
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: d */
    private static void m9240d(Window window, int i) {
        WindowManager.LayoutParams attributes = window.getAttributes();
        Field field = f19957c;
        if (field != null) {
            try {
                if (field.getInt(attributes) == i) {
                    return;
                }
                f19957c.set(attributes, Integer.valueOf(i));
                window.setAttributes(attributes);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: e */
    public static void m9239e(Activity activity, int i) {
        Method method = f19955a;
        if (method == null) {
            boolean m9242b = m9242b(i, 50);
            if (f19957c == null) {
                m9238f(activity, m9242b);
                return;
            }
            m9237g(activity, m9242b, m9242b);
            m9235i(activity.getWindow(), i);
            return;
        }
        try {
            method.invoke(activity, Integer.valueOf(i));
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (InvocationTargetException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: f */
    public static void m9238f(Activity activity, boolean z) {
        m9237g(activity, z, true);
    }

    /* renamed from: g */
    private static void m9237g(Activity activity, boolean z, boolean z2) {
        Method method = f19956b;
        if (method == null) {
            if (!z2) {
                return;
            }
            m9234j(activity.getWindow(), z);
            return;
        }
        try {
            method.invoke(activity, Boolean.valueOf(z));
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (InvocationTargetException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: h */
    private static void m9236h(View view, boolean z) {
        int systemUiVisibility = view.getSystemUiVisibility();
        int i = z ? f19958d | systemUiVisibility : (~f19958d) & systemUiVisibility;
        if (i != systemUiVisibility) {
            view.setSystemUiVisibility(i);
        }
    }

    /* renamed from: i */
    public static void m9235i(Window window, int i) {
        try {
            m9240d(window, i);
            if (Build.VERSION.SDK_INT <= 22) {
                return;
            }
            m9236h(window.getDecorView(), true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: j */
    public static void m9234j(Window window, boolean z) {
        if (Build.VERSION.SDK_INT < 23) {
            m9243a(window.getAttributes(), "MEIZU_FLAG_DARK_STATUS_BAR_ICON", z);
            return;
        }
        m9236h(window.getDecorView(), z);
        m9240d(window, 0);
    }

    /* renamed from: k */
    static int m9233k(int i) {
        return (((((i & 16711680) >> 16) * 38) + (((65280 & i) >> 8) * 75)) + ((i & 255) * 15)) >> 7;
    }
}
