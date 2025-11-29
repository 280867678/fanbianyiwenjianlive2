package com.alipay.sdk.p122h;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alipay.sdk.app.OpenAuthTask;
import com.alipay.sdk.p113a.C1634a;
import com.alipay.sdk.p116c.C1668e;
import com.alipay.sdk.util.C1699e;
import java.util.Random;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.h.c */
/* loaded from: classes.dex */
public class C1690c {

    /* renamed from: a */
    public static final String f11470a = "alipay_tid_storage";

    /* renamed from: b */
    public static final String f11471b = "tidinfo";

    /* renamed from: c */
    public static final String f11472c = "tid";

    /* renamed from: d */
    public static final String f11473d = "client_key";

    /* renamed from: e */
    public static final String f11474e = "timestamp";

    /* renamed from: f */
    public static final String f11475f = "vimei";

    /* renamed from: g */
    public static final String f11476g = "vimsi";

    /* renamed from: h */
    private static Context f11477h;

    /* renamed from: n */
    private static C1690c f11478n;

    /* renamed from: i */
    private String f11479i;

    /* renamed from: j */
    private String f11480j;

    /* renamed from: k */
    private long f11481k;

    /* renamed from: l */
    private String f11482l;

    /* renamed from: m */
    private String f11483m;

    /* renamed from: o */
    private boolean f11484o = false;

    /* renamed from: n */
    private void m32571n() {
    }

    /* renamed from: a */
    public static synchronized C1690c m32588a(Context context) {
        C1690c cVar;
        synchronized (C1690c.class) {
            if (f11478n == null) {
                f11478n = new C1690c();
            }
            if (f11477h == null) {
                f11478n.m32583b(context);
            }
            cVar = f11478n;
        }
        return cVar;
    }

    /* renamed from: b */
    private void m32583b(Context context) {
        if (context != null) {
            f11477h = context.getApplicationContext();
        }
        if (!this.f11484o) {
            this.f11484o = true;
            m32574k();
        }
    }

    /* renamed from: a */
    public String m32589a() {
        return this.f11479i;
    }

    /* renamed from: b */
    public String m32584b() {
        return this.f11480j;
    }

    /* renamed from: c */
    public String m32582c() {
        return this.f11482l;
    }

    /* renamed from: d */
    public String m32581d() {
        return this.f11483m;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0076  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m32574k() {
        /*
            r9 = this;
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r1 = 0
            java.lang.String r2 = "alipay_tid_storage"
            java.lang.String r3 = "tidinfo"
            r4 = 1
            java.lang.String r2 = com.alipay.sdk.p122h.C1690c.C1691a.m32565a(r2, r3, r4)     // Catch: Exception -> 0x005b
            boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch: Exception -> 0x005b
            if (r3 != 0) goto L_0x0057
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: Exception -> 0x005b
            r3.<init>(r2)     // Catch: Exception -> 0x005b
            java.lang.String r2 = "tid"
            java.lang.String r4 = ""
            java.lang.String r2 = r3.optString(r2, r4)     // Catch: Exception -> 0x005b
            java.lang.String r4 = "client_key"
            java.lang.String r5 = ""
            java.lang.String r4 = r3.optString(r4, r5)     // Catch: Exception -> 0x0054
            java.lang.String r5 = "timestamp"
            long r6 = java.lang.System.currentTimeMillis()     // Catch: Exception -> 0x0051
            long r5 = r3.optLong(r5, r6)     // Catch: Exception -> 0x0051
            java.lang.Long r0 = java.lang.Long.valueOf(r5)     // Catch: Exception -> 0x0051
            java.lang.String r5 = "vimei"
            java.lang.String r6 = ""
            java.lang.String r5 = r3.optString(r5, r6)     // Catch: Exception -> 0x0051
            java.lang.String r6 = "vimsi"
            java.lang.String r7 = ""
            java.lang.String r1 = r3.optString(r6, r7)     // Catch: Exception -> 0x004f
            r8 = r2
            r2 = r1
            r1 = r8
            goto L_0x0065
        L_0x004f:
            r3 = move-exception
            goto L_0x005f
        L_0x0051:
            r3 = move-exception
            r5 = r1
            goto L_0x005f
        L_0x0054:
            r3 = move-exception
            r4 = r1
            goto L_0x005e
        L_0x0057:
            r2 = r1
            r4 = r2
            r5 = r4
            goto L_0x0065
        L_0x005b:
            r3 = move-exception
            r2 = r1
            r4 = r2
        L_0x005e:
            r5 = r4
        L_0x005f:
            com.alipay.sdk.util.C1699e.m32533a(r3)
            r8 = r2
            r2 = r1
            r1 = r8
        L_0x0065:
            java.lang.String r3 = "mspl"
            java.lang.String r6 = "tid_str: load"
            com.alipay.sdk.util.C1699e.m32535a(r3, r6)
            boolean r3 = r9.m32586a(r1, r4, r5, r2)
            if (r3 == 0) goto L_0x0076
            r9.m32573l()
            goto L_0x0084
        L_0x0076:
            r9.f11479i = r1
            r9.f11480j = r4
            long r0 = r0.longValue()
            r9.f11481k = r0
            r9.f11482l = r5
            r9.f11483m = r2
        L_0x0084:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.p122h.C1690c.m32574k():void");
    }

    /* renamed from: a */
    private boolean m32586a(String str, String str2, String str3, String str4) {
        return TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4);
    }

    /* renamed from: e */
    public boolean m32580e() {
        return TextUtils.isEmpty(this.f11479i) || TextUtils.isEmpty(this.f11480j) || TextUtils.isEmpty(this.f11482l) || TextUtils.isEmpty(this.f11483m);
    }

    /* renamed from: l */
    private void m32573l() {
        this.f11479i = "";
        this.f11480j = m32579f();
        this.f11481k = System.currentTimeMillis();
        this.f11482l = m32572m();
        this.f11483m = m32572m();
        C1691a.m32564b(f11470a, f11471b);
    }

    /* renamed from: m */
    private String m32572m() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        Random random = new Random();
        return hexString + (random.nextInt(OpenAuthTask.f11158a) + 1000);
    }

