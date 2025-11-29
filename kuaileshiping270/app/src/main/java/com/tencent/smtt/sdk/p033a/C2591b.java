package com.tencent.smtt.sdk.p033a;

import org.json.JSONObject;

/* renamed from: com.tencent.smtt.sdk.a.b */
/* loaded from: classes4.dex */
public class C2591b {

    /* renamed from: a */
    public int f1635a;

    /* renamed from: b */
    public int f1636b;

    /* renamed from: c */
    public String f1637c;

    /* renamed from: d */
    public long f1638d;

    /* renamed from: a */
    public static C2591b m719a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C2591b bVar = new C2591b();
        bVar.f1635a = jSONObject.optInt("id", -1);
        bVar.f1636b = jSONObject.optInt("cmd_id", -1);
        bVar.f1637c = jSONObject.optString("ext_params", "");
        bVar.f1638d = jSONObject.optLong("expiration", 0L) * 1000;
        return bVar;
    }

    /* renamed from: a */
    public int m720a() {
        return this.f1635a;
    }

    /* renamed from: b */
    public int m718b() {
        return this.f1636b;
    }

    /* renamed from: c */
    public String m717c() {
        return this.f1637c;
    }

    /* renamed from: d */
    public long m716d() {
        return this.f1638d;
    }

    /* renamed from: e */
    public boolean m715e() {
        return System.currentTimeMillis() > this.f1638d;
    }

    public String toString() {
        return "[id=" + this.f1635a + ", cmd=" + this.f1636b + ", extra='" + this.f1637c + "', expiration=" + C2590a.m721a(this.f1638d) + ']';
    }
}
