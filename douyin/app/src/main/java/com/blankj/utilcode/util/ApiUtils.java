package com.blankj.utilcode.util;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class ApiUtils {

    /* renamed from: c  reason: collision with root package name */
    private static final String f3453c = "ApiUtils";

    /* renamed from: a  reason: collision with root package name */
    private Map<Class, b> f3454a;

    /* renamed from: b  reason: collision with root package name */
    private Map<Class, Class> f3455b;

    @Target({ElementType.TYPE})
    @Retention(RetentionPolicy.CLASS)
    /* loaded from: classes.dex */
    public @interface Api {
        boolean isMock() default false;
    }

    /* loaded from: classes.dex */
    public static class b {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private static final ApiUtils f3456a = new ApiUtils();

        private c() {
        }
    }

    @Nullable
    public static <T extends b> T a(@NonNull Class<T> cls) {
        if (cls != null) {
            return (T) ((b) a().b(cls));
        }
        throw new NullPointerException("Argument 'apiClass' of type Class<T> (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    private <Result> Result b(Class cls) {
        Result result = (Result) this.f3454a.get(cls);
        if (result != null) {
            return result;
        }
        synchronized (cls) {
            Result result2 = (Result) this.f3454a.get(cls);
            if (result2 != null) {
                return result2;
            }
            Class cls2 = this.f3455b.get(cls);
            if (cls2 != null) {
                try {
                    Result result3 = (Result) ((b) cls2.newInstance());
                    this.f3454a.put(cls, result3);
                    return result3;
                } catch (Exception unused) {
                    Log.e(f3453c, "The <" + cls2 + "> has no parameterless constructor.");
                    return null;
                }
            } else {
                Log.e(f3453c, "The <" + cls + "> doesn't implement.");
                return null;
            }
        }
    }

    private void b() {
    }

    public static void c(@Nullable Class<? extends b> cls) {
        if (cls != null) {
            a().d(cls);
        }
    }

    private void d(Class cls) {
        this.f3455b.put(cls.getSuperclass(), cls);
    }

    public String toString() {
        return "ApiUtils: " + this.f3455b;
    }

    private ApiUtils() {
        this.f3454a = new ConcurrentHashMap();
        this.f3455b = new HashMap();
        b();
    }

    @NonNull
    public static String c() {
        String apiUtils = a().toString();
        if (apiUtils != null) {
            return apiUtils;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ApiUtils.toString_() marked by @androidx.annotation.NonNull");
    }

    private static ApiUtils a() {
        return c.f3456a;
    }
}
