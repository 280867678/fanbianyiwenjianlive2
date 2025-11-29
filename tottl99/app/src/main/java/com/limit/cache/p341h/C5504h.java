package com.limit.cache.p341h;

/* renamed from: com.limit.cache.h.h */
/* loaded from: classes.dex */
public class C5504h {

    /* renamed from: a */
    private static long f21037a;

    /* renamed from: a */
    public static boolean m24441a() {
        long currentTimeMillis = System.currentTimeMillis();
        boolean z = currentTimeMillis - f21037a < 1000;
        f21037a = currentTimeMillis;
        return z;
    }

    /* renamed from: b */
    public static boolean m24442b() {
        return !m24441a();
    }
}
