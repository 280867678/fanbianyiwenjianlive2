package com.blankj.utilcode.util;

import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.util.Log;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.blankj.utilcode.util.b */
/* loaded from: classes.dex */
public final class AdaptScreenUtils {

    /* renamed from: a */
    private static List<Field> f12705a;

    private AdaptScreenUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static Resources m30280a(Resources resources, int i) {
        m30281a(resources, (resources.getDisplayMetrics().widthPixels * 72.0f) / i);
        return resources;
    }

    /* renamed from: b */
    public static Resources m30273b(Resources resources, int i) {
        return m30279a(resources, i, false);
    }

    /* renamed from: a */
    public static Resources m30279a(Resources resources, int i, boolean z) {
        m30281a(resources, ((resources.getDisplayMetrics().heightPixels + (z ? m30275b(resources) : 0)) * 72.0f) / i);
        return resources;
    }

    /* renamed from: b */
    private static int m30275b(Resources resources) {
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier != 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: a */
    public static Resources m30282a(Resources resources) {
        m30281a(resources, Resources.getSystem().getDisplayMetrics().density * 72.0f);
        return resources;
    }

    /* renamed from: a */
    public static int m30283a(float f) {
        return (int) (((f * C1973bg.m29992a().getResources().getDisplayMetrics().xdpi) / 72.0f) + 0.5d);
    }

    /* renamed from: b */
    public static int m30276b(float f) {
        return (int) (((f * 72.0f) / C1973bg.m29992a().getResources().getDisplayMetrics().xdpi) + 0.5d);
    }

    /* renamed from: a */
    private static void m30281a(Resources resources, float f) {
        resources.getDisplayMetrics().xdpi = f;
        C1973bg.m29992a().getResources().getDisplayMetrics().xdpi = f;
        m30274b(resources, f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Runnable m30284a() {
        return new Runnable() { // from class: com.blankj.utilcode.util.b.1
            @Override // java.lang.Runnable
            public void run() {
                AdaptScreenUtils.m30272c();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m30272c() {
        m30281a(Resources.getSystem(), Resources.getSystem().getDisplayMetrics().xdpi);
    }

    /* renamed from: b */
    private static void m30274b(Resources resources, float f) {
        if (f12705a == null) {
            f12705a = new ArrayList();
            Class<?> cls = resources.getClass();
            Field[] declaredFields = cls.getDeclaredFields();
            while (declaredFields != null && declaredFields.length > 0) {
                for (Field field : declaredFields) {
                    if (field.getType().isAssignableFrom(DisplayMetrics.class)) {
                        field.setAccessible(true);
                        DisplayMetrics a = m30278a(resources, field);
                        if (a != null) {
                            f12705a.add(field);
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
        m30271c(resources, f);
    }

    /* renamed from: c */
    private static void m30271c(Resources resources, float f) {
        for (Field field : f12705a) {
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
    private static DisplayMetrics m30278a(Resources resources, Field field) {
        try {
            return (DisplayMetrics) field.get(resources);
        } catch (Exception unused) {
            return null;
        }
    }
}
