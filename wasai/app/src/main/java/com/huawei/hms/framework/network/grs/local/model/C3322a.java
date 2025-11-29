package com.huawei.hms.framework.network.grs.local.model;

import java.util.HashMap;
import java.util.Map;

/* renamed from: com.huawei.hms.framework.network.grs.local.model.a */
/* loaded from: classes.dex */
public class C3322a {

    /* renamed from: a */
    private String f15784a;

    /* renamed from: b */
    private long f15785b;

    /* renamed from: c */
    private Map<String, C3324c> f15786c = new HashMap(16);

    /* renamed from: a */
    public String m8776a() {
        return this.f15784a;
    }

    /* renamed from: a */
    public void m8775a(long j) {
        this.f15785b = j;
    }

    /* renamed from: a */
    public void m8774a(String str) {
        this.f15784a = str;
    }

    /* renamed from: a */
    public void m8773a(String str, C3324c cVar) {
        this.f15786c.put(str, cVar);
    }

    /* renamed from: b */
    public C3324c m8771b(String str) {
        return this.f15786c.get(str);
    }

    /* renamed from: b */
    public Map<String, C3324c> m8772b() {
        return this.f15786c;
    }
}
