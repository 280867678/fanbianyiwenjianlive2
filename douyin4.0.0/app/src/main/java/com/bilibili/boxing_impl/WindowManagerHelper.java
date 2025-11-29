package com.bilibili.boxing_impl;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.WindowManager;

/* renamed from: com.bilibili.boxing_impl.c */
/* loaded from: classes.dex */
public class WindowManagerHelper {
    /* renamed from: e */
    private static WindowManager m31677e(Context context) {
        Object systemService = context.getSystemService("window");
        if (systemService == null) {
            return null;
        }
        return (WindowManager) systemService;
    }

    /* renamed from: f */
    private static Display m31676f(Context context) {
        WindowManager e = m31677e(context);
        if (e == null) {
            return null;
        }
        return e.getDefaultDisplay();
    }

    /* renamed from: a */
    public static int m31681a(Context context) {
        DisplayMetrics g = m31675g(context);
        if (g != null) {
            return g.heightPixels;
        }
        return 0;
    }

    /* renamed from: b */
    public static int m31680b(Context context) {
        DisplayMetrics g = m31675g(context);
        if (g != null) {
            return g.widthPixels;
        }
        return 0;
    }

    /* renamed from: g */
    private static DisplayMetrics m31675g(Context context) {
        Display f = m31676f(context);
        if (f == null) {
            return null;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        f.getMetrics(displayMetrics);
        return displayMetrics;
    }

    /* renamed from: c */
    public static int m31679c(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: d */
    public static int m31678d(Context context) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(16843499, typedValue, true)) {
            return TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
        }
        return 0;
    }
}
