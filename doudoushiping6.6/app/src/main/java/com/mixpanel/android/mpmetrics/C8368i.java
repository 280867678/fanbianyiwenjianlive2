package com.mixpanel.android.mpmetrics;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.blankj.utilcode.p116a.C3550e;
import com.mixpanel.android.util.AbstractC8437h;
import com.mixpanel.android.util.C8433e;
import com.mixpanel.android.util.C8435f;
import java.security.GeneralSecurityException;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;

/* renamed from: com.mixpanel.android.mpmetrics.i */
/* loaded from: classes3.dex */
public class C8368i {

    /* renamed from: L */
    private static C8368i f26995L = null;

    /* renamed from: M */
    private static final Object f26996M = new Object();

    /* renamed from: N */
    private static final String f26997N = "MixpanelAPI.Conf";

    /* renamed from: a */
    public static final String f26998a = "5.8.8";

    /* renamed from: b */
    public static boolean f26999b = false;

    /* renamed from: c */
    public static final int f27000c = 16;

    /* renamed from: d */
    static final String f27001d = "com.mixpanel.android.mpmetrics.ReferralInfo";

    /* renamed from: e */
    static final int f27002e = 2;

    /* renamed from: f */
    static final int f27003f = 2;

    /* renamed from: A */
    private final int f27004A;

    /* renamed from: B */
    private final boolean f27005B;

    /* renamed from: C */
    private final int f27006C;

    /* renamed from: D */
    private final int f27007D;

    /* renamed from: E */
    private final int f27008E;

    /* renamed from: F */
    private final boolean f27009F;

    /* renamed from: G */
    private final int f27010G;

    /* renamed from: H */
    private final String f27011H;

    /* renamed from: I */
    private final String f27012I;

    /* renamed from: J */
    private SSLSocketFactory f27013J;

    /* renamed from: K */
    private AbstractC8437h f27014K;

    /* renamed from: g */
    private final int f27015g;

    /* renamed from: h */
    private final int f27016h;

    /* renamed from: i */
    private final boolean f27017i;

    /* renamed from: j */
    private final long f27018j;

    /* renamed from: k */
    private final int f27019k;

    /* renamed from: l */
    private final boolean f27020l;

    /* renamed from: m */
    private final boolean f27021m;

    /* renamed from: n */
    private final boolean f27022n;

    /* renamed from: o */
    private final boolean f27023o;

    /* renamed from: p */
    private final boolean f27024p;

    /* renamed from: q */
    private final boolean f27025q;

    /* renamed from: r */
    private final String[] f27026r;

    /* renamed from: s */
    private String f27027s;

    /* renamed from: t */
    private String f27028t;

    /* renamed from: u */
    private String f27029u;

    /* renamed from: v */
    private String f27030v;

    /* renamed from: w */
    private final boolean f27031w;

    /* renamed from: x */
    private final String f27032x;

    /* renamed from: y */
    private final String f27033y;

    /* renamed from: z */
    private final boolean f27034z;

    /* renamed from: a */
    public static C8368i m42788a(Context context) {
        synchronized (f26996M) {
            if (f26995L == null) {
                f26995L = m42783b(context.getApplicationContext());
            }
        }
        return f26995L;
    }

    /* renamed from: a */
    public synchronized void m42785a(SSLSocketFactory sSLSocketFactory) {
        this.f27013J = sSLSocketFactory;
    }

    /* renamed from: a */
    public synchronized void m42787a(AbstractC8437h hVar) {
        this.f27014K = hVar;
    }

