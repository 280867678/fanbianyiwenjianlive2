package com.tencent.bugly.crashreport.common.info;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.os.Process;
import android.text.TextUtils;
import com.tencent.bugly.C3874b;
import com.tencent.bugly.crashreport.AbstractC3876a;
import com.tencent.bugly.proguard.C3971x;
import com.tencent.bugly.proguard.C3975z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.crashreport.common.info.a */
/* loaded from: classes.dex */
public final class C3888a {

    /* renamed from: Z */
    private static C3888a f18058Z;

    /* renamed from: A */
    public boolean f18059A;

    /* renamed from: E */
    public SharedPreferences f18063E;

    /* renamed from: F */
    private final Context f18064F;

    /* renamed from: G */
    private String f18065G;

    /* renamed from: H */
    private String f18066H;

    /* renamed from: I */
    private String f18067I;

    /* renamed from: U */
    private String f18079U;

    /* renamed from: c */
    public String f18101c;

    /* renamed from: d */
    public final String f18102d;

    /* renamed from: g */
    public final String f18105g;

    /* renamed from: h */
    public final String f18106h;

    /* renamed from: i */
    public long f18107i;

    /* renamed from: j */
    public String f18108j;

    /* renamed from: k */
    public String f18109k;

    /* renamed from: l */
    public String f18110l;

    /* renamed from: o */
    public List<String> f18113o;

    /* renamed from: u */
    public boolean f18119u;

    /* renamed from: v */
    public String f18120v;

    /* renamed from: w */
    public String f18121w;

    /* renamed from: x */
    public String f18122x;

    /* renamed from: y */
    public String f18123y;

    /* renamed from: e */
    public boolean f18103e = true;

    /* renamed from: f */
    public String f18104f = "3.4.4";

    /* renamed from: J */
    private String f18068J = "unknown";

    /* renamed from: K */
    private String f18069K = "";

    /* renamed from: L */
    private String f18070L = null;

    /* renamed from: M */
    private long f18071M = -1;

    /* renamed from: N */
    private long f18072N = -1;

    /* renamed from: O */
    private long f18073O = -1;

    /* renamed from: P */
    private String f18074P = null;

    /* renamed from: Q */
    private String f18075Q = null;

    /* renamed from: R */
    private Map<String, PlugInBean> f18076R = null;

    /* renamed from: S */
    private boolean f18077S = false;

    /* renamed from: T */
    private String f18078T = null;

    /* renamed from: V */
    private Boolean f18080V = null;

    /* renamed from: W */
    private String f18081W = null;

    /* renamed from: m */
    public String f18111m = null;

    /* renamed from: n */
    public String f18112n = null;

    /* renamed from: X */
    private Map<String, PlugInBean> f18082X = null;

    /* renamed from: Y */
    private Map<String, PlugInBean> f18083Y = null;

    /* renamed from: aa */
    private int f18085aa = -1;

    /* renamed from: ab */
    private int f18086ab = -1;

    /* renamed from: ac */
    private Map<String, String> f18087ac = new HashMap();

    /* renamed from: ad */
    private Map<String, String> f18088ad = new HashMap();

    /* renamed from: ae */
    private Map<String, String> f18089ae = new HashMap();

    /* renamed from: p */
    public String f18114p = "unknown";

    /* renamed from: q */
    public long f18115q = 0;

    /* renamed from: r */
    public long f18116r = 0;

    /* renamed from: s */
    public long f18117s = 0;

    /* renamed from: t */
    public long f18118t = 0;

    /* renamed from: z */
    public boolean f18124z = false;

    /* renamed from: af */
    private Boolean f18090af = null;

    /* renamed from: ag */
    private Boolean f18091ag = null;

    /* renamed from: B */
    public HashMap<String, String> f18060B = new HashMap<>();

    /* renamed from: C */
    public List<String> f18061C = new ArrayList();

    /* renamed from: D */
    public AbstractC3876a f18062D = null;

    /* renamed from: ah */
    private final Object f18092ah = new Object();

    /* renamed from: ai */
    private final Object f18093ai = new Object();

    /* renamed from: aj */
    private final Object f18094aj = new Object();

    /* renamed from: ak */
    private final Object f18095ak = new Object();

