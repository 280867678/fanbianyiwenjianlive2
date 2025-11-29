package com.tencent.smtt.sdk.p128a;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.tencent.smtt.sdk.a.d */
/* loaded from: classes12.dex */
public class C8542d {

    /* renamed from: a */
    private int f3679a;

    /* renamed from: b */
    private long f3680b;

    /* renamed from: c */
    private List<C8540b> f3681c;

    private C8542d() {
    }

    /* renamed from: a */
    public static C8542d m995a(String str) {
        C8542d dVar;
        JSONException e;
        if (str == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            dVar = new C8542d();
            try {
                dVar.f3679a = jSONObject.optInt("ret_code", -1);
                dVar.f3680b = jSONObject.optLong("next_req_interval", 1000L);
                JSONArray optJSONArray = jSONObject.optJSONArray("cmds");
                if (optJSONArray == null) {
                    return dVar;
                }
                dVar.f3681c = new ArrayList();
                for (int i = 0; i < optJSONArray.length(); i++) {
                    C8540b a = C8540b.m1007a(optJSONArray.optJSONObject(i));
                    if (a != null) {
                        dVar.f3681c.add(a);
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
    public int m996a() {
        return this.f3679a;
    }

    /* renamed from: b */
    public long m994b() {
        return this.f3680b;
    }

    /* renamed from: c */
    public List<C8540b> m993c() {
        return this.f3681c;
    }
}
