package com.alipay.sdk.tid;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alipay.sdk.encrypt.C0958b;
import com.alipay.sdk.util.C0984a;
import com.alipay.sdk.util.C0986c;
import java.util.Random;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.tid.b */
public class C0982b {

    /* renamed from: i */
    private static Context f1038i;

    /* renamed from: o */
    private static C0982b f1039o;

    /* renamed from: j */
    private String f1040j;

    /* renamed from: k */
    private String f1041k;

    /* renamed from: l */
    private long f1042l;

    /* renamed from: m */
    private String f1043m;

    /* renamed from: n */
    private String f1044n;

    /* renamed from: p */
    private boolean f1045p = false;

    /* renamed from: o */
    private void m1293o() {
    }

    /* renamed from: a */
    public static synchronized C0982b m1285a(Context context) {
        C0982b bVar;
        synchronized (C0982b.class) {
            if (f1039o == null) {
                f1039o = new C0982b();
            }
            if (f1038i == null) {
                f1039o.m1287b(context);
            }
            bVar = f1039o;
        }
        return bVar;
    }

    /* renamed from: b */
    private void m1287b(Context context) {
        if (context != null) {
            f1038i = context.getApplicationContext();
        }
        if (!this.f1045p) {
            this.f1045p = true;
            m1289k();
            m1290l();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x005b, code lost:
        if (r5 != null) goto L_0x004e;
     */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0079 A[DONT_GENERATE] */
    /* renamed from: k */
    private void m1289k() {
        C0981a aVar;
        Throwable th;
        Throwable th2;
        Context context = f1038i;
        if (context != null) {
            if (C0983a.m1304d("alipay_tid_storage", "upgraded_from_db")) {
                C0986c.m1315a("mspl", "tid_mig: pass");
                return;
            }
            try {
                C0986c.m1315a("mspl", "tid_mig: from db");
                aVar = new C0981a(context);
                try {
                    String b = C0984a.m1305a(context).mo12732b();
                    String a = C0984a.m1305a(context).mo12731a();
                    String a2 = aVar.mo12718a(b, a);
                    String b2 = aVar.mo12720b(b, a);
                    if (!TextUtils.isEmpty(a2) && !TextUtils.isEmpty(b2)) {
                        mo12724a(a2, b2);
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    try {
                        C0986c.m1317a(th2);
                    } catch (Throwable th4) {
                        if (aVar != null) {
                            aVar.close();
                        }
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                aVar = null;
                th2 = th5;
                C0986c.m1317a(th2);
            }
            aVar.close();
            try {
                C0986c.m1315a("mspl", "tid_mig: db purge");
                C0981a aVar2 = new C0981a(context);
                try {
                    aVar2.mo12719a();
                    aVar2.close();
                } catch (Throwable th6) {
                    th = th6;
                    aVar = aVar2;
                    try {
                        C0986c.m1317a(th);
                        C0983a.m1301a("alipay_tid_storage", "upgraded_from_db", "updated", false);
                    } finally {
                        if (aVar != null) {
                            aVar.close();
                        }
                    }
                }
            } catch (Throwable th7) {
                th = th7;
                C0986c.m1317a(th);
                C0983a.m1301a("alipay_tid_storage", "upgraded_from_db", "updated", false);
            }
            C0983a.m1301a("alipay_tid_storage", "upgraded_from_db", "updated", false);
        }
    }

    /* renamed from: a */
    public String mo12723a() {
        return this.f1040j;
    }

    /* renamed from: b */
    public String mo12725b() {
        return this.f1041k;
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0076  */
    /* renamed from: l */
    private void m1290l() {
        String str;
        String str2;
        String str3;
        String str4;
        Exception e;
        Long valueOf = Long.valueOf(System.currentTimeMillis());
        String str5 = null;
        try {
            String a = C0983a.m1300a("alipay_tid_storage", "tidinfo", true);
            if (!TextUtils.isEmpty(a)) {
                JSONObject jSONObject = new JSONObject(a);
                str4 = jSONObject.optString("tid", "");
                try {
                    str2 = jSONObject.optString("client_key", "");
                } catch (Exception e2) {
                    e = e2;
                    str2 = null;
                    str = str2;
                    C0986c.m1317a(e);
                    str3 = null;
                    str5 = str4;
                    C0986c.m1315a("mspl", "tid_str: load");
                    if (m1286a(str5, str2, str, str3)) {
                    }
                }
                try {
                    valueOf = Long.valueOf(jSONObject.optLong("timestamp", System.currentTimeMillis()));
                    str = jSONObject.optString("vimei", "");
                    try {
                        str3 = jSONObject.optString("vimsi", "");
                    } catch (Exception e3) {
                        e = e3;
                    }
                } catch (Exception e4) {
                    e = e4;
                    str = null;
                    C0986c.m1317a(e);
                    str3 = null;
                    str5 = str4;
                    C0986c.m1315a("mspl", "tid_str: load");
                    if (m1286a(str5, str2, str, str3)) {
                    }
                }
                str5 = str4;
                C0986c.m1315a("mspl", "tid_str: load");
                if (m1286a(str5, str2, str, str3)) {
                    m1291m();
                    return;
                }
                this.f1040j = str5;
                this.f1041k = str2;
                this.f1042l = valueOf.longValue();
                this.f1043m = str;
                this.f1044n = str3;
                return;
            }
            str3 = null;
            str2 = null;
            str = null;
            C0986c.m1315a("mspl", "tid_str: load");
            if (m1286a(str5, str2, str, str3)) {
            }
        } catch (Exception e5) {
            e = e5;
            str4 = null;
            str2 = null;
            str = str2;
            C0986c.m1317a(e);
            str3 = null;
            str5 = str4;
            C0986c.m1315a("mspl", "tid_str: load");
            if (m1286a(str5, str2, str, str3)) {
            }
        }
    }

    /* renamed from: a */
    private boolean m1286a(String str, String str2, String str3, String str4) {
        return TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4);
    }

    /* renamed from: m */
    private void m1291m() {
        this.f1040j = "";
        this.f1041k = mo12726f();
        this.f1042l = System.currentTimeMillis();
        this.f1043m = m1292n();
        this.f1044n = m1292n();
        C0983a.m1303b("alipay_tid_storage", "tidinfo");
    }

    /* renamed from: n */
    private String m1292n() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        Random random = new Random();
        return hexString + (random.nextInt(9000) + 1000);
    }

    /* renamed from: f */
    public String mo12726f() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        return hexString.length() > 10 ? hexString.substring(hexString.length() - 10) : hexString;
    }

    /* renamed from: a */
    public void mo12724a(String str, String str2) {
        C0986c.m1315a("mspl", "tid_str: save");
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            this.f1040j = str;
            this.f1041k = str2;
            this.f1042l = System.currentTimeMillis();
            m1294p();
            m1293o();
        }
    }

    /* renamed from: p */
    private void m1294p() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tid", this.f1040j);
            jSONObject.put("client_key", this.f1041k);
            jSONObject.put("timestamp", this.f1042l);
            jSONObject.put("vimei", this.f1043m);
            jSONObject.put("vimsi", this.f1044n);
            C0983a.m1301a("alipay_tid_storage", "tidinfo", jSONObject.toString(), true);
        } catch (Exception e) {
            C0986c.m1317a(e);
        }
    }

