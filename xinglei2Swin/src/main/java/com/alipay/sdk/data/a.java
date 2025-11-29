package com.alipay.sdk.data;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.sys.b;
import com.alipay.sdk.util.c;
import com.alipay.sdk.util.j;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class a {
    private static a F = null;
    private static final String b = "DynCon";
    private static final int c = 10000;
    private static final String d = "https://h5.m.taobao.com/mlapp/olist.html";
    private static final int e = 10;
    private static final boolean f = true;
    private static final boolean g = true;
    private static final boolean h = false;
    private static final boolean i = false;
    private static final int j = 1000;
    private static final int k = 20000;
    private static final String l = "alipay_cashier_dynamic_config";
    private static final String m = "timeout";
    private static final String n = "h5_port_degrade";
    private static final String o = "st_sdk_config";
    private static final String p = "tbreturl";
    private static final String q = "launchAppSwitch";
    private static final String r = "configQueryInterval";
    private static final String s = "deg_log_mcgw";
    private static final String t = "deg_start_srv_first";
    private static final String u = "scheme_pay_2";
    private static final String v = "intercept_batch";
    private boolean A = true;
    private boolean B = true;
    private boolean C = false;
    private boolean D = false;
    private List<a> E = null;
    public boolean a = false;
    private int w = 10000;
    private boolean x = false;
    private String y = d;
    private int z = 10;

    public static final class a {
        public final String a;
        public final int b;
        public final String c;

        public a(String str, int i, String str2) {
            this.a = str;
            this.b = i;
            this.c = str2;
        }

        public static a a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            return new a(jSONObject.optString("pn"), jSONObject.optInt("v", 0), jSONObject.optString("pk"));
        }

        public static List<a> a(JSONArray jSONArray) {
            if (jSONArray == null) {
                return null;
            }
            List arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                a a = a(jSONArray.optJSONObject(i));
                if (a != null) {
                    arrayList.add(a);
                }
            }
            return arrayList;
        }

        public static JSONObject a(a aVar) {
            if (aVar == null) {
                return null;
            }
            try {
                return new JSONObject().put("pn", aVar.a).put("v", aVar.b).put("pk", aVar.c);
            } catch (Throwable e) {
                c.a(e);
                return null;
            }
        }

        public static JSONArray a(List<a> list) {
            if (list == null) {
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            for (a a : list) {
                jSONArray.put(a(a));
            }
            return jSONArray;
        }

        public String toString() {
            return String.valueOf(a(this));
        }
    }

    public int a() {
        int i = this.w;
        String str = b;
        if (i >= 1000) {
            if (i <= 20000) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("time = ");
                stringBuilder.append(this.w);
                c.a(str, stringBuilder.toString());
                return this.w;
            }
        }
        c.a(str, "time(def) = 10000");
        return 10000;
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

    public List<a> i() {
        return this.E;
    }

    public void a(boolean z) {
        this.a = z;
    }

    public static a j() {
        if (F == null) {
            F = new a();
            F.k();
        }
        return F;
    }

    private void k() {
        a(j.b(com.alipay.sdk.sys.a.a(), b.a().b(), l, null));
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

    private void a(com.alipay.sdk.sys.a aVar) {
        try {
            j.a(aVar, b.a().b(), l, l().toString());
        } catch (Throwable e) {
            c.a(e);
        }
    }

    private void b(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject optJSONObject = new JSONObject(str).optJSONObject(o);
                if (optJSONObject != null) {
                    a(optJSONObject);
                } else {
                    c.c(b, "empty config");
                }
            } catch (Throwable th) {
                c.a(th);
            }
        }
    }

    private JSONObject l() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(m, a());
        jSONObject.put(n, b());
        jSONObject.put(p, e());
        jSONObject.put(r, f());
        jSONObject.put(q, a.a(i()));
        jSONObject.put(u, c());
        jSONObject.put(v, d());
        jSONObject.put(s, g());
        jSONObject.put(t, h());
        return jSONObject;
    }

    private void a(JSONObject jSONObject) {
        this.w = jSONObject.optInt(m, 10000);
        this.x = jSONObject.optBoolean(n, false);
        this.y = jSONObject.optString(p, d).trim();
        this.z = jSONObject.optInt(r, 10);
        this.E = a.a(jSONObject.optJSONArray(q));
        this.A = jSONObject.optBoolean(u, true);
        this.B = jSONObject.optBoolean(v, true);
        this.C = jSONObject.optBoolean(s, false);
        this.D = jSONObject.optBoolean(t, false);
    }

    public void a(com.alipay.sdk.sys.a aVar, Context context) {
        new Thread(new b(this, aVar, context)).start();
    }
}
