package com.tencent.smtt.sdk.a;

import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private int f1786a;

    /* renamed from: b  reason: collision with root package name */
    private int f1787b;
    private String c;
    private long d;

    private b() {
    }

    public static b a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        b bVar = new b();
        bVar.f1786a = jSONObject.optInt(DatabaseFieldConfigLoader.FIELD_NAME_ID, -1);
        bVar.f1787b = jSONObject.optInt("cmd_id", -1);
        bVar.c = jSONObject.optString("ext_params", "");
        bVar.d = jSONObject.optLong("expiration", 0L) * 1000;
        return bVar;
    }

    public int a() {
        return this.f1786a;
    }

    public int b() {
        return this.f1787b;
    }

    public String c() {
        return this.c;
    }

    public long d() {
        return this.d;
    }

    public boolean e() {
        return System.currentTimeMillis() > this.d;
    }

    public String toString() {
        return "[id=" + this.f1786a + ", cmd=" + this.f1787b + ", extra='" + this.c + "', expiration=" + a.a(this.d) + ']';
    }
}
