package com.alipay.sdk.tid;

import android.content.Context;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.alipay.sdk.app.OpenAuthTask;
import com.alipay.sdk.util.c;
import java.util.Random;
import org.json.JSONObject;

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
            boolean isEmpty = TextUtils.isEmpty(string);
            String str3 = com.alipay.sdk.cons.a.x;
            if (!isEmpty && z) {
                z = com.alipay.sdk.encrypt.b.b(string, b());
                if (TextUtils.isEmpty(z)) {
                    z = com.alipay.sdk.encrypt.b.b(string, a());
                    if (!TextUtils.isEmpty(z)) {
                        a(str, str2, z, true);
                    }
                }
                string = z;
                if (TextUtils.isEmpty(string) != null) {
                    c.a(str3, "tid_str: pref failed");
                }
            }
            c.a(str3, "tid_str: from local");
            return string;
        }

        public static void a(String str, String str2, String str3) {
            a(str, str2, str3, true);
        }

        public static void a(String str, String str2, String str3, boolean z) {
            if (b.i != null) {
                str = b.i.getSharedPreferences(str, 0);
                if (z) {
                    CharSequence a = com.alipay.sdk.encrypt.b.a(str3, b());
                    if (TextUtils.isEmpty(a)) {
                        String.format("LocalPreference::putLocalPreferences failed %s，%s", new Object[]{str3, z});
                    }
                    str3 = a;
                }
                str.edit().putString(str2, str3).apply();
            }
        }

        private static String b() {
            String packageName;
            try {
                packageName = b.i.getApplicationContext().getPackageName();
            } catch (Throwable th) {
                c.a(th);
                packageName = "";
            }
            if (TextUtils.isEmpty(packageName)) {
                packageName = "unknow";
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(packageName);
            stringBuilder.append("00000000");
            return stringBuilder.toString().substring(0, 8);
        }
    }

    private void o() {
    }

    public static synchronized b a(Context context) {
        synchronized (b.class) {
            if (o == null) {
                o = new b();
            }
            if (i == null) {
                o.b(context);
            }
            context = o;
        }
        return context;
    }

    private void b(Context context) {
        if (context != null) {
            i = context.getApplicationContext();
        }
        if (this.p == null) {
            this.p = true;
            k();
            l();
        }
    }

    private void k() {
        Throwable th;
        SQLiteOpenHelper aVar;
        Throwable th2;
        Context context = i;
        if (context != null) {
            String str = c;
            String str2 = a;
            boolean d = a.d(str2, str);
            String str3 = com.alipay.sdk.cons.a.x;
            if (d) {
                c.a(str3, "tid_mig: pass");
                return;
            }
            SQLiteOpenHelper aVar2;
            try {
                c.a(str3, "tid_mig: from db");
                aVar2 = new a(context);
                try {
                    String b = com.alipay.sdk.util.a.a(context).b();
                    String a = com.alipay.sdk.util.a.a(context).a();
                    Object a2 = aVar2.a(b, a);
                    Object b2 = aVar2.b(b, a);
                    if (!(TextUtils.isEmpty(a2) || TextUtils.isEmpty(b2))) {
                        a(a2, b2);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        c.a(th);
                        if (aVar2 != null) {
                            aVar2.close();
                        }
                        c.a(str3, "tid_mig: db purge");
                        aVar = new a(context);
                        try {
                            aVar.a();
                            aVar.close();
                        } catch (Throwable th4) {
                            th2 = th4;
                            aVar2 = aVar;
                            try {
                                c.a(th2);
                                a.a(str2, str, "updated", false);
                            } finally {
                                if (aVar2 != null) {
                                    aVar2.close();
                                }
                            }
                        }
                        a.a(str2, str, "updated", false);
                    } catch (Throwable th5) {
                        if (aVar2 != null) {
                            aVar2.close();
                        }
                    }
                }
            } catch (Throwable th6) {
                Throwable th7 = th6;
                aVar2 = null;
                th = th7;
                c.a(th);
                if (aVar2 != null) {
                    aVar2.close();
                }
                c.a(str3, "tid_mig: db purge");
                aVar = new a(context);
                aVar.a();
                aVar.close();
                a.a(str2, str, "updated", false);
            }
            aVar2.close();
            try {
                c.a(str3, "tid_mig: db purge");
                aVar = new a(context);
                aVar.a();
                aVar.close();
            } catch (Throwable th8) {
                th2 = th8;
                c.a(th2);
                a.a(str2, str, "updated", false);
            }
            a.a(str2, str, "updated", false);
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

    private void l() {
        String str;
        String optString;
        Throwable e;
        String str2 = "";
        Long valueOf = Long.valueOf(System.currentTimeMillis());
        String str3 = null;
        String str4;
        try {
            Object a = a.a(a, b, true);
            if (TextUtils.isEmpty(a)) {
                str2 = null;
                str = str2;
                str4 = str;
                c.a(com.alipay.sdk.cons.a.x, "tid_str: load");
                if (a(str3, str, str4, str2)) {
                    m();
                }
                this.j = str3;
                this.k = str;
                this.l = valueOf.longValue();
                this.m = str4;
                this.n = str2;
            }
            JSONObject jSONObject = new JSONObject(a);
            optString = jSONObject.optString("tid", str2);
            try {
                str = jSONObject.optString(e, str2);
            } catch (Exception e2) {
                e = e2;
                str = null;
                str4 = str;
                c.a(e);
                str2 = null;
                str3 = optString;
                c.a(com.alipay.sdk.cons.a.x, "tid_str: load");
                if (a(str3, str, str4, str2)) {
                    m();
                }
                this.j = str3;
                this.k = str;
                this.l = valueOf.longValue();
                this.m = str4;
                this.n = str2;
            }
            try {
                valueOf = Long.valueOf(jSONObject.optLong(f, System.currentTimeMillis()));
                str4 = jSONObject.optString(g, str2);
            } catch (Exception e3) {
                e = e3;
                str4 = null;
                c.a(e);
                str2 = null;
                str3 = optString;
                c.a(com.alipay.sdk.cons.a.x, "tid_str: load");
                if (a(str3, str, str4, str2)) {
                    this.j = str3;
                    this.k = str;
                    this.l = valueOf.longValue();
                    this.m = str4;
                    this.n = str2;
                }
                m();
            }
            try {
                str2 = jSONObject.optString(h, str2);
            } catch (Exception e4) {
                e = e4;
                c.a(e);
                str2 = null;
                str3 = optString;
                c.a(com.alipay.sdk.cons.a.x, "tid_str: load");
                if (a(str3, str, str4, str2)) {
                    m();
                }
                this.j = str3;
                this.k = str;
                this.l = valueOf.longValue();
                this.m = str4;
                this.n = str2;
            }
            str3 = optString;
            c.a(com.alipay.sdk.cons.a.x, "tid_str: load");
            if (a(str3, str, str4, str2)) {
                m();
            }
            this.j = str3;
            this.k = str;
            this.l = valueOf.longValue();
            this.m = str4;
            this.n = str2;
        } catch (Exception e5) {
            e = e5;
            optString = null;
            str = optString;
            str4 = str;
            c.a(e);
            str2 = null;
            str3 = optString;
            c.a(com.alipay.sdk.cons.a.x, "tid_str: load");
            if (a(str3, str, str4, str2)) {
                this.j = str3;
                this.k = str;
                this.l = valueOf.longValue();
                this.m = str4;
                this.n = str2;
            }
            m();
        }
    }

    private boolean a(String str, String str2, String str3, String str4) {
        if (TextUtils.isEmpty(str) == null && TextUtils.isEmpty(str2) == null && TextUtils.isEmpty(str3) == null) {
            if (TextUtils.isEmpty(str4) == null) {
                return null;
            }
        }
        return true;
    }

    public boolean e() {
        if (!(TextUtils.isEmpty(this.j) || TextUtils.isEmpty(this.k) || TextUtils.isEmpty(this.m))) {
            if (!TextUtils.isEmpty(this.n)) {
                return false;
            }
        }
        return true;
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
        String toHexString = Long.toHexString(System.currentTimeMillis());
        Random random = new Random();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(toHexString);
        stringBuilder.append(random.nextInt(OpenAuthTask.OK) + 1000);
        return stringBuilder.toString();
    }

    public String f() {
        String toHexString = Long.toHexString(System.currentTimeMillis());
        return toHexString.length() > 10 ? toHexString.substring(toHexString.length() - 10) : toHexString;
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
        if (!TextUtils.isEmpty(str)) {
            if (!TextUtils.isEmpty(str2)) {
                this.j = str;
                this.k = str2;
                this.l = System.currentTimeMillis();
                p();
                o();
            }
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
        } catch (Throwable e) {
            c.a(e);
        }
    }
}
