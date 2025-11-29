package com.alipay.sdk.p087h;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alipay.sdk.app.OpenAuthTask;
import com.alipay.sdk.p078a.C2719a;
import com.alipay.sdk.p081c.C2752b;
import com.alipay.sdk.util.C2788e;
import java.util.Random;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.h.d */
/* loaded from: classes2.dex */
public class C2779d {

    /* renamed from: a */
    public static final String f5696a = "alipay_tid_storage";

    /* renamed from: b */
    public static final String f5697b = "tidinfo";

    /* renamed from: c */
    public static final String f5698c = "upgraded_from_db";

    /* renamed from: d */
    public static final String f5699d = "tid";

    /* renamed from: e */
    public static final String f5700e = "client_key";

    /* renamed from: f */
    public static final String f5701f = "timestamp";

    /* renamed from: g */
    public static final String f5702g = "vimei";

    /* renamed from: h */
    public static final String f5703h = "vimsi";

    /* renamed from: i */
    private static Context f5704i;

    /* renamed from: o */
    private static C2779d f5705o;

    /* renamed from: j */
    private String f5706j;

    /* renamed from: k */
    private String f5707k;

    /* renamed from: l */
    private long f5708l;

    /* renamed from: m */
    private String f5709m;

    /* renamed from: n */
    private String f5710n;

    /* renamed from: p */
    private boolean f5711p = false;

    /* renamed from: o */
    private void m66616o() {
    }

    /* renamed from: a */
    public static synchronized C2779d m66634a(Context context) {
        C2779d dVar;
        synchronized (C2779d.class) {
            if (f5705o == null) {
                f5705o = new C2779d();
            }
            if (f5704i == null) {
                f5705o.m66629b(context);
            }
            dVar = f5705o;
        }
        return dVar;
    }

