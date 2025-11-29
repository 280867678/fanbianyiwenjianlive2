package com.gyf.immersionbar;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: com.gyf.immersionbar.g */
/* loaded from: classes4.dex */
public class C7531g {

    /* renamed from: a */
    private static Method f25200a;

    /* renamed from: b */
    private static Method f25201b;

    /* renamed from: c */
    private static Field f25202c;

    /* renamed from: d */
    private static int f25203d;

    /* renamed from: a */
    public static int m44819a(int i) {
        return (((((i & 16711680) >> 16) * 38) + (((65280 & i) >> 8) * 75)) + ((i & 255) * 15)) >> 7;
    }

    static {
        try {
            f25200a = Activity.class.getMethod("setStatusBarDarkIcon", Integer.TYPE);
        } catch (NoSuchMethodException unused) {
        }
        try {
            f25201b = Activity.class.getMethod("setStatusBarDarkIcon", Boolean.TYPE);
        } catch (NoSuchMethodException unused2) {
        }
        try {
            f25202c = WindowManager.LayoutParams.class.getField("statusBarColor");
        } catch (NoSuchFieldException unused3) {
        }
        try {
            f25203d = View.class.getField("SYSTEM_UI_FLAG_LIGHT_STATUS_BAR").getInt(null);
        } catch (IllegalAccessException | NoSuchFieldException unused4) {
        }
    }

    /* renamed from: a */
    public static boolean m44818a(int i, int i2) {
        return m44819a(i) < i2;
    }

    /* renamed from: a */
    public static void m44817a(Activity activity, int i) {
        Method method = f25200a;
        if (method != null) {
            try {
                method.invoke(activity, Integer.valueOf(i));
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (InvocationTargetException e2) {
                e2.printStackTrace();
            }
        } else {
            boolean a = m44818a(i, 50);
            if (f25202c != null) {
                m44815a(activity, a, a);
                m44813a(activity.getWindow(), i);
                return;
            }
            m44816a(activity, a);
        }
    }

    /* renamed from: a */
    public static void m44813a(Window window, int i) {
        try {
            m44810b(window, i);
            if (Build.VERSION.SDK_INT > 22) {
                m44814a(window.getDecorView(), true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m44816a(Activity activity, boolean z) {
        m44815a(activity, z, true);
    }

    /* renamed from: a */
    private static boolean m44811a(WindowManager.LayoutParams layoutParams, String str, boolean z) {
        try {
            Field declaredField = layoutParams.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            int i = declaredField.getInt(layoutParams);
            Field declaredField2 = layoutParams.getClass().getDeclaredField("meizuFlags");
            declaredField2.setAccessible(true);
            int i2 = declaredField2.getInt(layoutParams);
            int i3 = z ? i | i2 : (i ^ (-1)) & i2;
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

    /* renamed from: a */
    private static void m44814a(View view, boolean z) {
        int i;
        int systemUiVisibility = view.getSystemUiVisibility();
        if (z) {
            i = f25203d | systemUiVisibility;
        } else {
            i = (f25203d ^ (-1)) & systemUiVisibility;
        }
        if (i != systemUiVisibility) {
            view.setSystemUiVisibility(i);
        }
    }

    /* renamed from: b */
    private static void m44810b(Window window, int i) {
        WindowManager.LayoutParams attributes = window.getAttributes();
        Field field = f25202c;
        if (field != null) {
            try {
                if (field.getInt(attributes) != i) {
                    f25202c.set(attributes, Integer.valueOf(i));
                    window.setAttributes(attributes);
                }
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static void m44812a(Window window, boolean z) {
        if (Build.VERSION.SDK_INT < 23) {
            m44811a(window.getAttributes(), "MEIZU_FLAG_DARK_STATUS_BAR_ICON", z);
            return;
        }
        m44814a(window.getDecorView(), z);
        m44810b(window, 0);
    }

    /* renamed from: a */
    private static void m44815a(Activity activity, boolean z, boolean z2) {
        Method method = f25201b;
        if (method != null) {
            try {
                method.invoke(activity, Boolean.valueOf(z));
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (InvocationTargetException e2) {
                e2.printStackTrace();
            }
        } else if (z2) {
            m44812a(activity.getWindow(), z);
        }
    }
}
