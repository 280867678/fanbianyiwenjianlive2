package com.tencent.smtt.sdk.p128a;

import org.json.JSONObject;

/* renamed from: com.tencent.smtt.sdk.a.b */
/* loaded from: classes9.dex */
public class C8546b {

    /* renamed from: a */
    private int f3665a;

    /* renamed from: b */
    private int f3666b;

    /* renamed from: c */
    private String f3667c;

    /* renamed from: d */
    private long f3668d;

    private C8546b() {
    }

    /* renamed from: a */
    public static C8546b m880a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C8546b bVar = new C8546b();
        bVar.f3665a = jSONObject.optInt("id", -1);
        bVar.f3666b = jSONObject.optInt("cmd_id", -1);
        bVar.f3667c = jSONObject.optString("ext_params", "");
        bVar.f3668d = jSONObject.optLong("expiration", 0L) * 1000;
        return bVar;
    }

    /* renamed from: a */
    public int m881a() {
        return this.f3665a;
    }

    /* renamed from: b */
    public int m879b() {
        return this.f3666b;
    }

    /* renamed from: c */
    public String m878c() {
        return this.f3667c;
    }

    /* renamed from: d */
    public long m877d() {
        return this.f3668d;
    }

    /* renamed from: e */
    public boolean m876e() {
        return System.currentTimeMillis() > this.f3668d;
    }

    public String toString() {
        return "[id=" + this.f3665a + ", cmd=" + this.f3666b + ", extra='" + this.f3667c + "', expiration=" + C8545a.m882a(this.f3668d) + ']';
    }
}
