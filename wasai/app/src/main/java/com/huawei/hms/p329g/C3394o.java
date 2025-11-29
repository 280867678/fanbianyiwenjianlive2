package com.huawei.hms.p329g;

import java.util.HashMap;
import java.util.Map;

/* renamed from: com.huawei.hms.g.o */
/* loaded from: classes.dex */
public final class C3394o {

    /* renamed from: a */
    private static C3394o f15959a;

    /* renamed from: b */
    private volatile Map<String, C3395p> f15960b = new HashMap();

    private C3394o() {
    }

    /* renamed from: a */
    public static C3394o m8380a() {
        if (f15959a == null) {
            m8377b();
        }
        return f15959a;
    }

    /* renamed from: a */
    private C3395p m8379a(String str) {
        if (!this.f15960b.containsKey(str)) {
            this.f15960b.put(str, new C3395p());
        }
        return this.f15960b.get(str);
    }

    /* renamed from: b */
    private static synchronized void m8377b() {
        synchronized (C3394o.class) {
            if (f15959a == null) {
                f15959a = new C3394o();
            }
        }
    }

    /* renamed from: a */
    public C3395p m8378a(String str, long j) {
        C3395p a = m8379a(str);
        a.m8375a(j);
        return a;
    }
}