    C8368i(Bundle bundle, Context context) {
        long floatValue;
        SSLSocketFactory sSLSocketFactory = null;
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, null, null);
            sSLSocketFactory = sSLContext.getSocketFactory();
        } catch (GeneralSecurityException e) {
            C8435f.m42388c(f26997N, "System has no SSL support. Built-in events editor will not be available", e);
        }
        this.f27013J = sSLSocketFactory;
        f26999b = bundle.getBoolean("com.mixpanel.android.MPConfig.EnableDebugLogging", false);
        if (f26999b) {
            C8435f.m42395a(2);
        }
        if (bundle.containsKey("com.mixpanel.android.MPConfig.DebugFlushInterval")) {
            C8435f.m42387d(f26997N, "We do not support com.mixpanel.android.MPConfig.DebugFlushInterval anymore. There will only be one flush interval. Please, update your AndroidManifest.xml.");
        }
        this.f27015g = bundle.getInt("com.mixpanel.android.MPConfig.BulkUploadLimit", 40);
        this.f27016h = bundle.getInt("com.mixpanel.android.MPConfig.FlushInterval", C3550e.f10643c);
        this.f27017i = bundle.getBoolean("com.mixpanel.android.MPConfig.FlushOnBackground", true);
        this.f27019k = bundle.getInt("com.mixpanel.android.MPConfig.MinimumDatabaseLimit", 20971520);
        this.f27033y = bundle.getString("com.mixpanel.android.MPConfig.ResourcePackageName");
        this.f27021m = bundle.getBoolean("com.mixpanel.android.MPConfig.DisableGestureBindingUI", false);
        this.f27022n = bundle.getBoolean("com.mixpanel.android.MPConfig.DisableEmulatorBindingUI", false);
        this.f27023o = bundle.getBoolean("com.mixpanel.android.MPConfig.DisableAppOpenEvent", true);
        this.f27024p = bundle.getBoolean("com.mixpanel.android.MPConfig.DisableViewCrawler", false);
        this.f27034z = bundle.getBoolean("com.mixpanel.android.MPConfig.DisableDecideChecker", false);
        this.f27025q = bundle.getBoolean("com.mixpanel.android.MPConfig.DisableExceptionHandler", false);
        this.f27004A = bundle.getInt("com.mixpanel.android.MPConfig.ImageCacheMaxMemoryFactor", 10);
        this.f27005B = bundle.getBoolean("com.mixpanel.android.MPConfig.IgnoreInvisibleViewsVisualEditor", false);
        this.f27031w = bundle.getBoolean("com.mixpanel.android.MPConfig.AutoShowMixpanelUpdates", true);
        this.f27006C = bundle.getInt("com.mixpanel.android.MPConfig.NotificationDefaults", 0);
        this.f27007D = bundle.getInt("com.mixpanel.android.MPConfig.MinimumSessionDuration", 10000);
        this.f27008E = bundle.getInt("com.mixpanel.android.MPConfig.SessionTimeoutDuration", Integer.MAX_VALUE);
        this.f27009F = bundle.getBoolean("com.mixpanel.android.MPConfig.UseIpAddressForGeolocation", true);
        this.f27020l = bundle.getBoolean("com.mixpanel.android.MPConfig.TestMode", false);
        this.f27010G = bundle.getInt("com.mixpanel.android.MPConfig.NotificationChannelImportance", 3);
        Object obj = bundle.get("com.mixpanel.android.MPConfig.DataExpiration");
        long j = 432000000;
        if (obj != null) {
            try {
                if (obj instanceof Integer) {
                    floatValue = ((Integer) obj).intValue();
                } else if (obj instanceof Float) {
                    floatValue = ((Float) obj).floatValue();
                } else {
                    throw new NumberFormatException(obj.toString() + " is not a number.");
                }
                j = floatValue;
            } catch (Exception e2) {
                C8435f.m42384e(f26997N, "Error parsing com.mixpanel.android.MPConfig.DataExpiration meta-data value", e2);
            }
        }
        this.f27018j = j;
        String string = bundle.getString("com.mixpanel.android.MPConfig.NotificationChannelId");
        this.f27011H = string == null ? MixpanelNotificationData.f26798b : string;
        String string2 = bundle.getString("com.mixpanel.android.MPConfig.NotificationChannelName");
        this.f27012I = string2 == null ? C8407w.m42488a(context).m42485c() : string2;
        String string3 = bundle.getString("com.mixpanel.android.MPConfig.EventsEndpoint");
        if (string3 != null) {
            m42786a(string3);
        } else {
            m42769m();
        }
        String string4 = bundle.getString("com.mixpanel.android.MPConfig.PeopleEndpoint");
        if (string4 != null) {
            m42782b(string4);
        } else {
            m42767o();
        }
        String string5 = bundle.getString("com.mixpanel.android.MPConfig.GroupsEndpoint");
        if (string5 != null) {
            m42780c(string5);
        } else {
            m42765q();
        }
        String string6 = bundle.getString("com.mixpanel.android.MPConfig.DecideEndpoint");
        if (string6 != null) {
            m42778d(string6);
        } else {
            m42763s();
        }
        String string7 = bundle.getString("com.mixpanel.android.MPConfig.EditorUrl");
        this.f27032x = string7 == null ? C8433e.C8434a.f27250e : string7;
        int i = bundle.getInt("com.mixpanel.android.MPConfig.DisableViewCrawlerForProjects", -1);
        if (i != -1) {
            this.f27026r = context.getResources().getStringArray(i);
        } else {
            this.f27026r = new String[0];
        }
        C8435f.m42394a(f26997N, toString());
    }

    /* renamed from: a */
    public int m42789a() {
        return this.f27015g;
    }

    /* renamed from: b */
    public int m42784b() {
        return this.f27016h;
    }

    /* renamed from: c */
    public boolean m42781c() {
        return this.f27017i;
    }

    /* renamed from: d */
    public long m42779d() {
        return this.f27018j;
    }

    /* renamed from: e */
    public int m42777e() {
        return this.f27019k;
    }

    /* renamed from: f */
    public boolean m42776f() {
        return this.f27021m;
    }

    /* renamed from: g */
    public boolean m42775g() {
        return this.f27022n;
    }

    /* renamed from: h */
    public boolean m42774h() {
        return this.f27023o;
    }

    /* renamed from: i */
    public boolean m42773i() {
        return this.f27024p;
    }

    /* renamed from: j */
    public String[] m42772j() {
        return this.f27026r;
    }

    /* renamed from: k */
    public boolean m42771k() {
        return this.f27020l;
    }

    /* renamed from: l */
    public String m42770l() {
        return this.f27027s;
    }

    /* renamed from: m */
    public void m42769m() {
        StringBuilder sb = new StringBuilder();
        sb.append(C8433e.C8434a.f27247b);
        sb.append(m42794E() ? "1" : "0");
        m42786a(sb.toString());
    }

    /* renamed from: a */
    public void m42786a(String str) {
        this.f27027s = str;
    }

    /* renamed from: n */
    public String m42768n() {
        return this.f27028t;
    }

    /* renamed from: o */
    public void m42767o() {
        StringBuilder sb = new StringBuilder();
        sb.append(C8433e.C8434a.f27248c);
        sb.append(m42794E() ? "1" : "0");
        m42782b(sb.toString());
    }

    /* renamed from: b */
    public void m42782b(String str) {
        this.f27028t = str;
    }

    /* renamed from: p */
    public String m42766p() {
        return this.f27029u;
    }

    /* renamed from: q */
    public void m42765q() {
        m42780c(C8433e.C8434a.f27249d);
    }

    /* renamed from: c */
    public void m42780c(String str) {
        this.f27029u = str;
    }

    /* renamed from: r */
    public String m42764r() {
        return this.f27030v;
    }

    /* renamed from: s */
    public void m42763s() {
        m42778d(C8433e.C8434a.f27246a);
    }

    /* renamed from: d */
    public void m42778d(String str) {
        this.f27030v = str;
    }

    /* renamed from: t */
    public boolean m42762t() {
        return this.f27031w;
    }

    /* renamed from: u */
    public String m42761u() {
        return this.f27032x;
    }

    /* renamed from: v */
    public boolean m42760v() {
        return this.f27034z;
    }

    /* renamed from: w */
    public boolean m42759w() {
        return this.f27005B;
    }

    /* renamed from: x */
    public int m42758x() {
        return this.f27006C;
    }

    /* renamed from: y */
    public int m42757y() {
        return this.f27007D;
    }

    /* renamed from: z */
    public int m42756z() {
        return this.f27008E;
    }

    /* renamed from: A */
    public boolean m42798A() {
        return this.f27025q;
    }

    /* renamed from: B */
    public String m42797B() {
        return this.f27011H;
    }

    /* renamed from: C */
    public String m42796C() {
        return this.f27012I;
    }

    /* renamed from: D */
    public int m42795D() {
        return this.f27010G;
    }

    /* renamed from: E */
    public boolean m42794E() {
        return this.f27009F;
    }

    /* renamed from: F */
    public String m42793F() {
        return this.f27033y;
    }

    /* renamed from: G */
    public synchronized SSLSocketFactory m42792G() {
        return this.f27013J;
    }

    /* renamed from: H */
    public synchronized AbstractC8437h m42791H() {
        return this.f27014K;
    }

    /* renamed from: I */
    public int m42790I() {
        return this.f27004A;
    }

    /* renamed from: b */
    static C8368i m42783b(Context context) {
        String packageName = context.getPackageName();
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(packageName, 128).metaData;
            if (bundle == null) {
                bundle = new Bundle();
            }
            return new C8368i(bundle, context);
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException("Can't configure Mixpanel with package name " + packageName, e);
        }
    }

    public String toString() {
        return "Mixpanel (5.8.8) configured with:\n    AutoShowMixpanelUpdates " + m42762t() + "\n    BulkUploadLimit " + m42789a() + "\n    FlushInterval " + m42784b() + "\n    DataExpiration " + m42779d() + "\n    MinimumDatabaseLimit " + m42777e() + "\n    DisableAppOpenEvent " + m42774h() + "\n    DisableViewCrawler " + m42773i() + "\n    DisableGestureBindingUI " + m42776f() + "\n    DisableEmulatorBindingUI " + m42775g() + "\n    EnableDebugLogging " + f26999b + "\n    TestMode " + m42771k() + "\n    EventsEndpoint " + m42770l() + "\n    PeopleEndpoint " + m42768n() + "\n    DecideEndpoint " + m42764r() + "\n    EditorUrl " + m42761u() + "\n    ImageCacheMaxMemoryFactor " + m42790I() + "\n    DisableDecideChecker " + m42760v() + "\n    IgnoreInvisibleViewsEditor " + m42759w() + "\n    NotificationDefaults " + m42758x() + "\n    MinimumSessionDuration: " + m42757y() + "\n    SessionTimeoutDuration: " + m42756z() + "\n    DisableExceptionHandler: " + m42798A() + "\n    NotificationChannelId: " + m42797B() + "\n    NotificationChannelName: " + m42796C() + "\n    NotificationChannelImportance: " + m42795D() + "\n    FlushOnBackground: " + m42781c();
    }
}
