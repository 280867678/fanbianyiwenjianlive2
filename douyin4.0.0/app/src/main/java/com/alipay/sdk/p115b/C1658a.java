package com.alipay.sdk.p115b;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.p119f.C1681b;
import com.alipay.sdk.p119f.p120a.C1676b;
import com.alipay.sdk.p121g.C1685a;
import com.alipay.sdk.p121g.C1687b;
import com.alipay.sdk.util.C1699e;
import com.alipay.sdk.util.C1706h;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.b.a */
/* loaded from: classes.dex */
public final class C1658a {

    /* renamed from: A */
    private static final String f11321A = "prev_jump_dual";

    /* renamed from: B */
    private static final String f11322B = "use_sc_only";

    /* renamed from: C */
    private static final String f11323C = "bind_use_imp";

    /* renamed from: D */
    private static final String f11324D = "retry_bnd_once";

    /* renamed from: E */
    private static final String f11325E = "skip_trans";

    /* renamed from: F */
    private static final String f11326F = "up_before_pay";

    /* renamed from: G */
    private static final String f11327G = "scheme_pay_2";

    /* renamed from: H */
    private static final String f11328H = "intercept_batch";

    /* renamed from: X */
    private static C1658a f11329X = null;

    /* renamed from: b */
    private static final String f11330b = "DynCon";

    /* renamed from: c */
    private static final int f11331c = 10000;

    /* renamed from: d */
    private static final String f11332d = "https://h5.m.taobao.com/mlapp/olist.html";

    /* renamed from: e */
    private static final int f11333e = 10;

    /* renamed from: f */
    private static final boolean f11334f = true;

    /* renamed from: g */
    private static final boolean f11335g = true;

    /* renamed from: h */
    private static final boolean f11336h = false;

    /* renamed from: i */
    private static final boolean f11337i = true;

    /* renamed from: j */
    private static final boolean f11338j = true;

    /* renamed from: k */
    private static final String f11339k = "";

    /* renamed from: l */
    private static final boolean f11340l = false;

    /* renamed from: m */
    private static final boolean f11341m = false;

    /* renamed from: n */
    private static final boolean f11342n = false;

    /* renamed from: o */
    private static final boolean f11343o = false;

    /* renamed from: p */
    private static final int f11344p = 1000;

    /* renamed from: q */
    private static final int f11345q = 20000;

    /* renamed from: r */
    private static final String f11346r = "alipay_cashier_dynamic_config";

    /* renamed from: s */
    private static final String f11347s = "timeout";

    /* renamed from: t */
    private static final String f11348t = "h5_port_degrade";

    /* renamed from: u */
    private static final String f11349u = "st_sdk_config";

    /* renamed from: v */
    private static final String f11350v = "tbreturl";

    /* renamed from: w */
    private static final String f11351w = "launchAppSwitch";

    /* renamed from: x */
    private static final String f11352x = "configQueryInterval";

    /* renamed from: y */
    private static final String f11353y = "deg_log_mcgw";

    /* renamed from: z */
    private static final String f11354z = "deg_start_srv_first";

    /* renamed from: I */
    private int f11355I = 10000;

    /* renamed from: J */
    private boolean f11356J = false;

    /* renamed from: K */
    private String f11357K = f11332d;

    /* renamed from: L */
    private int f11358L = 10;

    /* renamed from: M */
    private boolean f11359M = true;

    /* renamed from: N */
    private boolean f11360N = true;

    /* renamed from: a */
    public boolean f11370a = false;

    /* renamed from: O */
    private boolean f11361O = false;

    /* renamed from: P */
    private boolean f11362P = true;

    /* renamed from: Q */
    private boolean f11363Q = true;

    /* renamed from: R */
    private String f11364R = "";

    /* renamed from: S */
    private boolean f11365S = false;

    /* renamed from: T */
    private boolean f11366T = false;

    /* renamed from: U */
    private boolean f11367U = false;

    /* renamed from: V */
    private boolean f11368V = false;

    /* renamed from: W */
    private List<C1660a> f11369W = null;

    /* renamed from: a */
    public int m32734a() {
        int i = this.f11355I;
        if (i < 1000 || i > f11345q) {
            C1699e.m32535a(f11330b, "time(def) = 10000");
            return 10000;
        }
        C1699e.m32535a(f11330b, "time = " + this.f11355I);
        return this.f11355I;
    }

    /* renamed from: b */
    public boolean m32726b() {
        return this.f11356J;
    }

    /* renamed from: c */
    public boolean m32724c() {
        return this.f11359M;
    }

    /* renamed from: d */
    public boolean m32723d() {
        return this.f11360N;
    }

    /* renamed from: e */
    public String m32722e() {
        return this.f11357K;
    }

    /* renamed from: f */
    public int m32721f() {
        return this.f11358L;
    }

    /* renamed from: g */
    public boolean m32720g() {
        return this.f11361O;
    }

    /* renamed from: h */
    public boolean m32719h() {
        return this.f11362P;
    }

    /* renamed from: i */
    public boolean m32718i() {
        return this.f11363Q;
    }

    /* renamed from: j */
    public String m32717j() {
        return this.f11364R;
    }

    /* renamed from: k */
    public boolean m32716k() {
        return this.f11365S;
    }

    /* renamed from: l */
    public boolean m32715l() {
        return this.f11366T;
    }

    /* renamed from: m */
    public boolean m32714m() {
        return this.f11367U;
    }

