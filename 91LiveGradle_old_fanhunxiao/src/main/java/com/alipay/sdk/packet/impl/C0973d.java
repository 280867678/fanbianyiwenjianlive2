package com.alipay.sdk.packet.impl;

import android.content.Context;
import com.alipay.sdk.packet.AbstractC0970e;
import com.alipay.sdk.packet.C0967b;
import com.alipay.sdk.sys.C0978a;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.packet.impl.d */
public class C0973d extends AbstractC0970e {
    /* access modifiers changed from: protected */
    @Override // com.alipay.sdk.packet.AbstractC0970e
    /* renamed from: a */
    public String mo12703a(C0978a aVar, String str, JSONObject jSONObject) {
        return str;
    }

    /* access modifiers changed from: protected */
    @Override // com.alipay.sdk.packet.AbstractC0970e
    /* renamed from: a */
    public JSONObject mo12706a() throws JSONException {
        return null;
    }

    /* access modifiers changed from: protected */
    @Override // com.alipay.sdk.packet.AbstractC0970e
    /* renamed from: a */
    public Map<String, String> mo12705a(boolean z, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("msp-gzip", String.valueOf(z));
        hashMap.put("content-type", "application/octet-stream");
        hashMap.put("des-mode", "CBC");
        return hashMap;
    }

    /* access modifiers changed from: protected */
    @Override // com.alipay.sdk.packet.AbstractC0970e
    /* renamed from: c */
    public String mo12708c() throws JSONException {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("api_name", "/sdk/log");
        hashMap.put("api_version", "1.0.0");
        HashMap<String, String> hashMap2 = new HashMap<>();
        hashMap2.put("log_v", "1.0");
        return mo12704a(hashMap, hashMap2);
    }

    @Override // com.alipay.sdk.packet.AbstractC0970e
    /* renamed from: a */
    public C0967b mo12700a(C0978a aVar, Context context, String str) throws Throwable {
        return mo12702a(aVar, context, str, "https://mcgw.alipay.com/sdklog.do", true);
    }
}
