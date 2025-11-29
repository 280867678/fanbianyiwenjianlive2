package com.blankj.utilcode.util;

import androidx.annotation.NonNull;

/* renamed from: com.blankj.utilcode.util.k */
/* loaded from: classes.dex */
public final class CacheMemoryStaticUtils {

    /* renamed from: a */
    private static CacheMemoryUtils f12853a;

    /* renamed from: a */
    public static void m29230a(CacheMemoryUtils lVar) {
        f12853a = lVar;
    }

    /* renamed from: a */
    public static void m29227a(@NonNull String str, Object obj) {
        if (str != null) {
            m29224a(str, obj, m29217c());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m29226a(@NonNull String str, Object obj, int i) {
        if (str != null) {
            m29225a(str, obj, i, m29217c());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static <T> T m29229a(@NonNull String str) {
        if (str != null) {
            return (T) m29228a(str, m29217c());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static <T> T m29219b(@NonNull String str, T t) {
        if (str != null) {
            return (T) m29218b(str, t, m29217c());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static int m29231a() {
        return m29222b(m29217c());
    }

    /* renamed from: b */
    public static Object m29221b(@NonNull String str) {
        if (str != null) {
            return m29220b(str, m29217c());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static void m29223b() {
        m29216c(m29217c());
    }

    /* renamed from: a */
    public static void m29224a(@NonNull String str, Object obj, @NonNull CacheMemoryUtils lVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (lVar != null) {
            lVar.m29211a(str, obj);
        } else {
            throw new NullPointerException("Argument 'cacheMemoryUtils' of type CacheMemoryUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m29225a(@NonNull String str, Object obj, int i, @NonNull CacheMemoryUtils lVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (lVar != null) {
            lVar.m29210a(str, obj, i);
        } else {
            throw new NullPointerException("Argument 'cacheMemoryUtils' of type CacheMemoryUtils (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static <T> T m29228a(@NonNull String str, @NonNull CacheMemoryUtils lVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (lVar != null) {
            return (T) lVar.m29213a(str);
        } else {
            throw new NullPointerException("Argument 'cacheMemoryUtils' of type CacheMemoryUtils (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static <T> T m29218b(@NonNull String str, T t, @NonNull CacheMemoryUtils lVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (lVar != null) {
            return (T) lVar.m29207b(str, t);
        } else {
            throw new NullPointerException("Argument 'cacheMemoryUtils' of type CacheMemoryUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static int m29222b(@NonNull CacheMemoryUtils lVar) {
        if (lVar != null) {
            return lVar.m29209b();
        }
        throw new NullPointerException("Argument 'cacheMemoryUtils' of type CacheMemoryUtils (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static Object m29220b(@NonNull String str, @NonNull CacheMemoryUtils lVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (lVar != null) {
            return lVar.m29208b(str);
        } else {
            throw new NullPointerException("Argument 'cacheMemoryUtils' of type CacheMemoryUtils (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: c */
    public static void m29216c(@NonNull CacheMemoryUtils lVar) {
        if (lVar != null) {
            lVar.m29206c();
            return;
        }
        throw new NullPointerException("Argument 'cacheMemoryUtils' of type CacheMemoryUtils (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    private static CacheMemoryUtils m29217c() {
        CacheMemoryUtils lVar = f12853a;
        return lVar != null ? lVar : CacheMemoryUtils.m29215a();
    }
}
