package com.tencent.bugly.crashreport.common.info;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.os.Process;
import android.text.TextUtils;
import com.alipay.sdk.util.C2794j;
import com.tencent.bugly.C12198b;
import com.tencent.bugly.crashreport.AbstractC12201a;
import com.tencent.bugly.proguard.C12296x;
import com.tencent.bugly.proguard.C12300z;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* renamed from: com.tencent.bugly.crashreport.common.info.a */
/* loaded from: classes5.dex */
public final class C12213a {

    /* renamed from: ah */
    private static C12213a f41380ah;

    /* renamed from: B */
    public boolean f41382B;

    /* renamed from: G */
    public SharedPreferences f41387G;

    /* renamed from: H */
    private final Context f41388H;

    /* renamed from: I */
    private String f41389I;

    /* renamed from: J */
    private String f41390J;

    /* renamed from: K */
    private String f41391K;

    /* renamed from: aa */
    private String f41410aa;

    /* renamed from: c */
    public String f41436c;

    /* renamed from: d */
    public final String f41437d;

    /* renamed from: g */
    public final String f41440g;

    /* renamed from: h */
    public final String f41441h;

    /* renamed from: i */
    public final String f41442i;

    /* renamed from: j */
    public long f41443j;

    /* renamed from: k */
    public String f41444k;

    /* renamed from: l */
    public String f41445l;

    /* renamed from: m */
    public String f41446m;

    /* renamed from: p */
    public List<String> f41449p;

    /* renamed from: v */
    public boolean f41455v;

    /* renamed from: w */
    public String f41456w;

    /* renamed from: x */
    public String f41457x;

    /* renamed from: y */
    public String f41458y;

    /* renamed from: z */
    public String f41459z;

    /* renamed from: e */
    public boolean f41438e = true;

    /* renamed from: f */
    public String f41439f = "3.2.1";

    /* renamed from: L */
    private String f41392L = "unknown";

    /* renamed from: M */
    private String f41393M = "unknown";

    /* renamed from: N */
    private String f41394N = "";

    /* renamed from: O */
    private String f41395O = null;

    /* renamed from: P */
    private String f41396P = null;

    /* renamed from: Q */
    private String f41397Q = null;

    /* renamed from: R */
    private String f41398R = null;

    /* renamed from: S */
    private long f41399S = -1;

    /* renamed from: T */
    private long f41400T = -1;

    /* renamed from: U */
    private long f41401U = -1;

    /* renamed from: V */
    private String f41402V = null;

    /* renamed from: W */
    private String f41403W = null;

    /* renamed from: X */
    private Map<String, PlugInBean> f41404X = null;

    /* renamed from: Y */
    private boolean f41405Y = true;

    /* renamed from: Z */
    private String f41406Z = null;

    /* renamed from: ab */
    private Boolean f41411ab = null;

    /* renamed from: ac */
    private String f41412ac = null;

    /* renamed from: ad */
    private String f41413ad = null;

    /* renamed from: ae */
    private String f41414ae = null;

    /* renamed from: n */
    public String f41447n = null;

    /* renamed from: o */
    public String f41448o = null;

    /* renamed from: af */
    private Map<String, PlugInBean> f41415af = null;

    /* renamed from: ag */
    private Map<String, PlugInBean> f41416ag = null;

    /* renamed from: ai */
    private int f41417ai = -1;

    /* renamed from: aj */
    private int f41418aj = -1;

    /* renamed from: ak */
    private Map<String, String> f41419ak = new HashMap();

    /* renamed from: al */
    private Map<String, String> f41420al = new HashMap();

    /* renamed from: am */
    private Map<String, String> f41421am = new HashMap();

    /* renamed from: an */
    private boolean f41422an = true;

    /* renamed from: q */
    public String f41450q = "unknown";

    /* renamed from: r */
    public long f41451r = 0;

    /* renamed from: s */
    public long f41452s = 0;

    /* renamed from: t */
    public long f41453t = 0;

    /* renamed from: u */
    public long f41454u = 0;

    /* renamed from: A */
    public boolean f41381A = false;

    /* renamed from: ao */
    private Boolean f41423ao = null;

    /* renamed from: ap */
    private Boolean f41424ap = null;

    /* renamed from: C */
    public HashMap<String, String> f41383C = new HashMap<>();

    /* renamed from: aq */
    private String f41425aq = null;

