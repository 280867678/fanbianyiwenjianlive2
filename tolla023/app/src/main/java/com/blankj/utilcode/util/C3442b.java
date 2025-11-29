package com.blankj.utilcode.util;

import android.content.res.Resources;
import android.util.DisplayMetrics;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* renamed from: com.blankj.utilcode.util.b */
/* loaded from: classes.dex */
public final class C3442b {

    /* renamed from: a */
    private static List<Field> f13882a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.b$a */
    /* loaded from: classes.dex */
    public static class RunnableC3443a implements Runnable {
        RunnableC3443a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3442b.m15369g();
        }
    }

    /* renamed from: b */
    private static void m15374b(Resources resources, float f) {
        Objects.requireNonNull(resources, "Argument 'resources' of type Resources (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        resources.getDisplayMetrics().xdpi = f;
        C3438a0.m15386a().getResources().getDisplayMetrics().xdpi = f;
        m15372d(resources, f);
    }

    /* renamed from: c */
    private static void m15373c(Resources resources, float f) {
        for (Field field : f13882a) {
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
    private static void m15372d(Resources resources, float f) {
        if (f13882a != null) {
            m15373c(resources, f);
            return;
        }
        f13882a = new ArrayList();
        Class<?> cls = resources.getClass();
        do {
            Field[] declaredFields = cls.getDeclaredFields();
            if (declaredFields == null || declaredFields.length <= 0) {
                return;
            }
            for (Field field : declaredFields) {
                if (field.getType().isAssignableFrom(DisplayMetrics.class)) {
                    field.setAccessible(true);
                    DisplayMetrics m15371e = m15371e(resources, field);
                    if (m15371e != null) {
                        f13882a.add(field);
                        m15371e.xdpi = f;
                    }
                }
            }
            cls = cls.getSuperclass();
        } while (cls != null);
    }

    /* renamed from: e */
    private static DisplayMetrics m15371e(Resources resources, Field field) {
        try {
            return (DisplayMetrics) field.get(resources);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static Runnable m15370f() {
        return new RunnableC3443a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static void m15369g() {
        m15374b(Resources.getSystem(), Resources.getSystem().getDisplayMetrics().xdpi);
    }
}
