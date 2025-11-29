package com.tencent.smtt.sdk.a;

import android.support.transition.Transition;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public int f6993a;

    /* renamed from: b  reason: collision with root package name */
    public int f6994b;

    /* renamed from: c  reason: collision with root package name */
    public String f6995c;

    /* renamed from: d  reason: collision with root package name */
    public long f6996d;

    public static b a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        b bVar = new b();
        bVar.f6993a = jSONObject.optInt(Transition.MATCH_ID_STR, -1);
        bVar.f6994b = jSONObject.optInt("cmd_id", -1);
        bVar.f6995c = jSONObject.optString("ext_params", "");
        bVar.f6996d = jSONObject.optLong("expiration", 0L) * 1000;
        return bVar;
    }

    public int a() {
        return this.f6993a;
    }

    public int b() {
        return this.f6994b;
    }

    public String c() {
        return this.f6995c;
    }

    public long d() {
        return this.f6996d;
    }

    public boolean e() {
        return System.currentTimeMillis() > this.f6996d;
    }

    public String toString() {
        return "[id=" + this.f6993a + ", cmd=" + this.f6994b + ", extra='" + this.f6995c + "', expiration=" + a.a(this.f6996d) + ']';
    }
}
