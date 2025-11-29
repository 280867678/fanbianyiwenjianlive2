package com.tencent.smtt.sdk.p058a;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.tencent.smtt.sdk.a.d */
/* loaded from: classes2.dex */
public class C3710d {

    /* renamed from: a */
    public int f11082a;

    /* renamed from: b */
    public long f11083b;

    /* renamed from: c */
    public List<C3708b> f11084c;

    /* renamed from: a */
    public static C3710d m11808a(String str) {
        C3710d dVar;
        JSONException e;
        if (str == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            dVar = new C3710d();
            try {
                dVar.f11082a = jSONObject.optInt("ret_code", -1);
                dVar.f11083b = jSONObject.optLong("next_req_interval", 1000L);
                JSONArray optJSONArray = jSONObject.optJSONArray("cmds");
                if (optJSONArray == null) {
                    return dVar;
                }
                dVar.f11084c = new ArrayList();
                for (int i = 0; i < optJSONArray.length(); i++) {
                    C3708b a = C3708b.m11820a(optJSONArray.optJSONObject(i));
                    if (a != null) {
                        dVar.f11084c.add(a);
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
    public int m11809a() {
        return this.f11082a;
    }

    /* renamed from: b */
    public long m11807b() {
        return this.f11083b;
    }

    /* renamed from: c */
    public List<C3708b> m11806c() {
        return this.f11084c;
    }
}
