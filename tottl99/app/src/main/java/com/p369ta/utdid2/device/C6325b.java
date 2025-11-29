package com.p369ta.utdid2.device;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;
import p063c.p254o.p255a.C3160b;
import p063c.p254o.p255a.p259e.C3174e;
import p063c.p254o.p255a.p260f.C3187h;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.ta.utdid2.device.b */
/* loaded from: classes.dex */
public class C6325b {

    /* renamed from: e */
    int f23430e = -1;

    C6325b() {
    }

    /* renamed from: a */
    public static C6325b m27264a(String str) {
        JSONObject jSONObject;
        C6325b c6325b = new C6325b();
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            if (jSONObject2.has("code")) {
                c6325b.f23430e = jSONObject2.getInt("code");
            }
            if (jSONObject2.has("data") && (jSONObject = jSONObject2.getJSONObject("data")) != null && jSONObject.has("utdid")) {
                String string = jSONObject.getString("utdid");
                if (C6326c.m27271c(string)) {
                    Context mo10644f = C3160b.m14889b().mo10644f();
                    C3174e.m14916c(string);
                    C3174e.m14915b(mo10644f, string);
                    C3174e.m14919f(string);
                }
            }
            C3187h.m14959e("BizResponse", "content", str);
        } catch (JSONException e) {
            C3187h.m14959e("", e.toString());
        }
        return c6325b;
    }

    /* renamed from: b */
    public static boolean m27265b(int i) {
        return i >= 0 && i != 10012;
    }
}
