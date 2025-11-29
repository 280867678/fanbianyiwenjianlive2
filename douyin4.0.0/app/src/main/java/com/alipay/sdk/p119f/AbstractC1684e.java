package com.alipay.sdk.p119f;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.app.C1647a;
import com.alipay.sdk.app.p114a.C1648a;
import com.alipay.sdk.app.p114a.C1654b;
import com.alipay.sdk.p113a.C1634a;
import com.alipay.sdk.p113a.C1635b;
import com.alipay.sdk.p115b.C1661b;
import com.alipay.sdk.p118e.C1671a;
import com.alipay.sdk.p121g.C1685a;
import com.alipay.sdk.p121g.C1687b;
import com.alipay.sdk.p122h.C1690c;
import com.alipay.sdk.util.C1697c;
import com.alipay.sdk.util.C1699e;
import com.alipay.sdk.util.C1709k;
import com.alipay.sdk.util.C1710l;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.f.e */
/* loaded from: classes.dex */
public abstract class AbstractC1684e {

    /* renamed from: a */
    public static final String f11418a = "msp-gzip";

    /* renamed from: b */
    public static final String f11419b = "Msp-Param";

    /* renamed from: c */
    public static final String f11420c = "Operation-Type";

    /* renamed from: d */
    public static final String f11421d = "content-type";

    /* renamed from: e */
    public static final String f11422e = "Version";

    /* renamed from: f */
    public static final String f11423f = "AppId";

    /* renamed from: g */
    public static final String f11424g = "des-mode";

    /* renamed from: h */
    public static final String f11425h = "namespace";

    /* renamed from: i */
    public static final String f11426i = "api_name";

    /* renamed from: j */
    public static final String f11427j = "api_version";

    /* renamed from: k */
    public static final String f11428k = "data";

    /* renamed from: l */
    public static final String f11429l = "params";

    /* renamed from: m */
    public static final String f11430m = "public_key";

    /* renamed from: n */
    public static final String f11431n = "device";

    /* renamed from: o */
    public static final String f11432o = "action";

    /* renamed from: p */
    public static final String f11433p = "type";

    /* renamed from: q */
    public static final String f11434q = "method";

    /* renamed from: r */
    protected boolean f11435r = true;

    /* renamed from: s */
    protected boolean f11436s = true;

    /* renamed from: a */
    protected abstract JSONObject mo32645a() throws JSONException;

    /* renamed from: b */
    protected String mo32633b() {
        return "4.9.0";
    }

    /* renamed from: a */
    protected Map<String, String> mo32634a(boolean z, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(f11418a, String.valueOf(z));
        hashMap.put(f11420c, "alipay.msp.cashier.dispatch.bytes");
        hashMap.put(f11421d, "application/octet-stream");
        hashMap.put(f11422e, "2.0");
        hashMap.put(f11423f, "TAOBAO");
        hashMap.put(f11419b, C1674a.m32664a(str));
        hashMap.put(f11424g, "CBC");
        return hashMap;
    }

    /* renamed from: c */
    protected String mo32632c() throws JSONException {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put(f11431n, Build.MODEL);
        hashMap.put("namespace", "com.alipay.mobilecashier");
        hashMap.put(f11426i, "com.alipay.mcpay");
        hashMap.put(f11427j, mo32633b());
        return m32635a(hashMap, new HashMap<>());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static JSONObject m32636a(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", str);
        jSONObject2.put("method", str2);
        jSONObject.put("action", jSONObject2);
        return jSONObject;
    }

    /* renamed from: a */
    protected String mo32638a(C1685a aVar, String str, JSONObject jSONObject) {
        C1687b a = C1687b.m32612a();
        C1690c a2 = C1690c.m32588a(a.m32610b());
        JSONObject a3 = C1697c.m32541a(new JSONObject(), jSONObject);
        try {
            a3.put(C1635b.f11121d, str);
            a3.put("tid", a2.m32589a());
            a3.put(C1635b.f11119b, a.m32609c().m32701a(aVar, a2));
            a3.put(C1635b.f11122e, C1710l.m32471b(aVar, a.m32610b(), C1647a.f11208a));
            a3.put(C1635b.f11123f, C1710l.m32491a(a.m32610b()));
            a3.put(C1635b.f11125h, C1634a.f11099f);
            a3.put(C1635b.f11124g, a.m32607e());
            a3.put(C1635b.f11127j, a2.m32584b());
            a3.put(C1635b.f11128k, C1661b.m32703a(a.m32610b()));
        } catch (Throwable th) {
            C1648a.m32785a(aVar, C1654b.f11265b, "BodyErr", th);
            C1699e.m32533a(th);
        }
        return a3.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static boolean m32644a(C1671a.C1673b bVar) {
        return Boolean.valueOf(m32643a(bVar, f11418a)).booleanValue();
    }

    /* renamed from: a */
    protected static String m32643a(C1671a.C1673b bVar, String str) {
        List<String> list;
        if (bVar == null || str == null || bVar.f11408a == null || (list = bVar.f11408a.get(str)) == null) {
            return null;
        }
        return TextUtils.join(",", list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public String m32635a(HashMap<String, String> hashMap, HashMap<String, String> hashMap2) throws JSONException {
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
    private static boolean m32637a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("data");
            if (!jSONObject.has("params")) {
                return false;
            }
            String optString = jSONObject.getJSONObject("params").optString(f11430m, null);
            if (TextUtils.isEmpty(optString)) {
                return false;
            }
            C1661b.m32700a(optString);
            return true;
        } catch (JSONException e) {
            C1699e.m32533a(e);
            return false;
        }
    }

    /* renamed from: a */
    public C1681b m32642a(C1685a aVar, Context context) throws Throwable {
        return mo32641a(aVar, context, "");
    }

    /* renamed from: a */
    public C1681b mo32641a(C1685a aVar, Context context, String str) throws Throwable {
        return m32640a(aVar, context, str, C1709k.m32495a(context));
    }

    /* renamed from: a */
    public C1681b m32640a(C1685a aVar, Context context, String str, String str2) throws Throwable {
        return m32639a(aVar, context, str, str2, true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public C1681b m32639a(C1685a aVar, Context context, String str, String str2, boolean z) throws Throwable {
        C1699e.m32535a(C1634a.f11117x, "Packet: " + str2);
        C1682c cVar = new C1682c(this.f11436s);
        C1681b bVar = new C1681b(mo32632c(), mo32638a(aVar, str, mo32645a()));
        Map<String, String> a = mo32634a(false, str);
        C1683d a2 = cVar.m32654a(bVar, this.f11435r, a.get("iSr"));
        C1671a.C1673b a3 = C1671a.m32668a(context, new C1671a.C1672a(str2, mo32634a(a2.m32647a(), str), a2.m32646b()));
        if (a3 != null) {
            C1681b a4 = cVar.m32653a(new C1683d(m32644a(a3), a3.f11410c), a.get("iSr"));
            return (a4 == null || !m32637a(a4.m32658a()) || !z) ? a4 : m32639a(aVar, context, str, str2, false);
        }
        throw new RuntimeException("Response is null.");
    }
}
