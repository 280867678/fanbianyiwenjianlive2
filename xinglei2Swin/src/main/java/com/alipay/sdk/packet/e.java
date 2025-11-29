package com.alipay.sdk.packet;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.app.i;
import com.alipay.sdk.data.c;
import com.alipay.sdk.sys.a;
import com.alipay.sdk.sys.b;
import com.alipay.sdk.util.m;
import com.alipay.sdk.util.n;
import com.amazonaws.services.s3.util.Mimetypes;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.fourthline.cling.model.UserConstants;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class e {
    public static final String a = "msp-gzip";
    public static final String b = "Msp-Param";
    public static final String c = "Operation-Type";
    public static final String d = "content-type";
    public static final String e = "Version";
    public static final String f = "AppId";
    public static final String g = "des-mode";
    public static final String h = "namespace";
    public static final String i = "api_name";
    public static final String j = "api_version";
    public static final String k = "data";
    public static final String l = "params";
    public static final String m = "public_key";
    public static final String n = "device";
    public static final String o = "action";
    public static final String p = "type";
    public static final String q = "method";
    protected boolean r = true;
    protected boolean s = true;

    protected abstract JSONObject a() throws JSONException;

    protected String b() {
        return "4.9.0";
    }

    protected Map<String, String> a(boolean z, String str) {
        Map<String, String> hashMap = new HashMap();
        hashMap.put(a, String.valueOf(z));
        hashMap.put(c, "alipay.msp.cashier.dispatch.bytes");
        hashMap.put(d, Mimetypes.MIMETYPE_OCTET_STREAM);
        hashMap.put("Version", UserConstants.PRODUCT_TOKEN_VERSION);
        hashMap.put(f, "TAOBAO");
        hashMap.put(b, a.a(str));
        hashMap.put(g, "CBC");
        return hashMap;
    }

    protected String c() throws JSONException {
        HashMap hashMap = new HashMap();
        hashMap.put("device", Build.MODEL);
        hashMap.put("namespace", "com.alipay.mobilecashier");
        hashMap.put(i, "com.alipay.mcpay");
        hashMap.put(j, b());
        return a(hashMap, new HashMap());
    }

    protected static JSONObject a(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", str);
        jSONObject2.put(q, str2);
        jSONObject.put("action", jSONObject2);
        return jSONObject;
    }

    protected String a(a aVar, String str, JSONObject jSONObject) {
        b a = b.a();
        com.alipay.sdk.tid.b a2 = com.alipay.sdk.tid.b.a(a.b());
        jSONObject = com.alipay.sdk.util.b.a(new JSONObject(), jSONObject);
        try {
            jSONObject.put("tid", a2.a());
            jSONObject.put(com.alipay.sdk.cons.b.b, a.c().a(aVar, a2));
            jSONObject.put(com.alipay.sdk.cons.b.e, n.b(aVar, a.b(), i.a));
            jSONObject.put(com.alipay.sdk.cons.b.f, n.a(a.b()));
            jSONObject.put(com.alipay.sdk.cons.b.d, str);
            jSONObject.put(com.alipay.sdk.cons.b.h, com.alipay.sdk.cons.a.f);
            jSONObject.put(com.alipay.sdk.cons.b.g, a.e());
            jSONObject.put(com.alipay.sdk.cons.b.j, a2.b());
            jSONObject.put(com.alipay.sdk.cons.b.k, c.a(a.b()));
        } catch (Throwable th) {
            com.alipay.sdk.util.c.a(th);
        }
        return jSONObject.toString();
    }

    protected static boolean a(com.alipay.sdk.net.a.b bVar) {
        return Boolean.valueOf(a(bVar, a)).booleanValue();
    }

    protected static String a(com.alipay.sdk.net.a.b bVar, String str) {
        if (bVar != null) {
            if (str != null) {
                bVar = bVar.a;
                if (bVar == null) {
                    return null;
                }
                List list = (List) bVar.get(str);
                if (list == null) {
                    return null;
                }
                return TextUtils.join(",", list);
            }
        }
        return null;
    }

    protected String a(HashMap<String, String> hashMap, HashMap<String, String> hashMap2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (hashMap != null) {
            hashMap = hashMap.entrySet().iterator();
            while (hashMap.hasNext()) {
                Entry entry = (Entry) hashMap.next();
                jSONObject2.put((String) entry.getKey(), entry.getValue());
            }
        }
        if (hashMap2 != null) {
            hashMap = new JSONObject();
            hashMap2 = hashMap2.entrySet().iterator();
            while (hashMap2.hasNext()) {
                entry = (Entry) hashMap2.next();
                hashMap.put((String) entry.getKey(), entry.getValue());
            }
            jSONObject2.put("params", hashMap);
        }
        jSONObject.put("data", jSONObject2);
        return jSONObject.toString();
    }

    private static boolean a(String str) {
        String str2 = "params";
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            str = new JSONObject(str).getJSONObject("data");
            if (!str.has(str2)) {
                return false;
            }
            str = str.getJSONObject(str2).optString(m, null);
            if (!TextUtils.isEmpty(str)) {
                c.a(str);
                z = true;
            }
            return z;
        } catch (Throwable e) {
            com.alipay.sdk.util.c.a(e);
        }
    }

    public b a(a aVar, Context context) throws Throwable {
        return a(aVar, context, "");
    }

    public b a(a aVar, Context context, String str) throws Throwable {
        return a(aVar, context, str, m.a(context));
    }

    public b a(a aVar, Context context, String str, String str2) throws Throwable {
        return a(aVar, context, str, str2, true);
    }

    protected b a(a aVar, Context context, String str, String str2, boolean z) throws Throwable {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Packet: ");
        stringBuilder.append(str2);
        com.alipay.sdk.util.c.a(com.alipay.sdk.cons.a.x, stringBuilder.toString());
        c cVar = new c(this.s);
        b bVar = new b(c(), a(aVar, str, a()));
        Map a = a(false, str);
        String str3 = "iSr";
        d a2 = cVar.a(bVar, this.r, (String) a.get(str3));
        com.alipay.sdk.net.a.b a3 = com.alipay.sdk.net.a.a(context, new com.alipay.sdk.net.a.a(str2, a(a2.a(), str), a2.b()));
        if (a3 != null) {
            b a4 = cVar.a(new d(a(a3), a3.c), (String) a.get(str3));
            if (a4 != null && a(a4.a()) && z) {
                return a(aVar, context, str, str2, false);
            }
            return a4;
        }
        throw new RuntimeException("Response is null.");
    }
}
