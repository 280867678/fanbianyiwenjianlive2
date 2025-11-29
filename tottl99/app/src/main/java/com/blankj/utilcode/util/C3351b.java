package com.blankj.utilcode.util;

import android.content.res.Resources;
import android.util.DisplayMetrics;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* renamed from: com.blankj.utilcode.util.b */
/* loaded from: classes.dex */
public final class C3351b {

    /* renamed from: a */
    private static List<Field> f13703a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.b$a */
    /* loaded from: classes.dex */
    public static class RunnableC3352a implements Runnable {
        RunnableC3352a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3351b.m15365g();
        }
    }

    /* renamed from: b */
    private static void m15360b(Resources resources, float f) {
        Objects.requireNonNull(resources, "Argument 'resources' of type Resources (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        resources.getDisplayMetrics().xdpi = f;
        C3347a0.m15347a().getResources().getDisplayMetrics().xdpi = f;
        m15362d(resources, f);
    }

    /* renamed from: c */
    private static void m15361c(Resources resources, float f) {
        for (Field field : f13703a) {
            try {
                DisplayMetrics displayMetrics = (DisplayMetrics) field.get(resources);
                if (displayMetrics != null) {
                    displayMetrics.xdpi = f;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: d */
    private static void m15362d(Resources resources, float f) {
        if (f13703a != null) {
            m15361c(resources, f);
            return;
        }
        f13703a = new ArrayList();
        Class<?> cls = resources.getClass();
        do {
            Field[] declaredFields = cls.getDeclaredFields();
            if (declaredFields == null || declaredFields.length <= 0) {
                return;
            }
            for (Field field : declaredFields) {
                if (field.getType().isAssignableFrom(DisplayMetrics.class)) {
                    field.setAccessible(true);
                    DisplayMetrics m15363e = m15363e(resources, field);
                    if (m15363e != null) {
                        f13703a.add(field);
                        m15363e.xdpi = f;
                    }
                }
            }
            cls = cls.getSuperclass();
        } while (cls != null);
    }

    /* renamed from: e */
    private static DisplayMetrics m15363e(Resources resources, Field field) {
        try {
            return (DisplayMetrics) field.get(resources);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static Runnable m15364f() {
        return new RunnableC3352a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static void m15365g() {
        m15360b(Resources.getSystem(), Resources.getSystem().getDisplayMetrics().xdpi);
    }
}
