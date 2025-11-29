package c.a.b.h;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import c.a.b.g.a;
import c.a.b.i.a;
import c.a.b.i.b;
import c.a.b.j.c;
import com.alipay.sdk.util.k;
import com.alipay.sdk.util.l;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: c  reason: collision with root package name */
    public static final String f2628c = "msp-gzip";

    /* renamed from: d  reason: collision with root package name */
    public static final String f2629d = "Msp-Param";
    public static final String e = "Operation-Type";
    public static final String f = "content-type";
    public static final String g = "Version";
    public static final String h = "AppId";
    public static final String i = "des-mode";
    public static final String j = "namespace";
    public static final String k = "api_name";
    public static final String l = "api_version";
    public static final String m = "data";
    public static final String n = "params";
    public static final String o = "public_key";
    public static final String p = "device";
    public static final String q = "action";
    public static final String r = "type";
    public static final String s = "method";

    /* renamed from: a  reason: collision with root package name */
    protected boolean f2630a = true;

    /* renamed from: b  reason: collision with root package name */
    protected boolean f2631b = true;

    protected Map<String, String> a(boolean z, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(f2628c, String.valueOf(z));
        hashMap.put(e, "alipay.msp.cashier.dispatch.bytes");
        hashMap.put(f, "application/octet-stream");
        hashMap.put(g, "2.0");
        hashMap.put(h, "TAOBAO");
        hashMap.put(f2629d, a.a(str));
        hashMap.put(i, "CBC");
        return hashMap;
    }

    protected abstract JSONObject a() throws JSONException;

    protected String b() {
        return "4.9.0";
    }

    protected String c() throws JSONException {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put(p, Build.MODEL);
        hashMap.put("namespace", "com.alipay.mobilecashier");
        hashMap.put(k, "com.alipay.mcpay");
        hashMap.put(l, b());
        return a(hashMap, new HashMap<>());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static JSONObject a(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", str);
        jSONObject2.put("method", str2);
        jSONObject.put("action", jSONObject2);
        return jSONObject;
    }

    protected String a(a aVar, String str, JSONObject jSONObject) {
        b d2 = b.d();
        c a2 = c.a(d2.a());
        JSONObject a3 = com.alipay.sdk.util.c.a(new JSONObject(), jSONObject);
        try {
            a3.put(c.a.b.c.b.f2585d, str);
            a3.put("tid", a2.a());
            a3.put(c.a.b.c.b.f2583b, d2.b().a(aVar, a2));
            a3.put(c.a.b.c.b.e, l.b(aVar, d2.a(), com.alipay.sdk.app.a.f3152d));
            a3.put(c.a.b.c.b.f, l.a(d2.a()));
            a3.put(c.a.b.c.b.h, c.a.b.c.a.f);
            a3.put(c.a.b.c.b.g, d2.c());
            a3.put(c.a.b.c.b.j, a2.b());
            a3.put(c.a.b.c.b.k, c.a.b.d.b.a(d2.a()));
        } catch (Throwable th) {
            com.alipay.sdk.app.c.a.a(aVar, com.alipay.sdk.app.c.b.l, "BodyErr", th);
            com.alipay.sdk.util.e.a(th);
        }
        return a3.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static boolean a(a.b bVar) {
        return Boolean.valueOf(a(bVar, f2628c)).booleanValue();
    }

    protected static String a(a.b bVar, String str) {
        Map<String, List<String>> map;
        List<String> list;
        if (bVar == null || str == null || (map = bVar.f2619a) == null || (list = map.get(str)) == null) {
            return null;
        }
        return TextUtils.join(",", list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String a(HashMap<String, String> hashMap, HashMap<String, String> hashMap2) throws JSONException {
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

    private static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("data");
            if (!jSONObject.has("params")) {
                return false;
            }
            String optString = jSONObject.getJSONObject("params").optString(o, null);
            if (TextUtils.isEmpty(optString)) {
                return false;
            }
            c.a.b.d.b.a(optString);
            return true;
        } catch (JSONException e2) {
            com.alipay.sdk.util.e.a(e2);
            return false;
        }
    }

    public b a(c.a.b.i.a aVar, Context context) throws Throwable {
        return a(aVar, context, "");
    }

    public b a(c.a.b.i.a aVar, Context context, String str) throws Throwable {
        return a(aVar, context, str, k.a(context));
    }

    public b a(c.a.b.i.a aVar, Context context, String str, String str2) throws Throwable {
        return a(aVar, context, str, str2, true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public b a(c.a.b.i.a aVar, Context context, String str, String str2, boolean z) throws Throwable {
        com.alipay.sdk.util.e.a(c.a.b.c.a.x, "Packet: " + str2);
        c cVar = new c(this.f2631b);
        b bVar = new b(c(), a(aVar, str, a()));
        Map<String, String> a2 = a(false, str);
        d a3 = cVar.a(bVar, this.f2630a, a2.get("iSr"));
        a.b a4 = c.a.b.g.a.a(context, new a.C0091a(str2, a(a3.a(), str), a3.b()));
        if (a4 != null) {
            b a5 = cVar.a(new d(a(a4), a4.f2621c), a2.get("iSr"));
            return (a5 == null || !a(a5.a()) || !z) ? a5 : a(aVar, context, str, str2, false);
        }
        throw new RuntimeException("Response is null.");
    }
}
