package com.tencent.smtt.sdk.p393a;

import org.json.JSONObject;

/* renamed from: com.tencent.smtt.sdk.a.b */
/* loaded from: classes3.dex */
public class C13184b {

    /* renamed from: a */
    private int f46122a;

    /* renamed from: b */
    private int f46123b;

    /* renamed from: c */
    private String f46124c;

    /* renamed from: d */
    private long f46125d;

    private C13184b() {
    }

    /* renamed from: a */
    public static C13184b m27081a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C13184b bVar = new C13184b();
        bVar.f46122a = jSONObject.optInt("id", -1);
        bVar.f46123b = jSONObject.optInt("cmd_id", -1);
        bVar.f46124c = jSONObject.optString("ext_params", "");
        bVar.f46125d = jSONObject.optLong("expiration", 0L) * 1000;
        return bVar;
    }

    /* renamed from: a */
    public int m27082a() {
        return this.f46122a;
    }

    /* renamed from: b */
    public int m27080b() {
        return this.f46123b;
    }

    /* renamed from: c */
    public String m27079c() {
        return this.f46124c;
    }

    /* renamed from: d */
    public long m27078d() {
        return this.f46125d;
    }

    /* renamed from: e */
    public boolean m27077e() {
        return System.currentTimeMillis() > this.f46125d;
    }

    public String toString() {
        return "[id=" + this.f46122a + ", cmd=" + this.f46123b + ", extra='" + this.f46124c + "', expiration=" + C13183a.m27083a(this.f46125d) + ']';
    }
}