    /* renamed from: n */
    public boolean m32713n() {
        return this.f11368V;
    }

    /* renamed from: o */
    public List<C1660a> m32712o() {
        return this.f11369W;
    }

    /* renamed from: a */
    public void m32727a(boolean z) {
        this.f11370a = z;
    }

    /* renamed from: p */
    public static C1658a m32711p() {
        if (f11329X == null) {
            f11329X = new C1658a();
            f11329X.m32710q();
        }
        return f11329X;
    }

    /* renamed from: q */
    private void m32710q() {
        m32729a(C1706h.m32504b(C1685a.m32631a(), C1687b.m32612a().m32610b(), f11346r, null));
    }

    /* renamed from: a */
    private void m32729a(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                m32728a(new JSONObject(str));
            } catch (Throwable th) {
                C1699e.m32533a(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m32731a(C1685a aVar) {
        try {
            C1706h.m32506a(aVar, C1687b.m32612a().m32610b(), f11346r, m32709r().toString());
        } catch (Exception e) {
            C1699e.m32533a(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m32725b(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject optJSONObject = new JSONObject(str).optJSONObject(f11349u);
                if (optJSONObject != null) {
                    m32728a(optJSONObject);
                } else {
                    C1699e.m32530c(f11330b, "empty config");
                }
            } catch (Throwable th) {
                C1699e.m32533a(th);
            }
        }
    }

    /* renamed from: r */
    private JSONObject m32709r() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(f11347s, m32734a());
        jSONObject.put(f11348t, m32726b());
        jSONObject.put(f11350v, m32722e());
        jSONObject.put(f11352x, m32721f());
        jSONObject.put(f11351w, C1660a.m32707a(m32712o()));
        jSONObject.put(f11327G, m32724c());
        jSONObject.put(f11328H, m32723d());
        jSONObject.put(f11353y, m32720g());
        jSONObject.put(f11354z, m32719h());
        jSONObject.put(f11321A, m32718i());
        jSONObject.put(f11322B, m32717j());
        jSONObject.put(f11323C, m32716k());
        jSONObject.put(f11324D, m32715l());
        jSONObject.put(f11325E, m32714m());
        jSONObject.put(f11326F, m32713n());
        return jSONObject;
    }

    /* renamed from: a */
    private void m32728a(JSONObject jSONObject) {
        this.f11355I = jSONObject.optInt(f11347s, 10000);
        this.f11356J = jSONObject.optBoolean(f11348t, false);
        this.f11357K = jSONObject.optString(f11350v, f11332d).trim();
        this.f11358L = jSONObject.optInt(f11352x, 10);
        this.f11369W = C1660a.m32706a(jSONObject.optJSONArray(f11351w));
        this.f11359M = jSONObject.optBoolean(f11327G, true);
        this.f11360N = jSONObject.optBoolean(f11328H, true);
        this.f11361O = jSONObject.optBoolean(f11353y, false);
        this.f11362P = jSONObject.optBoolean(f11354z, true);
        this.f11363Q = jSONObject.optBoolean(f11321A, true);
        this.f11364R = jSONObject.optString(f11322B, "");
        this.f11365S = jSONObject.optBoolean(f11323C, false);
        this.f11366T = jSONObject.optBoolean(f11324D, false);
        this.f11367U = jSONObject.optBoolean(f11325E, false);
        this.f11368V = jSONObject.optBoolean(f11326F, false);
    }

    /* renamed from: a */
    public void m32730a(final C1685a aVar, final Context context) {
        new Thread(new Runnable() { // from class: com.alipay.sdk.b.a.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C1681b a = new C1676b().m32642a(aVar, context);
                    if (a != null) {
                        C1658a.this.m32725b(a.m32657b());
                        C1658a.this.m32731a(C1685a.m32631a());
                    }
                } catch (Throwable th) {
                    C1699e.m32533a(th);
                }
            }
        }).start();
    }

    /* renamed from: com.alipay.sdk.b.a$a */
    /* loaded from: classes.dex */
    public static final class C1660a {

        /* renamed from: a */
        public final String f11374a;

        /* renamed from: b */
        public final int f11375b;

        /* renamed from: c */
        public final String f11376c;

        public C1660a(String str, int i, String str2) {
            this.f11374a = str;
            this.f11375b = i;
            this.f11376c = str2;
        }

        /* renamed from: a */
        public static C1660a m32705a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            return new C1660a(jSONObject.optString("pn"), jSONObject.optInt("v", 0), jSONObject.optString("pk"));
        }

        /* renamed from: a */
        public static List<C1660a> m32706a(JSONArray jSONArray) {
            if (jSONArray == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                C1660a a = m32705a(jSONArray.optJSONObject(i));
                if (a != null) {
                    arrayList.add(a);
                }
            }
            return arrayList;
        }

        /* renamed from: a */
        public static JSONObject m32708a(C1660a aVar) {
            if (aVar == null) {
                return null;
            }
            try {
                return new JSONObject().put("pn", aVar.f11374a).put("v", aVar.f11375b).put("pk", aVar.f11376c);
            } catch (JSONException e) {
                C1699e.m32533a(e);
                return null;
            }
        }

        /* renamed from: a */
        public static JSONArray m32707a(List<C1660a> list) {
            if (list == null) {
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            for (C1660a aVar : list) {
                jSONArray.put(m32708a(aVar));
            }
            return jSONArray;
        }

        public String toString() {
            return String.valueOf(m32708a(this));
        }
    }
}
