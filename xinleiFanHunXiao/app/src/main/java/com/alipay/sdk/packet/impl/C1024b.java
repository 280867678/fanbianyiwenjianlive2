package com.alipay.sdk.packet.impl;

import com.alipay.sdk.packet.AbstractC1022e;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.packet.impl.b */
/* loaded from: classes.dex */
public class C1024b extends AbstractC1022e {
    @Override // com.alipay.sdk.packet.AbstractC1022e
    /* renamed from: b */
    protected String mo2245b() {
        return "5.0.0";
    }

    @Override // com.alipay.sdk.packet.AbstractC1022e
    /* renamed from: a */
    protected JSONObject mo2240a() throws JSONException {
        return AbstractC1022e.m2247a("sdkConfig", "obtain");
    }
}
