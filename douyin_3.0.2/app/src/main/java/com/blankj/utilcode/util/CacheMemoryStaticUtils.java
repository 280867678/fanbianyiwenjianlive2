package com.blankj.utilcode.util;

import androidx.annotation.NonNull;

/* renamed from: com.blankj.utilcode.util.k */
/* loaded from: classes.dex */
public final class CacheMemoryStaticUtils {

    /* renamed from: a */
    private static CacheMemoryUtils f11119a;

    /* renamed from: a */
    public static void m26110a(CacheMemoryUtils lVar) {
        f11119a = lVar;
    }

    /* renamed from: a */
    public static void m26107a(@NonNull String str, Object obj) {
        if (str != null) {
            m26104a(str, obj, m26097c());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m26106a(@NonNull String str, Object obj, int i) {
        if (str != null) {
            m26105a(str, obj, i, m26097c());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static <T> T m26109a(@NonNull String str) {
        if (str != null) {
            return (T) m26108a(str, m26097c());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static <T> T m26099b(@NonNull String str, T t) {
        if (str != null) {
            return (T) m26098b(str, t, m26097c());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static int m26111a() {
        return m26102b(m26097c());
    }

    /* renamed from: b */
    public static Object m26101b(@NonNull String str) {
        if (str != null) {
            return m26100b(str, m26097c());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static void m26103b() {
        m26096c(m26097c());
    }

    /* renamed from: a */
    public static void m26104a(@NonNull String str, Object obj, @NonNull CacheMemoryUtils lVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (lVar != null) {
            lVar.m26091a(str, obj);
        } else {
            throw new NullPointerException("Argument 'cacheMemoryUtils' of type CacheMemoryUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m26105a(@NonNull String str, Object obj, int i, @NonNull CacheMemoryUtils lVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (lVar != null) {
            lVar.m26090a(str, obj, i);
        } else {
            throw new NullPointerException("Argument 'cacheMemoryUtils' of type CacheMemoryUtils (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static <T> T m26108a(@NonNull String str, @NonNull CacheMemoryUtils lVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (lVar != null) {
            return (T) lVar.m26093a(str);
        } else {
            throw new NullPointerException("Argument 'cacheMemoryUtils' of type CacheMemoryUtils (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static <T> T m26098b(@NonNull String str, T t, @NonNull CacheMemoryUtils lVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (lVar != null) {
            return (T) lVar.m26087b(str, t);
        } else {
            throw new NullPointerException("Argument 'cacheMemoryUtils' of type CacheMemoryUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static int m26102b(@NonNull CacheMemoryUtils lVar) {
        if (lVar != null) {
            return lVar.m26089b();
        }
        throw new NullPointerException("Argument 'cacheMemoryUtils' of type CacheMemoryUtils (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static Object m26100b(@NonNull String str, @NonNull CacheMemoryUtils lVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (lVar != null) {
            return lVar.m26088b(str);
        } else {
            throw new NullPointerException("Argument 'cacheMemoryUtils' of type CacheMemoryUtils (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: c */
    public static void m26096c(@NonNull CacheMemoryUtils lVar) {
        if (lVar != null) {
            lVar.m26086c();
            return;
        }
        throw new NullPointerException("Argument 'cacheMemoryUtils' of type CacheMemoryUtils (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    private static CacheMemoryUtils m26097c() {
        CacheMemoryUtils lVar = f11119a;
        return lVar != null ? lVar : CacheMemoryUtils.m26095a();
    }
}
