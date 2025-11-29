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

public class d extends e {
    public static final String t = "log_v";

    protected String a(a aVar, String str, JSONObject jSONObject) {
        return str;
    }

    protected JSONObject a() throws JSONException {
        return null;
    }

    protected Map<String, String> a(boolean z, String str) {
        str = new HashMap();
        str.put(e.a, String.valueOf(z));
        str.put(e.d, Mimetypes.MIMETYPE_OCTET_STREAM);
        str.put(e.g, "CBC");
        return str;
    }

    protected String c() throws JSONException {
        HashMap hashMap = new HashMap();
        hashMap.put(e.i, "/sdk/log");
        hashMap.put(e.j, BuildConfig.VERSION_NAME);
        HashMap hashMap2 = new HashMap();
        hashMap2.put(t, "1.0");
        return a(hashMap, hashMap2);
    }

    public b a(a aVar, Context context, String str) throws Throwable {
        return a(aVar, context, str, com.alipay.sdk.cons.a.c, true);
    }
}