    /* renamed from: ar */
    private String f41426ar = null;

    /* renamed from: as */
    private String f41427as = null;

    /* renamed from: at */
    private String f41428at = null;

    /* renamed from: au */
    private String f41429au = null;

    /* renamed from: D */
    public boolean f41384D = true;

    /* renamed from: E */
    public List<String> f41385E = new ArrayList();

    /* renamed from: F */
    public AbstractC12201a f41386F = null;

    /* renamed from: av */
    private final Object f41430av = new Object();

    /* renamed from: aw */
    private final Object f41431aw = new Object();

    /* renamed from: ax */
    private final Object f41432ax = new Object();

    /* renamed from: ay */
    private final Object f41433ay = new Object();

    /* renamed from: az */
    private final Object f41434az = new Object();

    /* renamed from: aA */
    private final Object f41408aA = new Object();

    /* renamed from: aB */
    private final Object f41409aB = new Object();

    /* renamed from: a */
    public final long f41407a = System.currentTimeMillis();

    /* renamed from: b */
    public final byte f41435b = 1;

    private C12213a(Context context) {
        this.f41444k = null;
        this.f41445l = null;
        this.f41410aa = null;
        this.f41446m = null;
        this.f41449p = null;
        this.f41455v = false;
        this.f41456w = null;
        this.f41457x = null;
        this.f41458y = null;
        this.f41459z = "";
        this.f41382B = false;
        this.f41388H = C12300z.m30546a(context);
        PackageInfo b = AppInfo.m31023b(context);
        if (b != null) {
            try {
                this.f41444k = b.versionName;
                this.f41456w = this.f41444k;
                this.f41457x = Integer.toString(b.versionCode);
            } catch (Throwable th) {
                if (!C12296x.m30575a(th)) {
                    th.printStackTrace();
                }
            }
        }
        this.f41436c = AppInfo.m31027a(context);
        this.f41437d = AppInfo.m31028a(Process.myPid());
        this.f41440g = C12214b.m30927o();
        this.f41441h = C12214b.m30954a();
        this.f41445l = AppInfo.m31022c(context);
        this.f41442i = "Android " + C12214b.m30951b() + ",level " + C12214b.m30949c();
        String str = this.f41441h + C2794j.f5764b + this.f41442i;
        Map<String, String> d = AppInfo.m31021d(context);
        if (d != null) {
            try {
                this.f41449p = AppInfo.m31025a(d);
                String str2 = d.get("BUGLY_APPID");
                if (str2 != null) {
                    this.f41410aa = str2;
                    m30982c("APP_ID", this.f41410aa);
                }
                String str3 = d.get("BUGLY_APP_VERSION");
                if (str3 != null) {
                    this.f41444k = str3;
                }
                String str4 = d.get("BUGLY_APP_CHANNEL");
                if (str4 != null) {
                    this.f41446m = str4;
                }
                String str5 = d.get("BUGLY_ENABLE_DEBUG");
                if (str5 != null) {
                    this.f41455v = str5.equalsIgnoreCase("true");
                }
                String str6 = d.get("com.tencent.rdm.uuid");
                if (str6 != null) {
                    this.f41458y = str6;
                }
                String str7 = d.get("BUGLY_APP_BUILD_NO");
                if (!TextUtils.isEmpty(str7)) {
                    Integer.parseInt(str7);
                }
                String str8 = d.get("BUGLY_AREA");
                if (str8 != null) {
                    this.f41459z = str8;
                }
            } catch (Throwable th2) {
                if (!C12296x.m30575a(th2)) {
                    th2.printStackTrace();
                }
            }
        }
        try {
            if (!context.getDatabasePath("bugly_db_").exists()) {
                this.f41382B = true;
                C12296x.m30571c("App is first time to be installed on the device.", new Object[0]);
            }
        } catch (Throwable th3) {
            if (C12198b.f41323c) {
                th3.printStackTrace();
            }
        }
        this.f41387G = C12300z.m30531a("BUGLY_COMMON_VALUES", context);
        C12296x.m30571c("com info create end", new Object[0]);
    }

    /* renamed from: a */
    public final boolean m30995a() {
        return this.f41422an;
    }

    /* renamed from: a */
    public final void m30990a(boolean z) {
        this.f41422an = z;
        AbstractC12201a aVar = this.f41386F;
        if (aVar != null) {
            aVar.setNativeIsAppForeground(z);
        }
    }

