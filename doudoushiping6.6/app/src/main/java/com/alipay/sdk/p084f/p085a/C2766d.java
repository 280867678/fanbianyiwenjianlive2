package com.alipay.sdk.p084f.p085a;

import android.content.Context;
import com.alipay.sdk.p078a.C2719a;
import com.alipay.sdk.p084f.AbstractC2772e;
import com.alipay.sdk.p084f.C2769b;
import com.alipay.sdk.p086g.C2773a;
import com.google.android.flexbox.C6898d;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.f.a.d */
/* loaded from: classes2.dex */
public class C2766d extends AbstractC2772e {

    /* renamed from: t */
    public static final String f5637t = "log_v";

    @Override // com.alipay.sdk.p084f.AbstractC2772e
    /* renamed from: a */
    protected String mo66686a(C2773a aVar, String str, JSONObject jSONObject) {
        return str;
    }

    @Override // com.alipay.sdk.p084f.AbstractC2772e
    /* renamed from: a */
    protected JSONObject mo66693a() throws JSONException {
        return null;
    }

    @Override // com.alipay.sdk.p084f.AbstractC2772e
    /* renamed from: a */
    protected Map<String, String> mo66682a(boolean z, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(AbstractC2772e.f5644a, String.valueOf(z));
        hashMap.put(AbstractC2772e.f5647d, "application/octet-stream");
        hashMap.put(AbstractC2772e.f5650g, "CBC");
        return hashMap;
    }

    @Override // com.alipay.sdk.p084f.AbstractC2772e
    /* renamed from: c */
    protected String mo66680c() throws JSONException {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put(AbstractC2772e.f5652i, "/sdk/log");
        hashMap.put(AbstractC2772e.f5653j, C6898d.f22956f);
        HashMap<String, String> hashMap2 = new HashMap<>();
        hashMap2.put(f5637t, "1.0");
        return m66683a(hashMap, hashMap2);
    }

    @Override // com.alipay.sdk.p084f.AbstractC2772e
    /* renamed from: a */
    public C2769b mo66689a(C2773a aVar, Context context, String str) throws Throwable {
        return m66687a(aVar, context, str, C2719a.f5338c, true);
    }
}
