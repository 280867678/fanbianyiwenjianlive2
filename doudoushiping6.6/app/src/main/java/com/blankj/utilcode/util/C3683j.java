package com.blankj.utilcode.util;

import android.support.annotation.AbstractC0208af;

/* renamed from: com.blankj.utilcode.util.j */
/* loaded from: classes2.dex */
public final class C3683j {

    /* renamed from: a */
    private static C3684k f11063a;

    /* renamed from: a */
    public static void m58378a(C3684k kVar) {
        f11063a = kVar;
    }

    /* renamed from: a */
    public static void m58375a(@AbstractC0208af String str, Object obj) {
        if (str != null) {
            m58372a(str, obj, m58365c());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m58374a(@AbstractC0208af String str, Object obj, int i) {
        if (str != null) {
            m58373a(str, obj, i, m58365c());
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static <T> T m58377a(@AbstractC0208af String str) {
        if (str != null) {
            return (T) m58376a(str, m58365c());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static <T> T m58367b(@AbstractC0208af String str, T t) {
        if (str != null) {
            return (T) m58366b(str, t, m58365c());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static int m58379a() {
        return m58370b(m58365c());
    }

    /* renamed from: b */
    public static Object m58369b(@AbstractC0208af String str) {
        if (str != null) {
            return m58368b(str, m58365c());
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static void m58371b() {
        m58364c(m58365c());
    }

    /* renamed from: a */
    public static void m58372a(@AbstractC0208af String str, Object obj, @AbstractC0208af C3684k kVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (kVar != null) {
            kVar.m58359a(str, obj);
        } else {
            throw new NullPointerException("Argument 'cacheMemoryUtils' of type CacheMemoryUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m58373a(@AbstractC0208af String str, Object obj, int i, @AbstractC0208af C3684k kVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (kVar != null) {
            kVar.m58358a(str, obj, i);
        } else {
            throw new NullPointerException("Argument 'cacheMemoryUtils' of type CacheMemoryUtils (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static <T> T m58376a(@AbstractC0208af String str, @AbstractC0208af C3684k kVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (kVar != null) {
            return (T) kVar.m58361a(str);
        } else {
            throw new NullPointerException("Argument 'cacheMemoryUtils' of type CacheMemoryUtils (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static <T> T m58366b(@AbstractC0208af String str, T t, @AbstractC0208af C3684k kVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (kVar != null) {
            return (T) kVar.m58355b(str, t);
        } else {
            throw new NullPointerException("Argument 'cacheMemoryUtils' of type CacheMemoryUtils (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static int m58370b(@AbstractC0208af C3684k kVar) {
        if (kVar != null) {
            return kVar.m58357b();
        }
        throw new NullPointerException("Argument 'cacheMemoryUtils' of type CacheMemoryUtils (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static Object m58368b(@AbstractC0208af String str, @AbstractC0208af C3684k kVar) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (kVar != null) {
            return kVar.m58356b(str);
        } else {
            throw new NullPointerException("Argument 'cacheMemoryUtils' of type CacheMemoryUtils (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: c */
    public static void m58364c(@AbstractC0208af C3684k kVar) {
        if (kVar != null) {
            kVar.m58354c();
            return;
        }
        throw new NullPointerException("Argument 'cacheMemoryUtils' of type CacheMemoryUtils (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    private static C3684k m58365c() {
        C3684k kVar = f11063a;
        return kVar != null ? kVar : C3684k.m58363a();
    }
}
