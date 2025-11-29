package com.blankj.utilcode.util;

import android.content.res.Resources;
import android.util.DisplayMetrics;
import androidx.annotation.NonNull;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* compiled from: AdaptScreenUtils.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static List<Field> f3532a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AdaptScreenUtils.java */
    /* loaded from: classes.dex */
    public static class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.c();
        }
    }

    private b() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    @NonNull
    public static Resources b(@NonNull Resources resources, int i) {
        if (resources != null) {
            a(resources, (resources.getDisplayMetrics().widthPixels * 72.0f) / i);
            if (resources != null) {
                return resources;
            }
            throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.AdaptScreenUtils.adaptWidth() marked by @androidx.annotation.NonNull");
        }
        throw new NullPointerException("Argument 'resources' of type Resources (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c() {
        a(Resources.getSystem(), Resources.getSystem().getDisplayMetrics().xdpi);
    }

    @NonNull
    public static Resources a(@NonNull Resources resources, int i) {
        if (resources != null) {
            Resources a2 = a(resources, i, false);
            if (a2 != null) {
                return a2;
            }
            throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.AdaptScreenUtils.adaptHeight() marked by @androidx.annotation.NonNull");
        }
        throw new NullPointerException("Argument 'resources' of type Resources (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    private static void c(Resources resources, float f) {
        if (f3532a == null) {
            f3532a = new ArrayList();
            Class<?> cls = resources.getClass();
            Field[] declaredFields = cls.getDeclaredFields();
            while (declaredFields != null && declaredFields.length > 0) {
                for (Field field : declaredFields) {
                    if (field.getType().isAssignableFrom(DisplayMetrics.class)) {
                        field.setAccessible(true);
                        DisplayMetrics a2 = a(resources, field);
                        if (a2 != null) {
                            f3532a.add(field);
                            a2.xdpi = f;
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
        b(resources, f);
    }

    @NonNull
    public static Resources a(@NonNull Resources resources, int i, boolean z) {
        if (resources != null) {
            a(resources, ((resources.getDisplayMetrics().heightPixels + (z ? b(resources) : 0)) * 72.0f) / i);
            if (resources != null) {
                return resources;
            }
            throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.AdaptScreenUtils.adaptHeight() marked by @androidx.annotation.NonNull");
        }
        throw new NullPointerException("Argument 'resources' of type Resources (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    private static int b(@NonNull Resources resources) {
        if (resources != null) {
            int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
            if (identifier != 0) {
                return resources.getDimensionPixelSize(identifier);
            }
            return 0;
        }
        throw new NullPointerException("Argument 'resources' of type Resources (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static int b(float f) {
        return (int) (((f * 72.0f) / g1.a().getResources().getDisplayMetrics().xdpi) + 0.5d);
    }

    @NonNull
    public static Resources a(@NonNull Resources resources) {
        if (resources != null) {
            a(resources, Resources.getSystem().getDisplayMetrics().density * 72.0f);
            if (resources != null) {
                return resources;
            }
            throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.AdaptScreenUtils.closeAdapt() marked by @androidx.annotation.NonNull");
        }
        throw new NullPointerException("Argument 'resources' of type Resources (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Runnable b() {
        return new a();
    }

    private static void b(Resources resources, float f) {
        for (Field field : f3532a) {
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

    public static int a(float f) {
        return (int) (((f * g1.a().getResources().getDisplayMetrics().xdpi) / 72.0f) + 0.5d);
    }

    private static void a(@NonNull Resources resources, float f) {
        if (resources != null) {
            resources.getDisplayMetrics().xdpi = f;
            g1.a().getResources().getDisplayMetrics().xdpi = f;
            c(resources, f);
            return;
        }
        throw new NullPointerException("Argument 'resources' of type Resources (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    private static DisplayMetrics a(Resources resources, Field field) {
        try {
            return (DisplayMetrics) field.get(resources);
        } catch (Exception unused) {
            return null;
        }
    }
}
