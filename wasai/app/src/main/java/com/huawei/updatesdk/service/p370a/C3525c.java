package com.huawei.updatesdk.service.p370a;

import com.huawei.updatesdk.p353a.p363b.p368d.p369a.C3517c;

/* renamed from: com.huawei.updatesdk.service.a.c */
/* loaded from: classes.dex */
public class C3525c extends C3517c {

    /* renamed from: a */
    private int f16496a = 0;

    /* renamed from: b */
    private String f16497b = null;

    /* renamed from: c */
    private String f16498c = null;

    /* renamed from: d */
    private int f16499d = 1;

    /* renamed from: e */
    private void m7585e(String str) {
        this.f16497b = str;
    }

    @Override // com.huawei.updatesdk.p353a.p363b.p368d.p369a.C3517c
    /* renamed from: c */
    protected void mo7587c() {
        m7585e(String.valueOf(System.currentTimeMillis()));
    }

    /* renamed from: d */
    public void m7586d(String str) {
        this.f16498c = str;
    }

    public String toString() {
        return getClass().getName() + " {\n\tmethod_: " + m7645a() + "\n}";
    }
}
