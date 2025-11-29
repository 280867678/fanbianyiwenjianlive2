package com.tencent.smtt.sdk.a;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public int f7005a;

    /* renamed from: b  reason: collision with root package name */
    public long f7006b;

    /* renamed from: c  reason: collision with root package name */
    public List<b> f7007c;

    public static d a(String str) {
        d dVar;
        JSONException e2;
        if (str == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            dVar = new d();
            try {
                dVar.f7005a = jSONObject.optInt("ret_code", -1);
                dVar.f7006b = jSONObject.optLong("next_req_interval", 1000L);
                JSONArray optJSONArray = jSONObject.optJSONArray("cmds");
                if (optJSONArray == null) {
                    return dVar;
                }
                dVar.f7007c = new ArrayList();
                for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                    b a2 = b.a(optJSONArray.optJSONObject(i2));
                    if (a2 != null) {
                        dVar.f7007c.add(a2);
                    }
                }
                return dVar;
            } catch (JSONException e3) {
                e2 = e3;
                e2.printStackTrace();
                return dVar;
            }
        } catch (JSONException e4) {
            e2 = e4;
            dVar = null;
        }
    }

    public int a() {
        return this.f7005a;
    }

    public long b() {
        return this.f7006b;
    }

    public List<b> c() {
        return this.f7007c;
    }
}
