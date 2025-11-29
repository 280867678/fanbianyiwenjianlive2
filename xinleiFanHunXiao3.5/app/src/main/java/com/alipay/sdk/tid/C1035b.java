package com.alipay.sdk.tid;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alipay.sdk.app.OpenAuthTask;
import com.alipay.sdk.cons.C1001a;
import com.alipay.sdk.encrypt.C1010b;
import com.alipay.sdk.util.C1037a;
import com.alipay.sdk.util.C1040c;
import java.util.Random;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.tid.b */
/* loaded from: classes.dex */
public class C1035b {

    /* renamed from: a */
    public static final String f594a = "alipay_tid_storage";

    /* renamed from: b */
    public static final String f595b = "tidinfo";

    /* renamed from: c */
    public static final String f596c = "upgraded_from_db";

    /* renamed from: d */
    public static final String f597d = "tid";

    /* renamed from: e */
    public static final String f598e = "client_key";

    /* renamed from: f */
    public static final String f599f = "timestamp";

    /* renamed from: g */
    public static final String f600g = "vimei";

    /* renamed from: h */
    public static final String f601h = "vimsi";

    /* renamed from: i */
    private static Context f602i;

    /* renamed from: o */
    private static C1035b f603o;

    /* renamed from: j */
    private String f604j;

    /* renamed from: k */
    private String f605k;

    /* renamed from: l */
    private long f606l;

    /* renamed from: m */
    private String f607m;

    /* renamed from: n */
    private String f608n;

    /* renamed from: p */
    private boolean f609p = false;

    /* renamed from: o */
    private void m2055o() {
    }

    /* renamed from: a */
    public static synchronized C1035b m2073a(Context context) {
        C1035b bVar;
        synchronized (C1035b.class) {
            if (f603o == null) {
                f603o = new C1035b();
            }
            if (f602i == null) {
                f603o.m2068b(context);
            }
            bVar = f603o;
        }
        return bVar;
    }

    /* renamed from: b */
    private void m2068b(Context context) {
        if (context != null) {
            f602i = context.getApplicationContext();
        }
        if (!this.f609p) {
            this.f609p = true;
            m2059k();
            m2058l();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
        if (r5 == null) goto L_0x0059;
     */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m2059k() {
        Throwable th;
        Throwable th2;
        Context context = f602i;
        if (context != null) {
            if (C1036a.m2045d(f594a, f596c)) {
                C1040c.m2033a(C1001a.f431x, "tid_mig: pass");
                return;
            }
            C1034a aVar = null;
            try {
                C1040c.m2033a(C1001a.f431x, "tid_mig: from db");
                aVar = new C1034a(context);
                try {
                    String b = C1037a.m2043a(context).m2042b();
                    String a = C1037a.m2043a(context).m2044a();
                    String a2 = aVar.m2077a(b, a);
                    String b2 = aVar.m2076b(b, a);
                    if (!TextUtils.isEmpty(a2) && !TextUtils.isEmpty(b2)) {
                        m2072a(a2, b2);
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    try {
                        C1040c.m2031a(th2);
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
                C1040c.m2033a(C1001a.f431x, "tid_mig: db purge");
                C1034a aVar2 = new C1034a(context);
                try {
                    aVar2.m2078a();
                    aVar2.close();
                } catch (Throwable th5) {
                    th = th5;
                    aVar = aVar2;
                    try {
                        C1040c.m2031a(th);
                        C1036a.m2050a(f594a, f596c, "updated", false);
                    } finally {
                        if (aVar != null) {
                            aVar.close();
                        }
                    }
                }
            } catch (Throwable th6) {
                th = th6;
            }
            C1036a.m2050a(f594a, f596c, "updated", false);
        }
    }

    /* renamed from: a */
    public String m2074a() {
        return this.f604j;
    }

    /* renamed from: b */
    public String m2069b() {
        return this.f605k;
    }

    /* renamed from: c */
    public String m2067c() {
        return this.f607m;
    }

    /* renamed from: d */
    public String m2066d() {
        return this.f608n;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006e  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m2058l() {
        String str;
        String str2;
        String str3;
        Exception e;
        String a;
        Long valueOf = Long.valueOf(System.currentTimeMillis());
        String str4 = null;
        try {
            a = C1036a.m2049a(f594a, f595b, true);
        } catch (Exception e2) {
            e = e2;
            str4 = null;
            str2 = null;
        }
        if (!TextUtils.isEmpty(a)) {
            JSONObject jSONObject = new JSONObject(a);
            str4 = jSONObject.optString("tid", "");
            try {
                str2 = jSONObject.optString(f598e, "");
                try {
                    valueOf = Long.valueOf(jSONObject.optLong(f599f, System.currentTimeMillis()));
                    str = jSONObject.optString(f600g, "");
                } catch (Exception e3) {
                    e = e3;
                    str = null;
                }
            } catch (Exception e4) {
                e = e4;
                str2 = null;
                str = str2;
                C1040c.m2031a(e);
                str3 = null;
                C1040c.m2033a(C1001a.f431x, "tid_str: load");
                if (!m2071a(str4, str2, str, str3)) {
                }
            }
            try {
                str3 = jSONObject.optString(f601h, "");
            } catch (Exception e5) {
                e = e5;
                C1040c.m2031a(e);
                str3 = null;
                C1040c.m2033a(C1001a.f431x, "tid_str: load");
                if (!m2071a(str4, str2, str, str3)) {
                }
            }
            C1040c.m2033a(C1001a.f431x, "tid_str: load");
            if (!m2071a(str4, str2, str, str3)) {
                m2057m();
                return;
            }
            this.f604j = str4;
            this.f605k = str2;
            this.f606l = valueOf.longValue();
            this.f607m = str;
            this.f608n = str3;
            return;
        }
        str3 = null;
        str2 = null;
        str = null;
        C1040c.m2033a(C1001a.f431x, "tid_str: load");
        if (!m2071a(str4, str2, str, str3)) {
        }
    }

    /* renamed from: a */
    private boolean m2071a(String str, String str2, String str3, String str4) {
        return TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4);
    }

    /* renamed from: e */
    public boolean m2065e() {
        return TextUtils.isEmpty(this.f604j) || TextUtils.isEmpty(this.f605k) || TextUtils.isEmpty(this.f607m) || TextUtils.isEmpty(this.f608n);
    }

    /* renamed from: m */
    private void m2057m() {
        this.f604j = "";
        this.f605k = m2064f();
        this.f606l = System.currentTimeMillis();
        this.f607m = m2056n();
        this.f608n = m2056n();
        C1036a.m2047b(f594a, f595b);
    }

    /* renamed from: n */
    private String m2056n() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        Random random = new Random();
        return hexString + (random.nextInt(OpenAuthTask.f253OK) + 1000);
    }

    /* renamed from: f */
    public String m2064f() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        return hexString.length() > 10 ? hexString.substring(hexString.length() - 10) : hexString;
    }

    /* renamed from: g */
    public void m2063g() {
        C1040c.m2033a(C1001a.f431x, "tid_str: del");
        m2057m();
    }

    /* renamed from: h */
    public boolean m2062h() {
        return m2065e();
    }

    /* renamed from: i */
    public Long m2061i() {
        return Long.valueOf(this.f606l);
    }

    /* renamed from: a */
    public void m2072a(String str, String str2) {
        C1040c.m2033a(C1001a.f431x, "tid_str: save");
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            this.f604j = str;
            this.f605k = str2;
            this.f606l = System.currentTimeMillis();
            m2054p();
            m2055o();
        }
    }

    /* renamed from: a */
    private void m2070a(String str, String str2, String str3, String str4, Long l) {
        if (!m2071a(str, str2, str3, str4)) {
            this.f604j = str;
            this.f605k = str2;
            this.f607m = str3;
            this.f608n = str4;
            if (l == null) {
                this.f606l = System.currentTimeMillis();
            } else {
                this.f606l = l.longValue();
            }
            m2054p();
        }
    }

    /* renamed from: p */
    private void m2054p() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tid", this.f604j);
            jSONObject.put(f598e, this.f605k);
            jSONObject.put(f599f, this.f606l);
            jSONObject.put(f600g, this.f607m);
            jSONObject.put(f601h, this.f608n);
            C1036a.m2050a(f594a, f595b, jSONObject.toString(), true);
        } catch (Exception e) {
            C1040c.m2031a(e);
        }
    }

