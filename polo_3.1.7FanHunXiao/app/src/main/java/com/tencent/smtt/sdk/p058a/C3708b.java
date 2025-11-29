package com.tencent.smtt.sdk.p058a;

import android.support.transition.Transition;
import org.json.JSONObject;

/* renamed from: com.tencent.smtt.sdk.a.b */
/* loaded from: classes2.dex */
public class C3708b {

    /* renamed from: a */
    public int f11070a;

    /* renamed from: b */
    public int f11071b;

    /* renamed from: c */
    public String f11072c;

    /* renamed from: d */
    public long f11073d;

    /* renamed from: a */
    public static C3708b m11820a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C3708b bVar = new C3708b();
        bVar.f11070a = jSONObject.optInt(Transition.MATCH_ID_STR, -1);
        bVar.f11071b = jSONObject.optInt("cmd_id", -1);
        bVar.f11072c = jSONObject.optString("ext_params", "");
        bVar.f11073d = jSONObject.optLong("expiration", 0L) * 1000;
        return bVar;
    }

    /* renamed from: a */
    public int m11821a() {
        return this.f11070a;
    }

    /* renamed from: b */
    public int m11819b() {
        return this.f11071b;
    }

    /* renamed from: c */
    public String m11818c() {
        return this.f11072c;
    }

    /* renamed from: d */
    public long m11817d() {
        return this.f11073d;
    }

    /* renamed from: e */
    public boolean m11816e() {
        return System.currentTimeMillis() > this.f11073d;
    }

    public String toString() {
        return "[id=" + this.f11070a + ", cmd=" + this.f11071b + ", extra='" + this.f11072c + "', expiration=" + C3707a.m11822a(this.f11073d) + ']';
    }
}
