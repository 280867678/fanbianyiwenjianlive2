package com.alipay.sdk.p080b;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.p086g.C2773a;
import com.alipay.sdk.p086g.C2775b;
import com.alipay.sdk.util.C2788e;
import com.alipay.sdk.util.C2795k;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.b.a */
/* loaded from: classes2.dex */
public final class C2746a {

    /* renamed from: F */
    private static C2746a f5567F = null;

    /* renamed from: b */
    private static final String f5568b = "DynCon";

    /* renamed from: c */
    private static final int f5569c = 10000;

    /* renamed from: d */
    private static final String f5570d = "https://h5.m.taobao.com/mlapp/olist.html";

    /* renamed from: e */
    private static final int f5571e = 10;

    /* renamed from: f */
    private static final boolean f5572f = true;

    /* renamed from: g */
    private static final boolean f5573g = true;

    /* renamed from: h */
    private static final boolean f5574h = false;

    /* renamed from: i */
    private static final boolean f5575i = false;

    /* renamed from: j */
    private static final int f5576j = 1000;

    /* renamed from: k */
    private static final int f5577k = 20000;

    /* renamed from: l */
    private static final String f5578l = "alipay_cashier_dynamic_config";

    /* renamed from: m */
    private static final String f5579m = "timeout";

    /* renamed from: n */
    private static final String f5580n = "h5_port_degrade";

    /* renamed from: o */
    private static final String f5581o = "st_sdk_config";

    /* renamed from: p */
    private static final String f5582p = "tbreturl";

    /* renamed from: q */
    private static final String f5583q = "launchAppSwitch";

    /* renamed from: r */
    private static final String f5584r = "configQueryInterval";

    /* renamed from: s */
    private static final String f5585s = "deg_log_mcgw";

    /* renamed from: t */
    private static final String f5586t = "deg_start_srv_first";

    /* renamed from: u */
    private static final String f5587u = "scheme_pay_2";

    /* renamed from: v */
    private static final String f5588v = "intercept_batch";

    /* renamed from: w */
    private int f5595w = 10000;

    /* renamed from: x */
    private boolean f5596x = false;

    /* renamed from: y */
    private String f5597y = f5570d;

    /* renamed from: z */
    private int f5598z = 10;

    /* renamed from: A */
    private boolean f5589A = true;

    /* renamed from: B */
    private boolean f5590B = true;

    /* renamed from: a */
    public boolean f5594a = false;

    /* renamed from: C */
    private boolean f5591C = false;

    /* renamed from: D */
    private boolean f5592D = false;

    /* renamed from: E */
    private List<C2747a> f5593E = null;

    /* renamed from: a */
    public int m66779a() {
        int i = this.f5595w;
        if (i < 1000 || i > f5577k) {
            C2788e.m66579a(f5568b, "time(def) = 10000");
            return 10000;
        }
        C2788e.m66579a(f5568b, "time = " + this.f5595w);
        return this.f5595w;
    }

    /* renamed from: b */
    public boolean m66771b() {
        return this.f5596x;
    }

    /* renamed from: c */
    public boolean m66769c() {
        return this.f5589A;
    }

    /* renamed from: d */
    public boolean m66768d() {
        return this.f5590B;
    }

    /* renamed from: e */
    public String m66767e() {
        return this.f5597y;
    }

    /* renamed from: f */
    public int m66766f() {
        return this.f5598z;
    }

    /* renamed from: g */
    public boolean m66765g() {
        return this.f5591C;
    }

    /* renamed from: h */
    public boolean m66764h() {
        return this.f5592D;
    }

    /* renamed from: i */
    public List<C2747a> m66763i() {
        return this.f5593E;
    }

    /* renamed from: a */
    public void m66772a(boolean z) {
        this.f5594a = z;
    }

    /* renamed from: j */
    public static C2746a m66762j() {
        if (f5567F == null) {
            f5567F = new C2746a();
            f5567F.m66761k();
        }
        return f5567F;
    }

