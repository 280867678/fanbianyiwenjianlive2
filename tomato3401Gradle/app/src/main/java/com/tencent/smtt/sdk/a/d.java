package com.tencent.smtt.sdk.a;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private int f1790a;

    /* renamed from: b  reason: collision with root package name */
    private long f1791b;
    private List<b> c;

    private d() {
    }

    public static d a(String str) {
        d dVar;
        JSONException e;
        if (str == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            dVar = new d();
            try {
                dVar.f1790a = jSONObject.optInt("ret_code", -1);
                dVar.f1791b = jSONObject.optLong("next_req_interval", 1000L);
                JSONArray optJSONArray = jSONObject.optJSONArray("cmds");
                if (optJSONArray == null) {
                    return dVar;
                }
                dVar.c = new ArrayList();
                for (int i = 0; i < optJSONArray.length(); i++) {
                    b a2 = b.a(optJSONArray.optJSONObject(i));
                    if (a2 != null) {
                        dVar.c.add(a2);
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

    public int a() {
        return this.f1790a;
    }

    public long b() {
        return this.f1791b;
    }

    public List<b> c() {
        return this.c;
    }
}
