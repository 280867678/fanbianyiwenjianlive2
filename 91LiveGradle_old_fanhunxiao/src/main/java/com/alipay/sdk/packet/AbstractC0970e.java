package com.alipay.sdk.packet;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.app.C0941i;
import com.alipay.sdk.data.C0955c;
import com.alipay.sdk.net.C0963a;
import com.alipay.sdk.sys.C0978a;
import com.alipay.sdk.sys.C0980b;
import com.alipay.sdk.tid.C0982b;
import com.alipay.sdk.util.C0985b;
import com.alipay.sdk.util.C0986c;
import com.alipay.sdk.util.C0997m;
import com.alipay.sdk.util.C0998n;
import com.bumptech.glide.BuildConfig;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.packet.e */
public abstract class AbstractC0970e {

    /* renamed from: r */
    protected boolean f1014r = true;

    /* renamed from: s */
    protected boolean f1015s = true;

    /* access modifiers changed from: protected */
    /* renamed from: a */
    public abstract JSONObject mo12706a() throws JSONException;

    /* access modifiers changed from: protected */
    /* renamed from: b */
    public String mo12707b() {
        return BuildConfig.VERSION_NAME;
    }

    /* access modifiers changed from: protected */
    /* renamed from: a */
    public Map<String, String> mo12705a(boolean z, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("msp-gzip", String.valueOf(z));
        hashMap.put("Operation-Type", "alipay.msp.cashier.dispatch.bytes");
        hashMap.put("content-type", "application/octet-stream");
        hashMap.put("Version", "2.0");
        hashMap.put("AppId", "TAOBAO");
        hashMap.put("Msp-Param", C0966a.m1205a(str));
        hashMap.put("des-mode", "CBC");
        return hashMap;
    }

    /* access modifiers changed from: protected */
    /* renamed from: c */
    public String mo12708c() throws JSONException {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("device", Build.MODEL);
        hashMap.put("namespace", "com.alipay.mobilecashier");
        hashMap.put("api_name", "com.alipay.mcpay");
        hashMap.put("api_version", mo12707b());
        return mo12704a(hashMap, new HashMap<>());
    }

    /* renamed from: a */
    protected static JSONObject m1225a(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", str);
        jSONObject2.put("method", str2);
        jSONObject.put("action", jSONObject2);
        return jSONObject;
    }

    /* access modifiers changed from: protected */
    /* renamed from: a */
    public String mo12703a(C0978a aVar, String str, JSONObject jSONObject) {
        C0980b a = C0980b.m1275a();
        C0982b a2 = C0982b.m1285a(a.mo12715b());
        JSONObject a3 = C0985b.m1313a(new JSONObject(), jSONObject);
        try {
            a3.put("tid", a2.mo12723a());
            a3.put("user_agent", a.mo12716c().mo12686a(aVar, a2));
            a3.put("has_alipay", C0998n.m1377b(aVar, a.mo12715b(), C0941i.f943a));
            a3.put("has_msp_app", C0998n.m1368a(a.mo12715b()));
            a3.put("external_info", str);
            a3.put("app_key", "2014052600006128");
            a3.put("utdid", a.mo12717e());
            a3.put("new_client_key", a2.mo12725b());
            a3.put("pa", C0955c.m1166a(a.mo12715b()));
        } catch (Throwable th) {
            C0986c.m1317a(th);
        }
        return a3.toString();
    }

    /* renamed from: a */
    protected static boolean m1226a(C0963a.C0965b bVar) {
        return Boolean.valueOf(m1224a(bVar, "msp-gzip")).booleanValue();
    }

    /* renamed from: a */
    protected static String m1224a(C0963a.C0965b bVar, String str) {
        Map<String, List<String>> map;
        List<String> list;
        if (bVar == null || str == null || (map = bVar.f1006a) == null || (list = map.get(str)) == null) {
            return null;
        }
        return TextUtils.join(",", list);
    }

    /* access modifiers changed from: protected */
    /* renamed from: a */
    public String mo12704a(HashMap<String, String> hashMap, HashMap<String, String> hashMap2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (hashMap != null) {
            for (Map.Entry<String, String> entry : hashMap.entrySet()) {
                jSONObject2.put(entry.getKey(), entry.getValue());
            }
        }
        if (hashMap2 != null) {
            JSONObject jSONObject3 = new JSONObject();
            for (Map.Entry<String, String> entry2 : hashMap2.entrySet()) {
                jSONObject3.put(entry2.getKey(), entry2.getValue());
            }
            jSONObject2.put("params", jSONObject3);
        }
        jSONObject.put("data", jSONObject2);
        return jSONObject.toString();
    }

    /* renamed from: a */
    private static boolean m1227a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("data");
            if (!jSONObject.has("params")) {
                return false;
            }
            String optString = jSONObject.getJSONObject("params").optString("public_key", null);
            if (TextUtils.isEmpty(optString)) {
                return false;
            }
            C0955c.m1168a(optString);
            return true;
        } catch (JSONException e) {
            C0986c.m1317a(e);
            return false;
        }
    }

    /* renamed from: a */
    public C0967b mo12699a(C0978a aVar, Context context) throws Throwable {
        return mo12700a(aVar, context, "");
    }

    /* renamed from: a */
    public C0967b mo12700a(C0978a aVar, Context context, String str) throws Throwable {
        return mo12701a(aVar, context, str, C0997m.m1354a(context));
    }

    /* renamed from: a */
    public C0967b mo12701a(C0978a aVar, Context context, String str, String str2) throws Throwable {
        return mo12702a(aVar, context, str, str2, true);
    }

    /* access modifiers changed from: protected */
    /* renamed from: a */
    public C0967b mo12702a(C0978a aVar, Context context, String str, String str2, boolean z) throws Throwable {
        C0986c.m1315a("mspl", "Packet: " + str2);
        C0968c cVar = new C0968c(this.f1015s);
        C0967b bVar = new C0967b(mo12708c(), mo12703a(aVar, str, mo12706a()));
        Map<String, String> a = mo12705a(false, str);
        C0969d a2 = cVar.mo12696a(bVar, this.f1014r, a.get("iSr"));
        C0963a.C0965b a3 = C0963a.m1200a(context, new C0963a.C0964a(str2, mo12705a(a2.mo12697a(), str), a2.mo12698b()));
        if (a3 != null) {
            C0967b a4 = cVar.mo12695a(new C0969d(m1226a(a3), a3.f1007c), a.get("iSr"));
            if (a4 == null || !m1227a(a4.mo12691a()) || !z) {
                return a4;
            }
            return mo12702a(aVar, context, str, str2, false);
        }
        throw new RuntimeException("Response is null.");
    }
}
