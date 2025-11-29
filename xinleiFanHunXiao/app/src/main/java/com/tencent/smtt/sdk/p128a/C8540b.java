package com.tencent.smtt.sdk.p128a;

import org.json.JSONObject;

/* renamed from: com.tencent.smtt.sdk.a.b */
/* loaded from: classes12.dex */
public class C8540b {

    /* renamed from: a */
    private int f3667a;

    /* renamed from: b */
    private int f3668b;

    /* renamed from: c */
    private String f3669c;

    /* renamed from: d */
    private long f3670d;

    private C8540b() {
    }

    /* renamed from: a */
    public static C8540b m1007a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C8540b bVar = new C8540b();
        bVar.f3667a = jSONObject.optInt("id", -1);
        bVar.f3668b = jSONObject.optInt("cmd_id", -1);
        bVar.f3669c = jSONObject.optString("ext_params", "");
        bVar.f3670d = jSONObject.optLong("expiration", 0L) * 1000;
        return bVar;
    }

    /* renamed from: a */
    public int m1008a() {
        return this.f3667a;
    }

    /* renamed from: b */
    public int m1006b() {
        return this.f3668b;
    }

    /* renamed from: c */
    public String m1005c() {
        return this.f3669c;
    }

    /* renamed from: d */
    public long m1004d() {
        return this.f3670d;
    }

    /* renamed from: e */
    public boolean m1003e() {
        return System.currentTimeMillis() > this.f3670d;
    }

    public String toString() {
        return "[id=" + this.f3667a + ", cmd=" + this.f3668b + ", extra='" + this.f3669c + "', expiration=" + C8539a.m1009a(this.f3670d) + ']';
    }
}
