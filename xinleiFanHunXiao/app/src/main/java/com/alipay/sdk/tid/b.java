package com.alipay.sdk.tid;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alipay.sdk.app.OpenAuthTask;
import com.alipay.sdk.util.c;
import java.util.Random;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class b {
    public static final String a = "alipay_tid_storage";
    public static final String b = "tidinfo";
    public static final String c = "upgraded_from_db";
    public static final String d = "tid";
    public static final String e = "client_key";
    public static final String f = "timestamp";
    public static final String g = "vimei";
    public static final String h = "vimsi";
    private static Context i;
    private static b o;
    private String j;
    private String k;
    private long l;
    private String m;
    private String n;
    private boolean p = false;

    private void o() {
    }

    public static synchronized b a(Context context) {
        b bVar;
        synchronized (b.class) {
            if (o == null) {
                o = new b();
            }
            if (i == null) {
                o.b(context);
            }
            bVar = o;
        }
        return bVar;
    }

    private void b(Context context) {
        if (context != null) {
            i = context.getApplicationContext();
        }
        if (!this.p) {
            this.p = true;
            k();
            l();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
        if (r5 == null) goto L_0x0059;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void k() {
        Throwable th;
        Throwable th2;
        Context context = i;
        if (context != null) {
            if (a.d(a, c)) {
                c.a(com.alipay.sdk.cons.a.x, "tid_mig: pass");
                return;
            }
            com.alipay.sdk.tid.a aVar = null;
            try {
                c.a(com.alipay.sdk.cons.a.x, "tid_mig: from db");
                aVar = new com.alipay.sdk.tid.a(context);
                try {
                    String b2 = com.alipay.sdk.util.a.a(context).b();
                    String a2 = com.alipay.sdk.util.a.a(context).a();
                    String a3 = aVar.a(b2, a2);
                    String b3 = aVar.b(b2, a2);
                    if (!TextUtils.isEmpty(a3) && !TextUtils.isEmpty(b3)) {
                        a(a3, b3);
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    try {
                        c.a(th2);
                    } finally {
                        if (aVar != null) {
                            aVar.close();
                        }
                    }
                }
            } catch (Throwable th4) {
                th2 = th4;
            }
            aVar.close();
            try {
                c.a(com.alipay.sdk.cons.a.x, "tid_mig: db purge");
                com.alipay.sdk.tid.a aVar2 = new com.alipay.sdk.tid.a(context);
                try {
                    aVar2.a();
                    aVar2.close();
                } catch (Throwable th5) {
                    th = th5;
                    aVar = aVar2;
                    try {
                        c.a(th);
                        a.a(a, c, "updated", false);
                    } finally {
                        if (aVar != null) {
                            aVar.close();
                        }
                    }
                }
            } catch (Throwable th6) {
                th = th6;
            }
            a.a(a, c, "updated", false);
        }
    }

    public String a() {
        return this.j;
    }

    public String b() {
        return this.k;
    }

    public String c() {
        return this.m;
    }

    public String d() {
        return this.n;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void l() {
        String str;
        String str2;
        String str3;
        Exception e2;
        String a2;
        Long valueOf = Long.valueOf(System.currentTimeMillis());
        String str4 = null;
        try {
            a2 = a.a(a, b, true);
        } catch (Exception e3) {
            e2 = e3;
            str4 = null;
            str2 = null;
        }
        if (!TextUtils.isEmpty(a2)) {
            JSONObject jSONObject = new JSONObject(a2);
            str4 = jSONObject.optString("tid", "");
            try {
                str2 = jSONObject.optString(e, "");
                try {
                    valueOf = Long.valueOf(jSONObject.optLong(f, System.currentTimeMillis()));
                    str = jSONObject.optString(g, "");
                } catch (Exception e4) {
                    e2 = e4;
                    str = null;
                }
            } catch (Exception e5) {
                e2 = e5;
                str2 = null;
                str = str2;
                c.a(e2);
                str3 = null;
                c.a(com.alipay.sdk.cons.a.x, "tid_str: load");
                if (!a(str4, str2, str, str3)) {
                }
            }
            try {
                str3 = jSONObject.optString(h, "");
            } catch (Exception e6) {
                e2 = e6;
                c.a(e2);
                str3 = null;
                c.a(com.alipay.sdk.cons.a.x, "tid_str: load");
                if (!a(str4, str2, str, str3)) {
                }
            }
            c.a(com.alipay.sdk.cons.a.x, "tid_str: load");
            if (!a(str4, str2, str, str3)) {
                m();
                return;
            }
            this.j = str4;
            this.k = str2;
            this.l = valueOf.longValue();
            this.m = str;
            this.n = str3;
            return;
        }
        str3 = null;
        str2 = null;
        str = null;
        c.a(com.alipay.sdk.cons.a.x, "tid_str: load");
        if (!a(str4, str2, str, str3)) {
        }
    }

    private boolean a(String str, String str2, String str3, String str4) {
        return TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4);
    }

    public boolean e() {
        return TextUtils.isEmpty(this.j) || TextUtils.isEmpty(this.k) || TextUtils.isEmpty(this.m) || TextUtils.isEmpty(this.n);
    }

    private void m() {
        this.j = "";
        this.k = f();
        this.l = System.currentTimeMillis();
        this.m = n();
        this.n = n();
        a.b(a, b);
    }

    private String n() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        Random random = new Random();
        return hexString + (random.nextInt(OpenAuthTask.OK) + 1000);
    }

    public String f() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        return hexString.length() > 10 ? hexString.substring(hexString.length() - 10) : hexString;
    }

    public void g() {
        c.a(com.alipay.sdk.cons.a.x, "tid_str: del");
        m();
    }

    public boolean h() {
        return e();
    }

    public Long i() {
        return Long.valueOf(this.l);
    }

    public void a(String str, String str2) {
        c.a(com.alipay.sdk.cons.a.x, "tid_str: save");
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            this.j = str;
            this.k = str2;
            this.l = System.currentTimeMillis();
            p();
            o();
        }
    }

    private void a(String str, String str2, String str3, String str4, Long l) {
        if (!a(str, str2, str3, str4)) {
            this.j = str;
            this.k = str2;
            this.m = str3;
            this.n = str4;
            if (l == null) {
                this.l = System.currentTimeMillis();
            } else {
                this.l = l.longValue();
            }
            p();
        }
    }

    private void p() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tid", this.j);
            jSONObject.put(e, this.k);
            jSONObject.put(f, this.l);
            jSONObject.put(g, this.m);
            jSONObject.put(h, this.n);
            a.a(a, b, jSONObject.toString(), true);
        } catch (Exception e2) {
            c.a(e2);
        }
    }

    /* loaded from: classes.dex */
    public static class a {
        private static String a() {
            return "!@#23457";
        }

        public static boolean a(String str, String str2) {
            if (b.i == null) {
                return false;
            }
            return b.i.getSharedPreferences(str, 0).contains(str2);
        }

        public static void b(String str, String str2) {
            if (b.i != null) {
                b.i.getSharedPreferences(str, 0).edit().remove(str2).apply();
            }
        }

        public static String c(String str, String str2) {
            return a(str, str2, true);
        }

        public static boolean d(String str, String str2) {
            if (b.i == null) {
                return false;
            }
            return b.i.getSharedPreferences(str, 0).contains(str2);
        }

        public static String a(String str, String str2, boolean z) {
            if (b.i == null) {
                return null;
            }
            String string = b.i.getSharedPreferences(str, 0).getString(str2, null);
            if (!TextUtils.isEmpty(string) && z) {
                string = com.alipay.sdk.encrypt.b.b(string, b());
                if (TextUtils.isEmpty(string)) {
                    string = com.alipay.sdk.encrypt.b.b(string, a());
                    if (!TextUtils.isEmpty(string)) {
                        a(str, str2, string, true);
                    }
                }
                if (TextUtils.isEmpty(string)) {
                    c.a(com.alipay.sdk.cons.a.x, "tid_str: pref failed");
                }
            }
            c.a(com.alipay.sdk.cons.a.x, "tid_str: from local");
            return string;
        }

        public static void a(String str, String str2, String str3) {
            a(str, str2, str3, true);
        }

        public static void a(String str, String str2, String str3, boolean z) {
            if (b.i != null) {
                SharedPreferences sharedPreferences = b.i.getSharedPreferences(str, 0);
                if (z) {
                    String b = b();
                    String a = com.alipay.sdk.encrypt.b.a(str3, b);
                    if (TextUtils.isEmpty(a)) {
                        String.format("LocalPreference::putLocalPreferences failed %s，%s", str3, b);
                    }
                    str3 = a;
                }
                sharedPreferences.edit().putString(str2, str3).apply();
            }
        }

        private static String b() {
            String str;
            try {
                str = b.i.getApplicationContext().getPackageName();
            } catch (Throwable th) {
                c.a(th);
                str = "";
            }
            if (TextUtils.isEmpty(str)) {
                str = "unknow";
            }
            return (str + "00000000").substring(0, 8);
        }
    }
}
