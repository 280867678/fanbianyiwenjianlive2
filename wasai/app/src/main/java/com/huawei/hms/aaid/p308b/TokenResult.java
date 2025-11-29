package com.huawei.hms.aaid.p308b;

import com.huawei.hms.p318e.p319a.p320a.Packed;
import com.huawei.hms.support.api.p337a.Result;

/* renamed from: com.huawei.hms.aaid.b.d */
/* loaded from: classes.dex */
public class TokenResult extends Result {
    @Packed

    /* renamed from: b */
    private String f15363b;
    @Packed

    /* renamed from: a */
    private String f15362a = "";
    @Packed

    /* renamed from: c */
    private int f15364c = 0;

    /* renamed from: a */
    public String m9313a() {
        return this.f15362a;
    }

    /* renamed from: a */
    public void m9311a(String str) {
        this.f15362a = str;
    }

    /* renamed from: b */
    public void m9310b(String str) {
        this.f15363b = str;
    }

    /* renamed from: a */
    public void m9312a(int i) {
        this.f15364c = i;
    }
}
