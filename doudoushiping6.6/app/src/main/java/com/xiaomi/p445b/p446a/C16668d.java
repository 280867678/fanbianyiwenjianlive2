package com.xiaomi.p445b.p446a;

import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16804aw;
import com.xiaomi.push.C17063it;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.xiaomi.b.a.d */
/* loaded from: classes3.dex */
public class C16668d {

    /* renamed from: a */
    private String f52411a = C16804aw.m21338a();

    /* renamed from: b */
    private String f52412b = C17063it.m19703d();

    /* renamed from: c */
    private String f52413c;

    /* renamed from: d */
    private String f52414d;

    /* renamed from: e */
    public int f52415e;

    /* renamed from: f */
    public String f52416f;

    /* renamed from: g */
    public int f52417g;

    /* renamed from: a */
    public void m21984a(String str) {
        this.f52413c = str;
    }

    /* renamed from: b */
    public JSONObject mo21983b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("production", this.f52415e);
            jSONObject.put("reportType", this.f52417g);
            jSONObject.put("clientInterfaceId", this.f52416f);
            jSONObject.put("os", this.f52411a);
            jSONObject.put("miuiVersion", this.f52412b);
            jSONObject.put("pkgName", this.f52413c);
            jSONObject.put("sdkVersion", this.f52414d);
            return jSONObject;
        } catch (JSONException e) {
            AbstractC16662c.m22020a(e);
            return null;
        }
    }

    /* renamed from: b */
    public void m21982b(String str) {
        this.f52414d = str;
    }

    /* renamed from: c */
    public String mo21981c() {
        JSONObject b = mo21983b();
        return b == null ? "" : b.toString();
    }

    /* renamed from: d */
    public String m21980d() {
        return this.f52413c;
    }
}
