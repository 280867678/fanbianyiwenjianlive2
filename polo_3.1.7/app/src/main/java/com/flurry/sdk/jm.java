package com.flurry.sdk;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class jm implements jp {
    public int o = 1;

    @Override // com.flurry.sdk.jp
    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fl.frame.version", this.o);
        return jSONObject;
    }
}
