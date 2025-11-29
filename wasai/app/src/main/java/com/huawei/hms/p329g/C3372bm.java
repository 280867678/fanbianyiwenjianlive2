package com.huawei.hms.p329g;

/* renamed from: com.huawei.hms.g.bm */
/* loaded from: classes.dex */
public class C3372bm {

    /* renamed from: a */
    private C3370bk f15902a;

    /* renamed from: b */
    private C3370bk f15903b;

    /* renamed from: c */
    private C3370bk f15904c;

    /* renamed from: d */
    private C3370bk f15905d;

    /* renamed from: e */
    private String f15906e;

    public C3372bm(String str) {
        this.f15906e = str;
    }

    /* renamed from: a */
    public C3370bk m8488a() {
        return this.f15902a;
    }

    /* renamed from: a */
    public C3370bk m8486a(String str) {
        if (str.equals("oper")) {
            return m8485b();
        }
        if (str.equals("maint")) {
            return m8488a();
        }
        if (str.equals("diffprivacy")) {
            return m8482d();
        }
        if (str.equals("preins")) {
            return m8483c();
        }
        C3385g.m8413c("hmsSdk", "HiAnalyticsInstData.getConfig(type): wrong type: " + str);
        return null;
    }

    /* renamed from: a */
    public void m8487a(C3370bk bkVar) {
        this.f15902a = bkVar;
    }

    /* renamed from: b */
    public C3370bk m8485b() {
        return this.f15903b;
    }

    /* renamed from: b */
    public void m8484b(C3370bk bkVar) {
        this.f15903b = bkVar;
    }

    /* renamed from: c */
    public C3370bk m8483c() {
        return this.f15905d;
    }

    /* renamed from: d */
    public C3370bk m8482d() {
        return this.f15904c;
    }
}
