package com.gg.ssp.net.x.d;

import org.json.JSONException;
import org.json.JSONObject;

/* access modifiers changed from: package-private */
/* compiled from: RequestParamsHelper */
public final class p implements q {
    final /* synthetic */ JSONObject a;

    p(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    @Override // com.gg.ssp.net.x.d.q
    public void a(String str, Object obj) {
        try {
            this.a.put(str, o.a(obj));
        } catch (JSONException e) {
            throw new IllegalArgumentException("parse RequestParams to json failed", e);
        }
    }
}
