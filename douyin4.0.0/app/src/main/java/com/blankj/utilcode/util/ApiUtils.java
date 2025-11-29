package com.blankj.utilcode.util;

import android.util.Log;
import androidx.annotation.NonNull;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class ApiUtils {

    /* renamed from: a */
    private static final String f12286a = "ApiUtils";

    /* renamed from: b */
    private Map<Class, C1861a> f12287b;

    /* renamed from: c */
    private Map<Class, Class> f12288c;

    @Target({ElementType.TYPE})
    @Retention(RetentionPolicy.CLASS)
    /* loaded from: classes.dex */
    public @interface Api {
        boolean isMock() default false;
    }

    /* renamed from: com.blankj.utilcode.util.ApiUtils$a */
    /* loaded from: classes.dex */
    public static class C1861a {
    }

    /* renamed from: b */
    private void m31580b() {
    }

    private ApiUtils() {
        this.f12287b = new ConcurrentHashMap();
        this.f12288c = new HashMap();
        m31580b();
    }

    /* renamed from: c */
    private void m31577c(Class cls) {
        this.f12288c.put(cls.getSuperclass(), cls);
    }

    /* renamed from: a */
    public static <T extends C1861a> T m31581a(@NonNull Class<T> cls) {
        if (cls != null) {
            return (T) ((C1861a) m31578c().m31576d(cls));
        }
        throw new NullPointerException("Argument 'apiClass' of type Class<T> (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static void m31579b(Class<? extends C1861a> cls) {
        m31578c().m31577c(cls);
    }

    /* renamed from: a */
    public static String m31582a() {
        return m31578c().toString();
    }

    public String toString() {
        return "ApiUtils: " + this.f12288c;
    }

    /* renamed from: c */
    private static ApiUtils m31578c() {
        return C1862b.f12289a;
    }

    /* renamed from: d */
    private <Result> Result m31576d(Class cls) {
        Result result = (Result) this.f12287b.get(cls);
        if (result != null) {
            return result;
        }
        synchronized (cls) {
            Result result2 = (Result) this.f12287b.get(cls);
            if (result2 != null) {
                return result2;
            }
            Class cls2 = this.f12288c.get(cls);
            if (cls2 != null) {
                try {
                    Result result3 = (Result) ((C1861a) cls2.newInstance());
                    this.f12287b.put(cls, result3);
                    return result3;
                } catch (Exception unused) {
                    Log.e(f12286a, "The <" + cls2 + "> has no parameterless constructor.");
                    return null;
                }
            } else {
                Log.e(f12286a, "The <" + cls + "> doesn't implement.");
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.blankj.utilcode.util.ApiUtils$b */
    /* loaded from: classes.dex */
    public static class C1862b {

        /* renamed from: a */
        private static final ApiUtils f12289a = new ApiUtils();

        private C1862b() {
        }
    }
}
