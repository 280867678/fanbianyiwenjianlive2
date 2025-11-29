package com.alipay.sdk.packet.impl;

import com.alipay.sdk.packet.e;
import org.json.JSONException;
import org.json.JSONObject;

public class b extends e {
    protected String b() {
        return "5.0.0";
    }

    protected JSONObject a() throws JSONException {
        return e.a("sdkConfig", "obtain");
    }
}
