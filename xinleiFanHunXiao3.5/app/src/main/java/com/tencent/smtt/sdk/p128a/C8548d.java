package com.tencent.smtt.sdk.p128a;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.tencent.smtt.sdk.a.d */
/* loaded from: classes9.dex */
public class C8548d {

    /* renamed from: a */
    private int f3677a;

    /* renamed from: b */
    private long f3678b;

    /* renamed from: c */
    private List<C8546b> f3679c;

    private C8548d() {
    }

    /* renamed from: a */
    public static C8548d m868a(String str) {
        C8548d dVar;
        JSONException e;
        if (str == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            dVar = new C8548d();
            try {
                dVar.f3677a = jSONObject.optInt("ret_code", -1);
                dVar.f3678b = jSONObject.optLong("next_req_interval", 1000L);
                JSONArray optJSONArray = jSONObject.optJSONArray("cmds");
                if (optJSONArray == null) {
                    return dVar;
                }
                dVar.f3679c = new ArrayList();
                for (int i = 0; i < optJSONArray.length(); i++) {
                    C8546b a = C8546b.m880a(optJSONArray.optJSONObject(i));
                    if (a != null) {
                        dVar.f3679c.add(a);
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
    public int m869a() {
        return this.f3677a;
    }

    /* renamed from: b */
    public long m867b() {
        return this.f3678b;
    }

    /* renamed from: c */
    public List<C8546b> m866c() {
        return this.f3679c;
    }
}
