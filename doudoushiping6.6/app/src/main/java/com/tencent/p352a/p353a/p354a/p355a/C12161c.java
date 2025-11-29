package com.tencent.p352a.p353a.p354a.p355a;

import android.util.Log;
import com.umeng.commonsdk.proguard.C16041ao;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.tencent.a.a.a.a.c */
/* loaded from: classes5.dex */
public final class C12161c {

    /* renamed from: a */
    String f41245a = null;

    /* renamed from: b */
    String f41246b = null;

    /* renamed from: c */
    String f41247c = "0";

    /* renamed from: T */
    long f41244T = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static C12161c m31150e(String str) {
        C12161c cVar = new C12161c();
        if (C12166h.m31134b(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (!jSONObject.isNull("ui")) {
                    cVar.f41245a = jSONObject.getString("ui");
                }
                if (!jSONObject.isNull(C16041ao.f49898z)) {
                    cVar.f41246b = jSONObject.getString(C16041ao.f49898z);
                }
                if (!jSONObject.isNull("mid")) {
                    cVar.f41247c = jSONObject.getString("mid");
                }
                if (!jSONObject.isNull("ts")) {
                    cVar.f41244T = jSONObject.getLong("ts");
                }
            } catch (JSONException e) {
                Log.w("MID", e);
            }
        }
        return cVar;
    }

    /* renamed from: n */
    private JSONObject m31149n() {
        JSONObject jSONObject = new JSONObject();
        try {
            C12166h.m31136a(jSONObject, "ui", this.f41245a);
            C12166h.m31136a(jSONObject, C16041ao.f49898z, this.f41246b);
            C12166h.m31136a(jSONObject, "mid", this.f41247c);
            jSONObject.put("ts", this.f41244T);
        } catch (JSONException e) {
            Log.w("MID", e);
        }
        return jSONObject;
    }

    /* renamed from: a */
    public final String m31151a() {
        return this.f41247c;
    }

    public final String toString() {
        return m31149n().toString();
    }
}
