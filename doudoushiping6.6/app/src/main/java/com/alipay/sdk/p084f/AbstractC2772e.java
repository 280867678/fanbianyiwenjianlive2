package com.alipay.sdk.p084f;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.app.C2742i;
import com.alipay.sdk.p078a.C2719a;
import com.alipay.sdk.p078a.C2720b;
import com.alipay.sdk.p080b.C2749c;
import com.alipay.sdk.p083e.C2759a;
import com.alipay.sdk.p086g.C2773a;
import com.alipay.sdk.p086g.C2775b;
import com.alipay.sdk.p087h.C2779d;
import com.alipay.sdk.util.C2786c;
import com.alipay.sdk.util.C2788e;
import com.alipay.sdk.util.C2798n;
import com.alipay.sdk.util.C2799o;
import com.bumptech.glide.BuildConfig;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.fourthline.cling.model.UserConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.f.e */
/* loaded from: classes2.dex */
public abstract class AbstractC2772e {

    /* renamed from: a */
    public static final String f5644a = "msp-gzip";

    /* renamed from: b */
    public static final String f5645b = "Msp-Param";

    /* renamed from: c */
    public static final String f5646c = "Operation-Type";

    /* renamed from: d */
    public static final String f5647d = "content-type";

    /* renamed from: e */
    public static final String f5648e = "Version";

    /* renamed from: f */
    public static final String f5649f = "AppId";

    /* renamed from: g */
    public static final String f5650g = "des-mode";

    /* renamed from: h */
    public static final String f5651h = "namespace";

    /* renamed from: i */
    public static final String f5652i = "api_name";

    /* renamed from: j */
    public static final String f5653j = "api_version";

    /* renamed from: k */
    public static final String f5654k = "data";

    /* renamed from: l */
    public static final String f5655l = "params";

    /* renamed from: m */
    public static final String f5656m = "public_key";

    /* renamed from: n */
    public static final String f5657n = "device";

    /* renamed from: o */
    public static final String f5658o = "action";

    /* renamed from: p */
    public static final String f5659p = "type";

    /* renamed from: q */
    public static final String f5660q = "method";

    /* renamed from: r */
    protected boolean f5661r = true;

    /* renamed from: s */
    protected boolean f5662s = true;

    /* renamed from: a */
    protected abstract JSONObject mo66693a() throws JSONException;

    /* renamed from: b */
    protected String mo66681b() {
        return BuildConfig.VERSION_NAME;
    }

    /* renamed from: a */
    protected Map<String, String> mo66682a(boolean z, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(f5644a, String.valueOf(z));
        hashMap.put(f5646c, "alipay.msp.cashier.dispatch.bytes");
        hashMap.put(f5647d, "application/octet-stream");
        hashMap.put("Version", UserConstants.PRODUCT_TOKEN_VERSION);
        hashMap.put(f5649f, "TAOBAO");
        hashMap.put(f5645b, C2762a.m66712a(str));
        hashMap.put(f5650g, "CBC");
        return hashMap;
    }

    /* renamed from: c */
    protected String mo66680c() throws JSONException {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("device", Build.MODEL);
        hashMap.put("namespace", "com.alipay.mobilecashier");
        hashMap.put(f5652i, "com.alipay.mcpay");
        hashMap.put(f5653j, mo66681b());
        return m66683a(hashMap, new HashMap<>());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static JSONObject m66684a(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", str);
        jSONObject2.put("method", str2);
        jSONObject.put("action", jSONObject2);
        return jSONObject;
    }

    /* renamed from: a */
    protected String mo66686a(C2773a aVar, String str, JSONObject jSONObject) {
        C2775b a = C2775b.m66662a();
        C2779d a2 = C2779d.m66634a(a.m66660b());
        JSONObject a3 = C2786c.m66585a(new JSONObject(), jSONObject);
        try {
            a3.put("tid", a2.m66635a());
            a3.put("user_agent", a.m66659c().m66752a(aVar, a2));
            a3.put(C2720b.f5364e, C2799o.m66519b(aVar, a.m66660b(), C2742i.f5542a));
            a3.put(C2720b.f5365f, C2799o.m66537a(a.m66660b()));
            a3.put(C2720b.f5363d, str);
            a3.put(C2720b.f5367h, C2719a.f5341f);
            a3.put(C2720b.f5366g, a.m66657e());
            a3.put(C2720b.f5369j, a2.m66630b());
            a3.put(C2720b.f5370k, C2749c.m66754a(a.m66660b()));
        } catch (Throwable th) {
            C2788e.m66577a(th);
        }
        return a3.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static boolean m66692a(C2759a.C2761b bVar) {
        return Boolean.valueOf(m66691a(bVar, f5644a)).booleanValue();
    }

    /* renamed from: a */
    protected static String m66691a(C2759a.C2761b bVar, String str) {
        List<String> list;
        if (bVar == null || str == null || bVar.f5634a == null || (list = bVar.f5634a.get(str)) == null) {
            return null;
        }
        return TextUtils.join(C16737c.f52602r, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public String m66683a(HashMap<String, String> hashMap, HashMap<String, String> hashMap2) throws JSONException {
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
    private static boolean m66685a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("data");
            if (!jSONObject.has("params")) {
                return false;
            }
            String optString = jSONObject.getJSONObject("params").optString(f5656m, null);
            if (TextUtils.isEmpty(optString)) {
                return false;
            }
            C2749c.m66751a(optString);
            return true;
        } catch (JSONException e) {
            C2788e.m66577a(e);
            return false;
        }
    }

    /* renamed from: a */
    public C2769b m66690a(C2773a aVar, Context context) throws Throwable {
        return mo66689a(aVar, context, "");
    }

    /* renamed from: a */
    public C2769b mo66689a(C2773a aVar, Context context, String str) throws Throwable {
        return m66688a(aVar, context, str, C2798n.m66541a(context));
    }

    /* renamed from: a */
    public C2769b m66688a(C2773a aVar, Context context, String str, String str2) throws Throwable {
        return m66687a(aVar, context, str, str2, true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public C2769b m66687a(C2773a aVar, Context context, String str, String str2, boolean z) throws Throwable {
        C2788e.m66579a(C2719a.f5359x, "Packet: " + str2);
        C2770c cVar = new C2770c(this.f5662s);
        C2769b bVar = new C2769b(mo66680c(), mo66686a(aVar, str, mo66693a()));
        Map<String, String> a = mo66682a(false, str);
        C2771d a2 = cVar.m66702a(bVar, this.f5661r, a.get("iSr"));
        C2759a.C2761b a3 = C2759a.m66716a(context, new C2759a.C2760a(str2, mo66682a(a2.m66695a(), str), a2.m66694b()));
        if (a3 != null) {
            C2769b a4 = cVar.m66701a(new C2771d(m66692a(a3), a3.f5636c), a.get("iSr"));
            return (a4 == null || !m66685a(a4.m66706a()) || !z) ? a4 : m66687a(aVar, context, str, str2, false);
        }
        throw new RuntimeException("Response is null.");
    }
}
