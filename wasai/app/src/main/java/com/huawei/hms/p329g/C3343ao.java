package com.huawei.hms.p329g;

import org.json.JSONObject;

/* renamed from: com.huawei.hms.g.ao */
/* loaded from: classes.dex */
public class C3343ao extends AbstractC3374bo {

    /* renamed from: g */
    private String f15819g = "";

    @Override // com.huawei.hms.p329g.AbstractC3378bs
    /* renamed from: a */
    public JSONObject mo8454a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("protocol_version", "1");
        jSONObject.put("compress_mode", "1");
        jSONObject.put("serviceid", this.f15911d);
        jSONObject.put("appid", this.f15908a);
        jSONObject.put("hmac", this.f15819g);
        jSONObject.put("chifer", this.f15913f);
        jSONObject.put("timestamp", this.f15909b);
        jSONObject.put("servicetag", this.f15910c);
        jSONObject.put("requestid", this.f15912e);
        return jSONObject;
    }

    /* renamed from: a */
    public void m8663a(String str) {
        this.f15819g = str;
    }
}
