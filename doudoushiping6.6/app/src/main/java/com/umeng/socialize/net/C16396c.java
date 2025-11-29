package com.umeng.socialize.net;

import co.tinode.tinodesdk.model.MsgGetMeta;
import com.umeng.socialize.net.base.C16395b;
import org.json.JSONObject;

/* renamed from: com.umeng.socialize.net.c */
/* loaded from: classes5.dex */
public class C16396c extends C16395b {

    /* renamed from: a */
    public String f51264a;

    /* renamed from: b */
    public String f51265b;

    /* renamed from: c */
    public String f51266c;

    public C16396c(Integer num, JSONObject jSONObject) {
        super(num, jSONObject);
        if (jSONObject.has("error") || jSONObject.has("error_code")) {
            this.f51266c = jSONObject.optString("error", "");
            return;
        }
        this.f51264a = jSONObject.optString("aid", "");
        this.f51265b = jSONObject.optString(MsgGetMeta.SUB, "");
    }

    @Override // com.umeng.socialize.net.base.C16395b
    /* renamed from: a */
    public JSONObject mo22833a(JSONObject jSONObject) {
        return jSONObject;
    }
}