    /* renamed from: a */
    public static synchronized C12213a m30993a(Context context) {
        C12213a aVar;
        synchronized (C12213a.class) {
            if (f41380ah == null) {
                f41380ah = new C12213a(context);
            }
            aVar = f41380ah;
        }
        return aVar;
    }

    /* renamed from: b */
    public static synchronized C12213a m30989b() {
        C12213a aVar;
        synchronized (C12213a.class) {
            aVar = f41380ah;
        }
        return aVar;
    }

    /* renamed from: c */
    public final String m30984c() {
        return this.f41439f;
    }

    /* renamed from: d */
    public final void m30981d() {
        synchronized (this.f41430av) {
            this.f41389I = UUID.randomUUID().toString();
        }
    }

    /* renamed from: e */
    public final String m30979e() {
        String str;
        synchronized (this.f41430av) {
            if (this.f41389I == null) {
                synchronized (this.f41430av) {
                    this.f41389I = UUID.randomUUID().toString();
                }
            }
            str = this.f41389I;
        }
        return str;
    }

    /* renamed from: f */
    public final String m30977f() {
        if (!C12300z.m30532a((String) null)) {
            return null;
        }
        return this.f41410aa;
    }

    /* renamed from: a */
    public final void m30992a(String str) {
        this.f41410aa = str;
        m30982c("APP_ID", str);
    }

    /* renamed from: g */
    public final String m30975g() {
        String str;
        synchronized (this.f41408aA) {
            str = this.f41392L;
        }
        return str;
    }

    /* renamed from: b */
    public final void m30987b(String str) {
        synchronized (this.f41408aA) {
            if (str == null) {
                str = "10000";
            }
            this.f41392L = str;
        }
    }

    /* renamed from: b */
    public final void m30985b(boolean z) {
        this.f41405Y = z;
    }

    /* renamed from: h */
    public final String m30973h() {
        String str = this.f41391K;
        if (str != null) {
            return str;
        }
        this.f41391K = m30967n();
        return this.f41391K;
    }

    /* renamed from: c */
    public final void m30983c(String str) {
        this.f41391K = str;
        synchronized (this.f41409aB) {
            this.f41420al.put("E8", str);
        }
    }

    /* renamed from: i */
    public final synchronized String m30972i() {
        return this.f41393M;
    }

    /* renamed from: d */
    public final synchronized void m30980d(String str) {
        this.f41393M = str;
    }

    /* renamed from: j */
    public final synchronized String m30971j() {
        return this.f41394N;
    }

    /* renamed from: e */
    public final synchronized void m30978e(String str) {
        this.f41394N = str;
    }

    /* renamed from: k */
    public final String m30970k() {
        if (!this.f41405Y) {
            return "";
        }
        if (this.f41395O == null) {
            Context context = this.f41388H;
            this.f41395O = C12214b.m30947d();
        }
        return this.f41395O;
    }

    /* renamed from: l */
    public final String m30969l() {
        if (!this.f41405Y) {
            return "";
        }
        String str = this.f41396P;
        if (str == null || !str.contains(C16737c.f52579I)) {
            Context context = this.f41388H;
            this.f41396P = C12214b.m30943f();
        }
        return this.f41396P;
    }

    /* renamed from: m */
    public final String m30968m() {
        if (!this.f41405Y) {
            return "";
        }
        if (this.f41397Q == null) {
            Context context = this.f41388H;
            this.f41397Q = C12214b.m30945e();
        }
        return this.f41397Q;
    }

    /* renamed from: n */
    public final String m30967n() {
        if (!this.f41405Y) {
            return "";
        }
        if (this.f41398R == null) {
            this.f41398R = C12214b.m30953a(this.f41388H);
        }
        return this.f41398R;
    }

    /* renamed from: o */
    public final long m30966o() {
        if (this.f41399S <= 0) {
            this.f41399S = C12214b.m30939h();
        }
        return this.f41399S;
    }

    /* renamed from: p */
    public final long m30965p() {
        if (this.f41400T <= 0) {
            this.f41400T = C12214b.m30935j();
        }
        return this.f41400T;
    }

    /* renamed from: q */
    public final long m30964q() {
        if (this.f41401U <= 0) {
            this.f41401U = C12214b.m30931l();
        }
        return this.f41401U;
    }

