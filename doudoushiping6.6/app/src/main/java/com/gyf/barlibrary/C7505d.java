package com.gyf.barlibrary;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: com.gyf.barlibrary.d */
/* loaded from: classes4.dex */
public class C7505d {

    /* renamed from: a */
    private static Method f25054a;

    /* renamed from: b */
    private static Method f25055b;

    /* renamed from: c */
    private static Field f25056c;

    /* renamed from: d */
    private static int f25057d;

    /* renamed from: a */
    public static int m45047a(int i) {
        return (((((i & 16711680) >> 16) * 38) + (((65280 & i) >> 8) * 75)) + ((i & 255) * 15)) >> 7;
    }

    static {
        try {
            f25054a = Activity.class.getMethod("setStatusBarDarkIcon", Integer.TYPE);
        } catch (NoSuchMethodException unused) {
        }
        try {
            f25055b = Activity.class.getMethod("setStatusBarDarkIcon", Boolean.TYPE);
        } catch (NoSuchMethodException unused2) {
        }
        try {
            f25056c = WindowManager.LayoutParams.class.getField("statusBarColor");
        } catch (NoSuchFieldException unused3) {
        }
        try {
            f25057d = View.class.getField("SYSTEM_UI_FLAG_LIGHT_STATUS_BAR").getInt(null);
        } catch (IllegalAccessException | NoSuchFieldException unused4) {
        }
    }

    /* renamed from: a */
    public static boolean m45046a(int i, int i2) {
        return m45047a(i) < i2;
    }

    /* renamed from: a */
    public static void m45045a(Activity activity, int i) {
        Method method = f25054a;
        if (method != null) {
            try {
                method.invoke(activity, Integer.valueOf(i));
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (InvocationTargetException e2) {
                e2.printStackTrace();
            }
        } else {
            boolean a = m45046a(i, 50);
            if (f25056c != null) {
                m45043a(activity, a, a);
                m45041a(activity.getWindow(), i);
                return;
            }
            m45044a(activity, a);
        }
    }

    /* renamed from: a */
    public static void m45041a(Window window, int i) {
        try {
            m45038b(window, i);
            if (Build.VERSION.SDK_INT > 22) {
                m45042a(window.getDecorView(), true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m45044a(Activity activity, boolean z) {
        m45043a(activity, z, true);
    }

    /* renamed from: a */
    private static boolean m45039a(WindowManager.LayoutParams layoutParams, String str, boolean z) {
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
    private static void m45042a(View view, boolean z) {
        int i;
        int systemUiVisibility = view.getSystemUiVisibility();
        if (z) {
            i = f25057d | systemUiVisibility;
        } else {
            i = (f25057d ^ (-1)) & systemUiVisibility;
        }
        if (i != systemUiVisibility) {
            view.setSystemUiVisibility(i);
        }
    }

    /* renamed from: b */
    private static void m45038b(Window window, int i) {
        WindowManager.LayoutParams attributes = window.getAttributes();
        Field field = f25056c;
        if (field != null) {
            try {
                if (field.getInt(attributes) != i) {
                    f25056c.set(attributes, Integer.valueOf(i));
                    window.setAttributes(attributes);
                }
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static void m45040a(Window window, boolean z) {
        if (Build.VERSION.SDK_INT < 23) {
            m45039a(window.getAttributes(), "MEIZU_FLAG_DARK_STATUS_BAR_ICON", z);
            return;
        }
        View decorView = window.getDecorView();
        if (decorView != null) {
            m45042a(decorView, z);
            m45038b(window, 0);
        }
    }

    /* renamed from: a */
    private static void m45043a(Activity activity, boolean z, boolean z2) {
        Method method = f25055b;
        if (method != null) {
            try {
                method.invoke(activity, Boolean.valueOf(z));
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (InvocationTargetException e2) {
                e2.printStackTrace();
            }
        } else if (z2) {
            m45040a(activity.getWindow(), z);
        }
    }
}