    /* renamed from: k */
    private void m66761k() {
        m66774a(C2795k.m66549b(C2773a.m66679a(), C2775b.m66662a().m66660b(), f5578l, null));
    }

    /* renamed from: a */
    private void m66774a(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                m66773a(new JSONObject(str));
            } catch (Throwable th) {
                C2788e.m66577a(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m66776a(C2773a aVar) {
        try {
            C2795k.m66551a(aVar, C2775b.m66662a().m66660b(), f5578l, m66760l().toString());
        } catch (Exception e) {
            C2788e.m66577a(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m66770b(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject optJSONObject = new JSONObject(str).optJSONObject(f5581o);
                if (optJSONObject != null) {
                    m66773a(optJSONObject);
                } else {
                    C2788e.m66574c(f5568b, "empty config");
                }
            } catch (Throwable th) {
                C2788e.m66577a(th);
            }
        }
    }

    /* renamed from: l */
    private JSONObject m66760l() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(f5579m, m66779a());
        jSONObject.put(f5580n, m66771b());
        jSONObject.put(f5582p, m66767e());
        jSONObject.put(f5584r, m66766f());
        jSONObject.put(f5583q, C2747a.m66758a(m66763i()));
        jSONObject.put(f5587u, m66769c());
        jSONObject.put(f5588v, m66768d());
        jSONObject.put(f5585s, m66765g());
        jSONObject.put(f5586t, m66764h());
        return jSONObject;
    }

    /* renamed from: a */
    private void m66773a(JSONObject jSONObject) {
        this.f5595w = jSONObject.optInt(f5579m, 10000);
        this.f5596x = jSONObject.optBoolean(f5580n, false);
        this.f5597y = jSONObject.optString(f5582p, f5570d).trim();
        this.f5598z = jSONObject.optInt(f5584r, 10);
        this.f5593E = C2747a.m66757a(jSONObject.optJSONArray(f5583q));
        this.f5589A = jSONObject.optBoolean(f5587u, true);
        this.f5590B = jSONObject.optBoolean(f5588v, true);
        this.f5591C = jSONObject.optBoolean(f5585s, false);
        this.f5592D = jSONObject.optBoolean(f5586t, false);
    }

    /* renamed from: a */
    public void m66775a(C2773a aVar, Context context) {
        new Thread(new RunnableC2748b(this, aVar, context)).start();
    }

    /* renamed from: com.alipay.sdk.b.a$a */
    /* loaded from: classes2.dex */
    public static final class C2747a {

        /* renamed from: a */
        public final String f5599a;

        /* renamed from: b */
        public final int f5600b;

        /* renamed from: c */
        public final String f5601c;

        public C2747a(String str, int i, String str2) {
            this.f5599a = str;
            this.f5600b = i;
            this.f5601c = str2;
        }

        /* renamed from: a */
        public static C2747a m66756a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            return new C2747a(jSONObject.optString("pn"), jSONObject.optInt("v", 0), jSONObject.optString("pk"));
        }

        /* renamed from: a */
        public static List<C2747a> m66757a(JSONArray jSONArray) {
            if (jSONArray == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                C2747a a = m66756a(jSONArray.optJSONObject(i));
                if (a != null) {
                    arrayList.add(a);
                }
            }
            return arrayList;
        }

        /* renamed from: a */
        public static JSONObject m66759a(C2747a aVar) {
            if (aVar == null) {
                return null;
            }
            try {
                return new JSONObject().put("pn", aVar.f5599a).put("v", aVar.f5600b).put("pk", aVar.f5601c);
            } catch (JSONException e) {
                C2788e.m66577a(e);
                return null;
            }
        }

        /* renamed from: a */
        public static JSONArray m66758a(List<C2747a> list) {
            if (list == null) {
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            for (C2747a aVar : list) {
                jSONArray.put(m66759a(aVar));
            }
            return jSONArray;
        }

        public String toString() {
            return String.valueOf(m66759a(this));
        }
    }
}
