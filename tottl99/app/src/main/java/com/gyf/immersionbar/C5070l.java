package com.gyf.immersionbar;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.TypedValue;
import android.view.DisplayCutout;
import android.view.Window;
import android.view.WindowInsets;
import java.lang.reflect.InvocationTargetException;

/* renamed from: com.gyf.immersionbar.l */
/* loaded from: classes.dex */
public class C5070l {
    /* renamed from: a */
    private static int m22736a(Context context, int i) {
        return (int) TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    /* renamed from: b */
    private static DisplayCutout m22737b(Activity activity) {
        Window window;
        WindowInsets rootWindowInsets;
        if (Build.VERSION.SDK_INT < 28 || activity == null || (window = activity.getWindow()) == null || (rootWindowInsets = window.getDecorView().getRootWindowInsets()) == null) {
            return null;
        }
        return rootWindowInsets.getDisplayCutout();
    }

    /* renamed from: c */
    private static int[] m22738c(Context context) {
        int[] iArr = {0, 0};
        try {
            Class<?> loadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            return (int[]) loadClass.getMethod("getNotchSize", new Class[0]).invoke(loadClass, new Object[0]);
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
            return iArr;
        }
    }

    /* renamed from: d */
    public static int m22739d(Activity activity) {
        int m22690y = C5062h.m22690y(activity);
        DisplayCutout m22737b = m22737b(activity);
        if (Build.VERSION.SDK_INT >= 28 && m22737b != null) {
            return activity.getResources().getConfiguration().orientation == 1 ? m22737b.getSafeInsetTop() : m22737b.getSafeInsetLeft() == 0 ? m22737b.getSafeInsetRight() : m22737b.getSafeInsetLeft();
        }
        int m22740e = m22745j(activity) ? m22740e(activity) : 0;
        if (m22742g(activity)) {
            m22740e = m22738c(activity)[1];
        }
        if (m22744i(activity) && (m22740e = m22736a(activity, 32)) < m22690y) {
            m22740e = m22690y;
        }
        if (!m22743h(activity)) {
            return m22740e;
        }
        if (80 >= m22690y) {
            return 80;
        }
        return m22690y;
    }

    /* renamed from: e */
    private static int m22740e(Context context) {
        int identifier = context.getResources().getIdentifier("notch_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: f */
    private static boolean m22741f(Activity activity) {
        return m22737b(activity) != null;
    }

    /* renamed from: g */
    private static boolean m22742g(Context context) {
        try {
            Class<?> loadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            return ((Boolean) loadClass.getMethod("hasNotchInScreen", new Class[0]).invoke(loadClass, new Object[0])).booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
            return false;
        }
    }

    /* renamed from: h */
    private static boolean m22743h(Context context) {
        try {
            return context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: i */
    private static boolean m22744i(Context context) {
        try {
            Class<?> loadClass = context.getClassLoader().loadClass("android.util.FtFeature");
            return ((Boolean) loadClass.getMethod("isFeatureSupport", Integer.TYPE).invoke(loadClass, 32)).booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0042 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:? A[RETURN, SYNTHETIC] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m22745j(Context context) {
        int intValue;
        if ("Xiaomi".equals(Build.MANUFACTURER)) {
            try {
                Class<?> loadClass = context.getClassLoader().loadClass("android.os.SystemProperties");
                intValue = ((Integer) loadClass.getMethod("getInt", String.class, Integer.TYPE).invoke(loadClass, "ro.miui.notch", 0)).intValue();
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            return intValue != 1;
        }
        intValue = 0;
        if (intValue != 1) {
        }
    }

    /* renamed from: k */
    public static boolean m22746k(Activity activity) {
        return activity != null && (m22745j(activity) || m22742g(activity) || m22743h(activity) || m22744i(activity) || m22741f(activity));
    }
}