    /* renamed from: com.alipay.sdk.tid.b$a */
    public static class C0983a {
        /* renamed from: a */
        private static String m1299a() {
            return "!@#23457";
        }

        /* renamed from: b */
        public static void m1303b(String str, String str2) {
            if (C0982b.f1038i != null) {
                C0982b.f1038i.getSharedPreferences(str, 0).edit().remove(str2).apply();
            }
        }

        /* renamed from: d */
        public static boolean m1304d(String str, String str2) {
            if (C0982b.f1038i == null) {
                return false;
            }
            return C0982b.f1038i.getSharedPreferences(str, 0).contains(str2);
        }

        /* renamed from: a */
        public static String m1300a(String str, String str2, boolean z) {
            if (C0982b.f1038i == null) {
                return null;
            }
            String string = C0982b.f1038i.getSharedPreferences(str, 0).getString(str2, null);
            if (!TextUtils.isEmpty(string) && z) {
                String b = C0958b.m1190b(string, m1302b());
                if (TextUtils.isEmpty(b)) {
                    b = C0958b.m1190b(string, m1299a());
                    if (!TextUtils.isEmpty(b)) {
                        m1301a(str, str2, b, true);
                    }
                }
                string = b;
                if (TextUtils.isEmpty(string)) {
                    C0986c.m1315a("mspl", "tid_str: pref failed");
                }
            }
            C0986c.m1315a("mspl", "tid_str: from local");
            return string;
        }

        /* renamed from: a */
        public static void m1301a(String str, String str2, String str3, boolean z) {
            if (C0982b.f1038i != null) {
                SharedPreferences sharedPreferences = C0982b.f1038i.getSharedPreferences(str, 0);
                if (z) {
                    String b = m1302b();
                    String a = C0958b.m1189a(str3, b);
                    if (TextUtils.isEmpty(a)) {
                        String.format("LocalPreference::putLocalPreferences failed %s，%s", str3, b);
                    }
                    str3 = a;
                }
                sharedPreferences.edit().putString(str2, str3).apply();
            }
        }

        /* renamed from: b */
        private static String m1302b() {
            String str;
            try {
                str = C0982b.f1038i.getApplicationContext().getPackageName();
            } catch (Throwable th) {
                C0986c.m1317a(th);
                str = "";
            }
            if (TextUtils.isEmpty(str)) {
                str = "unknow";
            }
            return (str + "00000000").substring(0, 8);
        }
    }
}
