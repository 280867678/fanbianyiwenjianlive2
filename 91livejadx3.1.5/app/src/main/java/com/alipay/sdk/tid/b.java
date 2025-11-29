package com.alipay.sdk.tid;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alipay.sdk.util.c;
import java.util.Random;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class b {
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

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005b, code lost:
        if (r5 == null) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void k() {
        Throwable th;
        Throwable th2;
        Context context = i;
        if (context != null) {
            if (a.d("alipay_tid_storage", "upgraded_from_db")) {
                c.a("mspl", "tid_mig: pass");
                return;
            }
            com.alipay.sdk.tid.a aVar = null;
            try {
                c.a("mspl", "tid_mig: from db");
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
                    th = th3;
                    try {
                        c.a(th);
                    } finally {
                        if (aVar != null) {
                            aVar.close();
                        }
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
            aVar.close();
            try {
                c.a("mspl", "tid_mig: db purge");
                com.alipay.sdk.tid.a aVar2 = new com.alipay.sdk.tid.a(context);
                try {
                    aVar2.a();
                    aVar2.close();
                } catch (Throwable th5) {
                    th2 = th5;
                    aVar = aVar2;
                    try {
                        c.a(th2);
                        a.a("alipay_tid_storage", "upgraded_from_db", "updated", false);
                    } finally {
                        if (aVar != null) {
                            aVar.close();
                        }
                    }
                }
            } catch (Throwable th6) {
                th2 = th6;
            }
            a.a("alipay_tid_storage", "upgraded_from_db", "updated", false);
        }
    }

    public String a() {
        return this.j;
    }

    public String b() {
        return this.k;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void l() {
        String str;
        String str2;
        String str3;
        String str4;
        Exception e;
        String a2;
        Long valueOf = Long.valueOf(System.currentTimeMillis());
        String str5 = null;
        try {
            a2 = a.a("alipay_tid_storage", "tidinfo", true);
        } catch (Exception e2) {
            e = e2;
            str4 = null;
            str2 = null;
        }
        if (!TextUtils.isEmpty(a2)) {
            JSONObject jSONObject = new JSONObject(a2);
            str4 = jSONObject.optString("tid", "");
            try {
                str2 = jSONObject.optString("client_key", "");
                try {
                    valueOf = Long.valueOf(jSONObject.optLong("timestamp", System.currentTimeMillis()));
                    str = jSONObject.optString("vimei", "");
                } catch (Exception e3) {
                    e = e3;
                    str = null;
                }
                try {
                    str3 = jSONObject.optString("vimsi", "");
                } catch (Exception e4) {
                    e = e4;
                    c.a(e);
                    str3 = null;
                    str5 = str4;
                    c.a("mspl", "tid_str: load");
                    if (!a(str5, str2, str, str3)) {
                    }
                }
            } catch (Exception e5) {
                e = e5;
                str2 = null;
                str = str2;
                c.a(e);
                str3 = null;
                str5 = str4;
                c.a("mspl", "tid_str: load");
                if (!a(str5, str2, str, str3)) {
                }
            }
            str5 = str4;
            c.a("mspl", "tid_str: load");
            if (!a(str5, str2, str, str3)) {
                m();
                return;
            }
            this.j = str5;
            this.k = str2;
            this.l = valueOf.longValue();
            this.m = str;
            this.n = str3;
            return;
        }
        str3 = null;
        str2 = null;
        str = null;
        c.a("mspl", "tid_str: load");
        if (!a(str5, str2, str, str3)) {
        }
    }

    private boolean a(String str, String str2, String str3, String str4) {
        return TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4);
    }

    private void m() {
        this.j = "";
        this.k = f();
        this.l = System.currentTimeMillis();
        this.m = n();
        this.n = n();
        a.b("alipay_tid_storage", "tidinfo");
    }

    private String n() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        Random random = new Random();
        return hexString + (random.nextInt(9000) + 1000);
    }

    public String f() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        return hexString.length() > 10 ? hexString.substring(hexString.length() - 10) : hexString;
    }

    public void a(String str, String str2) {
        c.a("mspl", "tid_str: save");
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            this.j = str;
            this.k = str2;
            this.l = System.currentTimeMillis();
            p();
            o();
        }
    }

    private void p() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tid", this.j);
            jSONObject.put("client_key", this.k);
            jSONObject.put("timestamp", this.l);
            jSONObject.put("vimei", this.m);
            jSONObject.put("vimsi", this.n);
            a.a("alipay_tid_storage", "tidinfo", jSONObject.toString(), true);
        } catch (Exception e) {
            c.a(e);
        }
    }

    /* loaded from: classes2.dex */
    public static class a {
        private static String a() {
            return "!@#23457";
        }

        public static void b(String str, String str2) {
            if (b.i != null) {
                b.i.getSharedPreferences(str, 0).edit().remove(str2).apply();
            }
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
                String b2 = com.alipay.sdk.encrypt.b.b(string, b());
                if (TextUtils.isEmpty(b2)) {
                    b2 = com.alipay.sdk.encrypt.b.b(string, a());
                    if (!TextUtils.isEmpty(b2)) {
                        a(str, str2, b2, true);
                    }
                }
                string = b2;
                if (TextUtils.isEmpty(string)) {
                    c.a("mspl", "tid_str: pref failed");
                }
            }
            c.a("mspl", "tid_str: from local");
            return string;
        }

        public static void a(String str, String str2, String str3, boolean z) {
            if (b.i != null) {
                SharedPreferences sharedPreferences = b.i.getSharedPreferences(str, 0);
                if (z) {
                    String b2 = b();
                    String a2 = com.alipay.sdk.encrypt.b.a(str3, b2);
                    if (TextUtils.isEmpty(a2)) {
                        String.format("LocalPreference::putLocalPreferences failed %s，%s", str3, b2);
                    }
                    str3 = a2;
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
