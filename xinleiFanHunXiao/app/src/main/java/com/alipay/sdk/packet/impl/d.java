package com.alipay.sdk.packet.impl;

import android.content.Context;
import com.alipay.sdk.packet.b;
import com.alipay.sdk.packet.e;
import com.alipay.sdk.sys.a;
import com.amazonaws.services.s3.util.Mimetypes;
import com.mh.video.cipher.BuildConfig;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class d extends e {
    public static final String t = "log_v";

    @Override // com.alipay.sdk.packet.e
    protected String a(a aVar, String str, JSONObject jSONObject) {
        return str;
    }

    @Override // com.alipay.sdk.packet.e
    protected JSONObject a() throws JSONException {
        return null;
    }

    @Override // com.alipay.sdk.packet.e
    protected Map<String, String> a(boolean z, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(e.a, String.valueOf(z));
        hashMap.put(e.d, Mimetypes.MIMETYPE_OCTET_STREAM);
        hashMap.put(e.g, "CBC");
        return hashMap;
    }

    @Override // com.alipay.sdk.packet.e
    protected String c() throws JSONException {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put(e.i, "/sdk/log");
        hashMap.put(e.j, BuildConfig.VERSION_NAME);
        HashMap<String, String> hashMap2 = new HashMap<>();
        hashMap2.put(t, "1.0");
        return a(hashMap, hashMap2);
    }

    @Override // com.alipay.sdk.packet.e
    public b a(a aVar, Context context, String str) throws Throwable {
        return a(aVar, context, str, com.alipay.sdk.cons.a.c, true);
    }
}