    /* renamed from: b */
    private void m66629b(Context context) {
        if (context != null) {
            f5704i = context.getApplicationContext();
        }
        if (!this.f5711p) {
            this.f5711p = true;
            m66620k();
            m66619l();
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:18:0x004f
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: k */
    private void m66620k() {
        /*
            r9 = this;
            android.content.Context r0 = com.alipay.sdk.p087h.C2779d.f5704i
            if (r0 != 0) goto L5
            return
        L5:
            java.lang.String r1 = "upgraded_from_db"
            java.lang.String r2 = "alipay_tid_storage"
            boolean r3 = com.alipay.sdk.p087h.C2779d.C2780a.m66606d(r2, r1)
            java.lang.String r4 = "mspl"
            if (r3 == 0) goto L17
            java.lang.String r0 = "tid_mig: pass"
            com.alipay.sdk.util.C2788e.m66579a(r4, r0)
            return
        L17:
            r3 = 0
            java.lang.String r5 = "tid_mig: from db"
            com.alipay.sdk.util.C2788e.m66579a(r4, r5)     // Catch: java.lang.Throwable -> L52
            com.alipay.sdk.h.c r5 = new com.alipay.sdk.h.c     // Catch: java.lang.Throwable -> L52
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L52
            com.alipay.sdk.util.b r3 = com.alipay.sdk.util.C2785b.m66592a(r0)     // Catch: java.lang.Throwable -> L4d
            java.lang.String r3 = r3.m66591b()     // Catch: java.lang.Throwable -> L4d
            com.alipay.sdk.util.b r6 = com.alipay.sdk.util.C2785b.m66592a(r0)     // Catch: java.lang.Throwable -> L4d
            java.lang.String r6 = r6.m66593a()     // Catch: java.lang.Throwable -> L4d
            java.lang.String r7 = r5.m66638a(r3, r6)     // Catch: java.lang.Throwable -> L4d
            java.lang.String r3 = r5.m66637b(r3, r6)     // Catch: java.lang.Throwable -> L4d
            boolean r6 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Throwable -> L4d
            if (r6 != 0) goto L49
            boolean r6 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L4d
            if (r6 != 0) goto L49
            r9.m66633a(r7, r3)     // Catch: java.lang.Throwable -> L4d
        L49:
            r5.close()
            goto L5c
        L4d:
            r3 = move-exception
            goto L56
        L4f:
            r0 = move-exception
            r5 = r3
            goto L8c
        L52:
            r5 = move-exception
            r8 = r5
            r5 = r3
            r3 = r8
        L56:
            com.alipay.sdk.util.C2788e.m66577a(r3)     // Catch: java.lang.Throwable -> L8b
            if (r5 == 0) goto L5c
            goto L49
        L5c:
            java.lang.String r3 = "tid_mig: db purge"
            com.alipay.sdk.util.C2788e.m66579a(r4, r3)     // Catch: java.lang.Throwable -> L75
            com.alipay.sdk.h.c r3 = new com.alipay.sdk.h.c     // Catch: java.lang.Throwable -> L75
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L75
            r3.m66639a()     // Catch: java.lang.Throwable -> L70
            r3.close()
            goto L7e
        L6d:
            r0 = move-exception
            r5 = r3
            goto L85
        L70:
            r0 = move-exception
            r5 = r3
            goto L76
        L73:
            r0 = move-exception
            goto L85
        L75:
            r0 = move-exception
        L76:
            com.alipay.sdk.util.C2788e.m66577a(r0)     // Catch: java.lang.Throwable -> L73
            if (r5 == 0) goto L7e
            r5.close()
        L7e:
            r0 = 0
            java.lang.String r3 = "updated"
            com.alipay.sdk.p087h.C2779d.C2780a.m66611a(r2, r1, r3, r0)
            return
        L85:
            if (r5 == 0) goto L8a
            r5.close()
        L8a:
            throw r0
        L8b:
            r0 = move-exception
        L8c:
            if (r5 == 0) goto L91
            r5.close()
        L91:
            goto L93
        L92:
            throw r0
        L93:
            goto L92
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.p087h.C2779d.m66620k():void");
    }

    /* renamed from: a */
    public String m66635a() {
        return this.f5706j;
    }

    /* renamed from: b */
    public String m66630b() {
        return this.f5707k;
    }

    /* renamed from: c */
    public String m66628c() {
        return this.f5709m;
    }

    /* renamed from: d */
    public String m66627d() {
        return this.f5710n;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m66619l() {
        /*
            r9 = this;
            java.lang.String r0 = ""
            long r1 = java.lang.System.currentTimeMillis()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r2 = 0
            java.lang.String r3 = "alipay_tid_storage"
            java.lang.String r4 = "tidinfo"
            r5 = 1
            java.lang.String r3 = com.alipay.sdk.p087h.C2779d.C2780a.m66610a(r3, r4, r5)     // Catch: java.lang.Exception -> L52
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
            com.alipay.sdk.util.C2788e.m66577a(r0)
            r0 = r2
        L5a:
            r2 = r3
        L5b:
            java.lang.String r3 = "mspl"
            java.lang.String r4 = "tid_str: load"
            com.alipay.sdk.util.C2788e.m66579a(r3, r4)
            boolean r3 = r9.m66632a(r2, r5, r6, r0)
            if (r3 == 0) goto L6c
            r9.m66618m()
            goto L7a
        L6c:
            r9.f5706j = r2
            r9.f5707k = r5
            long r1 = r1.longValue()
            r9.f5708l = r1
            r9.f5709m = r6
            r9.f5710n = r0
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.p087h.C2779d.m66619l():void");
    }

    /* renamed from: a */
    private boolean m66632a(String str, String str2, String str3, String str4) {
        return TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4);
    }

    /* renamed from: e */
    public boolean m66626e() {
        return TextUtils.isEmpty(this.f5706j) || TextUtils.isEmpty(this.f5707k) || TextUtils.isEmpty(this.f5709m) || TextUtils.isEmpty(this.f5710n);
    }

    /* renamed from: m */
    private void m66618m() {
        this.f5706j = "";
        this.f5707k = m66625f();
        this.f5708l = System.currentTimeMillis();
        this.f5709m = m66617n();
        this.f5710n = m66617n();
        C2780a.m66608b(f5696a, f5697b);
    }

    /* renamed from: n */
    private String m66617n() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        Random random = new Random();
        return hexString + (random.nextInt(OpenAuthTask.f5399a) + 1000);
    }

    /* renamed from: f */
    public String m66625f() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        return hexString.length() > 10 ? hexString.substring(hexString.length() - 10) : hexString;
    }

    /* renamed from: g */
    public void m66624g() {
        C2788e.m66579a(C2719a.f5359x, "tid_str: del");
        m66618m();
    }

    /* renamed from: h */
    public boolean m66623h() {
        return m66626e();
    }

    /* renamed from: i */
    public Long m66622i() {
        return Long.valueOf(this.f5708l);
    }

    /* renamed from: a */
    public void m66633a(String str, String str2) {
        C2788e.m66579a(C2719a.f5359x, "tid_str: save");
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            this.f5706j = str;
            this.f5707k = str2;
            this.f5708l = System.currentTimeMillis();
            m66615p();
            m66616o();
        }
    }

    /* renamed from: a */
    private void m66631a(String str, String str2, String str3, String str4, Long l) {
        if (!m66632a(str, str2, str3, str4)) {
            this.f5706j = str;
            this.f5707k = str2;
            this.f5709m = str3;
            this.f5710n = str4;
            if (l == null) {
                this.f5708l = System.currentTimeMillis();
            } else {
                this.f5708l = l.longValue();
            }
            m66615p();
        }
    }

    /* renamed from: p */
    private void m66615p() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tid", this.f5706j);
            jSONObject.put(f5700e, this.f5707k);
            jSONObject.put(f5701f, this.f5708l);
            jSONObject.put(f5702g, this.f5709m);
            jSONObject.put(f5703h, this.f5710n);
            C2780a.m66611a(f5696a, f5697b, jSONObject.toString(), true);
        } catch (Exception e) {
            C2788e.m66577a(e);
        }
    }

    /* renamed from: com.alipay.sdk.h.d$a */
    /* loaded from: classes2.dex */
    public static class C2780a {
        /* renamed from: a */
        private static String m66614a() {
            return "!@#23457";
        }

        /* renamed from: a */
        public static boolean m66613a(String str, String str2) {
            if (C2779d.f5704i == null) {
                return false;
            }
            return C2779d.f5704i.getSharedPreferences(str, 0).contains(str2);
        }

        /* renamed from: b */
        public static void m66608b(String str, String str2) {
            if (C2779d.f5704i != null) {
                C2779d.f5704i.getSharedPreferences(str, 0).edit().remove(str2).apply();
            }
        }

        /* renamed from: c */
        public static String m66607c(String str, String str2) {
            return m66610a(str, str2, true);
        }

        /* renamed from: d */
        public static boolean m66606d(String str, String str2) {
            if (C2779d.f5704i == null) {
                return false;
            }
            return C2779d.f5704i.getSharedPreferences(str, 0).contains(str2);
        }

        /* renamed from: a */
        public static String m66610a(String str, String str2, boolean z) {
            if (C2779d.f5704i == null) {
                return null;
            }
            String string = C2779d.f5704i.getSharedPreferences(str, 0).getString(str2, null);
            if (!TextUtils.isEmpty(string) && z) {
                String b = C2752b.m66730b(string, m66609b());
                if (TextUtils.isEmpty(b)) {
                    b = C2752b.m66730b(string, m66614a());
                    if (!TextUtils.isEmpty(b)) {
                        m66611a(str, str2, b, true);
                    }
                }
                string = b;
                if (TextUtils.isEmpty(string)) {
                    C2788e.m66579a(C2719a.f5359x, "tid_str: pref failed");
                }
            }
            C2788e.m66579a(C2719a.f5359x, "tid_str: from local");
            return string;
        }

        /* renamed from: a */
        public static void m66612a(String str, String str2, String str3) {
            m66611a(str, str2, str3, true);
        }

        /* renamed from: a */
        public static void m66611a(String str, String str2, String str3, boolean z) {
            if (C2779d.f5704i != null) {
                SharedPreferences sharedPreferences = C2779d.f5704i.getSharedPreferences(str, 0);
                if (z) {
                    String b = m66609b();
                    String a = C2752b.m66731a(str3, b);
                    if (TextUtils.isEmpty(a)) {
                        String.format("LocalPreference::putLocalPreferences failed %s，%s", str3, b);
                    }
                    str3 = a;
                }
                sharedPreferences.edit().putString(str2, str3).apply();
            }
        }

        /* renamed from: b */
        private static String m66609b() {
            String str;
            try {
                str = C2779d.f5704i.getApplicationContext().getPackageName();
            } catch (Throwable th) {
                C2788e.m66577a(th);
                str = "";
            }
            if (TextUtils.isEmpty(str)) {
                str = "unknow";
            }
            return (str + "00000000").substring(0, 8);
        }
    }
}
