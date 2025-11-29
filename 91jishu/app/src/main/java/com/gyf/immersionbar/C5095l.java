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
public class C5095l {
    /* renamed from: a */
    private static int m8369a(Context context, int i) {
        return (int) TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    /* renamed from: b */
    private static DisplayCutout m8368b(Activity activity) {
        Window window;
        WindowInsets rootWindowInsets;
        if (Build.VERSION.SDK_INT < 28 || activity == null || (window = activity.getWindow()) == null || (rootWindowInsets = window.getDecorView().getRootWindowInsets()) == null) {
            return null;
        }
        return rootWindowInsets.getDisplayCutout();
    }

    /* renamed from: c */
    private static int[] m8367c(Context context) {
        int[] iArr = {0, 0};
        try {
            Class<?> loadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            return (int[]) loadClass.getMethod("getNotchSize", new Class[0]).invoke(loadClass, new Object[0]);
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
            return iArr;
        }
    }

    /* renamed from: d */
    public static int m8366d(Activity activity) {
        int m8381y = C5087h.m8381y(activity);
        DisplayCutout m8368b = m8368b(activity);
        if (Build.VERSION.SDK_INT >= 28 && m8368b != null) {
            return activity.getResources().getConfiguration().orientation == 1 ? m8368b.getSafeInsetTop() : m8368b.getSafeInsetLeft() == 0 ? m8368b.getSafeInsetRight() : m8368b.getSafeInsetLeft();
        }
        int m8365e = m8360j(activity) ? m8365e(activity) : 0;
        if (m8363g(activity)) {
            m8365e = m8367c(activity)[1];
        }
        if (m8361i(activity) && (m8365e = m8369a(activity, 32)) < m8381y) {
            m8365e = m8381y;
        }
        if (!m8362h(activity)) {
            return m8365e;
        }
        if (80 >= m8381y) {
            return 80;
        }
        return m8381y;
    }

    /* renamed from: e */
    private static int m8365e(Context context) {
        int identifier = context.getResources().getIdentifier("notch_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: f */
    private static boolean m8364f(Activity activity) {
        return m8368b(activity) != null;
    }

    /* renamed from: g */
    private static boolean m8363g(Context context) {
        try {
            Class<?> loadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            return ((Boolean) loadClass.getMethod("hasNotchInScreen", new Class[0]).invoke(loadClass, new Object[0])).booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
            return false;
        }
    }

    /* renamed from: h */
    private static boolean m8362h(Context context) {
        try {
            return context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: i */
    private static boolean m8361i(Context context) {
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
    private static boolean m8360j(Context context) {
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
    public static boolean m8359k(Activity activity) {
        return activity != null && (m8360j(activity) || m8363g(activity) || m8362h(activity) || m8361i(activity) || m8364f(activity));
    }
}
