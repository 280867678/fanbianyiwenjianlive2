package com.tencent.smtt.sdk.p033a;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.tencent.smtt.sdk.a.d */
/* loaded from: classes4.dex */
public class C2593d {

    /* renamed from: a */
    public int f1647a;

    /* renamed from: b */
    public long f1648b;

    /* renamed from: c */
    public List<C2591b> f1649c;

    /* renamed from: a */
    public static C2593d m704a(String str) {
        C2593d dVar;
        JSONException e;
        if (str == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            dVar = new C2593d();
            try {
                dVar.f1647a = jSONObject.optInt("ret_code", -1);
                dVar.f1648b = jSONObject.optLong("next_req_interval", 1000L);
                JSONArray optJSONArray = jSONObject.optJSONArray("cmds");
                if (optJSONArray != null) {
                    dVar.f1649c = new ArrayList();
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        C2591b a = C2591b.m719a(optJSONArray.optJSONObject(i));
                        if (a != null) {
                            dVar.f1649c.add(a);
                        }
                    }
                }
            } catch (JSONException e2) {
                e = e2;
                e.printStackTrace();
                return dVar;
            }
        } catch (JSONException e3) {
            e = e3;
            dVar = null;
        }
        return dVar;
    }

    /* renamed from: a */
    public int m705a() {
        return this.f1647a;
    }

    /* renamed from: b */
    public long m703b() {
        return this.f1648b;
    }

    /* renamed from: c */
    public List<C2591b> m702c() {
        return this.f1649c;
    }
}
