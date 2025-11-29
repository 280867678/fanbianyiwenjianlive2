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
public class C5168l {
    /* renamed from: a */
    private static int m9279a(Context context, int i) {
        return (int) TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    /* renamed from: b */
    private static DisplayCutout m9278b(Activity activity) {
        Window window;
        WindowInsets rootWindowInsets;
        if (Build.VERSION.SDK_INT < 28 || activity == null || (window = activity.getWindow()) == null || (rootWindowInsets = window.getDecorView().getRootWindowInsets()) == null) {
            return null;
        }
        return rootWindowInsets.getDisplayCutout();
    }

    /* renamed from: c */
    private static int[] m9277c(Context context) {
        int[] iArr = {0, 0};
        try {
            Class<?> loadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            return (int[]) loadClass.getMethod("getNotchSize", new Class[0]).invoke(loadClass, new Object[0]);
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
            return iArr;
        }
    }

    /* renamed from: d */
    public static int m9276d(Activity activity) {
        int m9291y = C5160h.m9291y(activity);
        DisplayCutout m9278b = m9278b(activity);
        if (Build.VERSION.SDK_INT >= 28 && m9278b != null) {
            return activity.getResources().getConfiguration().orientation == 1 ? m9278b.getSafeInsetTop() : m9278b.getSafeInsetLeft() == 0 ? m9278b.getSafeInsetRight() : m9278b.getSafeInsetLeft();
        }
        int m9275e = m9270j(activity) ? m9275e(activity) : 0;
        if (m9273g(activity)) {
            m9275e = m9277c(activity)[1];
        }
        if (m9271i(activity) && (m9275e = m9279a(activity, 32)) < m9291y) {
            m9275e = m9291y;
        }
        if (!m9272h(activity)) {
            return m9275e;
        }
        if (80 >= m9291y) {
            return 80;
        }
        return m9291y;
    }

    /* renamed from: e */
    private static int m9275e(Context context) {
        int identifier = context.getResources().getIdentifier("notch_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: f */
    private static boolean m9274f(Activity activity) {
        return m9278b(activity) != null;
    }

    /* renamed from: g */
    private static boolean m9273g(Context context) {
        try {
            Class<?> loadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            return ((Boolean) loadClass.getMethod("hasNotchInScreen", new Class[0]).invoke(loadClass, new Object[0])).booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
            return false;
        }
    }

    /* renamed from: h */
    private static boolean m9272h(Context context) {
        try {
            return context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: i */
    private static boolean m9271i(Context context) {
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
    private static boolean m9270j(Context context) {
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
    public static boolean m9269k(Activity activity) {
        return activity != null && (m9270j(activity) || m9273g(activity) || m9272h(activity) || m9271i(activity) || m9274f(activity));
    }
}
