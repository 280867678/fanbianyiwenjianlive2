package com.alipay.sdk.p115h;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alipay.sdk.app.OpenAuthTask;
import com.alipay.sdk.p106a.C1422a;
import com.alipay.sdk.p109c.C1456e;
import com.alipay.sdk.util.C1487e;
import java.util.Random;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.h.c */
/* loaded from: classes.dex */
public class C1478c {

    /* renamed from: a */
    public static final String f9940a = "alipay_tid_storage";

    /* renamed from: b */
    public static final String f9941b = "tidinfo";

    /* renamed from: c */
    public static final String f9942c = "tid";

    /* renamed from: d */
    public static final String f9943d = "client_key";

    /* renamed from: e */
    public static final String f9944e = "timestamp";

    /* renamed from: f */
    public static final String f9945f = "vimei";

    /* renamed from: g */
    public static final String f9946g = "vimsi";

    /* renamed from: h */
    private static Context f9947h;

    /* renamed from: n */
    private static C1478c f9948n;

    /* renamed from: i */
    private String f9949i;

    /* renamed from: j */
    private String f9950j;

    /* renamed from: k */
    private long f9951k;

    /* renamed from: l */
    private String f9952l;

    /* renamed from: m */
    private String f9953m;

    /* renamed from: o */
    private boolean f9954o = false;

    /* renamed from: n */
    private void m28727n() {
    }

    /* renamed from: a */
    public static synchronized C1478c m28744a(Context context) {
        C1478c cVar;
        synchronized (C1478c.class) {
            if (f9948n == null) {
                f9948n = new C1478c();
            }
            if (f9947h == null) {
                f9948n.m28739b(context);
            }
            cVar = f9948n;
        }
        return cVar;
    }

    /* renamed from: b */
    private void m28739b(Context context) {
        if (context != null) {
            f9947h = context.getApplicationContext();
        }
        if (!this.f9954o) {
            this.f9954o = true;
            m28730k();
        }
    }

    /* renamed from: a */
    public String m28745a() {
        return this.f9949i;
    }

    /* renamed from: b */
    public String m28740b() {
        return this.f9950j;
    }

    /* renamed from: c */
    public String m28738c() {
        return this.f9952l;
    }

    /* renamed from: d */
    public String m28737d() {
        return this.f9953m;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0076  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m28730k() {
        /*
            r9 = this;
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r1 = 0
            java.lang.String r2 = "alipay_tid_storage"
            java.lang.String r3 = "tidinfo"
            r4 = 1
            java.lang.String r2 = com.alipay.sdk.p115h.C1478c.C1479a.m28721a(r2, r3, r4)     // Catch: Exception -> 0x005b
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
            com.alipay.sdk.util.C1487e.m28689a(r3)
            r8 = r2
            r2 = r1
            r1 = r8
        L_0x0065:
            java.lang.String r3 = "mspl"
            java.lang.String r6 = "tid_str: load"
            com.alipay.sdk.util.C1487e.m28691a(r3, r6)
            boolean r3 = r9.m28742a(r1, r4, r5, r2)
            if (r3 == 0) goto L_0x0076
            r9.m28729l()
            goto L_0x0084
        L_0x0076:
            r9.f9949i = r1
            r9.f9950j = r4
            long r0 = r0.longValue()
            r9.f9951k = r0
            r9.f9952l = r5
            r9.f9953m = r2
        L_0x0084:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.p115h.C1478c.m28730k():void");
    }

    /* renamed from: a */
    private boolean m28742a(String str, String str2, String str3, String str4) {
        return TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4);
    }

    /* renamed from: e */
    public boolean m28736e() {
        return TextUtils.isEmpty(this.f9949i) || TextUtils.isEmpty(this.f9950j) || TextUtils.isEmpty(this.f9952l) || TextUtils.isEmpty(this.f9953m);
    }

    /* renamed from: l */
    private void m28729l() {
        this.f9949i = "";
        this.f9950j = m28735f();
        this.f9951k = System.currentTimeMillis();
        this.f9952l = m28728m();
        this.f9953m = m28728m();
        C1479a.m28720b(f9940a, f9941b);
    }

    /* renamed from: m */
    private String m28728m() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        Random random = new Random();
        return hexString + (random.nextInt(OpenAuthTask.f9628a) + 1000);
    }

