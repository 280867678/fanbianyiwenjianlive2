package com.alipay.sdk.data;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.packet.C2593b;
import com.alipay.sdk.packet.impl.C2598b;
import com.alipay.sdk.sys.C2605a;
import com.alipay.sdk.sys.C2607b;
import com.alipay.sdk.util.C2613c;
import com.alipay.sdk.util.C2621g;
import de.robv.android.xposed.callbacks.XCallback;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.data.a */
/* loaded from: classes.dex */
public final class C2578a {

    /* renamed from: a */
    public static C2578a f8844a;

    /* renamed from: b */
    public int f8845b = XCallback.PRIORITY_HIGHEST;

    /* renamed from: c */
    public boolean f8846c = false;

    /* renamed from: d */
    public String f8847d = "https://h5.m.taobao.com/mlapp/olist.html";

    /* renamed from: e */
    public int f8848e = 10;

    /* renamed from: f */
    public boolean f8849f = true;

    /* renamed from: g */
    public boolean f8850g = true;

    /* renamed from: h */
    public boolean f8851h = false;

    /* renamed from: i */
    public boolean f8852i = false;

    /* renamed from: j */
    public boolean f8853j = true;

    /* renamed from: k */
    public boolean f8854k = true;

    /* renamed from: l */
    public String f8855l = "";

    /* renamed from: m */
    public boolean f8856m = false;

    /* renamed from: n */
    public boolean f8857n = false;

    /* renamed from: o */
    public boolean f8858o = false;

    /* renamed from: p */
    public boolean f8859p = false;

    /* renamed from: q */
    public List<C2580a> f8860q = null;

    /* renamed from: p */
    public static C2578a m35606p() {
        if (f8844a == null) {
            f8844a = new C2578a();
            f8844a.m35605q();
        }
        return f8844a;
    }

    /* renamed from: b */
    public boolean m35621b() {
        return this.f8846c;
    }

    /* renamed from: c */
    public boolean m35619c() {
        return this.f8849f;
    }

    /* renamed from: d */
    public boolean m35618d() {
        return this.f8850g;
    }

    /* renamed from: e */
    public String m35617e() {
        return this.f8847d;
    }

    /* renamed from: f */
    public int m35616f() {
        return this.f8848e;
    }

    /* renamed from: g */
    public boolean m35615g() {
        return this.f8852i;
    }

    /* renamed from: h */
    public boolean m35614h() {
        return this.f8853j;
    }

    /* renamed from: i */
    public boolean m35613i() {
        return this.f8854k;
    }

    /* renamed from: j */
    public String m35612j() {
        return this.f8855l;
    }

    /* renamed from: k */
    public boolean m35611k() {
        return this.f8856m;
    }

    /* renamed from: l */
    public boolean m35610l() {
        return this.f8857n;
    }

    /* renamed from: m */
    public boolean m35609m() {
        return this.f8858o;
    }

    /* renamed from: n */
    public boolean m35608n() {
        return this.f8859p;
    }

    /* renamed from: o */
    public List<C2580a> m35607o() {
        return this.f8860q;
    }

    /* renamed from: q */
    public final void m35605q() {
        m35623a(C2621g.m35436b(C2605a.m35522a(), C2607b.m35503a().m35501b(), "alipay_cashier_dynamic_config", null));
    }

