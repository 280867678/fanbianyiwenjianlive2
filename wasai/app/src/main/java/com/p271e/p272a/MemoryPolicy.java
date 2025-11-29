package com.p271e.p272a;

/* renamed from: com.e.a.p */
/* loaded from: classes.dex */
public enum MemoryPolicy {
    NO_CACHE(1),
    NO_STORE(2);
    

    /* renamed from: c */
    final int f14705c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m10108a(int i) {
        return (i & NO_CACHE.f14705c) == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static boolean m10107b(int i) {
        return (i & NO_STORE.f14705c) == 0;
    }

    MemoryPolicy(int i) {
        this.f14705c = i;
    }
}
