package com.blankj.utilcode.util;

import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.util.Log;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.blankj.utilcode.util.b */
/* loaded from: classes2.dex */
public final class C3653b {

    /* renamed from: a */
    private static List<Field> f10994a;

    /* renamed from: a */
    public static Resources m58875a(Resources resources, int i) {
        m58876a(resources, (resources.getDisplayMetrics().widthPixels * 72.0f) / i);
        return resources;
    }

    /* renamed from: b */
    public static Resources m58869b(Resources resources, int i) {
        return m58874a(resources, i, false);
    }

    /* renamed from: a */
    public static Resources m58874a(Resources resources, int i, boolean z) {
        m58876a(resources, ((resources.getDisplayMetrics().heightPixels + (z ? m58871b(resources) : 0)) * 72.0f) / i);
        return resources;
    }

    /* renamed from: b */
    private static int m58871b(Resources resources) {
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier != 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: a */
    public static Resources m58877a(Resources resources) {
        m58876a(resources, Resources.getSystem().getDisplayMetrics().density * 72.0f);
        return resources;
    }

    /* renamed from: a */
    public static int m58878a(float f) {
        double d = (f * Utils.m59791a().getResources().getDisplayMetrics().xdpi) / 72.0f;
        Double.isNaN(d);
        return (int) (d + 0.5d);
    }

    /* renamed from: b */
    public static int m58872b(float f) {
        double d = (f * 72.0f) / Utils.m59791a().getResources().getDisplayMetrics().xdpi;
        Double.isNaN(d);
        return (int) (d + 0.5d);
    }

    /* renamed from: a */
    private static void m58876a(Resources resources, float f) {
        resources.getDisplayMetrics().xdpi = f;
        Utils.m59791a().getResources().getDisplayMetrics().xdpi = f;
        m58870b(resources, f);
    }

    /* renamed from: b */
    private static void m58870b(Resources resources, float f) {
        if (f10994a == null) {
            f10994a = new ArrayList();
            Class<?> cls = resources.getClass();
            Field[] declaredFields = cls.getDeclaredFields();
            while (declaredFields != null && declaredFields.length > 0) {
                for (Field field : declaredFields) {
                    if (field.getType().isAssignableFrom(DisplayMetrics.class)) {
                        field.setAccessible(true);
                        DisplayMetrics a = m58873a(resources, field);
                        if (a != null) {
                            f10994a.add(field);
                            a.xdpi = f;
                        }
                    }
                }
                cls = cls.getSuperclass();
                if (cls != null) {
                    declaredFields = cls.getDeclaredFields();
                } else {
                    return;
                }
            }
            return;
        }
        m58868c(resources, f);
    }

    /* renamed from: c */
    private static void m58868c(Resources resources, float f) {
        for (Field field : f10994a) {
            try {
                DisplayMetrics displayMetrics = (DisplayMetrics) field.get(resources);
                if (displayMetrics != null) {
                    displayMetrics.xdpi = f;
                }
            } catch (Exception e) {
                Log.e("AdaptScreenUtils", "applyMetricsFields: " + e);
            }
        }
    }

    /* renamed from: a */
    private static DisplayMetrics m58873a(Resources resources, Field field) {
        try {
            return (DisplayMetrics) field.get(resources);
        } catch (Exception e) {
            Log.e("AdaptScreenUtils", "getMetricsFromField: " + e);
            return null;
        }
    }
}
