package com.flurry.sdk;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.jm */
/* loaded from: classes.dex */
public abstract class AbstractC1393jm implements AbstractC1396jp {

    /* renamed from: o */
    public int f3110o = 1;

    @Override // com.flurry.sdk.AbstractC1396jp
    /* renamed from: a */
    public JSONObject mo19326a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fl.frame.version", this.f3110o);
        return jSONObject;
    }
}
