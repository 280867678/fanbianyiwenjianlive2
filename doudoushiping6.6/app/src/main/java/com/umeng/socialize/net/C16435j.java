package com.umeng.socialize.net;

import com.umeng.socialize.net.base.C16395b;
import com.umeng.socialize.utils.C16506e;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.umeng.socialize.net.j */
/* loaded from: classes5.dex */
public class C16435j extends C16395b {

    /* renamed from: a */
    public Map<String, String> f51445a;

    public C16435j(Integer num, JSONObject jSONObject) {
        super(num, jSONObject);
        this.f51445a = C16506e.m22526d(jSONObject.toString());
    }

    @Override // com.umeng.socialize.net.base.C16395b
    /* renamed from: a */
    public JSONObject mo22833a(JSONObject jSONObject) {
        return jSONObject;
    }
}
