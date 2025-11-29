package com.p373ta.utdid2.device;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;
import p063c.p258p.p259a.C3207b;
import p063c.p258p.p259a.p263e.C3221e;
import p063c.p258p.p259a.p264f.C3234h;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.ta.utdid2.device.b */
/* loaded from: classes.dex */
public class C6694b {

    /* renamed from: e */
    int f26345e = -1;

    C6694b() {
    }

    /* renamed from: a */
    public static C6694b m4952a(String str) {
        JSONObject jSONObject;
        C6694b c6694b = new C6694b();
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            if (jSONObject2.has("code")) {
                c6694b.f26345e = jSONObject2.getInt("code");
            }
            if (jSONObject2.has("data") && (jSONObject = jSONObject2.getJSONObject("data")) != null && jSONObject.has("utdid")) {
                String string = jSONObject.getString("utdid");
                if (C6695c.m4944c(string)) {
                    Context m15871f = C3207b.m15875b().m15871f();
                    C3221e.m15851c(string);
                    C3221e.m15852b(m15871f, string);
                    C3221e.m15848f(string);
                }
            }
            C3234h.m15808e("BizResponse", "content", str);
        } catch (JSONException e) {
            C3234h.m15808e("", e.toString());
        }
        return c6694b;
    }

    /* renamed from: b */
    public static boolean m4951b(int i) {
        return i >= 0 && i != 10012;
    }
}
