package com.alipay.sdk.packet.impl;

import android.content.Context;
import com.alipay.sdk.cons.C1001a;
import com.alipay.sdk.packet.AbstractC1022e;
import com.alipay.sdk.packet.C1019b;
import com.alipay.sdk.sys.C1031a;
import com.amazonaws.services.p025s3.util.Mimetypes;
import com.p048mh.video.cipher.BuildConfig;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.packet.impl.d */
/* loaded from: classes.dex */
public class C1026d extends AbstractC1022e {

    /* renamed from: t */
    public static final String f552t = "log_v";

    @Override // com.alipay.sdk.packet.AbstractC1022e
    /* renamed from: a */
    protected String mo2115a(C1031a aVar, String str, JSONObject jSONObject) {
        return str;
    }

    @Override // com.alipay.sdk.packet.AbstractC1022e
    /* renamed from: a */
    protected JSONObject mo2113a() throws JSONException {
        return null;
    }

    @Override // com.alipay.sdk.packet.AbstractC1022e
    /* renamed from: a */
    protected Map<String, String> mo2114a(boolean z, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(AbstractC1022e.f533a, String.valueOf(z));
        hashMap.put(AbstractC1022e.f536d, Mimetypes.MIMETYPE_OCTET_STREAM);
        hashMap.put(AbstractC1022e.f539g, "CBC");
        return hashMap;
    }

    @Override // com.alipay.sdk.packet.AbstractC1022e
    /* renamed from: c */
    protected String mo2117c() throws JSONException {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put(AbstractC1022e.f541i, "/sdk/log");
        hashMap.put(AbstractC1022e.f542j, BuildConfig.VERSION_NAME);
        HashMap<String, String> hashMap2 = new HashMap<>();
        hashMap2.put(f552t, "1.0");
        return m2119a(hashMap, hashMap2);
    }

    @Override // com.alipay.sdk.packet.AbstractC1022e
    /* renamed from: a */
    public C1019b mo2116a(C1031a aVar, Context context, String str) throws Throwable {
        return m2122a(aVar, context, str, C1001a.f410c, true);
    }
}
