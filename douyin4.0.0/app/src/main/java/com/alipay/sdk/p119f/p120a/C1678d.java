package com.alipay.sdk.p119f.p120a;

import android.content.Context;
import com.alipay.sdk.p113a.C1634a;
import com.alipay.sdk.p119f.AbstractC1684e;
import com.alipay.sdk.p119f.C1681b;
import com.alipay.sdk.p121g.C1685a;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.f.a.d */
/* loaded from: classes.dex */
public class C1678d extends AbstractC1684e {

    /* renamed from: t */
    public static final String f11411t = "log_v";

    @Override // com.alipay.sdk.p119f.AbstractC1684e
    /* renamed from: a */
    protected String mo32638a(C1685a aVar, String str, JSONObject jSONObject) {
        return str;
    }

    @Override // com.alipay.sdk.p119f.AbstractC1684e
    /* renamed from: a */
    protected JSONObject mo32645a() throws JSONException {
        return null;
    }

    @Override // com.alipay.sdk.p119f.AbstractC1684e
    /* renamed from: a */
    protected Map<String, String> mo32634a(boolean z, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(AbstractC1684e.f11418a, String.valueOf(z));
        hashMap.put(AbstractC1684e.f11421d, "application/octet-stream");
        hashMap.put(AbstractC1684e.f11424g, "CBC");
        return hashMap;
    }

    @Override // com.alipay.sdk.p119f.AbstractC1684e
    /* renamed from: c */
    protected String mo32632c() throws JSONException {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put(AbstractC1684e.f11426i, "/sdk/log");
        hashMap.put(AbstractC1684e.f11427j, "1.0.0");
        HashMap<String, String> hashMap2 = new HashMap<>();
        hashMap2.put(f11411t, "1.0");
        return m32635a(hashMap, hashMap2);
    }

    @Override // com.alipay.sdk.p119f.AbstractC1684e
    /* renamed from: a */
    public C1681b mo32641a(C1685a aVar, Context context, String str) throws Throwable {
        return m32639a(aVar, context, str, C1634a.f11096c, true);
    }
}