    /* renamed from: r */
    public final String m30963r() {
        if (this.f41402V == null) {
            this.f41402V = C12214b.m30952a(this.f41388H, true);
        }
        return this.f41402V;
    }

    /* renamed from: s */
    public final String m30962s() {
        if (this.f41403W == null) {
            this.f41403W = C12214b.m30944e(this.f41388H);
        }
        return this.f41403W;
    }

    /* renamed from: a */
    public final void m30991a(String str, String str2) {
        if (str != null && str2 != null) {
            synchronized (this.f41431aw) {
                this.f41383C.put(str, str2);
            }
        }
    }

    /* renamed from: t */
    public final String m30961t() {
        try {
            Map<String, ?> all = this.f41388H.getSharedPreferences("BuglySdkInfos", 0).getAll();
            if (!all.isEmpty()) {
                synchronized (this.f41431aw) {
                    for (Map.Entry<String, ?> entry : all.entrySet()) {
                        this.f41383C.put(entry.getKey(), entry.getValue().toString());
                    }
                }
            }
        } catch (Throwable th) {
            C12296x.m30575a(th);
        }
        if (this.f41383C.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry2 : this.f41383C.entrySet()) {
            sb.append("[");
            sb.append(entry2.getKey());
            sb.append(C16737c.f52602r);
            sb.append(entry2.getValue());
            sb.append("] ");
        }
        m30982c("SDK_INFO", sb.toString());
        return sb.toString();
    }

    /* renamed from: u */
    public final String m30960u() {
        if (this.f41429au == null) {
            this.f41429au = AppInfo.m31020e(this.f41388H);
        }
        return this.f41429au;
    }

    /* renamed from: v */
    public final synchronized Map<String, PlugInBean> m30959v() {
        return null;
    }

    /* renamed from: w */
    public final String m30958w() {
        if (this.f41406Z == null) {
            this.f41406Z = C12214b.m30928n();
        }
        return this.f41406Z;
    }

    /* renamed from: x */
    public final Boolean m30957x() {
        if (this.f41411ab == null) {
            this.f41411ab = Boolean.valueOf(C12214b.m30926p());
        }
        return this.f41411ab;
    }

    /* renamed from: y */
    public final String m30956y() {
        if (this.f41412ac == null) {
            this.f41412ac = C12214b.m30946d(this.f41388H);
            C12296x.m30576a("ROM ID: %s", this.f41412ac);
        }
        return this.f41412ac;
    }

    /* renamed from: z */
    public final String m30955z() {
        if (this.f41413ad == null) {
            this.f41413ad = C12214b.m30950b(this.f41388H);
            C12296x.m30576a("SIM serial number: %s", this.f41413ad);
        }
        return this.f41413ad;
    }

    /* renamed from: A */
    public final String m31015A() {
        if (this.f41414ae == null) {
            this.f41414ae = C12214b.m30941g();
            C12296x.m30576a("Hardware serial number: %s", this.f41414ae);
        }
        return this.f41414ae;
    }

    /* renamed from: B */
    public final Map<String, String> m31014B() {
        synchronized (this.f41432ax) {
            if (this.f41419ak.size() <= 0) {
                return null;
            }
            return new HashMap(this.f41419ak);
        }
    }

    /* renamed from: f */
    public final String m30976f(String str) {
        String remove;
        if (C12300z.m30532a(str)) {
            C12296x.m30570d("key should not be empty %s", str);
            return null;
        }
        synchronized (this.f41432ax) {
            remove = this.f41419ak.remove(str);
        }
        return remove;
    }

    /* renamed from: C */
    public final void m31013C() {
        synchronized (this.f41432ax) {
            this.f41419ak.clear();
        }
    }

    /* renamed from: g */
    public final String m30974g(String str) {
        String str2;
        if (C12300z.m30532a(str)) {
            C12296x.m30570d("key should not be empty %s", str);
            return null;
        }
        synchronized (this.f41432ax) {
            str2 = this.f41419ak.get(str);
        }
        return str2;
    }

    /* renamed from: b */
    public final void m30986b(String str, String str2) {
        if (C12300z.m30532a(str) || C12300z.m30532a(str2)) {
            C12296x.m30570d("key&value should not be empty %s %s", str, str2);
            return;
        }
        synchronized (this.f41432ax) {
            this.f41419ak.put(str, str2);
        }
    }

