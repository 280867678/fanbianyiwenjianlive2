package com.alipay.sdk.p112f.p113a;

import android.content.Context;
import com.alipay.sdk.p106a.C1422a;
import com.alipay.sdk.p112f.AbstractC1472e;
import com.alipay.sdk.p112f.C1469b;
import com.alipay.sdk.p114g.C1473a;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.f.a.d */
/* loaded from: classes.dex */
public class C1466d extends AbstractC1472e {

    /* renamed from: t */
    public static final String f9881t = "log_v";

    @Override // com.alipay.sdk.p112f.AbstractC1472e
    /* renamed from: a */
    protected String mo28794a(C1473a aVar, String str, JSONObject jSONObject) {
        return str;
    }

    @Override // com.alipay.sdk.p112f.AbstractC1472e
    /* renamed from: a */
    protected JSONObject mo28801a() throws JSONException {
        return null;
    }

    @Override // com.alipay.sdk.p112f.AbstractC1472e
    /* renamed from: a */
    protected Map<String, String> mo28790a(boolean z, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(AbstractC1472e.f9888a, String.valueOf(z));
        hashMap.put(AbstractC1472e.f9891d, "application/octet-stream");
        hashMap.put(AbstractC1472e.f9894g, "CBC");
        return hashMap;
    }

    @Override // com.alipay.sdk.p112f.AbstractC1472e
    /* renamed from: c */
    protected String mo28788c() throws JSONException {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put(AbstractC1472e.f9896i, "/sdk/log");
        hashMap.put(AbstractC1472e.f9897j, "1.0.0");
        HashMap<String, String> hashMap2 = new HashMap<>();
        hashMap2.put(f9881t, "1.0");
        return m28791a(hashMap, hashMap2);
    }

    @Override // com.alipay.sdk.p112f.AbstractC1472e
    /* renamed from: a */
    public C1469b mo28797a(C1473a aVar, Context context, String str) throws Throwable {
        return m28795a(aVar, context, str, C1422a.f9566c, true);
    }
}
