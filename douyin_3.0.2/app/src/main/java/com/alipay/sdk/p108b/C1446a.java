package com.alipay.sdk.p108b;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.p112f.C1469b;
import com.alipay.sdk.p112f.p113a.C1464b;
import com.alipay.sdk.p114g.C1473a;
import com.alipay.sdk.p114g.C1475b;
import com.alipay.sdk.util.C1487e;
import com.alipay.sdk.util.C1494h;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.b.a */
/* loaded from: classes.dex */
public final class C1446a {

    /* renamed from: A */
    private static final String f9791A = "prev_jump_dual";

    /* renamed from: B */
    private static final String f9792B = "use_sc_only";

    /* renamed from: C */
    private static final String f9793C = "bind_use_imp";

    /* renamed from: D */
    private static final String f9794D = "retry_bnd_once";

    /* renamed from: E */
    private static final String f9795E = "skip_trans";

    /* renamed from: F */
    private static final String f9796F = "up_before_pay";

    /* renamed from: G */
    private static final String f9797G = "scheme_pay_2";

    /* renamed from: H */
    private static final String f9798H = "intercept_batch";

    /* renamed from: X */
    private static C1446a f9799X = null;

    /* renamed from: b */
    private static final String f9800b = "DynCon";

    /* renamed from: c */
    private static final int f9801c = 10000;

    /* renamed from: d */
    private static final String f9802d = "https://h5.m.taobao.com/mlapp/olist.html";

    /* renamed from: e */
    private static final int f9803e = 10;

    /* renamed from: f */
    private static final boolean f9804f = true;

    /* renamed from: g */
    private static final boolean f9805g = true;

    /* renamed from: h */
    private static final boolean f9806h = false;

    /* renamed from: i */
    private static final boolean f9807i = true;

    /* renamed from: j */
    private static final boolean f9808j = true;

    /* renamed from: k */
    private static final String f9809k = "";

    /* renamed from: l */
    private static final boolean f9810l = false;

    /* renamed from: m */
    private static final boolean f9811m = false;

    /* renamed from: n */
    private static final boolean f9812n = false;

    /* renamed from: o */
    private static final boolean f9813o = false;

    /* renamed from: p */
    private static final int f9814p = 1000;

    /* renamed from: q */
    private static final int f9815q = 20000;

    /* renamed from: r */
    private static final String f9816r = "alipay_cashier_dynamic_config";

    /* renamed from: s */
    private static final String f9817s = "timeout";

    /* renamed from: t */
    private static final String f9818t = "h5_port_degrade";

    /* renamed from: u */
    private static final String f9819u = "st_sdk_config";

    /* renamed from: v */
    private static final String f9820v = "tbreturl";

    /* renamed from: w */
    private static final String f9821w = "launchAppSwitch";

    /* renamed from: x */
    private static final String f9822x = "configQueryInterval";

    /* renamed from: y */
    private static final String f9823y = "deg_log_mcgw";

    /* renamed from: z */
    private static final String f9824z = "deg_start_srv_first";

    /* renamed from: I */
    private int f9825I = 10000;

    /* renamed from: J */
    private boolean f9826J = false;

    /* renamed from: K */
    private String f9827K = f9802d;

    /* renamed from: L */
    private int f9828L = 10;

    /* renamed from: M */
    private boolean f9829M = true;

    /* renamed from: N */
    private boolean f9830N = true;

    /* renamed from: a */
    public boolean f9840a = false;

    /* renamed from: O */
    private boolean f9831O = false;

    /* renamed from: P */
    private boolean f9832P = true;

    /* renamed from: Q */
    private boolean f9833Q = true;

    /* renamed from: R */
    private String f9834R = "";

    /* renamed from: S */
    private boolean f9835S = false;

    /* renamed from: T */
    private boolean f9836T = false;

    /* renamed from: U */
    private boolean f9837U = false;

    /* renamed from: V */
    private boolean f9838V = false;

    /* renamed from: W */
    private List<C1448a> f9839W = null;

    /* renamed from: a */
    public int m28890a() {
        int i = this.f9825I;
        if (i < 1000 || i > f9815q) {
            C1487e.m28691a(f9800b, "time(def) = 10000");
            return 10000;
        }
        C1487e.m28691a(f9800b, "time = " + this.f9825I);
        return this.f9825I;
    }

    /* renamed from: b */
    public boolean m28882b() {
        return this.f9826J;
    }

    /* renamed from: c */
    public boolean m28880c() {
        return this.f9829M;
    }

    /* renamed from: d */
    public boolean m28879d() {
        return this.f9830N;
    }

    /* renamed from: e */
    public String m28878e() {
        return this.f9827K;
    }

    /* renamed from: f */
    public int m28877f() {
        return this.f9828L;
    }

    /* renamed from: g */
    public boolean m28876g() {
        return this.f9831O;
    }

    /* renamed from: h */
    public boolean m28875h() {
        return this.f9832P;
    }

    /* renamed from: i */
    public boolean m28874i() {
        return this.f9833Q;
    }

    /* renamed from: j */
    public String m28873j() {
        return this.f9834R;
    }

    /* renamed from: k */
    public boolean m28872k() {
        return this.f9835S;
    }

    /* renamed from: l */
    public boolean m28871l() {
        return this.f9836T;
    }

    /* renamed from: m */
    public boolean m28870m() {
        return this.f9837U;
    }

    /* renamed from: n */
    public boolean m28869n() {
        return this.f9838V;
    }

