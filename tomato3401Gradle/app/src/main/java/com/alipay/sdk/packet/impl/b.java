package com.alipay.sdk.packet.impl;

import com.alipay.sdk.packet.e;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class b extends e {
    @Override // com.alipay.sdk.packet.e
    protected String b() {
        return "5.0.0";
    }

    @Override // com.alipay.sdk.packet.e
    protected JSONObject a() throws JSONException {
        return e.a("sdkConfig", "obtain");
    }
}
