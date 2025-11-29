package com.xiaomi.p449b.p450a;

import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6351bq;
import com.xiaomi.push.C6613l;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.xiaomi.b.a.d */
/* loaded from: classes2.dex */
public class C6194d {

    /* renamed from: a */
    private String f23765a = C6351bq.m2505a();

    /* renamed from: b */
    private String f23766b = C6613l.m937a();

    /* renamed from: c */
    private String f23767c;

    /* renamed from: d */
    private String f23768d;

    /* renamed from: e */
    public int f23769e;

    /* renamed from: f */
    public String f23770f;

    /* renamed from: g */
    public int f23771g;

    /* renamed from: a */
    public JSONObject mo3135a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("production", this.f23769e);
            jSONObject.put("reportType", this.f23771g);
            jSONObject.put("clientInterfaceId", this.f23770f);
            jSONObject.put("os", this.f23765a);
            jSONObject.put("miuiVersion", this.f23766b);
            jSONObject.put("pkgName", this.f23767c);
            jSONObject.put("sdkVersion", this.f23768d);
            return jSONObject;
        } catch (JSONException e) {
            AbstractC6188c.m3170a(e);
            return null;
        }
    }

    /* renamed from: a */
    public void m3134a(String str) {
        this.f23767c = str;
    }

    /* renamed from: b */
    public String mo3133b() {
        JSONObject a = mo3135a();
        return a == null ? "" : a.toString();
    }

    /* renamed from: b */
    public void m3132b(String str) {
        this.f23768d = str;
    }
}
