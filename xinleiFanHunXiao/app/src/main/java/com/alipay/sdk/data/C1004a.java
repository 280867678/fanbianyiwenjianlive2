package com.alipay.sdk.data;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.sys.C1031a;
import com.alipay.sdk.sys.C1033b;
import com.alipay.sdk.util.C1040c;
import com.alipay.sdk.util.C1048j;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.data.a */
/* loaded from: classes.dex */
public final class C1004a {

    /* renamed from: F */
    private static C1004a f457F = null;

    /* renamed from: b */
    private static final String f458b = "DynCon";

    /* renamed from: c */
    private static final int f459c = 10000;

    /* renamed from: d */
    private static final String f460d = "https://h5.m.taobao.com/mlapp/olist.html";

    /* renamed from: e */
    private static final int f461e = 10;

    /* renamed from: f */
    private static final boolean f462f = true;

    /* renamed from: g */
    private static final boolean f463g = true;

    /* renamed from: h */
    private static final boolean f464h = false;

    /* renamed from: i */
    private static final boolean f465i = false;

    /* renamed from: j */
    private static final int f466j = 1000;

    /* renamed from: k */
    private static final int f467k = 20000;

    /* renamed from: l */
    private static final String f468l = "alipay_cashier_dynamic_config";

    /* renamed from: m */
    private static final String f469m = "timeout";

    /* renamed from: n */
    private static final String f470n = "h5_port_degrade";

    /* renamed from: o */
    private static final String f471o = "st_sdk_config";

    /* renamed from: p */
    private static final String f472p = "tbreturl";

    /* renamed from: q */
    private static final String f473q = "launchAppSwitch";

    /* renamed from: r */
    private static final String f474r = "configQueryInterval";

    /* renamed from: s */
    private static final String f475s = "deg_log_mcgw";

    /* renamed from: t */
    private static final String f476t = "deg_start_srv_first";

    /* renamed from: u */
    private static final String f477u = "scheme_pay_2";

    /* renamed from: v */
    private static final String f478v = "intercept_batch";

    /* renamed from: w */
    private int f485w = 10000;

    /* renamed from: x */
    private boolean f486x = false;

    /* renamed from: y */
    private String f487y = f460d;

    /* renamed from: z */
    private int f488z = 10;

    /* renamed from: A */
    private boolean f479A = true;

    /* renamed from: B */
    private boolean f480B = true;

    /* renamed from: a */
    public boolean f484a = false;

    /* renamed from: C */
    private boolean f481C = false;

    /* renamed from: D */
    private boolean f482D = false;

    /* renamed from: E */
    private List<C1005a> f483E = null;

    /* renamed from: a */
    public int m2336a() {
        int i = this.f485w;
        if (i < 1000 || i > 20000) {
            C1040c.m2160a(f458b, "time(def) = 10000");
            return 10000;
        }
        C1040c.m2160a(f458b, "time = " + this.f485w);
        return this.f485w;
    }

    /* renamed from: b */
    public boolean m2328b() {
        return this.f486x;
    }

    /* renamed from: c */
    public boolean m2326c() {
        return this.f479A;
    }

    /* renamed from: d */
    public boolean m2325d() {
        return this.f480B;
    }

    /* renamed from: e */
    public String m2324e() {
        return this.f487y;
    }

    /* renamed from: f */
    public int m2323f() {
        return this.f488z;
    }

    /* renamed from: g */
    public boolean m2322g() {
        return this.f481C;
    }

    /* renamed from: h */
    public boolean m2321h() {
        return this.f482D;
    }

    /* renamed from: i */
    public List<C1005a> m2320i() {
        return this.f483E;
    }

    /* renamed from: a */
    public void m2329a(boolean z) {
        this.f484a = z;
    }

    /* renamed from: j */
    public static C1004a m2319j() {
        if (f457F == null) {
            f457F = new C1004a();
            f457F.m2318k();
        }
        return f457F;
    }

