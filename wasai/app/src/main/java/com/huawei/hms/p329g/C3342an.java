package com.huawei.hms.p329g;

import org.json.JSONObject;

/* renamed from: com.huawei.hms.g.an */
/* loaded from: classes.dex */
public class C3342an extends AbstractC3373bn {

    /* renamed from: g */
    private String f15818g;

    /* renamed from: c */
    private String f15814c = "";

    /* renamed from: d */
    private String f15815d = "";

    /* renamed from: e */
    private String f15816e = "";

    /* renamed from: f */
    private String f15817f = "";

    /* renamed from: a */
    protected String f15813a = "";

    @Override // com.huawei.hms.p329g.AbstractC3378bs
    /* renamed from: a */
    public JSONObject mo8454a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("androidid", this.f15907b);
        jSONObject.put("oaid", this.f15818g);
        jSONObject.put("uuid", this.f15813a);
        jSONObject.put("upid", this.f15817f);
        jSONObject.put("imei", this.f15814c);
        jSONObject.put("sn", this.f15815d);
        jSONObject.put("udid", this.f15816e);
        return jSONObject;
    }

    /* renamed from: a */
    public void m8669a(String str) {
        this.f15814c = str;
    }

    /* renamed from: b */
    public void m8668b(String str) {
        this.f15815d = str;
    }

    /* renamed from: c */
    public void m8667c(String str) {
        this.f15817f = str;
    }

    /* renamed from: d */
    public void m8666d(String str) {
        this.f15816e = str;
    }

    /* renamed from: e */
    public void m8665e(String str) {
        this.f15813a = str;
    }

    /* renamed from: f */
    public void m8664f(String str) {
        this.f15818g = str;
    }
}
