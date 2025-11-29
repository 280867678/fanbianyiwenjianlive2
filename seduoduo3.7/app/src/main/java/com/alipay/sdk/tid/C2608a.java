package com.alipay.sdk.tid;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alipay.sdk.encrypt.C2588e;
import com.alipay.sdk.util.C2613c;
import java.util.Random;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.tid.a */
/* loaded from: classes.dex */
public class C2608a {

    /* renamed from: a */
    public static Context f8927a;

    /* renamed from: b */
    public static C2608a f8928b;

    /* renamed from: c */
    public String f8929c;

    /* renamed from: d */
    public String f8930d;

    /* renamed from: e */
    public long f8931e;

    /* renamed from: f */
    public String f8932f;

    /* renamed from: g */
    public String f8933g;

    /* renamed from: h */
    public boolean f8934h = false;

    /* renamed from: a */
    public static synchronized C2608a m35496a(Context context) {
        C2608a aVar;
        synchronized (C2608a.class) {
            if (f8928b == null) {
                f8928b = new C2608a();
            }
            if (f8927a == null) {
                f8928b.m35492b(context);
            }
            aVar = f8928b;
        }
        return aVar;
    }

    /* renamed from: b */
    public final void m35492b(Context context) {
        if (context != null) {
            f8927a = context.getApplicationContext();
        }
        if (!this.f8934h) {
            this.f8934h = true;
            m35489e();
        }
    }

    /* renamed from: c */
    public String m35491c() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        return hexString.length() > 10 ? hexString.substring(hexString.length() - 10) : hexString;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m35489e() {
        /*
            r9 = this;
            java.lang.String r0 = ""
            long r1 = java.lang.System.currentTimeMillis()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r2 = 0
            java.lang.String r3 = "alipay_tid_storage"
            java.lang.String r4 = "tidinfo"
            r5 = 1
            java.lang.String r3 = com.alipay.sdk.tid.C2608a.C2609a.m35481a(r3, r4, r5)     // Catch: java.lang.Exception -> L52
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Exception -> L52
            if (r4 != 0) goto L4e
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Exception -> L52
            r4.<init>(r3)     // Catch: java.lang.Exception -> L52
            java.lang.String r3 = "tid"
            java.lang.String r3 = r4.optString(r3, r0)     // Catch: java.lang.Exception -> L52
            java.lang.String r5 = "client_key"
            java.lang.String r5 = r4.optString(r5, r0)     // Catch: java.lang.Exception -> L4b
            java.lang.String r6 = "timestamp"
            long r7 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L48
            long r6 = r4.optLong(r6, r7)     // Catch: java.lang.Exception -> L48
            java.lang.Long r1 = java.lang.Long.valueOf(r6)     // Catch: java.lang.Exception -> L48
            java.lang.String r6 = "vimei"
            java.lang.String r6 = r4.optString(r6, r0)     // Catch: java.lang.Exception -> L48
            java.lang.String r7 = "vimsi"
            java.lang.String r0 = r4.optString(r7, r0)     // Catch: java.lang.Exception -> L46
            goto L5a
        L46:
            r0 = move-exception
            goto L56
        L48:
            r0 = move-exception
            r6 = r2
            goto L56
        L4b:
            r0 = move-exception
            r5 = r2
            goto L55
        L4e:
            r0 = r2
            r5 = r0
            r6 = r5
            goto L5b
        L52:
            r0 = move-exception
            r3 = r2
            r5 = r3
        L55:
            r6 = r5
        L56:
            com.alipay.sdk.util.C2613c.m35466a(r0)
            r0 = r2
        L5a:
            r2 = r3
        L5b:
            java.lang.String r3 = "mspl"
            java.lang.String r4 = "tid_str: load"
            com.alipay.sdk.util.C2613c.m35468a(r3, r4)
            boolean r3 = r9.m35494a(r2, r5, r6, r0)
            if (r3 == 0) goto L6c
            r9.m35488f()
            goto L7a
        L6c:
            r9.f8929c = r2
            r9.f8930d = r5
            long r1 = r1.longValue()
            r9.f8931e = r1
            r9.f8932f = r6
            r9.f8933g = r0
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.tid.C2608a.m35489e():void");
    }

    /* renamed from: f */
    public final void m35488f() {
        this.f8929c = "";
        this.f8930d = m35491c();
        this.f8931e = System.currentTimeMillis();
        this.f8932f = m35487g();
        this.f8933g = m35487g();
        C2609a.m35483a("alipay_tid_storage", "tidinfo");
    }

    /* renamed from: g */
    public final String m35487g() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        Random random = new Random();
        return hexString + (random.nextInt(9000) + 1000);
    }

    /* renamed from: h */
    public final void m35486h() {
    }

    /* renamed from: i */
    public final void m35485i() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tid", this.f8929c);
            jSONObject.put("client_key", this.f8930d);
            jSONObject.put("timestamp", this.f8931e);
            jSONObject.put("vimei", this.f8932f);
            jSONObject.put("vimsi", this.f8933g);
            C2609a.m35482a("alipay_tid_storage", "tidinfo", jSONObject.toString(), true);
        } catch (Exception e) {
            C2613c.m35466a(e);
        }
    }

    /* renamed from: com.alipay.sdk.tid.a$a */
    /* loaded from: classes.dex */
    public static class C2609a {
        /* renamed from: a */
        public static void m35483a(String str, String str2) {
            if (C2608a.f8927a != null) {
                C2608a.f8927a.getSharedPreferences(str, 0).edit().remove(str2).apply();
            }
        }

        /* renamed from: a */
        public static String m35481a(String str, String str2, boolean z) {
            if (C2608a.f8927a == null) {
                return null;
            }
            String string = C2608a.f8927a.getSharedPreferences(str, 0).getString(str2, null);
            if (!TextUtils.isEmpty(string) && z) {
                string = C2588e.m35570b(m35484a(), string, string);
                if (TextUtils.isEmpty(string)) {
                    C2613c.m35468a("mspl", "tid_str: pref failed");
                }
            }
            C2613c.m35468a("mspl", "tid_str: from local");
            return string;
        }

        /* renamed from: a */
        public static void m35482a(String str, String str2, String str3, boolean z) {
            if (C2608a.f8927a != null) {
                SharedPreferences sharedPreferences = C2608a.f8927a.getSharedPreferences(str, 0);
                if (z) {
                    String a = m35484a();
                    String a2 = C2588e.m35572a(a, str3, str3);
                    if (TextUtils.isEmpty(a2)) {
                        String.format("LocalPreference::putLocalPreferences failed %s，%s", str3, a);
                    }
                    str3 = a2;
                }
                sharedPreferences.edit().putString(str2, str3).apply();
            }
        }

        /* renamed from: a */
        public static String m35484a() {
            String str;
            try {
                str = C2608a.f8927a.getApplicationContext().getPackageName();
            } catch (Throwable th) {
                C2613c.m35466a(th);
                str = "";
            }
            return (str + "0000000000000000000000000000").substring(0, 24);
        }
    }

    /* renamed from: b */
    public String m35493b() {
        return this.f8930d;
    }

    /* renamed from: a */
    public String m35497a() {
        return this.f8929c;
    }

    /* renamed from: a */
    public final boolean m35494a(String str, String str2, String str3, String str4) {
        return TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4);
    }

    /* renamed from: a */
    public void m35495a(String str, String str2) {
        C2613c.m35468a("mspl", "tid_str: save");
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            this.f8929c = str;
            this.f8930d = str2;
            this.f8931e = System.currentTimeMillis();
            m35485i();
            m35486h();
        }
    }
}