    /* renamed from: o */
    public List<C1448a> m28868o() {
        return this.f9839W;
    }

    /* renamed from: a */
    public void m28883a(boolean z) {
        this.f9840a = z;
    }

    /* renamed from: p */
    public static C1446a m28867p() {
        if (f9799X == null) {
            f9799X = new C1446a();
            f9799X.m28866q();
        }
        return f9799X;
    }

    /* renamed from: q */
    private void m28866q() {
        m28885a(C1494h.m28660b(C1473a.m28787a(), C1475b.m28768a().m28766b(), f9816r, null));
    }

    /* renamed from: a */
    private void m28885a(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                m28884a(new JSONObject(str));
            } catch (Throwable th) {
                C1487e.m28689a(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m28887a(C1473a aVar) {
        try {
            C1494h.m28662a(aVar, C1475b.m28768a().m28766b(), f9816r, m28865r().toString());
        } catch (Exception e) {
            C1487e.m28689a(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m28881b(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject optJSONObject = new JSONObject(str).optJSONObject(f9819u);
                if (optJSONObject != null) {
                    m28884a(optJSONObject);
                } else {
                    C1487e.m28686c(f9800b, "empty config");
                }
            } catch (Throwable th) {
                C1487e.m28689a(th);
            }
        }
    }

    /* renamed from: r */
    private JSONObject m28865r() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(f9817s, m28890a());
        jSONObject.put(f9818t, m28882b());
        jSONObject.put(f9820v, m28878e());
        jSONObject.put(f9822x, m28877f());
        jSONObject.put(f9821w, C1448a.m28863a(m28868o()));
        jSONObject.put(f9797G, m28880c());
        jSONObject.put(f9798H, m28879d());
        jSONObject.put(f9823y, m28876g());
        jSONObject.put(f9824z, m28875h());
        jSONObject.put(f9791A, m28874i());
        jSONObject.put(f9792B, m28873j());
        jSONObject.put(f9793C, m28872k());
        jSONObject.put(f9794D, m28871l());
        jSONObject.put(f9795E, m28870m());
        jSONObject.put(f9796F, m28869n());
        return jSONObject;
    }

    /* renamed from: a */
    private void m28884a(JSONObject jSONObject) {
        this.f9825I = jSONObject.optInt(f9817s, 10000);
        this.f9826J = jSONObject.optBoolean(f9818t, false);
        this.f9827K = jSONObject.optString(f9820v, f9802d).trim();
        this.f9828L = jSONObject.optInt(f9822x, 10);
        this.f9839W = C1448a.m28862a(jSONObject.optJSONArray(f9821w));
        this.f9829M = jSONObject.optBoolean(f9797G, true);
        this.f9830N = jSONObject.optBoolean(f9798H, true);
        this.f9831O = jSONObject.optBoolean(f9823y, false);
        this.f9832P = jSONObject.optBoolean(f9824z, true);
        this.f9833Q = jSONObject.optBoolean(f9791A, true);
        this.f9834R = jSONObject.optString(f9792B, "");
        this.f9835S = jSONObject.optBoolean(f9793C, false);
        this.f9836T = jSONObject.optBoolean(f9794D, false);
        this.f9837U = jSONObject.optBoolean(f9795E, false);
        this.f9838V = jSONObject.optBoolean(f9796F, false);
    }

    /* renamed from: a */
    public void m28886a(final C1473a aVar, final Context context) {
        new Thread(new Runnable() { // from class: com.alipay.sdk.b.a.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C1469b a = new C1464b().m28798a(aVar, context);
                    if (a != null) {
                        C1446a.this.m28881b(a.m28813b());
                        C1446a.this.m28887a(C1473a.m28787a());
                    }
                } catch (Throwable th) {
                    C1487e.m28689a(th);
                }
            }
        }).start();
    }

    /* renamed from: com.alipay.sdk.b.a$a */
    /* loaded from: classes.dex */
    public static final class C1448a {

        /* renamed from: a */
        public final String f9844a;

        /* renamed from: b */
        public final int f9845b;

        /* renamed from: c */
        public final String f9846c;

        public C1448a(String str, int i, String str2) {
            this.f9844a = str;
            this.f9845b = i;
            this.f9846c = str2;
        }

        /* renamed from: a */
        public static C1448a m28861a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            return new C1448a(jSONObject.optString("pn"), jSONObject.optInt("v", 0), jSONObject.optString("pk"));
        }

        /* renamed from: a */
        public static List<C1448a> m28862a(JSONArray jSONArray) {
            if (jSONArray == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                C1448a a = m28861a(jSONArray.optJSONObject(i));
                if (a != null) {
                    arrayList.add(a);
                }
            }
            return arrayList;
        }

        /* renamed from: a */
        public static JSONObject m28864a(C1448a aVar) {
            if (aVar == null) {
                return null;
            }
            try {
                return new JSONObject().put("pn", aVar.f9844a).put("v", aVar.f9845b).put("pk", aVar.f9846c);
            } catch (JSONException e) {
                C1487e.m28689a(e);
                return null;
            }
        }

        /* renamed from: a */
        public static JSONArray m28863a(List<C1448a> list) {
            if (list == null) {
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            for (C1448a aVar : list) {
                jSONArray.put(m28864a(aVar));
            }
            return jSONArray;
        }

        public String toString() {
            return String.valueOf(m28864a(this));
        }
    }
}