    /* renamed from: r */
    public final JSONObject m35604r() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("timeout", m35628a());
        jSONObject.put("h5_port_degrade", m35621b());
        jSONObject.put("tbreturl", m35617e());
        jSONObject.put("configQueryInterval", m35616f());
        jSONObject.put("launchAppSwitch", C2580a.m35602a(m35607o()));
        jSONObject.put("scheme_pay_2", m35619c());
        jSONObject.put("intercept_batch", m35618d());
        jSONObject.put("deg_log_mcgw", m35615g());
        jSONObject.put("deg_start_srv_first", m35614h());
        jSONObject.put("prev_jump_dual", m35613i());
        jSONObject.put("use_sc_only", m35612j());
        jSONObject.put("bind_use_imp", m35611k());
        jSONObject.put("retry_bnd_once", m35610l());
        jSONObject.put("skip_trans", m35609m());
        jSONObject.put("up_before_pay", m35608n());
        return jSONObject;
    }

    /* renamed from: b */
    public final void m35620b(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject optJSONObject = new JSONObject(str).optJSONObject("st_sdk_config");
                if (optJSONObject != null) {
                    m35622a(optJSONObject);
                } else {
                    C2613c.m35463c("DynCon", "empty config");
                }
            } catch (Throwable th) {
                C2613c.m35466a(th);
            }
        }
    }

    /* renamed from: com.alipay.sdk.data.a$a */
    /* loaded from: classes.dex */
    public static final class C2580a {

        /* renamed from: a */
        public final String f8864a;

        /* renamed from: b */
        public final int f8865b;

        /* renamed from: c */
        public final String f8866c;

        public C2580a(String str, int i, String str2) {
            this.f8864a = str;
            this.f8865b = i;
            this.f8866c = str2;
        }

        /* renamed from: a */
        public static C2580a m35600a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            return new C2580a(jSONObject.optString("pn"), jSONObject.optInt("v", 0), jSONObject.optString("pk"));
        }

        public String toString() {
            return String.valueOf(m35603a(this));
        }

        /* renamed from: a */
        public static List<C2580a> m35601a(JSONArray jSONArray) {
            if (jSONArray == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                C2580a a = m35600a(jSONArray.optJSONObject(i));
                if (a != null) {
                    arrayList.add(a);
                }
            }
            return arrayList;
        }

        /* renamed from: a */
        public static JSONObject m35603a(C2580a aVar) {
            if (aVar == null) {
                return null;
            }
            try {
                return new JSONObject().put("pn", aVar.f8864a).put("v", aVar.f8865b).put("pk", aVar.f8866c);
            } catch (JSONException e) {
                C2613c.m35466a(e);
                return null;
            }
        }

        /* renamed from: a */
        public static JSONArray m35602a(List<C2580a> list) {
            if (list == null) {
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            for (C2580a aVar : list) {
                jSONArray.put(m35603a(aVar));
            }
            return jSONArray;
        }
    }

    /* renamed from: a */
    public int m35628a() {
        int i = this.f8845b;
        if (i < 1000 || i > 20000) {
            C2613c.m35468a("DynCon", "time(def) = 10000");
            return XCallback.PRIORITY_HIGHEST;
        }
        C2613c.m35468a("DynCon", "time = " + this.f8845b);
        return this.f8845b;
    }

    /* renamed from: a */
    public final void m35623a(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                m35622a(new JSONObject(str));
            } catch (Throwable th) {
                C2613c.m35466a(th);
            }
        }
    }

    /* renamed from: a */
    public final void m35625a(C2605a aVar) {
        try {
            C2621g.m35437a(aVar, C2607b.m35503a().m35501b(), "alipay_cashier_dynamic_config", m35604r().toString());
        } catch (Exception e) {
            C2613c.m35466a(e);
        }
    }

    /* renamed from: a */
    public final void m35622a(JSONObject jSONObject) {
        this.f8845b = jSONObject.optInt("timeout", XCallback.PRIORITY_HIGHEST);
        this.f8846c = jSONObject.optBoolean("h5_port_degrade", false);
        this.f8847d = jSONObject.optString("tbreturl", "https://h5.m.taobao.com/mlapp/olist.html").trim();
        this.f8848e = jSONObject.optInt("configQueryInterval", 10);
        this.f8860q = C2580a.m35601a(jSONObject.optJSONArray("launchAppSwitch"));
        this.f8849f = jSONObject.optBoolean("scheme_pay_2", true);
        this.f8850g = jSONObject.optBoolean("intercept_batch", true);
        this.f8852i = jSONObject.optBoolean("deg_log_mcgw", false);
        this.f8853j = jSONObject.optBoolean("deg_start_srv_first", true);
        this.f8854k = jSONObject.optBoolean("prev_jump_dual", true);
        this.f8855l = jSONObject.optString("use_sc_only", "");
        this.f8856m = jSONObject.optBoolean("bind_use_imp", false);
        this.f8857n = jSONObject.optBoolean("retry_bnd_once", false);
        this.f8858o = jSONObject.optBoolean("skip_trans", false);
        this.f8859p = jSONObject.optBoolean("up_before_pay", false);
    }

    /* renamed from: a */
    public void m35624a(final C2605a aVar, final Context context) {
        new Thread(new Runnable() { // from class: com.alipay.sdk.data.a.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C2593b a = new C2598b().m35541a(aVar, context);
                    if (a != null) {
                        C2578a.this.m35620b(a.m35555b());
                        C2578a.this.m35625a(C2605a.m35522a());
                    }
                } catch (Throwable th) {
                    C2613c.m35466a(th);
                }
            }
        }).start();
    }
}
