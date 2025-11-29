package com.tencent.smtt.sdk.p106a;

import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import org.json.JSONObject;

/* renamed from: com.tencent.smtt.sdk.a.b */
public class C4645b {

    /* renamed from: a */
    private int f2415a;

    /* renamed from: b */
    private int f2416b;

    /* renamed from: c */
    private String f2417c;

    /* renamed from: d */
    private long f2418d;

    private C4645b() {
    }

    /* renamed from: a */
    public static C4645b m2483a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C4645b bVar = new C4645b();
        bVar.f2415a = jSONObject.optInt(DatabaseFieldConfigLoader.FIELD_NAME_ID, -1);
        bVar.f2416b = jSONObject.optInt("cmd_id", -1);
        bVar.f2417c = jSONObject.optString("ext_params", "");
        bVar.f2418d = jSONObject.optLong("expiration", 0) * 1000;
        return bVar;
    }

    /* renamed from: a */
    public int mo52267a() {
        return this.f2415a;
    }

    /* renamed from: b */
    public int mo52268b() {
        return this.f2416b;
    }

    /* renamed from: c */
    public String mo52269c() {
        return this.f2417c;
    }

    /* renamed from: d */
    public long mo52270d() {
        return this.f2418d;
    }

    /* renamed from: e */
    public boolean mo52271e() {
        return System.currentTimeMillis() > this.f2418d;
    }

    public String toString() {
        return "[id=" + this.f2415a + ", cmd=" + this.f2416b + ", extra='" + this.f2417c + '\'' + ", expiration=" + C4644a.m2482a(this.f2418d) + ']';
    }
}
