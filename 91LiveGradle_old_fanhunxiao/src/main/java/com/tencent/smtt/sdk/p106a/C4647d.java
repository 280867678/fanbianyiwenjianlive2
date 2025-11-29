package com.tencent.smtt.sdk.p106a;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.tencent.smtt.sdk.a.d */
public class C4647d {

    /* renamed from: a */
    private int f2427a;

    /* renamed from: b */
    private long f2428b;

    /* renamed from: c */
    private List<C4645b> f2429c;

    private C4647d() {
    }

    /* renamed from: a */
    public static C4647d m2495a(String str) {
        C4647d dVar;
        JSONException e;
        if (str == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            dVar = new C4647d();
            try {
                dVar.f2427a = jSONObject.optInt("ret_code", -1);
                dVar.f2428b = jSONObject.optLong("next_req_interval", 1000);
                JSONArray optJSONArray = jSONObject.optJSONArray("cmds");
                if (optJSONArray == null) {
                    return dVar;
                }
                dVar.f2429c = new ArrayList();
                for (int i = 0; i < optJSONArray.length(); i++) {
                    C4645b a = C4645b.m2483a(optJSONArray.optJSONObject(i));
                    if (a != null) {
                        dVar.f2429c.add(a);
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
            e.printStackTrace();
            return dVar;
        }
    }

    /* renamed from: a */
    public int mo52279a() {
        return this.f2427a;
    }

    /* renamed from: b */
    public long mo52280b() {
        return this.f2428b;
    }

    /* renamed from: c */
    public List<C4645b> mo52281c() {
        return this.f2429c;
    }
}
