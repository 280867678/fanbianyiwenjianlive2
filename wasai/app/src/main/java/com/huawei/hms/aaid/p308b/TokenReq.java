package com.huawei.hms.aaid.p308b;

import com.huawei.hms.p318e.p319a.IMessageEntity;
import com.huawei.hms.p318e.p319a.p320a.Packed;

/* renamed from: com.huawei.hms.aaid.b.b */
/* loaded from: classes.dex */
public class TokenReq implements IMessageEntity {
    @Packed

    /* renamed from: a */
    private String f15354a;
    @Packed

    /* renamed from: b */
    private String f15355b;
    @Packed

    /* renamed from: c */
    private String f15356c;
    @Packed

    /* renamed from: d */
    private String f15357d;
    @Packed

    /* renamed from: e */
    private boolean f15358e;

    /* renamed from: a */
    public void m9320a(boolean z) {
        this.f15358e = z;
    }

    /* renamed from: a */
    public void m9321a(String str) {
        this.f15354a = str;
    }

    /* renamed from: b */
    public void m9319b(String str) {
        this.f15355b = str;
    }

    /* renamed from: c */
    public void m9318c(String str) {
        this.f15356c = str;
    }

    /* renamed from: d */
    public void m9317d(String str) {
        this.f15357d = str;
    }

    public String toString() {
        return getClass().getName() + "{ pkgName: " + this.f15354a + " isFirstTime: " + this.f15358e + " scope: " + this.f15357d + " appId: " + this.f15355b + "}";
    }
}
