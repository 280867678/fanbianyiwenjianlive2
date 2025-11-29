package com.alipay.sdk.packet;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.app.C0991i;
import com.alipay.sdk.cons.C1001a;
import com.alipay.sdk.cons.C1002b;
import com.alipay.sdk.data.C1007c;
import com.alipay.sdk.net.C1015a;
import com.alipay.sdk.sys.C1031a;
import com.alipay.sdk.sys.C1033b;
import com.alipay.sdk.tid.C1035b;
import com.alipay.sdk.util.C1039b;
import com.alipay.sdk.util.C1040c;
import com.alipay.sdk.util.C1051m;
import com.alipay.sdk.util.C1052n;
import com.amazonaws.services.p025s3.util.Mimetypes;
import com.seven.movie.commonres.utils.CommonUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.fourthline.cling.model.UserConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.packet.e */
/* loaded from: classes.dex */
public abstract class AbstractC1022e {

    /* renamed from: a */
    public static final String f533a = "msp-gzip";

    /* renamed from: b */
    public static final String f534b = "Msp-Param";

    /* renamed from: c */
    public static final String f535c = "Operation-Type";

    /* renamed from: d */
    public static final String f536d = "content-type";

    /* renamed from: e */
    public static final String f537e = "Version";

    /* renamed from: f */
    public static final String f538f = "AppId";

    /* renamed from: g */
    public static final String f539g = "des-mode";

    /* renamed from: h */
    public static final String f540h = "namespace";

    /* renamed from: i */
    public static final String f541i = "api_name";

    /* renamed from: j */
    public static final String f542j = "api_version";

    /* renamed from: k */
    public static final String f543k = "data";

    /* renamed from: l */
    public static final String f544l = "params";

    /* renamed from: m */
    public static final String f545m = "public_key";

    /* renamed from: n */
    public static final String f546n = "device";

    /* renamed from: o */
    public static final String f547o = "action";

    /* renamed from: p */
    public static final String f548p = "type";

    /* renamed from: q */
    public static final String f549q = "method";

    /* renamed from: r */
    protected boolean f550r = true;

    /* renamed from: s */
    protected boolean f551s = true;

    /* renamed from: a */
    protected abstract JSONObject mo2113a() throws JSONException;

    /* renamed from: b */
    protected String mo2118b() {
        return "4.9.0";
    }

    /* renamed from: a */
    protected Map<String, String> mo2114a(boolean z, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(f533a, String.valueOf(z));
        hashMap.put(f535c, "alipay.msp.cashier.dispatch.bytes");
        hashMap.put(f536d, Mimetypes.MIMETYPE_OCTET_STREAM);
        hashMap.put("Version", UserConstants.PRODUCT_TOKEN_VERSION);
        hashMap.put(f538f, "TAOBAO");
        hashMap.put(f534b, C1018a.m2145a(str));
        hashMap.put(f539g, "CBC");
        return hashMap;
    }

    /* renamed from: c */
    protected String mo2117c() throws JSONException {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("device", Build.MODEL);
        hashMap.put("namespace", "com.alipay.mobilecashier");
        hashMap.put(f541i, "com.alipay.mcpay");
        hashMap.put(f542j, mo2118b());
        return m2119a(hashMap, new HashMap<>());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static JSONObject m2120a(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", str);
        jSONObject2.put(f549q, str2);
        jSONObject.put("action", jSONObject2);
        return jSONObject;
    }

    /* renamed from: a */
    protected String mo2115a(C1031a aVar, String str, JSONObject jSONObject) {
        C1033b a = C1033b.m2087a();
        C1035b a2 = C1035b.m2073a(a.m2085b());
        JSONObject a3 = C1039b.m2036a(new JSONObject(), jSONObject);
        try {
            a3.put("tid", a2.m2074a());
            a3.put(C1002b.f433b, a.m2084c().m2182a(aVar, a2));
            a3.put(C1002b.f436e, C1052n.m1970b(aVar, a.m2085b(), C0991i.f306a));
            a3.put(C1002b.f437f, C1052n.m1988a(a.m2085b()));
            a3.put(C1002b.f435d, str);
            a3.put(C1002b.f439h, C1001a.f413f);
            a3.put(C1002b.f438g, a.m2082e());
            a3.put(C1002b.f441j, a2.m2069b());
            a3.put(C1002b.f442k, C1007c.m2184a(a.m2085b()));
        } catch (Throwable th) {
            C1040c.m2031a(th);
        }
        return a3.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static boolean m2126a(C1015a.C1017b bVar) {
        return Boolean.valueOf(m2125a(bVar, f533a)).booleanValue();
    }

    /* renamed from: a */
    protected static String m2125a(C1015a.C1017b bVar, String str) {
        Map<String, List<String>> map;
        List<String> list;
        if (bVar == null || str == null || (map = bVar.f524a) == null || (list = map.get(str)) == null) {
            return null;
        }
        return TextUtils.join(CommonUtils.COMMA_STR, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public String m2119a(HashMap<String, String> hashMap, HashMap<String, String> hashMap2) throws JSONException {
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
    private static boolean m2121a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("data");
            if (!jSONObject.has("params")) {
                return false;
            }
            String optString = jSONObject.getJSONObject("params").optString(f545m, null);
            if (TextUtils.isEmpty(optString)) {
                return false;
            }
            C1007c.m2181a(optString);
            return true;
        } catch (JSONException e) {
            C1040c.m2031a(e);
            return false;
        }
    }

    /* renamed from: a */
    public C1019b m2124a(C1031a aVar, Context context) throws Throwable {
        return mo2116a(aVar, context, "");
    }

    /* renamed from: a */
    public C1019b mo2116a(C1031a aVar, Context context, String str) throws Throwable {
        return m2123a(aVar, context, str, C1051m.m1992a(context));
    }

    /* renamed from: a */
    public C1019b m2123a(C1031a aVar, Context context, String str, String str2) throws Throwable {
        return m2122a(aVar, context, str, str2, true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public C1019b m2122a(C1031a aVar, Context context, String str, String str2, boolean z) throws Throwable {
        C1040c.m2033a(C1001a.f431x, "Packet: " + str2);
        C1020c cVar = new C1020c(this.f551s);
        C1019b bVar = new C1019b(mo2117c(), mo2115a(aVar, str, mo2113a()));
        Map<String, String> a = mo2114a(false, str);
        C1021d a2 = cVar.m2135a(bVar, this.f550r, a.get("iSr"));
        C1015a.C1017b a3 = C1015a.m2149a(context, new C1015a.C1016a(str2, mo2114a(a2.m2128a(), str), a2.m2127b()));
        if (a3 != null) {
            C1019b a4 = cVar.m2134a(new C1021d(m2126a(a3), a3.f526c), a.get("iSr"));
            return (a4 == null || !m2121a(a4.m2139a()) || !z) ? a4 : m2122a(aVar, context, str, str2, false);
        }
        throw new RuntimeException("Response is null.");
    }
}