    /* renamed from: f */
    public String m28735f() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        return hexString.length() > 10 ? hexString.substring(hexString.length() - 10) : hexString;
    }

    /* renamed from: g */
    public void m28734g() {
        C1487e.m28691a(C1422a.f9587x, "tid_str: del");
        m28729l();
    }

    /* renamed from: h */
    public boolean m28733h() {
        return m28736e();
    }

    /* renamed from: i */
    public Long m28732i() {
        return Long.valueOf(this.f9951k);
    }

    /* renamed from: a */
    public void m28743a(String str, String str2) {
        C1487e.m28691a(C1422a.f9587x, "tid_str: save");
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            this.f9949i = str;
            this.f9950j = str2;
            this.f9951k = System.currentTimeMillis();
            m28726o();
            m28727n();
        }
    }

    /* renamed from: a */
    private void m28741a(String str, String str2, String str3, String str4, Long l) {
        if (!m28742a(str, str2, str3, str4)) {
            this.f9949i = str;
            this.f9950j = str2;
            this.f9952l = str3;
            this.f9953m = str4;
            if (l == null) {
                this.f9951k = System.currentTimeMillis();
            } else {
                this.f9951k = l.longValue();
            }
            m28726o();
        }
    }

    /* renamed from: o */
    private void m28726o() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tid", this.f9949i);
            jSONObject.put(f9943d, this.f9950j);
            jSONObject.put("timestamp", this.f9951k);
            jSONObject.put(f9945f, this.f9952l);
            jSONObject.put(f9946g, this.f9953m);
            C1479a.m28722a(f9940a, f9941b, jSONObject.toString(), true);
        } catch (Exception e) {
            C1487e.m28689a(e);
        }
    }

    /* renamed from: com.alipay.sdk.h.c$a */
    /* loaded from: classes.dex */
    public static class C1479a {
        /* renamed from: a */
        public static boolean m28724a(String str, String str2) {
            if (C1478c.f9947h == null) {
                return false;
            }
            return C1478c.f9947h.getSharedPreferences(str, 0).contains(str2);
        }

        /* renamed from: b */
        public static void m28720b(String str, String str2) {
            if (C1478c.f9947h != null) {
                C1478c.f9947h.getSharedPreferences(str, 0).edit().remove(str2).apply();
            }
        }

        /* renamed from: c */
        public static String m28719c(String str, String str2) {
            return m28721a(str, str2, true);
        }

        /* renamed from: d */
        public static boolean m28718d(String str, String str2) {
            if (C1478c.f9947h == null) {
                return false;
            }
            return C1478c.f9947h.getSharedPreferences(str, 0).contains(str2);
        }

        /* renamed from: a */
        public static String m28721a(String str, String str2, boolean z) {
            if (C1478c.f9947h == null) {
                return null;
            }
            String string = C1478c.f9947h.getSharedPreferences(str, 0).getString(str2, null);
            if (!TextUtils.isEmpty(string) && z) {
                string = C1456e.m28830b(m28725a(), string, string);
                if (TextUtils.isEmpty(string)) {
                    C1487e.m28691a(C1422a.f9587x, "tid_str: pref failed");
                }
            }
            C1487e.m28691a(C1422a.f9587x, "tid_str: from local");
            return string;
        }

        /* renamed from: a */
        public static void m28723a(String str, String str2, String str3) {
            m28722a(str, str2, str3, true);
        }

        /* renamed from: a */
        public static void m28722a(String str, String str2, String str3, boolean z) {
            if (C1478c.f9947h != null) {
                SharedPreferences sharedPreferences = C1478c.f9947h.getSharedPreferences(str, 0);
                if (z) {
                    String a = m28725a();
                    String a2 = C1456e.m28832a(a, str3, str3);
                    if (TextUtils.isEmpty(a2)) {
                        String.format("LocalPreference::putLocalPreferences failed %s，%s", str3, a);
                    }
                    str3 = a2;
                }
                sharedPreferences.edit().putString(str2, str3).apply();
            }
        }

        /* renamed from: a */
        private static String m28725a() {
            String str = "";
            try {
                str = C1478c.f9947h.getApplicationContext().getPackageName();
            } catch (Throwable th) {
                C1487e.m28689a(th);
            }
            return (str + "0000000000000000000000000000").substring(0, 24);
        }
    }
}
