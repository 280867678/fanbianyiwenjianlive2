package c.a.b.d;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.util.e;
import com.alipay.sdk.util.h;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class a {
    private static final boolean A = false;
    private static final boolean B = false;
    private static final boolean C = false;
    private static final boolean D = false;
    private static final int E = 1000;
    private static final int F = 20000;
    private static final String G = "alipay_cashier_dynamic_config";
    private static final String H = "timeout";
    private static final String I = "h5_port_degrade";
    private static final String J = "st_sdk_config";
    private static final String K = "tbreturl";
    private static final String L = "launchAppSwitch";
    private static final String M = "configQueryInterval";
    private static final String N = "deg_log_mcgw";
    private static final String O = "deg_start_srv_first";
    private static final String P = "prev_jump_dual";
    private static final String Q = "use_sc_only";
    private static final String R = "bind_use_imp";
    private static final String S = "retry_bnd_once";
    private static final String T = "skip_trans";
    private static final String U = "up_before_pay";
    private static final String V = "scheme_pay_2";
    private static final String W = "intercept_batch";
    private static a X = null;
    private static final String q = "DynCon";
    private static final int r = 10000;
    private static final String s = "https://h5.m.taobao.com/mlapp/olist.html";
    private static final int t = 10;
    private static final boolean u = true;
    private static final boolean v = true;
    private static final boolean w = false;
    private static final boolean x = true;
    private static final boolean y = true;
    private static final String z = "";

    /* renamed from: a  reason: collision with root package name */
    private int f2590a = 10000;

    /* renamed from: b  reason: collision with root package name */
    private boolean f2591b = false;

    /* renamed from: c  reason: collision with root package name */
    private String f2592c = s;

    /* renamed from: d  reason: collision with root package name */
    private int f2593d = 10;
    private boolean e = true;
    private boolean f = true;
    public boolean g = false;
    private boolean h = false;
    private boolean i = true;
    private boolean j = true;
    private String k = "";
    private boolean l = false;
    private boolean m = false;
    private boolean n = false;
    private boolean o = false;
    private List<b> p = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.a.b.d.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0088a implements Runnable {
        final /* synthetic */ c.a.b.i.a o0;
        final /* synthetic */ Context p0;

        RunnableC0088a(c.a.b.i.a aVar, Context context) {
            this.o0 = aVar;
            this.p0 = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                c.a.b.h.b a2 = new c.a.b.h.f.b().a(this.o0, this.p0);
                if (a2 != null) {
                    a.this.b(a2.b());
                    a.this.a(c.a.b.i.a.d());
                }
            } catch (Throwable th) {
                e.a(th);
            }
        }
    }

    public static a p() {
        if (X == null) {
            X = new a();
            X.q();
        }
        return X;
    }

    private void q() {
        a(h.b(c.a.b.i.a.d(), c.a.b.i.b.d().a(), G, null));
    }

    private JSONObject r() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(H, a());
        jSONObject.put(I, b());
        jSONObject.put(K, e());
        jSONObject.put(M, f());
        jSONObject.put(L, b.a(o()));
        jSONObject.put(V, c());
        jSONObject.put(W, d());
        jSONObject.put(N, g());
        jSONObject.put(O, h());
        jSONObject.put(P, i());
        jSONObject.put(Q, j());
        jSONObject.put(R, k());
        jSONObject.put(S, l());
        jSONObject.put(T, m());
        jSONObject.put(U, n());
        return jSONObject;
    }

    public boolean b() {
        return this.f2591b;
    }

    public boolean c() {
        return this.e;
    }

    public boolean d() {
        return this.f;
    }

    public String e() {
        return this.f2592c;
    }

    public int f() {
        return this.f2593d;
    }

    public boolean g() {
        return this.h;
    }

    public boolean h() {
        return this.i;
    }

    public boolean i() {
        return this.j;
    }

    public String j() {
        return this.k;
    }

    public boolean k() {
        return this.l;
    }

    public boolean l() {
        return this.m;
    }

    public boolean m() {
        return this.n;
    }

    public boolean n() {
        return this.o;
    }

    public List<b> o() {
        return this.p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject optJSONObject = new JSONObject(str).optJSONObject(J);
                if (optJSONObject != null) {
                    a(optJSONObject);
                } else {
                    e.c(q, "empty config");
                }
            } catch (Throwable th) {
                e.a(th);
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final String f2594a;

        /* renamed from: b  reason: collision with root package name */
        public final int f2595b;

        /* renamed from: c  reason: collision with root package name */
        public final String f2596c;

        public b(String str, int i, String str2) {
            this.f2594a = str;
            this.f2595b = i;
            this.f2596c = str2;
        }

        public static b a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            return new b(jSONObject.optString("pn"), jSONObject.optInt("v", 0), jSONObject.optString("pk"));
        }

        public String toString() {
            return String.valueOf(a(this));
        }

        public static List<b> a(JSONArray jSONArray) {
            if (jSONArray == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                b a2 = a(jSONArray.optJSONObject(i));
                if (a2 != null) {
                    arrayList.add(a2);
                }
            }
            return arrayList;
        }

        public static JSONObject a(b bVar) {
            if (bVar == null) {
                return null;
            }
            try {
                return new JSONObject().put("pn", bVar.f2594a).put("v", bVar.f2595b).put("pk", bVar.f2596c);
            } catch (JSONException e) {
                e.a(e);
                return null;
            }
        }

        public static JSONArray a(List<b> list) {
            if (list == null) {
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            for (b bVar : list) {
                jSONArray.put(a(bVar));
            }
            return jSONArray;
        }
    }

    public int a() {
        int i = this.f2590a;
        if (i < 1000 || i > F) {
            e.a(q, "time(def) = 10000");
            return 10000;
        }
        e.a(q, "time = " + this.f2590a);
        return this.f2590a;
    }

    public void a(boolean z2) {
        this.g = z2;
    }

    private void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                a(new JSONObject(str));
            } catch (Throwable th) {
                e.a(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(c.a.b.i.a aVar) {
        try {
            h.a(aVar, c.a.b.i.b.d().a(), G, r().toString());
        } catch (Exception e) {
            e.a(e);
        }
    }

    private void a(JSONObject jSONObject) {
        this.f2590a = jSONObject.optInt(H, 10000);
        this.f2591b = jSONObject.optBoolean(I, false);
        this.f2592c = jSONObject.optString(K, s).trim();
        this.f2593d = jSONObject.optInt(M, 10);
        this.p = b.a(jSONObject.optJSONArray(L));
        this.e = jSONObject.optBoolean(V, true);
        this.f = jSONObject.optBoolean(W, true);
        this.h = jSONObject.optBoolean(N, false);
        this.i = jSONObject.optBoolean(O, true);
        this.j = jSONObject.optBoolean(P, true);
        this.k = jSONObject.optString(Q, "");
        this.l = jSONObject.optBoolean(R, false);
        this.m = jSONObject.optBoolean(S, false);
        this.n = jSONObject.optBoolean(T, false);
        this.o = jSONObject.optBoolean(U, false);
    }

    public void a(c.a.b.i.a aVar, Context context) {
        new Thread(new RunnableC0088a(aVar, context)).start();
    }
}
