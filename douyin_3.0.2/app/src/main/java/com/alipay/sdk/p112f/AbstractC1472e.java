package com.alipay.sdk.p112f;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.app.C1435a;
import com.alipay.sdk.app.p107a.C1436a;
import com.alipay.sdk.app.p107a.C1442b;
import com.alipay.sdk.p106a.C1422a;
import com.alipay.sdk.p106a.C1423b;
import com.alipay.sdk.p108b.C1449b;
import com.alipay.sdk.p111e.C1459a;
import com.alipay.sdk.p114g.C1473a;
import com.alipay.sdk.p114g.C1475b;
import com.alipay.sdk.p115h.C1478c;
import com.alipay.sdk.util.C1485c;
import com.alipay.sdk.util.C1487e;
import com.alipay.sdk.util.C1497k;
import com.alipay.sdk.util.C1498l;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.f.e */
/* loaded from: classes.dex */
public abstract class AbstractC1472e {

    /* renamed from: a */
    public static final String f9888a = "msp-gzip";

    /* renamed from: b */
    public static final String f9889b = "Msp-Param";

    /* renamed from: c */
    public static final String f9890c = "Operation-Type";

    /* renamed from: d */
    public static final String f9891d = "content-type";

    /* renamed from: e */
    public static final String f9892e = "Version";

    /* renamed from: f */
    public static final String f9893f = "AppId";

    /* renamed from: g */
    public static final String f9894g = "des-mode";

    /* renamed from: h */
    public static final String f9895h = "namespace";

    /* renamed from: i */
    public static final String f9896i = "api_name";

    /* renamed from: j */
    public static final String f9897j = "api_version";

    /* renamed from: k */
    public static final String f9898k = "data";

    /* renamed from: l */
    public static final String f9899l = "params";

    /* renamed from: m */
    public static final String f9900m = "public_key";

    /* renamed from: n */
    public static final String f9901n = "device";

    /* renamed from: o */
    public static final String f9902o = "action";

    /* renamed from: p */
    public static final String f9903p = "type";

    /* renamed from: q */
    public static final String f9904q = "method";

    /* renamed from: r */
    protected boolean f9905r = true;

    /* renamed from: s */
    protected boolean f9906s = true;

    /* renamed from: a */
    protected abstract JSONObject mo28801a() throws JSONException;

    /* renamed from: b */
    protected String mo28789b() {
        return "4.9.0";
    }

    /* renamed from: a */
    protected Map<String, String> mo28790a(boolean z, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(f9888a, String.valueOf(z));
        hashMap.put(f9890c, "alipay.msp.cashier.dispatch.bytes");
        hashMap.put(f9891d, "application/octet-stream");
        hashMap.put(f9892e, "2.0");
        hashMap.put(f9893f, "TAOBAO");
        hashMap.put(f9889b, C1462a.m28820a(str));
        hashMap.put(f9894g, "CBC");
        return hashMap;
    }

    /* renamed from: c */
    protected String mo28788c() throws JSONException {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put(f9901n, Build.MODEL);
        hashMap.put("namespace", "com.alipay.mobilecashier");
        hashMap.put(f9896i, "com.alipay.mcpay");
        hashMap.put(f9897j, mo28789b());
        return m28791a(hashMap, new HashMap<>());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static JSONObject m28792a(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", str);
        jSONObject2.put("method", str2);
        jSONObject.put("action", jSONObject2);
        return jSONObject;
    }

    /* renamed from: a */
    protected String mo28794a(C1473a aVar, String str, JSONObject jSONObject) {
        C1475b a = C1475b.m28768a();
        C1478c a2 = C1478c.m28744a(a.m28766b());
        JSONObject a3 = C1485c.m28697a(new JSONObject(), jSONObject);
        try {
            a3.put(C1423b.f9591d, str);
            a3.put("tid", a2.m28745a());
            a3.put(C1423b.f9589b, a.m28765c().m28857a(aVar, a2));
            a3.put(C1423b.f9592e, C1498l.m28627b(aVar, a.m28766b(), C1435a.f9678a));
            a3.put(C1423b.f9593f, C1498l.m28647a(a.m28766b()));
            a3.put(C1423b.f9595h, C1422a.f9569f);
            a3.put(C1423b.f9594g, a.m28763e());
            a3.put(C1423b.f9597j, a2.m28740b());
            a3.put(C1423b.f9598k, C1449b.m28859a(a.m28766b()));
        } catch (Throwable th) {
            C1436a.m28941a(aVar, C1442b.f9735b, "BodyErr", th);
            C1487e.m28689a(th);
        }
        return a3.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static boolean m28800a(C1459a.C1461b bVar) {
        return Boolean.valueOf(m28799a(bVar, f9888a)).booleanValue();
    }

    /* renamed from: a */
    protected static String m28799a(C1459a.C1461b bVar, String str) {
        List<String> list;
        if (bVar == null || str == null || bVar.f9878a == null || (list = bVar.f9878a.get(str)) == null) {
            return null;
        }
        return TextUtils.join(",", list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public String m28791a(HashMap<String, String> hashMap, HashMap<String, String> hashMap2) throws JSONException {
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
    private static boolean m28793a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("data");
            if (!jSONObject.has("params")) {
                return false;
            }
            String optString = jSONObject.getJSONObject("params").optString(f9900m, null);
            if (TextUtils.isEmpty(optString)) {
                return false;
            }
            C1449b.m28856a(optString);
            return true;
        } catch (JSONException e) {
            C1487e.m28689a(e);
            return false;
        }
    }

    /* renamed from: a */
    public C1469b m28798a(C1473a aVar, Context context) throws Throwable {
        return mo28797a(aVar, context, "");
    }

    /* renamed from: a */
    public C1469b mo28797a(C1473a aVar, Context context, String str) throws Throwable {
        return m28796a(aVar, context, str, C1497k.m28651a(context));
    }

    /* renamed from: a */
    public C1469b m28796a(C1473a aVar, Context context, String str, String str2) throws Throwable {
        return m28795a(aVar, context, str, str2, true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public C1469b m28795a(C1473a aVar, Context context, String str, String str2, boolean z) throws Throwable {
        C1487e.m28691a(C1422a.f9587x, "Packet: " + str2);
        C1470c cVar = new C1470c(this.f9906s);
        C1469b bVar = new C1469b(mo28788c(), mo28794a(aVar, str, mo28801a()));
        Map<String, String> a = mo28790a(false, str);
        C1471d a2 = cVar.m28810a(bVar, this.f9905r, a.get("iSr"));
        C1459a.C1461b a3 = C1459a.m28824a(context, new C1459a.C1460a(str2, mo28790a(a2.m28803a(), str), a2.m28802b()));
        if (a3 != null) {
            C1469b a4 = cVar.m28809a(new C1471d(m28800a(a3), a3.f9880c), a.get("iSr"));
            return (a4 == null || !m28793a(a4.m28814a()) || !z) ? a4 : m28795a(aVar, context, str, str2, false);
        }
        throw new RuntimeException("Response is null.");
    }
}