    /* renamed from: k */
    private void m2318k() {
        m2331a(C1048j.m2127b(C1031a.m2231a(), C1033b.m2214a().m2212b(), f468l, null));
    }

    /* renamed from: a */
    private void m2331a(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                m2330a(new JSONObject(str));
            } catch (Throwable th) {
                C1040c.m2158a(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m2333a(C1031a aVar) {
        try {
            C1048j.m2129a(aVar, C1033b.m2214a().m2212b(), f468l, m2317l().toString());
        } catch (Exception e) {
            C1040c.m2158a(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m2327b(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject optJSONObject = new JSONObject(str).optJSONObject(f471o);
                if (optJSONObject != null) {
                    m2330a(optJSONObject);
                } else {
                    C1040c.m2155c(f458b, "empty config");
                }
            } catch (Throwable th) {
                C1040c.m2158a(th);
            }
        }
    }

    /* renamed from: l */
    private JSONObject m2317l() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(f469m, m2336a());
        jSONObject.put(f470n, m2328b());
        jSONObject.put(f472p, m2324e());
        jSONObject.put(f474r, m2323f());
        jSONObject.put(f473q, C1005a.m2315a(m2320i()));
        jSONObject.put(f477u, m2326c());
        jSONObject.put(f478v, m2325d());
        jSONObject.put(f475s, m2322g());
        jSONObject.put(f476t, m2321h());
        return jSONObject;
    }

    /* renamed from: a */
    private void m2330a(JSONObject jSONObject) {
        this.f485w = jSONObject.optInt(f469m, 10000);
        this.f486x = jSONObject.optBoolean(f470n, false);
        this.f487y = jSONObject.optString(f472p, f460d).trim();
        this.f488z = jSONObject.optInt(f474r, 10);
        this.f483E = C1005a.m2314a(jSONObject.optJSONArray(f473q));
        this.f479A = jSONObject.optBoolean(f477u, true);
        this.f480B = jSONObject.optBoolean(f478v, true);
        this.f481C = jSONObject.optBoolean(f475s, false);
        this.f482D = jSONObject.optBoolean(f476t, false);
    }

    /* renamed from: a */
    public void m2332a(C1031a aVar, Context context) {
        new Thread(new RunnableC1006b(this, aVar, context)).start();
    }

    /* renamed from: com.alipay.sdk.data.a$a */
    /* loaded from: classes.dex */
    public static final class C1005a {

        /* renamed from: a */
        public final String f489a;

        /* renamed from: b */
        public final int f490b;

        /* renamed from: c */
        public final String f491c;

        public C1005a(String str, int i, String str2) {
            this.f489a = str;
            this.f490b = i;
            this.f491c = str2;
        }

        /* renamed from: a */
        public static C1005a m2313a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            return new C1005a(jSONObject.optString("pn"), jSONObject.optInt("v", 0), jSONObject.optString("pk"));
        }

        /* renamed from: a */
        public static List<C1005a> m2314a(JSONArray jSONArray) {
            if (jSONArray == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                C1005a a = m2313a(jSONArray.optJSONObject(i));
                if (a != null) {
                    arrayList.add(a);
                }
            }
            return arrayList;
        }

        /* renamed from: a */
        public static JSONObject m2316a(C1005a aVar) {
            if (aVar == null) {
                return null;
            }
            try {
                return new JSONObject().put("pn", aVar.f489a).put("v", aVar.f490b).put("pk", aVar.f491c);
            } catch (JSONException e) {
                C1040c.m2158a(e);
                return null;
            }
        }

        /* renamed from: a */
        public static JSONArray m2315a(List<C1005a> list) {
            if (list == null) {
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            for (C1005a aVar : list) {
                jSONArray.put(m2316a(aVar));
            }
            return jSONArray;
        }

        public String toString() {
            return String.valueOf(m2316a(this));
        }
    }
}
