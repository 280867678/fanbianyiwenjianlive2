package com.p368ta.utdid2.device;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;
import p063c.p254o.p255a.C3178b;
import p063c.p254o.p255a.p259e.C3192e;
import p063c.p254o.p255a.p260f.C3205h;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.ta.utdid2.device.b */
/* loaded from: classes.dex */
public class C6352b {

    /* renamed from: e */
    int f25587e = -1;

    C6352b() {
    }

    /* renamed from: a */
    public static C6352b m4823a(String str) {
        JSONObject jSONObject;
        C6352b c6352b = new C6352b();
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            if (jSONObject2.has("code")) {
                c6352b.f25587e = jSONObject2.getInt("code");
            }
            if (jSONObject2.has("data") && (jSONObject = jSONObject2.getJSONObject("data")) != null && jSONObject.has("utdid")) {
                String string = jSONObject.getString("utdid");
                if (C6353c.m4815c(string)) {
                    Context m14884f = C3178b.m14888b().m14884f();
                    C3192e.m14864c(string);
                    C3192e.m14865b(m14884f, string);
                    C3192e.m14861f(string);
                }
            }
            C3205h.m14821e("BizResponse", "content", str);
        } catch (JSONException e) {
            C3205h.m14821e("", e.toString());
        }
        return c6352b;
    }

    /* renamed from: b */
    public static boolean m4822b(int i) {
        return i >= 0 && i != 10012;
    }
}