    /* renamed from: com.alipay.sdk.tid.b$a */
    /* loaded from: classes.dex */
    public static class C1036a {
        /* renamed from: a */
        private static String m2053a() {
            return "!@#23457";
        }

        /* renamed from: a */
        public static boolean m2052a(String str, String str2) {
            if (C1035b.f602i == null) {
                return false;
            }
            return C1035b.f602i.getSharedPreferences(str, 0).contains(str2);
        }

        /* renamed from: b */
        public static void m2047b(String str, String str2) {
            if (C1035b.f602i != null) {
                C1035b.f602i.getSharedPreferences(str, 0).edit().remove(str2).apply();
            }
        }

        /* renamed from: c */
        public static String m2046c(String str, String str2) {
            return m2049a(str, str2, true);
        }

        /* renamed from: d */
        public static boolean m2045d(String str, String str2) {
            if (C1035b.f602i == null) {
                return false;
            }
            return C1035b.f602i.getSharedPreferences(str, 0).contains(str2);
        }

        /* renamed from: a */
        public static String m2049a(String str, String str2, boolean z) {
            if (C1035b.f602i == null) {
                return null;
            }
            String string = C1035b.f602i.getSharedPreferences(str, 0).getString(str2, null);
            if (!TextUtils.isEmpty(string) && z) {
                string = C1010b.m2160b(string, m2048b());
                if (TextUtils.isEmpty(string)) {
                    string = C1010b.m2160b(string, m2053a());
                    if (!TextUtils.isEmpty(string)) {
                        m2050a(str, str2, string, true);
                    }
                }
                if (TextUtils.isEmpty(string)) {
                    C1040c.m2033a(C1001a.f431x, "tid_str: pref failed");
                }
            }
            C1040c.m2033a(C1001a.f431x, "tid_str: from local");
            return string;
        }

        /* renamed from: a */
        public static void m2051a(String str, String str2, String str3) {
            m2050a(str, str2, str3, true);
        }

        /* renamed from: a */
        public static void m2050a(String str, String str2, String str3, boolean z) {
            if (C1035b.f602i != null) {
                SharedPreferences sharedPreferences = C1035b.f602i.getSharedPreferences(str, 0);
                if (z) {
                    String b = m2048b();
                    String a = C1010b.m2161a(str3, b);
                    if (TextUtils.isEmpty(a)) {
                        String.format("LocalPreference::putLocalPreferences failed %s，%s", str3, b);
                    }
                    str3 = a;
                }
                sharedPreferences.edit().putString(str2, str3).apply();
            }
        }

        /* renamed from: b */
        private static String m2048b() {
            String str;
            try {
                str = C1035b.f602i.getApplicationContext().getPackageName();
            } catch (Throwable th) {
                C1040c.m2031a(th);
                str = "";
            }
            if (TextUtils.isEmpty(str)) {
                str = "unknow";
            }
            return (str + "00000000").substring(0, 8);
        }
    }
}
