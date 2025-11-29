package com.gen.mh.webapp_extensions.utils;

import android.app.Activity;
import android.os.Build;
import android.view.Window;
import android.view.WindowManager;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class l {
    public static void a(Activity activity) {
        char c = Build.VERSION.SDK_INT >= 23 ? (char) 3 : i.a() ? (char) 1 : i.b() ? (char) 2 : (char) 0;
        if (c == 1) {
            a(activity, true);
        } else if (c == 2) {
            a(activity.getWindow(), true);
        } else if (c == 3) {
            activity.getWindow().getDecorView().setSystemUiVisibility(9216);
        }
    }

    private static boolean a(Activity activity, boolean z) {
        Exception e;
        Window window = activity.getWindow();
        boolean z2 = true;
        if (window == null) {
            return false;
        }
        Class<?> cls = window.getClass();
        try {
            Class<?> cls2 = Class.forName("android.view.MiuiWindowManager$LayoutParams");
            int i = cls2.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(cls2);
            Method method = cls.getMethod("setExtraFlags", Integer.TYPE, Integer.TYPE);
            Object[] objArr = new Object[2];
            if (z) {
                objArr[0] = Integer.valueOf(i);
                objArr[1] = Integer.valueOf(i);
                method.invoke(window, objArr);
            } else {
                objArr[0] = 0;
                objArr[1] = Integer.valueOf(i);
                method.invoke(window, objArr);
            }
        } catch (Exception e2) {
            e = e2;
            z2 = false;
        }
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                if (z) {
                    activity.getWindow().getDecorView().setSystemUiVisibility(9216);
                } else {
                    activity.getWindow().getDecorView().setSystemUiVisibility(0);
                }
            }
            return true;
        } catch (Exception e3) {
            e = e3;
            e.printStackTrace();
            return z2;
        }
    }

    private static boolean a(Window window, boolean z) {
        if (window != null) {
            try {
                WindowManager.LayoutParams attributes = window.getAttributes();
                Field declaredField = WindowManager.LayoutParams.class.getDeclaredField("MEIZU_FLAG_DARK_STATUS_BAR_ICON");
                Field declaredField2 = WindowManager.LayoutParams.class.getDeclaredField("meizuFlags");
                declaredField.setAccessible(true);
                declaredField2.setAccessible(true);
                int i = declaredField.getInt(null);
                int i2 = declaredField2.getInt(attributes);
                declaredField2.setInt(attributes, z ? i2 | i : (~i) & i2);
                window.setAttributes(attributes);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static void b(Activity activity) {
        char c = Build.VERSION.SDK_INT >= 23 ? (char) 3 : i.a() ? (char) 1 : i.b() ? (char) 2 : (char) 0;
        if (c == 1) {
            a(activity, false);
        } else if (c == 2) {
            a(activity.getWindow(), false);
        } else if (c == 3) {
            activity.getWindow().getDecorView().setSystemUiVisibility(0);
        }
        k.a(activity, 0, null);
    }
}