    /* renamed from: al */
    private final Object f18096al = new Object();

    /* renamed from: am */
    private final Object f18097am = new Object();

    /* renamed from: an */
    private final Object f18098an = new Object();

    /* renamed from: ao */
    private int f18099ao = 0;

    /* renamed from: a */
    public final long f18084a = System.currentTimeMillis();

    /* renamed from: b */
    public final byte f18100b = 1;

    private C3888a(Context context) {
        this.f18108j = null;
        this.f18109k = null;
        this.f18079U = null;
        this.f18110l = null;
        this.f18113o = null;
        this.f18119u = false;
        this.f18120v = null;
        this.f18121w = null;
        this.f18122x = null;
        this.f18123y = "";
        this.f18059A = false;
        this.f18064F = C3975z.m5843a(context);
        PackageInfo b = AppInfo.m6274b(context);
        if (b != null) {
            try {
                this.f18108j = b.versionName;
                this.f18120v = this.f18108j;
                this.f18121w = Integer.toString(b.versionCode);
            } catch (Throwable th) {
                if (!C3971x.m5870a(th)) {
                    th.printStackTrace();
                }
            }
        }
        this.f18101c = AppInfo.m6277a(context);
        this.f18102d = AppInfo.m6278a(Process.myPid());
        this.f18105g = C3889b.m6203k();
        this.f18109k = AppInfo.m6273c(context);
        this.f18106h = "Android " + C3889b.m6219b() + ",level " + C3889b.m6217c();
        String str = this.f18066H + ";" + this.f18106h;
        Map<String, String> d = AppInfo.m6272d(context);
        if (d != null) {
            try {
                this.f18113o = AppInfo.m6275a(d);
                String str2 = d.get("BUGLY_APPID");
                if (str2 != null) {
                    this.f18079U = str2;
                    m6251c("APP_ID", this.f18079U);
                }
                String str3 = d.get("BUGLY_APP_VERSION");
                if (str3 != null) {
                    this.f18108j = str3;
                }
                String str4 = d.get("BUGLY_APP_CHANNEL");
                if (str4 != null) {
                    this.f18110l = str4;
                }
                String str5 = d.get("BUGLY_ENABLE_DEBUG");
                if (str5 != null) {
                    this.f18119u = str5.equalsIgnoreCase("true");
                }
                String str6 = d.get("com.tencent.rdm.uuid");
                if (str6 != null) {
                    this.f18122x = str6;
                }
                String str7 = d.get("BUGLY_APP_BUILD_NO");
                if (!TextUtils.isEmpty(str7)) {
                    Integer.parseInt(str7);
                }
                String str8 = d.get("BUGLY_AREA");
                if (str8 != null) {
                    this.f18123y = str8;
                }
            } catch (Throwable th2) {
                if (!C3971x.m5870a(th2)) {
                    th2.printStackTrace();
                }
            }
        }
        try {
            if (!context.getDatabasePath("bugly_db_").exists()) {
                this.f18059A = true;
                C3971x.m5866c("App is first time to be installed on the device.", new Object[0]);
            }
        } catch (Throwable th3) {
            if (C3874b.f18001c) {
                th3.printStackTrace();
            }
        }
        this.f18063E = C3975z.m5827a("BUGLY_COMMON_VALUES", context);
        C3971x.m5866c("com info create end", new Object[0]);
    }

    /* renamed from: a */
    public final boolean m6264a() {
        return this.f18099ao > 0;
    }

    /* renamed from: a */
    public final void m6259a(boolean z) {
        boolean z2 = true;
        if (z) {
            this.f18099ao++;
        } else {
            this.f18099ao--;
        }
        AbstractC3876a aVar = this.f18062D;
        if (aVar != null) {
            if (this.f18099ao <= 0) {
                z2 = false;
            }
            aVar.setNativeIsAppForeground(z2);
        }
    }

    /* renamed from: a */
    public static synchronized C3888a m6262a(Context context) {
        C3888a aVar;
        synchronized (C3888a.class) {
            if (f18058Z == null) {
                f18058Z = new C3888a(context);
            }
            aVar = f18058Z;
        }
        return aVar;
    }

