package com.alipay.sdk.tid;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alipay.sdk.app.OpenAuthTask;
import com.alipay.sdk.cons.C1001a;
import com.alipay.sdk.encrypt.C1010b;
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
    private void m2182o() {
    }

    /* renamed from: a */
    public static synchronized C1035b m2200a(Context context) {
        C1035b bVar;
        synchronized (C1035b.class) {
            if (f603o == null) {
                f603o = new C1035b();
            }
            if (f602i == null) {
                f603o.m2195b(context);
            }
            bVar = f603o;
        }
        return bVar;
    }

    /* renamed from: b */
    private void m2195b(Context context) {
        if (context != null) {
            f602i = context.getApplicationContext();
        }
        if (!this.f609p) {
            this.f609p = true;
            m2186k();
            m2185l();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
        if (r5 == null) goto L47;
     */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m2186k() {
        /*
            r9 = this;
            android.content.Context r0 = com.alipay.sdk.tid.C1035b.f602i
            if (r0 != 0) goto L5
            return
        L5:
            java.lang.String r1 = "upgraded_from_db"
            java.lang.String r2 = "alipay_tid_storage"
            boolean r3 = com.alipay.sdk.tid.C1035b.C1036a.m2172d(r2, r1)
            java.lang.String r4 = "mspl"
            if (r3 == 0) goto L17
            java.lang.String r0 = "tid_mig: pass"
            com.alipay.sdk.util.C1040c.m2160a(r4, r0)
            return
        L17:
            r3 = 0
            java.lang.String r5 = "tid_mig: from db"
            com.alipay.sdk.util.C1040c.m2160a(r4, r5)     // Catch: java.lang.Throwable -> L4f
            com.alipay.sdk.tid.a r5 = new com.alipay.sdk.tid.a     // Catch: java.lang.Throwable -> L4f
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L4f
            com.alipay.sdk.util.a r3 = com.alipay.sdk.util.C1037a.m2170a(r0)     // Catch: java.lang.Throwable -> L4d
            java.lang.String r3 = r3.m2169b()     // Catch: java.lang.Throwable -> L4d
            com.alipay.sdk.util.a r6 = com.alipay.sdk.util.C1037a.m2170a(r0)     // Catch: java.lang.Throwable -> L4d
            java.lang.String r6 = r6.m2171a()     // Catch: java.lang.Throwable -> L4d
            java.lang.String r7 = r5.m2204a(r3, r6)     // Catch: java.lang.Throwable -> L4d
            java.lang.String r3 = r5.m2203b(r3, r6)     // Catch: java.lang.Throwable -> L4d
            boolean r6 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Throwable -> L4d
            if (r6 != 0) goto L49
            boolean r6 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L4d
            if (r6 != 0) goto L49
            r9.m2199a(r7, r3)     // Catch: java.lang.Throwable -> L4d
        L49:
            r5.close()
            goto L59
        L4d:
            r3 = move-exception
            goto L53
        L4f:
            r5 = move-exception
            r8 = r5
            r5 = r3
            r3 = r8
        L53:
            com.alipay.sdk.util.C1040c.m2158a(r3)     // Catch: java.lang.Throwable -> L84
            if (r5 == 0) goto L59
            goto L49
        L59:
            java.lang.String r3 = "tid_mig: db purge"
            com.alipay.sdk.util.C1040c.m2160a(r4, r3)     // Catch: java.lang.Throwable -> L6d
            com.alipay.sdk.tid.a r3 = new com.alipay.sdk.tid.a     // Catch: java.lang.Throwable -> L6d
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L6d
            r3.m2205a()     // Catch: java.lang.Throwable -> L6a
            r3.close()
            goto L76
        L6a:
            r0 = move-exception
            r5 = r3
            goto L6e
        L6d:
            r0 = move-exception
        L6e:
            com.alipay.sdk.util.C1040c.m2158a(r0)     // Catch: java.lang.Throwable -> L7d
            if (r5 == 0) goto L76
            r5.close()
        L76:
            r0 = 0
            java.lang.String r3 = "updated"
            com.alipay.sdk.tid.C1035b.C1036a.m2177a(r2, r1, r3, r0)
            return
        L7d:
            r0 = move-exception
            if (r5 == 0) goto L83
            r5.close()
        L83:
            throw r0
        L84:
            r0 = move-exception
            if (r5 == 0) goto L8a
            r5.close()
        L8a:
            goto L8c
        L8b:
            throw r0
        L8c:
            goto L8b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.tid.C1035b.m2186k():void");
    }

    /* renamed from: a */
    public String m2201a() {
        return this.f604j;
    }

    /* renamed from: b */
    public String m2196b() {
        return this.f605k;
    }

    /* renamed from: c */
    public String m2194c() {
        return this.f607m;
    }

    /* renamed from: d */
    public String m2193d() {
        return this.f608n;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006e  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m2185l() {
        /*
            r9 = this;
            java.lang.String r0 = ""
            long r1 = java.lang.System.currentTimeMillis()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r2 = 0
            java.lang.String r3 = "alipay_tid_storage"
            java.lang.String r4 = "tidinfo"
            r5 = 1
            java.lang.String r3 = com.alipay.sdk.tid.C1035b.C1036a.m2176a(r3, r4, r5)     // Catch: java.lang.Exception -> L54
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Exception -> L54
            if (r4 != 0) goto L50
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Exception -> L54
            r4.<init>(r3)     // Catch: java.lang.Exception -> L54
            java.lang.String r3 = "tid"
            java.lang.String r3 = r4.optString(r3, r0)     // Catch: java.lang.Exception -> L54
            java.lang.String r5 = "client_key"
            java.lang.String r5 = r4.optString(r5, r0)     // Catch: java.lang.Exception -> L4d
            java.lang.String r6 = "timestamp"
            long r7 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L4a
            long r6 = r4.optLong(r6, r7)     // Catch: java.lang.Exception -> L4a
            java.lang.Long r1 = java.lang.Long.valueOf(r6)     // Catch: java.lang.Exception -> L4a
            java.lang.String r6 = "vimei"
            java.lang.String r6 = r4.optString(r6, r0)     // Catch: java.lang.Exception -> L4a
            java.lang.String r7 = "vimsi"
            java.lang.String r0 = r4.optString(r7, r0)     // Catch: java.lang.Exception -> L48
            goto L5c
        L48:
            r0 = move-exception
            goto L58
        L4a:
            r0 = move-exception
            r6 = r2
            goto L58
        L4d:
            r0 = move-exception
            r5 = r2
            goto L57
        L50:
            r0 = r2
            r5 = r0
            r6 = r5
            goto L5d
        L54:
            r0 = move-exception
            r3 = r2
            r5 = r3
        L57:
            r6 = r5
        L58:
            com.alipay.sdk.util.C1040c.m2158a(r0)
            r0 = r2
        L5c:
            r2 = r3
        L5d:
            java.lang.String r3 = "mspl"
            java.lang.String r4 = "tid_str: load"
            com.alipay.sdk.util.C1040c.m2160a(r3, r4)
            boolean r3 = r9.m2198a(r2, r5, r6, r0)
            if (r3 == 0) goto L6e
            r9.m2184m()
            goto L7c
        L6e:
            r9.f604j = r2
            r9.f605k = r5
            long r1 = r1.longValue()
            r9.f606l = r1
            r9.f607m = r6
            r9.f608n = r0
        L7c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.tid.C1035b.m2185l():void");
    }

    /* renamed from: a */
    private boolean m2198a(String str, String str2, String str3, String str4) {
        return TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4);
    }

    /* renamed from: e */
    public boolean m2192e() {
        return TextUtils.isEmpty(this.f604j) || TextUtils.isEmpty(this.f605k) || TextUtils.isEmpty(this.f607m) || TextUtils.isEmpty(this.f608n);
    }

    /* renamed from: m */
    private void m2184m() {
        this.f604j = "";
        this.f605k = m2191f();
        this.f606l = System.currentTimeMillis();
        this.f607m = m2183n();
        this.f608n = m2183n();
        C1036a.m2174b(f594a, f595b);
    }

    /* renamed from: n */
    private String m2183n() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        Random random = new Random();
        return hexString + (random.nextInt(OpenAuthTask.f253OK) + 1000);
    }

    /* renamed from: f */
    public String m2191f() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        return hexString.length() > 10 ? hexString.substring(hexString.length() - 10) : hexString;
    }

    /* renamed from: g */
    public void m2190g() {
        C1040c.m2160a(C1001a.f431x, "tid_str: del");
        m2184m();
    }

    /* renamed from: h */
    public boolean m2189h() {
        return m2192e();
    }

    /* renamed from: i */
    public Long m2188i() {
        return Long.valueOf(this.f606l);
    }

    /* renamed from: a */
    public void m2199a(String str, String str2) {
        C1040c.m2160a(C1001a.f431x, "tid_str: save");
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            this.f604j = str;
            this.f605k = str2;
            this.f606l = System.currentTimeMillis();
            m2181p();
            m2182o();
        }
    }

    /* renamed from: a */
    private void m2197a(String str, String str2, String str3, String str4, Long l) {
        if (!m2198a(str, str2, str3, str4)) {
            this.f604j = str;
            this.f605k = str2;
            this.f607m = str3;
            this.f608n = str4;
            if (l == null) {
                this.f606l = System.currentTimeMillis();
            } else {
                this.f606l = l.longValue();
            }
            m2181p();
        }
    }

    /* renamed from: p */
    private void m2181p() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tid", this.f604j);
            jSONObject.put(f598e, this.f605k);
            jSONObject.put(f599f, this.f606l);
            jSONObject.put(f600g, this.f607m);
            jSONObject.put(f601h, this.f608n);
            C1036a.m2177a(f594a, f595b, jSONObject.toString(), true);
        } catch (Exception e) {
            C1040c.m2158a(e);
        }
    }

    /* renamed from: com.alipay.sdk.tid.b$a */
    /* loaded from: classes.dex */
    public static class C1036a {
        /* renamed from: a */
        private static String m2180a() {
            return "!@#23457";
        }

        /* renamed from: a */
        public static boolean m2179a(String str, String str2) {
            if (C1035b.f602i == null) {
                return false;
            }
            return C1035b.f602i.getSharedPreferences(str, 0).contains(str2);
        }

        /* renamed from: b */
        public static void m2174b(String str, String str2) {
            if (C1035b.f602i != null) {
                C1035b.f602i.getSharedPreferences(str, 0).edit().remove(str2).apply();
            }
        }

        /* renamed from: c */
        public static String m2173c(String str, String str2) {
            return m2176a(str, str2, true);
        }

        /* renamed from: d */
        public static boolean m2172d(String str, String str2) {
            if (C1035b.f602i == null) {
                return false;
            }
            return C1035b.f602i.getSharedPreferences(str, 0).contains(str2);
        }

        /* renamed from: a */
        public static String m2176a(String str, String str2, boolean z) {
            if (C1035b.f602i == null) {
                return null;
            }
            String string = C1035b.f602i.getSharedPreferences(str, 0).getString(str2, null);
            if (!TextUtils.isEmpty(string) && z) {
                String b = C1010b.m2287b(string, m2175b());
                if (TextUtils.isEmpty(b)) {
                    b = C1010b.m2287b(string, m2180a());
                    if (!TextUtils.isEmpty(b)) {
                        m2177a(str, str2, b, true);
                    }
                }
                string = b;
                if (TextUtils.isEmpty(string)) {
                    C1040c.m2160a(C1001a.f431x, "tid_str: pref failed");
                }
            }
            C1040c.m2160a(C1001a.f431x, "tid_str: from local");
            return string;
        }

        /* renamed from: a */
        public static void m2178a(String str, String str2, String str3) {
            m2177a(str, str2, str3, true);
        }

        /* renamed from: a */
        public static void m2177a(String str, String str2, String str3, boolean z) {
            if (C1035b.f602i != null) {
                SharedPreferences sharedPreferences = C1035b.f602i.getSharedPreferences(str, 0);
                if (z) {
                    String b = m2175b();
                    String a = C1010b.m2288a(str3, b);
                    if (TextUtils.isEmpty(a)) {
                        String.format("LocalPreference::putLocalPreferences failed %s，%s", str3, b);
                    }
                    str3 = a;
                }
                sharedPreferences.edit().putString(str2, str3).apply();
            }
        }

        /* renamed from: b */
        private static String m2175b() {
            String str;
            try {
                str = C1035b.f602i.getApplicationContext().getPackageName();
            } catch (Throwable th) {
                C1040c.m2158a(th);
                str = "";
            }
            if (TextUtils.isEmpty(str)) {
                str = "unknow";
            }
            return (str + "00000000").substring(0, 8);
        }
    }
}
