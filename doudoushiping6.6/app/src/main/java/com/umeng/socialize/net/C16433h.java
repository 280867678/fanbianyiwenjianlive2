package com.umeng.socialize.net;

import com.umeng.socialize.net.base.C16395b;
import com.umeng.socialize.p421e.p425d.C16323b;
import org.json.JSONObject;

/* renamed from: com.umeng.socialize.net.h */
/* loaded from: classes5.dex */
public class C16433h extends C16395b {

    /* renamed from: a */
    public int f51442a;

    /* renamed from: b */
    public String f51443b;

    public C16433h(Integer num, JSONObject jSONObject) {
        super(num, jSONObject);
        this.f51442a = jSONObject.optInt(C16323b.f50960t, -2);
        this.f51443b = jSONObject.optString("data", "");
    }

    @Override // com.umeng.socialize.net.base.C16395b
    /* renamed from: a */
    public JSONObject mo22833a(JSONObject jSONObject) {
        return jSONObject;
    }
}
