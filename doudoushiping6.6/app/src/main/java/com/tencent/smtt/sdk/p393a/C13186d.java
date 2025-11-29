package com.tencent.smtt.sdk.p393a;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.tencent.smtt.sdk.a.d */
/* loaded from: classes3.dex */
public class C13186d {

    /* renamed from: a */
    private int f46134a;

    /* renamed from: b */
    private long f46135b;

    /* renamed from: c */
    private List<C13184b> f46136c;

    private C13186d() {
    }

    /* renamed from: a */
    public static C13186d m27069a(String str) {
        C13186d dVar;
        JSONException e;
        if (str == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            dVar = new C13186d();
            try {
                dVar.f46134a = jSONObject.optInt("ret_code", -1);
                dVar.f46135b = jSONObject.optLong("next_req_interval", 1000L);
                JSONArray optJSONArray = jSONObject.optJSONArray("cmds");
                if (optJSONArray == null) {
                    return dVar;
                }
                dVar.f46136c = new ArrayList();
                for (int i = 0; i < optJSONArray.length(); i++) {
                    C13184b a = C13184b.m27081a(optJSONArray.optJSONObject(i));
                    if (a != null) {
                        dVar.f46136c.add(a);
                    }
                }
                return dVar;
            } catch (JSONException e2) {
                e = e2;
                e.printStackTrace();
                return dVar;
            }
        } catch (JSONException e3) {
            e = e3;
            dVar = null;
        }
    }

    /* renamed from: a */
    public int m27070a() {
        return this.f46134a;
    }

    /* renamed from: b */
    public long m27068b() {
        return this.f46135b;
    }

    /* renamed from: c */
    public List<C13184b> m27067c() {
        return this.f46136c;
    }
}
