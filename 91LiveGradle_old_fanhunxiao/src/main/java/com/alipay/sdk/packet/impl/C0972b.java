package com.alipay.sdk.packet.impl;

import com.alipay.sdk.packet.AbstractC0970e;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.packet.impl.b */
public class C0972b extends AbstractC0970e {
    /* access modifiers changed from: protected */
    @Override // com.alipay.sdk.packet.AbstractC0970e
    /* renamed from: b */
    public String mo12707b() {
        return "5.0.0";
    }

    /* access modifiers changed from: protected */
    @Override // com.alipay.sdk.packet.AbstractC0970e
    /* renamed from: a */
    public JSONObject mo12706a() throws JSONException {
        return AbstractC0970e.m1225a("sdkConfig", "obtain");
    }
}
