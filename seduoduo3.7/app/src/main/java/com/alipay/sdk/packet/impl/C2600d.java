package com.alipay.sdk.packet.impl;

import android.content.Context;
import com.alipay.sdk.packet.AbstractC2596e;
import com.alipay.sdk.packet.C2593b;
import com.alipay.sdk.sys.C2605a;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.packet.impl.d */
/* loaded from: classes.dex */
public class C2600d extends AbstractC2596e {
    @Override // com.alipay.sdk.packet.AbstractC2596e
    /* renamed from: a */
    public String mo35532a(C2605a aVar, String str, JSONObject jSONObject) {
        return str;
    }

    @Override // com.alipay.sdk.packet.AbstractC2596e
    /* renamed from: a */
    public Map<String, String> mo35531a(boolean z, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("msp-gzip", String.valueOf(z));
        hashMap.put("content-type", "application/octet-stream");
        hashMap.put("des-mode", "CBC");
        return hashMap;
    }

    @Override // com.alipay.sdk.packet.AbstractC2596e
    /* renamed from: a */
    public JSONObject mo35530a() throws JSONException {
        return null;
    }

    @Override // com.alipay.sdk.packet.AbstractC2596e
    /* renamed from: c */
    public String mo35534c() throws JSONException {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("api_name", "/sdk/log");
        hashMap.put("api_version", "1.0.0");
        HashMap<String, String> hashMap2 = new HashMap<>();
        hashMap2.put("log_v", "1.0");
        return m35536a(hashMap, hashMap2);
    }

    @Override // com.alipay.sdk.packet.AbstractC2596e
    /* renamed from: a */
    public C2593b mo35533a(C2605a aVar, Context context, String str) throws Throwable {
        return m35539a(aVar, context, str, "https://mcgw.alipay.com/sdklog.do", true);
    }
}
