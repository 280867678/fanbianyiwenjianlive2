package org.jsoup.helper;

/* renamed from: org.jsoup.helper.c */
/* loaded from: classes.dex */
public final class C21220c {
    private C21220c() {
    }

    /* renamed from: a */
    public static void m2337a(Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException("Object must not be null");
        }
    }

    /* renamed from: a */
    public static void m2336a(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }

    /* renamed from: a */
    public static void m2333a(boolean z) {
        if (!z) {
            throw new IllegalArgumentException("Must be true");
        }
    }

    /* renamed from: a */
    public static void m2332a(boolean z, String str) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    /* renamed from: b */
    public static void m2328b(boolean z) {
        if (z) {
            throw new IllegalArgumentException("Must be false");
        }
    }

    /* renamed from: b */
    public static void m2327b(boolean z, String str) {
        if (z) {
            throw new IllegalArgumentException(str);
        }
    }

    /* renamed from: a */
    public static void m2331a(Object[] objArr) {
        m2330a(objArr, "Array must not contain any null objects");
    }

    /* renamed from: a */
    public static void m2330a(Object[] objArr, String str) {
        for (Object obj : objArr) {
            if (obj == null) {
                throw new IllegalArgumentException(str);
            }
        }
    }

    /* renamed from: a */
    public static void m2335a(String str) {
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("String must not be empty");
        }
    }

    /* renamed from: a */
    public static void m2334a(String str, String str2) {
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException(str2);
        }
    }

    /* renamed from: b */
    public static void m2329b(String str) {
        throw new IllegalStateException(str);
    }

    /* renamed from: c */
    public static void m2326c(String str) {
        throw new IllegalArgumentException(str);
    }
}
