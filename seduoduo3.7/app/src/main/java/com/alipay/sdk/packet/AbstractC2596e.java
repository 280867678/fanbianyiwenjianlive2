package com.alipay.sdk.packet;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.app.C2565a;
import com.alipay.sdk.app.statistic.C2568a;
import com.alipay.sdk.data.C2581b;
import com.alipay.sdk.net.C2589a;
import com.alipay.sdk.sys.C2605a;
import com.alipay.sdk.sys.C2607b;
import com.alipay.sdk.tid.C2608a;
import com.alipay.sdk.util.C2612b;
import com.alipay.sdk.util.C2613c;
import com.alipay.sdk.util.C2624j;
import com.alipay.sdk.util.C2625k;
import com.lody.virtual.BuildConfig;
import com.lody.virtual.client.ipc.ServiceManagerNative;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.packet.e */
/* loaded from: classes.dex */
public abstract class AbstractC2596e {

    /* renamed from: a */
    public boolean f8892a = true;

    /* renamed from: b */
    public boolean f8893b = true;

    /* renamed from: a */
    public Map<String, String> mo35531a(boolean z, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("msp-gzip", String.valueOf(z));
        hashMap.put("Operation-Type", "alipay.msp.cashier.dispatch.bytes");
        hashMap.put("content-type", "application/octet-stream");
        hashMap.put("Version", BuildConfig.VERSION_NAME);
        hashMap.put("AppId", "TAOBAO");
        hashMap.put("Msp-Param", C2592a.m35562a(str));
        hashMap.put("des-mode", "CBC");
        return hashMap;
    }

    /* renamed from: a */
    public abstract JSONObject mo35530a() throws JSONException;

    /* renamed from: b */
    public String mo35535b() {
        return "4.9.0";
    }

    /* renamed from: c */
    public String mo35534c() throws JSONException {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put(ServiceManagerNative.DEVICE, Build.MODEL);
        hashMap.put("namespace", "com.alipay.mobilecashier");
        hashMap.put("api_name", "com.alipay.mcpay");
        hashMap.put("api_version", mo35535b());
        return m35536a(hashMap, new HashMap<>());
    }

    /* renamed from: a */
    public static JSONObject m35537a(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", str);
        jSONObject2.put("method", str2);
        jSONObject.put("action", jSONObject2);
        return jSONObject;
    }

    /* renamed from: a */
    public String mo35532a(C2605a aVar, String str, JSONObject jSONObject) {
        C2607b a = C2607b.m35503a();
        C2608a a2 = C2608a.m35496a(a.m35501b());
        JSONObject a3 = C2612b.m35470a(new JSONObject(), jSONObject);
        try {
            a3.put("external_info", str);
            a3.put("tid", a2.m35497a());
            a3.put("user_agent", a.m35500c().m35596a(aVar, a2));
            a3.put("has_alipay", C2625k.m35406b(aVar, a.m35501b(), C2565a.f8815d));
            a3.put("has_msp_app", C2625k.m35424a(a.m35501b()));
            a3.put("app_key", "2014052600006128");
            a3.put("utdid", a.m35498e());
            a3.put("new_client_key", a2.m35493b());
            a3.put("pa", C2581b.m35598a(a.m35501b()));
        } catch (Throwable th) {
            C2568a.m35664a(aVar, "biz", "BodyErr", th);
            C2613c.m35466a(th);
        }
        return a3.toString();
    }

    /* renamed from: a */
    public static boolean m35543a(C2589a.C2591b bVar) {
        return Boolean.valueOf(m35542a(bVar, "msp-gzip")).booleanValue();
    }

    /* renamed from: a */
    public static String m35542a(C2589a.C2591b bVar, String str) {
        Map<String, List<String>> map;
        List<String> list;
        if (bVar == null || str == null || (map = bVar.f8883a) == null || (list = map.get(str)) == null) {
            return null;
        }
        return TextUtils.join(",", list);
    }

    /* renamed from: a */
    public String m35536a(HashMap<String, String> hashMap, HashMap<String, String> hashMap2) throws JSONException {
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
    public static boolean m35538a(String str) {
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
            C2581b.m35595a(optString);
            return true;
        } catch (JSONException e) {
            C2613c.m35466a(e);
            return false;
        }
    }

    /* renamed from: a */
    public C2593b m35541a(C2605a aVar, Context context) throws Throwable {
        return mo35533a(aVar, context, "");
    }

    /* renamed from: a */
    public C2593b mo35533a(C2605a aVar, Context context, String str) throws Throwable {
        return m35540a(aVar, context, str, C2624j.m35427a(context));
    }

    /* renamed from: a */
    public C2593b m35540a(C2605a aVar, Context context, String str, String str2) throws Throwable {
        return m35539a(aVar, context, str, str2, true);
    }

    /* renamed from: a */
    public C2593b m35539a(C2605a aVar, Context context, String str, String str2, boolean z) throws Throwable {
        C2613c.m35468a("mspl", "Packet: " + str2);
        C2594c cVar = new C2594c(this.f8893b);
        C2593b bVar = new C2593b(mo35534c(), mo35532a(aVar, str, mo35530a()));
        Map<String, String> a = mo35531a(false, str);
        C2595d a2 = cVar.m35552a(bVar, this.f8892a, a.get("iSr"));
        C2589a.C2591b a3 = C2589a.m35566a(context, new C2589a.C2590a(str2, mo35531a(a2.m35545a(), str), a2.m35544b()));
        if (a3 != null) {
            C2593b a4 = cVar.m35551a(new C2595d(m35543a(a3), a3.f8885c), a.get("iSr"));
            return (a4 == null || !m35538a(a4.m35556a()) || !z) ? a4 : m35539a(aVar, context, str, str2, false);
        }
        throw new RuntimeException("Response is null.");
    }
}
