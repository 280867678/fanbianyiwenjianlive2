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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void k() {
        /*
            r9 = this;
            android.content.Context r0 = com.alipay.sdk.tid.b.i
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            java.lang.String r1 = "upgraded_from_db"
            java.lang.String r2 = "alipay_tid_storage"
            boolean r3 = com.alipay.sdk.tid.b.a.d(r2, r1)
            java.lang.String r4 = "mspl"
            if (r3 == 0) goto L_0x0017
            java.lang.String r0 = "tid_mig: pass"
            com.alipay.sdk.util.c.a(r4, r0)
            return
        L_0x0017:
            r3 = 0
            java.lang.String r5 = "tid_mig: from db"
            com.alipay.sdk.util.c.a(r4, r5)     // Catch: all -> 0x004f
            com.alipay.sdk.tid.a r5 = new com.alipay.sdk.tid.a     // Catch: all -> 0x004f
            r5.<init>(r0)     // Catch: all -> 0x004f
            com.alipay.sdk.util.a r3 = com.alipay.sdk.util.a.a(r0)     // Catch: all -> 0x004d
            java.lang.String r3 = r3.b()     // Catch: all -> 0x004d
            com.alipay.sdk.util.a r6 = com.alipay.sdk.util.a.a(r0)     // Catch: all -> 0x004d
            java.lang.String r6 = r6.a()     // Catch: all -> 0x004d
            java.lang.String r7 = r5.a(r3, r6)     // Catch: all -> 0x004d
            java.lang.String r3 = r5.b(r3, r6)     // Catch: all -> 0x004d
            boolean r6 = android.text.TextUtils.isEmpty(r7)     // Catch: all -> 0x004d
            if (r6 != 0) goto L_0x0049
            boolean r6 = android.text.TextUtils.isEmpty(r3)     // Catch: all -> 0x004d
            if (r6 != 0) goto L_0x0049
            r9.a(r7, r3)     // Catch: all -> 0x004d
        L_0x0049:
            r5.close()
            goto L_0x0059
        L_0x004d:
            r3 = move-exception
            goto L_0x0053
        L_0x004f:
            r5 = move-exception
            r8 = r5
            r5 = r3
            r3 = r8
        L_0x0053:
            com.alipay.sdk.util.c.a(r3)     // Catch: all -> 0x0084
            if (r5 == 0) goto L_0x0059
            goto L_0x0049
        L_0x0059:
            java.lang.String r3 = "tid_mig: db purge"
            com.alipay.sdk.util.c.a(r4, r3)     // Catch: all -> 0x006d
            com.alipay.sdk.tid.a r3 = new com.alipay.sdk.tid.a     // Catch: all -> 0x006d
            r3.<init>(r0)     // Catch: all -> 0x006d
            r3.a()     // Catch: all -> 0x006a
            r3.close()
            goto L_0x0076
        L_0x006a:
            r0 = move-exception
            r5 = r3
            goto L_0x006e
        L_0x006d:
            r0 = move-exception
        L_0x006e:
            com.alipay.sdk.util.c.a(r0)     // Catch: all -> 0x007d
            if (r5 == 0) goto L_0x0076
            r5.close()
        L_0x0076:
            r0 = 0
            java.lang.String r3 = "updated"
            com.alipay.sdk.tid.b.a.a(r2, r1, r3, r0)
            return
        L_0x007d:
            r0 = move-exception
            if (r5 == 0) goto L_0x0083
            r5.close()
        L_0x0083:
            throw r0
        L_0x0084:
            r0 = move-exception
            if (r5 == 0) goto L_0x008a
            r5.close()
        L_0x008a:
            goto L_0x008c
        L_0x008b:
            throw r0
        L_0x008c:
            goto L_0x008b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.tid.b.k():void");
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void l() {
        /*
            r9 = this;
            java.lang.String r0 = ""
            long r1 = java.lang.System.currentTimeMillis()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r2 = 0
            java.lang.String r3 = "alipay_tid_storage"
            java.lang.String r4 = "tidinfo"
            r5 = 1
            java.lang.String r3 = com.alipay.sdk.tid.b.a.a(r3, r4, r5)     // Catch: Exception -> 0x0054
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch: Exception -> 0x0054
            if (r4 != 0) goto L_0x0050
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: Exception -> 0x0054
            r4.<init>(r3)     // Catch: Exception -> 0x0054
            java.lang.String r3 = "tid"
            java.lang.String r3 = r4.optString(r3, r0)     // Catch: Exception -> 0x0054
            java.lang.String r5 = "client_key"
            java.lang.String r5 = r4.optString(r5, r0)     // Catch: Exception -> 0x004d
            java.lang.String r6 = "timestamp"
            long r7 = java.lang.System.currentTimeMillis()     // Catch: Exception -> 0x004a
            long r6 = r4.optLong(r6, r7)     // Catch: Exception -> 0x004a
            java.lang.Long r1 = java.lang.Long.valueOf(r6)     // Catch: Exception -> 0x004a
            java.lang.String r6 = "vimei"
            java.lang.String r6 = r4.optString(r6, r0)     // Catch: Exception -> 0x004a
            java.lang.String r7 = "vimsi"
            java.lang.String r0 = r4.optString(r7, r0)     // Catch: Exception -> 0x0048
            goto L_0x005c
        L_0x0048:
            r0 = move-exception
            goto L_0x0058
        L_0x004a:
            r0 = move-exception
            r6 = r2
            goto L_0x0058
        L_0x004d:
            r0 = move-exception
            r5 = r2
            goto L_0x0057
        L_0x0050:
            r0 = r2
            r5 = r0
            r6 = r5
            goto L_0x005d
        L_0x0054:
            r0 = move-exception
            r3 = r2
            r5 = r3
        L_0x0057:
            r6 = r5
        L_0x0058:
            com.alipay.sdk.util.c.a(r0)
            r0 = r2
        L_0x005c:
            r2 = r3
        L_0x005d:
            java.lang.String r3 = "mspl"
            java.lang.String r4 = "tid_str: load"
            com.alipay.sdk.util.c.a(r3, r4)
            boolean r3 = r9.a(r2, r5, r6, r0)
            if (r3 == 0) goto L_0x006e
            r9.m()
            goto L_0x007c
        L_0x006e:
            r9.j = r2
            r9.k = r5
            long r1 = r1.longValue()
            r9.l = r1
            r9.m = r6
            r9.n = r0
        L_0x007c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.tid.b.l():void");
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
