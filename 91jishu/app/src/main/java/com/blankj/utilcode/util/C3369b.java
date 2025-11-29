package com.blankj.utilcode.util;

import android.content.res.Resources;
import android.util.DisplayMetrics;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* renamed from: com.blankj.utilcode.util.b */
/* loaded from: classes.dex */
public final class C3369b {

    /* renamed from: a */
    private static List<Field> f13709a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.b$a */
    /* loaded from: classes.dex */
    public static class RunnableC3370a implements Runnable {
        RunnableC3370a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3369b.m14459g();
        }
    }

    /* renamed from: b */
    private static void m14464b(Resources resources, float f) {
        Objects.requireNonNull(resources, "Argument 'resources' of type Resources (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        resources.getDisplayMetrics().xdpi = f;
        C3365a0.m14476a().getResources().getDisplayMetrics().xdpi = f;
        m14462d(resources, f);
    }

    /* renamed from: c */
    private static void m14463c(Resources resources, float f) {
        for (Field field : f13709a) {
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
    private static void m14462d(Resources resources, float f) {
        if (f13709a != null) {
            m14463c(resources, f);
            return;
        }
        f13709a = new ArrayList();
        Class<?> cls = resources.getClass();
        do {
            Field[] declaredFields = cls.getDeclaredFields();
            if (declaredFields == null || declaredFields.length <= 0) {
                return;
            }
            for (Field field : declaredFields) {
                if (field.getType().isAssignableFrom(DisplayMetrics.class)) {
                    field.setAccessible(true);
                    DisplayMetrics m14461e = m14461e(resources, field);
                    if (m14461e != null) {
                        f13709a.add(field);
                        m14461e.xdpi = f;
                    }
                }
            }
            cls = cls.getSuperclass();
        } while (cls != null);
    }

    /* renamed from: e */
    private static DisplayMetrics m14461e(Resources resources, Field field) {
        try {
            return (DisplayMetrics) field.get(resources);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static Runnable m14460f() {
        return new RunnableC3370a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static void m14459g() {
        m14464b(Resources.getSystem(), Resources.getSystem().getDisplayMetrics().xdpi);
    }
}
