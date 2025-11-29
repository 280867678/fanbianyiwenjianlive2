package com.limit.cache.p340h;

/* renamed from: com.limit.cache.h.h */
/* loaded from: classes.dex */
public class C5530h {

    /* renamed from: a */
    private static long f23189a;

    /* renamed from: a */
    public static boolean m7000a() {
        long currentTimeMillis = System.currentTimeMillis();
        boolean z = currentTimeMillis - f23189a < 1000;
        f23189a = currentTimeMillis;
        return z;
    }

    /* renamed from: b */
    public static boolean m6999b() {
        return !m7000a();
    }
}
