package c.a.b.j;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alipay.sdk.app.OpenAuthTask;
import com.alipay.sdk.util.e;
import java.util.Random;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class c {
    public static final String g = "alipay_tid_storage";
    public static final String h = "tidinfo";
    public static final String i = "tid";
    public static final String j = "client_key";
    public static final String k = "timestamp";
    public static final String l = "vimei";
    public static final String m = "vimsi";
    private static Context n;
    private static c o;

    /* renamed from: a  reason: collision with root package name */
    private String f2644a;

    /* renamed from: b  reason: collision with root package name */
    private String f2645b;

    /* renamed from: c  reason: collision with root package name */
    private long f2646c;

    /* renamed from: d  reason: collision with root package name */
    private String f2647d;
    private String e;
    private boolean f = false;

    public static synchronized c a(Context context) {
        c cVar;
        synchronized (c.class) {
            if (o == null) {
                o = new c();
            }
            if (n == null) {
                o.b(context);
            }
            cVar = o;
        }
        return cVar;
    }

    private void b(Context context) {
        if (context != null) {
            n = context.getApplicationContext();
        }
        if (!this.f) {
            this.f = true;
            k();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void k() {
        /*
            r9 = this;
            java.lang.String r0 = ""
            long r1 = java.lang.System.currentTimeMillis()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r2 = 0
            java.lang.String r3 = "alipay_tid_storage"
            java.lang.String r4 = "tidinfo"
            r5 = 1
            java.lang.String r3 = c.a.b.j.c.a.a(r3, r4, r5)     // Catch: Exception -> 0x0052
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch: Exception -> 0x0052
            if (r4 != 0) goto L_0x004e
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: Exception -> 0x0052
            r4.<init>(r3)     // Catch: Exception -> 0x0052
            java.lang.String r3 = "tid"
            java.lang.String r3 = r4.optString(r3, r0)     // Catch: Exception -> 0x0052
            java.lang.String r5 = "client_key"
            java.lang.String r5 = r4.optString(r5, r0)     // Catch: Exception -> 0x004b
            java.lang.String r6 = "timestamp"
            long r7 = java.lang.System.currentTimeMillis()     // Catch: Exception -> 0x0048
            long r6 = r4.optLong(r6, r7)     // Catch: Exception -> 0x0048
            java.lang.Long r1 = java.lang.Long.valueOf(r6)     // Catch: Exception -> 0x0048
            java.lang.String r6 = "vimei"
            java.lang.String r6 = r4.optString(r6, r0)     // Catch: Exception -> 0x0048
            java.lang.String r7 = "vimsi"
            java.lang.String r0 = r4.optString(r7, r0)     // Catch: Exception -> 0x0046
            goto L_0x005a
        L_0x0046:
            r0 = move-exception
            goto L_0x0056
        L_0x0048:
            r0 = move-exception
            r6 = r2
            goto L_0x0056
        L_0x004b:
            r0 = move-exception
            r5 = r2
            goto L_0x0055
        L_0x004e:
            r0 = r2
            r5 = r0
            r6 = r5
            goto L_0x005b
        L_0x0052:
            r0 = move-exception
            r3 = r2
            r5 = r3
        L_0x0055:
            r6 = r5
        L_0x0056:
            com.alipay.sdk.util.e.a(r0)
            r0 = r2
        L_0x005a:
            r2 = r3
        L_0x005b:
            java.lang.String r3 = "mspl"
            java.lang.String r4 = "tid_str: load"
            com.alipay.sdk.util.e.a(r3, r4)
            boolean r3 = r9.a(r2, r5, r6, r0)
            if (r3 == 0) goto L_0x006c
            r9.l()
            goto L_0x007a
        L_0x006c:
            r9.f2644a = r2
            r9.f2645b = r5
            long r1 = r1.longValue()
            r9.f2646c = r1
            r9.f2647d = r6
            r9.e = r0
        L_0x007a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c.a.b.j.c.k():void");
    }

    private void l() {
        this.f2644a = "";
        this.f2645b = f();
        this.f2646c = System.currentTimeMillis();
        this.f2647d = m();
        this.e = m();
        a.b(g, h);
    }

    private String m() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        Random random = new Random();
        return hexString + (random.nextInt(OpenAuthTask.g) + 1000);
    }

    private void n() {
    }

    private void o() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tid", this.f2644a);
            jSONObject.put(j, this.f2645b);
            jSONObject.put("timestamp", this.f2646c);
            jSONObject.put(l, this.f2647d);
            jSONObject.put(m, this.e);
            a.a(g, h, jSONObject.toString(), true);
        } catch (Exception e) {
            e.a(e);
        }
    }

    public String c() {
        return this.f2647d;
    }

    public String d() {
        return this.e;
    }

    public boolean e() {
        return TextUtils.isEmpty(this.f2644a) || TextUtils.isEmpty(this.f2645b) || TextUtils.isEmpty(this.f2647d) || TextUtils.isEmpty(this.e);
    }

    public String f() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        return hexString.length() > 10 ? hexString.substring(hexString.length() - 10) : hexString;
    }

    public void g() {
        e.a(c.a.b.c.a.x, "tid_str: del");
        l();
    }

    public boolean h() {
        return e();
    }

    public Long i() {
        return Long.valueOf(this.f2646c);
    }

    /* loaded from: classes.dex */
    public static class a {
        public static boolean a(String str, String str2) {
            if (c.n == null) {
                return false;
            }
            return c.n.getSharedPreferences(str, 0).contains(str2);
        }

        public static void b(String str, String str2) {
            if (c.n != null) {
                c.n.getSharedPreferences(str, 0).edit().remove(str2).apply();
            }
        }

        public static String c(String str, String str2) {
            return a(str, str2, true);
        }

        public static boolean d(String str, String str2) {
            if (c.n == null) {
                return false;
            }
            return c.n.getSharedPreferences(str, 0).contains(str2);
        }

        public static String a(String str, String str2, boolean z) {
            if (c.n == null) {
                return null;
            }
            String string = c.n.getSharedPreferences(str, 0).getString(str2, null);
            if (!TextUtils.isEmpty(string) && z) {
                string = c.a.b.e.e.b(a(), string, string);
                if (TextUtils.isEmpty(string)) {
                    e.a(c.a.b.c.a.x, "tid_str: pref failed");
                }
            }
            e.a(c.a.b.c.a.x, "tid_str: from local");
            return string;
        }

        public static void a(String str, String str2, String str3) {
            a(str, str2, str3, true);
        }

        public static void a(String str, String str2, String str3, boolean z) {
            if (c.n != null) {
                SharedPreferences sharedPreferences = c.n.getSharedPreferences(str, 0);
                if (z) {
                    String a2 = a();
                    String a3 = c.a.b.e.e.a(a2, str3, str3);
                    if (TextUtils.isEmpty(a3)) {
                        String.format("LocalPreference::putLocalPreferences failed %s，%s", str3, a2);
                    }
                    str3 = a3;
                }
                sharedPreferences.edit().putString(str2, str3).apply();
            }
        }

        private static String a() {
            String str;
            try {
                str = c.n.getApplicationContext().getPackageName();
            } catch (Throwable th) {
                e.a(th);
                str = "";
            }
            return (str + "0000000000000000000000000000").substring(0, 24);
        }
    }

    public String b() {
        return this.f2645b;
    }

    public String a() {
        return this.f2644a;
    }

    private boolean a(String str, String str2, String str3, String str4) {
        return TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4);
    }

    public void a(String str, String str2) {
        e.a(c.a.b.c.a.x, "tid_str: save");
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            this.f2644a = str;
            this.f2645b = str2;
            this.f2646c = System.currentTimeMillis();
            o();
            n();
        }
    }

    private void a(String str, String str2, String str3, String str4, Long l2) {
        if (!a(str, str2, str3, str4)) {
            this.f2644a = str;
            this.f2645b = str2;
            this.f2647d = str3;
            this.e = str4;
            if (l2 == null) {
                this.f2646c = System.currentTimeMillis();
            } else {
                this.f2646c = l2.longValue();
            }
            o();
        }
    }
}