    /* renamed from: D */
    public final int m31012D() {
        int size;
        synchronized (this.f41432ax) {
            size = this.f41419ak.size();
        }
        return size;
    }

    /* renamed from: E */
    public final Set<String> m31011E() {
        Set<String> keySet;
        synchronized (this.f41432ax) {
            keySet = this.f41419ak.keySet();
        }
        return keySet;
    }

    /* renamed from: F */
    public final Map<String, String> m31010F() {
        synchronized (this.f41409aB) {
            if (this.f41420al.size() <= 0) {
                return null;
            }
            return new HashMap(this.f41420al);
        }
    }

    /* renamed from: c */
    public final void m30982c(String str, String str2) {
        if (C12300z.m30532a(str) || C12300z.m30532a(str2)) {
            C12296x.m30570d("server key&value should not be empty %s %s", str, str2);
            return;
        }
        synchronized (this.f41433ay) {
            this.f41421am.put(str, str2);
        }
    }

    /* renamed from: G */
    public final Map<String, String> m31009G() {
        synchronized (this.f41433ay) {
            if (this.f41421am.size() <= 0) {
                return null;
            }
            return new HashMap(this.f41421am);
        }
    }

    /* renamed from: a */
    public final void m30994a(int i) {
        synchronized (this.f41434az) {
            int i2 = this.f41417ai;
            if (i2 != i) {
                this.f41417ai = i;
                C12296x.m30576a("user scene tag %d changed to tag %d", Integer.valueOf(i2), Integer.valueOf(this.f41417ai));
            }
        }
    }

    /* renamed from: H */
    public final int m31008H() {
        int i;
        synchronized (this.f41434az) {
            i = this.f41417ai;
        }
        return i;
    }

    /* renamed from: b */
    public final void m30988b(int i) {
        int i2 = this.f41418aj;
        if (i2 != 24096) {
            this.f41418aj = 24096;
            C12296x.m30576a("server scene tag %d changed to tag %d", Integer.valueOf(i2), Integer.valueOf(this.f41418aj));
        }
    }

    /* renamed from: I */
    public final int m31007I() {
        return this.f41418aj;
    }

    /* renamed from: J */
    public final synchronized Map<String, PlugInBean> m31006J() {
        return null;
    }

    /* renamed from: K */
    public static int m31005K() {
        return C12214b.m30949c();
    }

    /* renamed from: L */
    public final String m31004L() {
        if (this.f41425aq == null) {
            this.f41425aq = C12214b.m30925q();
        }
        return this.f41425aq;
    }

    /* renamed from: M */
    public final String m31003M() {
        if (this.f41426ar == null) {
            this.f41426ar = C12214b.m30942f(this.f41388H);
        }
        return this.f41426ar;
    }

    /* renamed from: N */
    public final String m31002N() {
        if (this.f41427as == null) {
            this.f41427as = C12214b.m30940g(this.f41388H);
        }
        return this.f41427as;
    }

    /* renamed from: O */
    public final String m31001O() {
        Context context = this.f41388H;
        return C12214b.m30924r();
    }

    /* renamed from: P */
    public final String m31000P() {
        if (this.f41428at == null) {
            this.f41428at = C12214b.m30938h(this.f41388H);
        }
        return this.f41428at;
    }

    /* renamed from: Q */
    public final long m30999Q() {
        Context context = this.f41388H;
        return C12214b.m30923s();
    }

    /* renamed from: R */
    public final boolean m30998R() {
        if (this.f41423ao == null) {
            this.f41423ao = Boolean.valueOf(C12214b.m30936i(this.f41388H));
            C12296x.m30576a("Is it a virtual machine? " + this.f41423ao, new Object[0]);
        }
        return this.f41423ao.booleanValue();
    }

    /* renamed from: S */
    public final boolean m30997S() {
        if (this.f41424ap == null) {
            this.f41424ap = Boolean.valueOf(C12214b.m30934j(this.f41388H));
            C12296x.m30576a("Does it has hook frame? " + this.f41424ap, new Object[0]);
        }
        return this.f41424ap.booleanValue();
    }

    /* renamed from: T */
    public final String m30996T() {
        if (this.f41390J == null) {
            this.f41390J = AppInfo.m31018g(this.f41388H);
            C12296x.m30576a("Beacon channel " + this.f41390J, new Object[0]);
        }
        return this.f41390J;
    }
}
