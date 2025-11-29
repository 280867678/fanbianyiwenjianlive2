package com.huawei.hms.p329g;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: com.huawei.hms.g.bi */
/* loaded from: classes.dex */
public final class C3368bi {

    /* renamed from: a */
    static Map<String, C3372bm> f15856a = new HashMap();

    /* renamed from: c */
    private static C3368bi f15857c;

    /* renamed from: b */
    private C3371bl f15858b = new C3371bl();

    private C3368bi() {
    }

    /* renamed from: a */
    public static C3368bi m8567a() {
        if (f15857c == null) {
            m8562d();
        }
        return f15857c;
    }

    /* renamed from: d */
    private static synchronized void m8562d() {
        synchronized (C3368bi.class) {
            if (f15857c == null) {
                f15857c = new C3368bi();
            }
        }
    }

    /* renamed from: a */
    public C3372bm m8566a(String str) {
        return f15856a.get(str);
    }

    /* renamed from: a */
    public void m8565a(String str, C3372bm bmVar) {
        f15856a.put(str, bmVar);
    }

    /* renamed from: b */
    public Set<String> m8564b() {
        return f15856a.keySet();
    }

    /* renamed from: c */
    public C3371bl m8563c() {
        return this.f15858b;
    }
}