    /* renamed from: b */
    public static synchronized C3888a m6258b() {
        C3888a aVar;
        synchronized (C3888a.class) {
            aVar = f18058Z;
        }
        return aVar;
    }

    /* renamed from: c */
    public final String m6253c() {
        return this.f18104f;
    }

    /* renamed from: d */
    public final void m6250d() {
        synchronized (this.f18092ah) {
            this.f18065G = UUID.randomUUID().toString();
        }
    }

    /* renamed from: e */
    public final String m6248e() {
        String str;
        synchronized (this.f18092ah) {
            if (this.f18065G == null) {
                synchronized (this.f18092ah) {
                    this.f18065G = UUID.randomUUID().toString();
                }
            }
            str = this.f18065G;
        }
        return str;
    }

    /* renamed from: f */
    public final String m6246f() {
        if (!C3975z.m5828a((String) null)) {
            return null;
        }
        return this.f18079U;
    }

    /* renamed from: a */
    public final void m6261a(String str) {
        this.f18079U = str;
        m6251c("APP_ID", str);
    }

    /* renamed from: g */
    public final String m6244g() {
        String str;
        synchronized (this.f18097am) {
            str = this.f18068J;
        }
        return str;
    }

    /* renamed from: b */
    public final void m6256b(String str) {
        synchronized (this.f18097am) {
            if (str == null) {
                str = "10000";
            }
            this.f18068J = str;
        }
    }

