package com.alipay.sdk.data;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.sys.C0978a;
import com.alipay.sdk.sys.C0980b;
import com.alipay.sdk.util.C0986c;
import com.alipay.sdk.util.C0994j;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.data.a */
public final class C0952a {

    /* renamed from: F */
    private static C0952a f975F;

    /* renamed from: A */
    private boolean f976A = true;

    /* renamed from: B */
    private boolean f977B = true;

    /* renamed from: C */
    private boolean f978C = false;

    /* renamed from: D */
    private boolean f979D = false;

    /* renamed from: E */
    private List<C0953a> f980E = null;

    /* renamed from: a */
    public boolean f981a = false;

    /* renamed from: w */
    private int f982w = ConstantUtils.MAX_ITEM_NUM;

    /* renamed from: x */
    private boolean f983x = false;

    /* renamed from: y */
    private String f984y = "https://h5.m.taobao.com/mlapp/olist.html";

    /* renamed from: z */
    private int f985z = 10;

    /* renamed from: a */
    public int mo12674a() {
        int i = this.f982w;
        if (i < 1000 || i > 20000) {
            C0986c.m1315a("DynCon", "time(def) = 10000");
            return ConstantUtils.MAX_ITEM_NUM;
        }
        C0986c.m1315a("DynCon", "time = " + this.f982w);
        return this.f982w;
    }

    /* renamed from: b */
    public boolean mo12676b() {
        return this.f983x;
    }

    /* renamed from: c */
    public boolean mo12677c() {
        return this.f976A;
    }

    /* renamed from: d */
    public boolean mo12678d() {
        return this.f977B;
    }

    /* renamed from: e */
    public String mo12679e() {
        return this.f984y;
    }

    /* renamed from: f */
    public int mo12680f() {
        return this.f985z;
    }

    /* renamed from: g */
    public boolean mo12681g() {
        return this.f978C;
    }

    /* renamed from: h */
    public boolean mo12682h() {
        return this.f979D;
    }

    /* renamed from: i */
    public List<C0953a> mo12683i() {
        return this.f980E;
    }

    /* renamed from: j */
    public static C0952a m1149j() {
        if (f975F == null) {
            f975F = new C0952a();
            f975F.m1150k();
        }
        return f975F;
    }

    /* renamed from: k */
    private void m1150k() {
        m1146a(C0994j.m1346b(C0978a.m1258a(), C0980b.m1275a().mo12715b(), "alipay_cashier_dynamic_config", null));
    }

    /* renamed from: a */
    private void m1146a(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                m1147a(new JSONObject(str));
            } catch (Throwable th) {
                C0986c.m1317a(th);
            }
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: a */
    public void m1145a(C0978a aVar) {
        try {
            C0994j.m1345a(aVar, C0980b.m1275a().mo12715b(), "alipay_cashier_dynamic_config", m1151l().toString());
        } catch (Exception e) {
            C0986c.m1317a(e);
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: b */
    public void m1148b(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject optJSONObject = new JSONObject(str).optJSONObject("st_sdk_config");
                if (optJSONObject != null) {
                    m1147a(optJSONObject);
                } else {
                    C0986c.m1320c("DynCon", "empty config");
                }
            } catch (Throwable th) {
                C0986c.m1317a(th);
            }
        }
    }

    /* renamed from: l */
    private JSONObject m1151l() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("timeout", mo12674a());
        jSONObject.put("h5_port_degrade", mo12676b());
        jSONObject.put("tbreturl", mo12679e());
        jSONObject.put("configQueryInterval", mo12680f());
        jSONObject.put("launchAppSwitch", C0953a.m1164a(mo12683i()));
        jSONObject.put("scheme_pay_2", mo12677c());
        jSONObject.put("intercept_batch", mo12678d());
        jSONObject.put("deg_log_mcgw", mo12681g());
        jSONObject.put("deg_start_srv_first", mo12682h());
        return jSONObject;
    }

    /* renamed from: a */
    private void m1147a(JSONObject jSONObject) {
        this.f982w = jSONObject.optInt("timeout", ConstantUtils.MAX_ITEM_NUM);
        this.f983x = jSONObject.optBoolean("h5_port_degrade", false);
        this.f984y = jSONObject.optString("tbreturl", "https://h5.m.taobao.com/mlapp/olist.html").trim();
        this.f985z = jSONObject.optInt("configQueryInterval", 10);
        this.f980E = C0953a.m1163a(jSONObject.optJSONArray("launchAppSwitch"));
        this.f976A = jSONObject.optBoolean("scheme_pay_2", true);
        this.f977B = jSONObject.optBoolean("intercept_batch", true);
        this.f978C = jSONObject.optBoolean("deg_log_mcgw", false);
        this.f979D = jSONObject.optBoolean("deg_start_srv_first", false);
    }

    /* renamed from: a */
    public void mo12675a(C0978a aVar, Context context) {
        new Thread(new RunnableC0954b(this, aVar, context)).start();
    }

    /* renamed from: com.alipay.sdk.data.a$a */
    public static final class C0953a {

        /* renamed from: a */
        public final String f986a;

        /* renamed from: b */
        public final int f987b;

        /* renamed from: c */
        public final String f988c;

        public C0953a(String str, int i, String str2) {
            this.f986a = str;
            this.f987b = i;
            this.f988c = str2;
        }

        /* renamed from: a */
        public static C0953a m1162a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            return new C0953a(jSONObject.optString("pn"), jSONObject.optInt("v", 0), jSONObject.optString("pk"));
        }

        /* renamed from: a */
        public static List<C0953a> m1163a(JSONArray jSONArray) {
            if (jSONArray == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                C0953a a = m1162a(jSONArray.optJSONObject(i));
                if (a != null) {
                    arrayList.add(a);
                }
            }
            return arrayList;
        }

        /* renamed from: a */
        public static JSONObject m1165a(C0953a aVar) {
            if (aVar == null) {
                return null;
            }
            try {
                return new JSONObject().put("pn", aVar.f986a).put("v", aVar.f987b).put("pk", aVar.f988c);
            } catch (JSONException e) {
                C0986c.m1317a(e);
                return null;
            }
        }

        /* renamed from: a */
        public static JSONArray m1164a(List<C0953a> list) {
            if (list == null) {
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            for (C0953a aVar : list) {
                jSONArray.put(m1165a(aVar));
            }
            return jSONArray;
        }

        public String toString() {
            return String.valueOf(m1165a(this));
        }
    }
}
