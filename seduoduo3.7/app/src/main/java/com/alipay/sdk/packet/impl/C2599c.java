package com.alipay.sdk.packet.impl;

import com.alipay.sdk.packet.AbstractC2596e;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.packet.impl.c */
/* loaded from: classes.dex */
public class C2599c extends AbstractC2596e {
    @Override // com.alipay.sdk.packet.AbstractC2596e
    /* renamed from: a */
    public JSONObject mo35530a() throws JSONException {
        return AbstractC2596e.m35537a("cashier", "gentid");
    }

    @Override // com.alipay.sdk.packet.AbstractC2596e
    /* renamed from: b */
    public String mo35535b() {
        return "5.0.0";
    }
}