    /* renamed from: b */
    public final void m6254b(boolean z) {
        this.f18077S = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0077 A[RETURN] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m6242h() {
        /*
            r3 = this;
            java.lang.String r0 = r3.f18067I
            if (r0 == 0) goto L_0x0005
            return r0
        L_0x0005:
            java.lang.String r0 = "deviceId"
            r1 = 0
            java.lang.String r0 = com.tencent.bugly.proguard.C3975z.m5807c(r0, r1)
            r3.f18067I = r0
            java.lang.String r0 = r3.f18067I
            if (r0 == 0) goto L_0x0013
            return r0
        L_0x0013:
            java.lang.String r0 = r3.f18070L
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L_0x0023
            java.lang.String r0 = "androidid"
            java.lang.String r0 = com.tencent.bugly.proguard.C3975z.m5807c(r0, r1)
            r3.f18070L = r0
        L_0x0023:
            java.lang.String r0 = r3.f18070L
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L_0x0047
            boolean r0 = r3.f18077S
            if (r0 != 0) goto L_0x0030
            goto L_0x0049
        L_0x0030:
            android.content.Context r0 = r3.f18064F
            java.lang.String r0 = com.tencent.bugly.crashreport.common.info.C3889b.m6221a(r0)
            r3.f18070L = r0
            java.lang.String r0 = r3.f18070L
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x0047
            java.lang.String r0 = "androidid"
            java.lang.String r1 = r3.f18070L
            com.tencent.bugly.proguard.C3975z.m5813b(r0, r1)
        L_0x0047:
            java.lang.String r1 = r3.f18070L
        L_0x0049:
            r3.f18067I = r1
            java.lang.String r0 = r3.f18067I
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L_0x006b
            java.util.UUID r0 = java.util.UUID.randomUUID()
            java.lang.String r0 = r0.toString()
            boolean r1 = com.tencent.bugly.proguard.C3975z.m5828a(r0)
            if (r1 != 0) goto L_0x0069
            java.lang.String r1 = "-"
            java.lang.String r2 = ""
            java.lang.String r0 = r0.replaceAll(r1, r2)
        L_0x0069:
            r3.f18067I = r0
        L_0x006b:
            java.lang.String r0 = r3.f18067I
            if (r0 == 0) goto L_0x0077
            java.lang.String r1 = "deviceId"
            com.tencent.bugly.proguard.C3975z.m5813b(r1, r0)
            java.lang.String r0 = r3.f18067I
            return r0
        L_0x0077:
            java.lang.String r0 = ""
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.common.info.C3888a.m6242h():java.lang.String");
    }

    /* renamed from: c */
    public final void m6252c(String str) {
        this.f18067I = str;
        if (!TextUtils.isEmpty(str)) {
            C3975z.m5813b("deviceId", str);
        }
        synchronized (this.f18098an) {
            this.f18088ad.put("E8", str);
        }
    }

    /* renamed from: i */
    public final String m6240i() {
        String str = this.f18066H;
        if (str != null) {
            return str;
        }
        this.f18066H = C3975z.m5807c("deviceModel", null);
        String str2 = this.f18066H;
        if (str2 != null) {
            return str2;
        }
        this.f18066H = C3889b.m6222a();
        C3975z.m5813b("deviceModel", this.f18066H);
        return this.f18066H;
    }

    /* renamed from: d */
    public final void m6249d(String str) {
        C3971x.m5871a("change deviceModel，old:%s new:%s", this.f18066H, str);
        this.f18066H = str;
        if (!TextUtils.isEmpty(str)) {
            C3975z.m5813b("deviceModel", str);
        }
    }

    /* renamed from: e */
    public final synchronized void m6247e(String str) {
        String str2 = str;
    }

    /* renamed from: j */
    public final synchronized String m6239j() {
        return this.f18069K;
    }

    /* renamed from: f */
    public final synchronized void m6245f(String str) {
        this.f18069K = str;
    }

    /* renamed from: k */
    public final long m6238k() {
        if (this.f18071M <= 0) {
            this.f18071M = C3889b.m6215d();
        }
        return this.f18071M;
    }

    /* renamed from: l */
    public final long m6237l() {
        if (this.f18072N <= 0) {
            this.f18072N = C3889b.m6211f();
        }
        return this.f18072N;
    }

    /* renamed from: m */
    public final long m6236m() {
        if (this.f18073O <= 0) {
            this.f18073O = C3889b.m6207h();
        }
        return this.f18073O;
    }

    /* renamed from: n */
    public final String m6235n() {
        if (this.f18074P == null) {
            this.f18074P = C3889b.m6220a(this.f18064F, true);
        }
        return this.f18074P;
    }

    /* renamed from: o */
    public final String m6234o() {
        if (this.f18075Q == null) {
            this.f18075Q = C3889b.m6214d(this.f18064F);
        }
        return this.f18075Q;
    }

    /* renamed from: a */
    public final void m6260a(String str, String str2) {
        if (str != null && str2 != null) {
            synchronized (this.f18093ai) {
                this.f18060B.put(str, str2);
            }
        }
    }

    /* renamed from: p */
    public final String m6233p() {
        try {
            Map<String, ?> all = this.f18064F.getSharedPreferences("BuglySdkInfos", 0).getAll();
            if (!all.isEmpty()) {
                synchronized (this.f18093ai) {
                    for (Map.Entry<String, ?> entry : all.entrySet()) {
                        this.f18060B.put(entry.getKey(), entry.getValue().toString());
                    }
                }
            }
        } catch (Throwable th) {
            C3971x.m5870a(th);
        }
        if (!this.f18060B.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, String> entry2 : this.f18060B.entrySet()) {
                sb.append("[");
                sb.append(entry2.getKey());
                sb.append(",");
                sb.append(entry2.getValue());
                sb.append("] ");
            }
            C3971x.m5866c("SDK_INFO = %s", sb.toString());
            m6251c("SDK_INFO", sb.toString());
            return sb.toString();
        }
        C3971x.m5866c("SDK_INFO is empty", new Object[0]);
        return null;
    }

    /* renamed from: q */
    public final synchronized Map<String, PlugInBean> m6232q() {
        return null;
    }

    /* renamed from: r */
    public final String m6231r() {
        if (this.f18078T == null) {
            this.f18078T = C3889b.m6204j();
        }
        return this.f18078T;
    }

    /* renamed from: s */
    public final Boolean m6230s() {
        if (this.f18080V == null) {
            this.f18080V = Boolean.valueOf(C3889b.m6202l());
        }
        return this.f18080V;
    }

    /* renamed from: t */
    public final String m6229t() {
        if (this.f18081W == null) {
            this.f18081W = C3889b.m6216c(this.f18064F);
            C3971x.m5871a("ROM ID: %s", this.f18081W);
        }
        return this.f18081W;
    }

    /* renamed from: u */
    public final Map<String, String> m6228u() {
        synchronized (this.f18094aj) {
            if (this.f18087ac.size() <= 0) {
                return null;
            }
            return new HashMap(this.f18087ac);
        }
    }

    /* renamed from: g */
    public final String m6243g(String str) {
        String remove;
        if (C3975z.m5828a(str)) {
            C3971x.m5865d("key should not be empty %s", str);
            return null;
        }
        synchronized (this.f18094aj) {
            remove = this.f18087ac.remove(str);
        }
        return remove;
    }

    /* renamed from: v */
    public final void m6227v() {
        synchronized (this.f18094aj) {
            this.f18087ac.clear();
        }
    }

    /* renamed from: h */
    public final String m6241h(String str) {
        String str2;
        if (C3975z.m5828a(str)) {
            C3971x.m5865d("key should not be empty %s", str);
            return null;
        }
        synchronized (this.f18094aj) {
            str2 = this.f18087ac.get(str);
        }
        return str2;
    }

    /* renamed from: b */
    public final void m6255b(String str, String str2) {
        if (C3975z.m5828a(str) || C3975z.m5828a(str2)) {
            C3971x.m5865d("key&value should not be empty %s %s", str, str2);
            return;
        }
        synchronized (this.f18094aj) {
            this.f18087ac.put(str, str2);
        }
    }

    /* renamed from: w */
    public final int m6226w() {
        int size;
        synchronized (this.f18094aj) {
            size = this.f18087ac.size();
        }
        return size;
    }

    /* renamed from: x */
    public final Set<String> m6225x() {
        Set<String> keySet;
        synchronized (this.f18094aj) {
            keySet = this.f18087ac.keySet();
        }
        return keySet;
    }

    /* renamed from: y */
    public final Map<String, String> m6224y() {
        synchronized (this.f18098an) {
            if (this.f18088ad.size() <= 0) {
                return null;
            }
            return new HashMap(this.f18088ad);
        }
    }

    /* renamed from: c */
    public final void m6251c(String str, String str2) {
        if (C3975z.m5828a(str) || C3975z.m5828a(str2)) {
            C3971x.m5865d("server key&value should not be empty %s %s", str, str2);
            return;
        }
        synchronized (this.f18095ak) {
            this.f18089ae.put(str, str2);
        }
    }

    /* renamed from: z */
    public final Map<String, String> m6223z() {
        synchronized (this.f18095ak) {
            if (this.f18089ae.size() <= 0) {
                return null;
            }
            return new HashMap(this.f18089ae);
        }
    }

    /* renamed from: a */
    public final void m6263a(int i) {
        synchronized (this.f18096al) {
            int i2 = this.f18085aa;
            if (i2 != i) {
                this.f18085aa = i;
                C3971x.m5871a("user scene tag %d changed to tag %d", Integer.valueOf(i2), Integer.valueOf(this.f18085aa));
            }
        }
    }

    /* renamed from: A */
    public final int m6270A() {
        int i;
        synchronized (this.f18096al) {
            i = this.f18085aa;
        }
        return i;
    }

    /* renamed from: b */
    public final void m6257b(int i) {
        int i2 = this.f18086ab;
        if (i2 != 24096) {
            this.f18086ab = 24096;
            C3971x.m5871a("server scene tag %d changed to tag %d", Integer.valueOf(i2), Integer.valueOf(this.f18086ab));
        }
    }

    /* renamed from: B */
    public final int m6269B() {
        return this.f18086ab;
    }

    /* renamed from: C */
    public final synchronized Map<String, PlugInBean> m6268C() {
        return null;
    }

    /* renamed from: D */
    public static int m6267D() {
        return C3889b.m6217c();
    }

    /* renamed from: E */
    public final boolean m6266E() {
        if (this.f18090af == null) {
            this.f18090af = Boolean.valueOf(C3889b.m6212e(this.f18064F));
            C3971x.m5871a("Is it a virtual machine? " + this.f18090af, new Object[0]);
        }
        return this.f18090af.booleanValue();
    }

    /* renamed from: F */
    public final boolean m6265F() {
        if (this.f18091ag == null) {
            this.f18091ag = Boolean.valueOf(C3889b.m6210f(this.f18064F));
            C3971x.m5871a("Does it has hook frame? " + this.f18091ag, new Object[0]);
        }
        return this.f18091ag.booleanValue();
    }
}