    /* renamed from: f */
    public String m32579f() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        return hexString.length() > 10 ? hexString.substring(hexString.length() - 10) : hexString;
    }

    /* renamed from: g */
    public void m32578g() {
        C1699e.m32535a(C1634a.f11117x, "tid_str: del");
        m32573l();
    }

    /* renamed from: h */
    public boolean m32577h() {
        return m32580e();
    }

    /* renamed from: i */
    public Long m32576i() {
        return Long.valueOf(this.f11481k);
    }

    /* renamed from: a */
    public void m32587a(String str, String str2) {
        C1699e.m32535a(C1634a.f11117x, "tid_str: save");
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            this.f11479i = str;
            this.f11480j = str2;
            this.f11481k = System.currentTimeMillis();
            m32570o();
            m32571n();
        }
    }

    /* renamed from: a */
    private void m32585a(String str, String str2, String str3, String str4, Long l) {
        if (!m32586a(str, str2, str3, str4)) {
            this.f11479i = str;
            this.f11480j = str2;
            this.f11482l = str3;
            this.f11483m = str4;
            if (l == null) {
                this.f11481k = System.currentTimeMillis();
            } else {
                this.f11481k = l.longValue();
            }
            m32570o();
        }
    }

    /* renamed from: o */
    private void m32570o() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tid", this.f11479i);
            jSONObject.put(f11473d, this.f11480j);
            jSONObject.put("timestamp", this.f11481k);
            jSONObject.put(f11475f, this.f11482l);
            jSONObject.put(f11476g, this.f11483m);
            C1691a.m32566a(f11470a, f11471b, jSONObject.toString(), true);
        } catch (Exception e) {
            C1699e.m32533a(e);
        }
    }

    /* renamed from: com.alipay.sdk.h.c$a */
    /* loaded from: classes.dex */
    public static class C1691a {
        /* renamed from: a */
        public static boolean m32568a(String str, String str2) {
            if (C1690c.f11477h == null) {
                return false;
            }
            return C1690c.f11477h.getSharedPreferences(str, 0).contains(str2);
        }

        /* renamed from: b */
        public static void m32564b(String str, String str2) {
            if (C1690c.f11477h != null) {
                C1690c.f11477h.getSharedPreferences(str, 0).edit().remove(str2).apply();
            }
        }

        /* renamed from: c */
        public static String m32563c(String str, String str2) {
            return m32565a(str, str2, true);
        }

        /* renamed from: d */
        public static boolean m32562d(String str, String str2) {
            if (C1690c.f11477h == null) {
                return false;
            }
            return C1690c.f11477h.getSharedPreferences(str, 0).contains(str2);
        }

        /* renamed from: a */
        public static String m32565a(String str, String str2, boolean z) {
            if (C1690c.f11477h == null) {
                return null;
            }
            String string = C1690c.f11477h.getSharedPreferences(str, 0).getString(str2, null);
            if (!TextUtils.isEmpty(string) && z) {
                string = C1668e.m32674b(m32569a(), string, string);
                if (TextUtils.isEmpty(string)) {
                    C1699e.m32535a(C1634a.f11117x, "tid_str: pref failed");
                }
            }
            C1699e.m32535a(C1634a.f11117x, "tid_str: from local");
            return string;
        }

        /* renamed from: a */
        public static void m32567a(String str, String str2, String str3) {
            m32566a(str, str2, str3, true);
        }

        /* renamed from: a */
        public static void m32566a(String str, String str2, String str3, boolean z) {
            if (C1690c.f11477h != null) {
                SharedPreferences sharedPreferences = C1690c.f11477h.getSharedPreferences(str, 0);
                if (z) {
                    String a = m32569a();
                    String a2 = C1668e.m32676a(a, str3, str3);
                    if (TextUtils.isEmpty(a2)) {
                        String.format("LocalPreference::putLocalPreferences failed %s，%s", str3, a);
                    }
                    str3 = a2;
                }
                sharedPreferences.edit().putString(str2, str3).apply();
            }
        }

        /* renamed from: a */
        private static String m32569a() {
            String str = "";
            try {
                str = C1690c.f11477h.getApplicationContext().getPackageName();
            } catch (Throwable th) {
                C1699e.m32533a(th);
            }
            return (str + "0000000000000000000000000000").substring(0, 24);
        }
    }
}
