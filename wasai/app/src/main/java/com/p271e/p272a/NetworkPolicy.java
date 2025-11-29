package com.p271e.p272a;

/* renamed from: com.e.a.q */
/* loaded from: classes.dex */
public enum NetworkPolicy {
    NO_CACHE(1),
    NO_STORE(2),
    OFFLINE(4);
    

    /* renamed from: d */
    final int f14710d;

    /* renamed from: a */
    public static boolean m10106a(int i) {
        return (i & NO_CACHE.f14710d) == 0;
    }

    /* renamed from: b */
    public static boolean m10105b(int i) {
        return (i & NO_STORE.f14710d) == 0;
    }

    /* renamed from: c */
    public static boolean m10104c(int i) {
        return (i & OFFLINE.f14710d) != 0;
    }

    NetworkPolicy(int i) {
        this.f14710d = i;
    }
}
