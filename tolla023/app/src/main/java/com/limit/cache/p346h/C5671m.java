package com.limit.cache.p346h;

/* renamed from: com.limit.cache.h.m */
/* loaded from: classes.dex */
public class C5671m {

    /* renamed from: a */
    private static long f23529a;

    /* renamed from: a */
    public static boolean m7668a() {
        long currentTimeMillis = System.currentTimeMillis();
        boolean z = currentTimeMillis - f23529a < 1000;
        f23529a = currentTimeMillis;
        return z;
    }

    /* renamed from: b */
    public static boolean m7667b() {
        return !m7668a();
    }
}
