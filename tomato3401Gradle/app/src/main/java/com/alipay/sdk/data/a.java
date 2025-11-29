package com.alipay.sdk.data;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.sys.b;
import com.alipay.sdk.util.c;
import com.alipay.sdk.util.j;
import com.tomatolive.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class a {
    private static a F;
    private int w = ConstantUtils.MAX_ITEM_NUM;
    private boolean x = false;
    private String y = "https://h5.m.taobao.com/mlapp/olist.html";
    private int z = 10;
    private boolean A = true;
    private boolean B = true;

    /* renamed from: a  reason: collision with root package name */
    public boolean f375a = false;
    private boolean C = false;
    private boolean D = false;
    private List<C0010a> E = null;

    public int a() {
        int i = this.w;
        if (i < 1000 || i > 20000) {
            c.a("DynCon", "time(def) = 10000");
            return ConstantUtils.MAX_ITEM_NUM;
        }
        c.a("DynCon", "time = " + this.w);
        return this.w;
    }

    public boolean b() {
        return this.x;
    }

    public boolean c() {
        return this.A;
    }

    public boolean d() {
        return this.B;
    }

    public String e() {
        return this.y;
    }

    public int f() {
        return this.z;
    }

    public boolean g() {
        return this.C;
    }

    public boolean h() {
        return this.D;
    }

    public List<C0010a> i() {
        return this.E;
    }

    public static a j() {
        if (F == null) {
            F = new a();
            F.k();
        }
        return F;
    }

    private void k() {
        a(j.b(com.alipay.sdk.sys.a.a(), b.a().b(), "alipay_cashier_dynamic_config", null));
    }

    private void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                a(new JSONObject(str));
            } catch (Throwable th) {
                c.a(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.alipay.sdk.sys.a aVar) {
        try {
            j.a(aVar, b.a().b(), "alipay_cashier_dynamic_config", l().toString());
        } catch (Exception e) {
            c.a(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject optJSONObject = new JSONObject(str).optJSONObject("st_sdk_config");
                if (optJSONObject != null) {
                    a(optJSONObject);
                } else {
                    c.c("DynCon", "empty config");
                }
            } catch (Throwable th) {
                c.a(th);
            }
        }
    }

    private JSONObject l() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("timeout", a());
        jSONObject.put("h5_port_degrade", b());
        jSONObject.put("tbreturl", e());
        jSONObject.put("configQueryInterval", f());
        jSONObject.put("launchAppSwitch", C0010a.a(i()));
        jSONObject.put("scheme_pay_2", c());
        jSONObject.put("intercept_batch", d());
        jSONObject.put("deg_log_mcgw", g());
        jSONObject.put("deg_start_srv_first", h());
        return jSONObject;
    }

    private void a(JSONObject jSONObject) {
        this.w = jSONObject.optInt("timeout", ConstantUtils.MAX_ITEM_NUM);
        this.x = jSONObject.optBoolean("h5_port_degrade", false);
        this.y = jSONObject.optString("tbreturl", "https://h5.m.taobao.com/mlapp/olist.html").trim();
        this.z = jSONObject.optInt("configQueryInterval", 10);
        this.E = C0010a.a(jSONObject.optJSONArray("launchAppSwitch"));
        this.A = jSONObject.optBoolean("scheme_pay_2", true);
        this.B = jSONObject.optBoolean("intercept_batch", true);
        this.C = jSONObject.optBoolean("deg_log_mcgw", false);
        this.D = jSONObject.optBoolean("deg_start_srv_first", false);
    }

    public void a(com.alipay.sdk.sys.a aVar, Context context) {
        new Thread(new b(this, aVar, context)).start();
    }

    /* renamed from: com.alipay.sdk.data.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0010a {

        /* renamed from: a  reason: collision with root package name */
        public final String f376a;

        /* renamed from: b  reason: collision with root package name */
        public final int f377b;
        public final String c;

        public C0010a(String str, int i, String str2) {
            this.f376a = str;
            this.f377b = i;
            this.c = str2;
        }

        public static C0010a a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            return new C0010a(jSONObject.optString("pn"), jSONObject.optInt("v", 0), jSONObject.optString("pk"));
        }

        public static List<C0010a> a(JSONArray jSONArray) {
            if (jSONArray == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                C0010a a2 = a(jSONArray.optJSONObject(i));
                if (a2 != null) {
                    arrayList.add(a2);
                }
            }
            return arrayList;
        }

        public static JSONObject a(C0010a aVar) {
            if (aVar == null) {
                return null;
            }
            try {
                return new JSONObject().put("pn", aVar.f376a).put("v", aVar.f377b).put("pk", aVar.c);
            } catch (JSONException e) {
                c.a(e);
                return null;
            }
        }

        public static JSONArray a(List<C0010a> list) {
            if (list == null) {
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            for (C0010a aVar : list) {
                jSONArray.put(a(aVar));
            }
            return jSONArray;
        }

        public String toString() {
            return String.valueOf(a(this));
        }
    }
}
