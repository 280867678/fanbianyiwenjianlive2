package com.alipay.sdk.packet.impl;

import com.alipay.sdk.packet.AbstractC1022e;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.packet.impl.c */
/* loaded from: classes.dex */
public class C1025c extends AbstractC1022e {
    @Override // com.alipay.sdk.packet.AbstractC1022e
    /* renamed from: b */
    protected String mo2118b() {
        return "5.0.0";
    }

    @Override // com.alipay.sdk.packet.AbstractC1022e
    /* renamed from: a */
    protected JSONObject mo2113a() throws JSONException {
        return AbstractC1022e.m2120a("cashier", "gentid");
    }
}
