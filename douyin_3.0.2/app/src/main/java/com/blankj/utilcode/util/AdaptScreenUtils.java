package com.blankj.utilcode.util;

import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.util.Log;
import java.lang.reflect.Field;

/* renamed from: com.blankj.utilcode.util.b */
/* loaded from: classes.dex */
public final class AdaptScreenUtils {

    /* renamed from: a */
    private static boolean f11076a;

    /* renamed from: b */
    private static Field f11077b;

    /* renamed from: a */
    public static Resources m26554a(Resources resources, int i) {
        DisplayMetrics b = m26552b(resources);
        float f = (b.widthPixels * 72.0f) / i;
        b.xdpi = f;
        m26550c(f);
        return resources;
    }

    /* renamed from: b */
    public static Resources m26551b(Resources resources, int i) {
        DisplayMetrics b = m26552b(resources);
        float f = (b.heightPixels * 72.0f) / i;
        b.xdpi = f;
        m26550c(f);
        return resources;
    }

    /* renamed from: a */
    public static Resources m26555a(Resources resources) {
        DisplayMetrics b = m26552b(resources);
        float f = b.density * 72.0f;
        b.xdpi = f;
        m26550c(f);
        return resources;
    }

    /* renamed from: a */
    public static int m26556a(float f) {
        return (int) (((f * Utils.m27424a().getResources().getDisplayMetrics().xdpi) / 72.0f) + 0.5d);
    }

    /* renamed from: b */
    public static int m26553b(float f) {
        return (int) (((f * 72.0f) / Utils.m27424a().getResources().getDisplayMetrics().xdpi) + 0.5d);
    }

    /* renamed from: c */
    private static void m26550c(float f) {
        Utils.m27424a().getResources().getDisplayMetrics().xdpi = f;
    }

    /* renamed from: b */
    private static DisplayMetrics m26552b(Resources resources) {
        DisplayMetrics c = m26549c(resources);
        return c == null ? resources.getDisplayMetrics() : c;
    }

    /* renamed from: c */
    private static DisplayMetrics m26549c(Resources resources) {
        DisplayMetrics displayMetrics;
        if (!f11076a) {
            String simpleName = resources.getClass().getSimpleName();
            if ("MiuiResources".equals(simpleName) || "XResources".equals(simpleName)) {
                try {
                    f11077b = Resources.class.getDeclaredField("mTmpMetrics");
                    f11077b.setAccessible(true);
                    displayMetrics = (DisplayMetrics) f11077b.get(resources);
                } catch (Exception unused) {
                    Log.e("AdaptScreenUtils", "no field of mTmpMetrics in resources.");
                }
                f11076a = true;
                return displayMetrics;
            }
            displayMetrics = null;
            f11076a = true;
            return displayMetrics;
        }
        Field field = f11077b;
        if (field == null) {
            return null;
        }
        try {
            return (DisplayMetrics) field.get(resources);
        } catch (Exception unused2) {
            return null;
        }
    }
}
