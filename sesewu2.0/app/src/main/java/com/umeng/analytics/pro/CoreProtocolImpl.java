package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.InternalAgent;
import com.umeng.analytics.InternalConfig;
import com.umeng.analytics.process.UMProcessDBHelper;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.common.ReportPolicy;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.statistics.internal.StatTracer;
import com.umeng.commonsdk.statistics.noise.ABTest;
import com.umeng.commonsdk.statistics.noise.Defcon;
import com.umeng.commonsdk.utils.JSONArraySortUtil;
import com.umeng.commonsdk.utils.UMUtils;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import tencent.p583s1.outline;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.umeng.analytics.pro.k */
/* loaded from: classes.dex */
public class CoreProtocolImpl {

    /* renamed from: a */
    private static Context f3756a = null;

    /* renamed from: l */
    private static final String f3757l = "first_activate_time";

    /* renamed from: m */
    private static final String f3758m = "ana_is_f";

    /* renamed from: n */
    private static final String f3759n = "thtstart";

    /* renamed from: o */
    private static final String f3760o = "dstk_last_time";

    /* renamed from: p */
    private static final String f3761p = "dstk_cnt";

    /* renamed from: q */
    private static final String f3762q = "gkvc";

    /* renamed from: r */
    private static final String f3763r = "ekvc";

    /* renamed from: t */
    private static final String f3764t = "-1";

    /* renamed from: b */
    private C0637c f3765b;

    /* renamed from: c */
    private SharedPreferences f3766c;

    /* renamed from: d */
    private String f3767d;

    /* renamed from: e */
    private String f3768e;

    /* renamed from: f */
    private int f3769f;

    /* renamed from: g */
    private JSONArray f3770g;

    /* renamed from: h */
    private final int f3771h;

    /* renamed from: i */
    private int f3772i;

    /* renamed from: j */
    private int f3773j;

    /* renamed from: k */
    private long f3774k;

    /* renamed from: s */
    private final long f3775s;

    /* renamed from: u */
    private boolean f3776u;

    /* renamed from: v */
    private boolean f3777v;

    /* renamed from: w */
    private Object f3778w;

    /* compiled from: CoreProtocolImpl.java */
    /* renamed from: com.umeng.analytics.pro.k$a */
    /* loaded from: classes.dex */
    public static class C0635a {

        /* renamed from: a */
        public static final int f3779a = 4097;

        /* renamed from: b */
        public static final int f3780b = 4098;

        /* renamed from: c */
        public static final int f3781c = 4099;

        /* renamed from: d */
        public static final int f3782d = 4100;

        /* renamed from: e */
        public static final int f3783e = 4101;

        /* renamed from: f */
        public static final int f3784f = 4102;

        /* renamed from: g */
        public static final int f3785g = 4103;

        /* renamed from: h */
        public static final int f3786h = 4104;

        /* renamed from: i */
        public static final int f3787i = 4105;

        /* renamed from: j */
        public static final int f3788j = 4106;

        /* renamed from: k */
        public static final int f3789k = 4352;

        /* renamed from: l */
        public static final int f3790l = 4353;

        /* renamed from: m */
        public static final int f3791m = 4354;

        /* renamed from: n */
        public static final int f3792n = 8193;

        /* renamed from: o */
        public static final int f3793o = 8194;

        /* renamed from: p */
        public static final int f3794p = 8195;

        /* renamed from: q */
        public static final int f3795q = 8196;

        /* renamed from: r */
        public static final int f3796r = 8197;

        /* renamed from: s */
        public static final int f3797s = 8199;

        /* renamed from: t */
        public static final int f3798t = 8200;

        /* renamed from: u */
        public static final int f3799u = 8201;
    }

    /* compiled from: CoreProtocolImpl.java */
    /* renamed from: com.umeng.analytics.pro.k$b */
    /* loaded from: classes.dex */
    public static class C0636b {

        /* renamed from: a */
        private static final CoreProtocolImpl f3800a = new CoreProtocolImpl();

        private C0636b() {
        }
    }

    /* renamed from: a */
    public static CoreProtocolImpl m11175a(Context context) {
        if (f3756a == null && context != null) {
            f3756a = context.getApplicationContext();
        }
        return C0636b.f3800a;
    }

    /* renamed from: e */
    private void m11152e(Object obj) {
        try {
            JSONObject jSONObject = (JSONObject) obj;
            if (2050 == jSONObject.getInt("__t")) {
                if (m11176a(this.f3774k, this.f3772i)) {
                    this.f3772i++;
                } else {
                    return;
                }
            } else if (2049 == jSONObject.getInt("__t")) {
                if (m11176a(this.f3774k, this.f3773j)) {
                    this.f3773j++;
                } else {
                    return;
                }
            }
            if (this.f3770g.length() >= this.f3769f) {
                UMStoreManager.m11220a(f3756a).m11214a(this.f3770g);
                this.f3770g = new JSONArray();
            }
            if (this.f3774k == 0) {
                this.f3774k = System.currentTimeMillis();
            }
            this.f3770g.put(jSONObject);
        } catch (Throwable th) {
            MLog.m10360e(th);
        }
    }

    /* renamed from: h */
    private void m11146h() {
        JSONObject b = m11167b(UMEnvelopeBuild.maxDataSpace(f3756a));
        if (b != null && b.length() >= 1) {
            JSONObject jSONObject = (JSONObject) b.opt("header");
            JSONObject jSONObject2 = (JSONObject) b.opt("content");
            if (f3756a != null && jSONObject != null && jSONObject2 != null) {
                UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> constructInstantMessage: request build envelope.");
                JSONObject buildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(f3756a, jSONObject, jSONObject2);
                if (buildEnvelopeWithExtHeader != null) {
                    try {
                        if (buildEnvelopeWithExtHeader.has("exception")) {
                            UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "Build envelope error code: " + buildEnvelopeWithExtHeader.getInt("exception"));
                        }
                    } catch (Throwable unused) {
                    }
                    m11165b((Object) buildEnvelopeWithExtHeader);
                }
            }
        }
    }

    /* renamed from: i */
    private void m11144i() {
        JSONObject buildEnvelopeWithExtHeader;
        JSONObject a = m11177a(UMEnvelopeBuild.maxDataSpace(f3756a));
        if (a != null && a.length() >= 1) {
            JSONObject jSONObject = (JSONObject) a.opt("header");
            JSONObject jSONObject2 = (JSONObject) a.opt("content");
            Context context = f3756a;
            if (context != null && jSONObject != null && jSONObject2 != null && (buildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(context, jSONObject, jSONObject2)) != null) {
                try {
                    if (buildEnvelopeWithExtHeader.has("exception")) {
                        UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "Build envelope error code: " + buildEnvelopeWithExtHeader.getInt("exception"));
                    }
                } catch (Throwable unused) {
                }
                m11159c(buildEnvelopeWithExtHeader);
                m11174a((Object) buildEnvelopeWithExtHeader);
            }
        }
    }

    /* renamed from: j */
    private JSONObject m11143j() {
        JSONObject k = m11142k();
        if (k != null) {
            try {
                k.put("st", "1");
            } catch (Throwable unused) {
            }
        }
        return k;
    }

    /* renamed from: k */
    private JSONObject m11142k() {
        String str;
        JSONObject jSONObject = new JSONObject();
        try {
            if (!(AnalyticsConfig.mWrapperType == null || (str = AnalyticsConfig.mWrapperVersion) == null)) {
                jSONObject.put("wrapper_version", str);
                jSONObject.put("wrapper_type", AnalyticsConfig.mWrapperType);
            }
            jSONObject.put(UContent.f3533i, AnalyticsConfig.getVerticalType(f3756a));
            jSONObject.put("sdk_version", AnalyticsSdkVersion.f3849a);
            String MD5 = HelperUtils.MD5(AnalyticsConfig.getSecretKey(f3756a));
            if (!TextUtils.isEmpty(MD5)) {
                jSONObject.put("secret", MD5);
            }
            String imprintProperty = UMEnvelopeBuild.imprintProperty(f3756a, "pr_ve", null);
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f3756a);
            String imprintProperty2 = UMEnvelopeBuild.imprintProperty(f3756a, UContent.f3510ak, "");
            if (!TextUtils.isEmpty(imprintProperty2)) {
                if (AnalyticsConfig.CLEAR_EKV_BL) {
                    jSONObject.put(UContent.f3512am, "");
                } else {
                    jSONObject.put(UContent.f3512am, imprintProperty2);
                }
            }
            String imprintProperty3 = UMEnvelopeBuild.imprintProperty(f3756a, UContent.f3511al, "");
            if (!TextUtils.isEmpty(imprintProperty3)) {
                if (AnalyticsConfig.CLEAR_EKV_WL) {
                    jSONObject.put(UContent.f3513an, "");
                } else {
                    jSONObject.put(UContent.f3513an, imprintProperty3);
                }
            }
            jSONObject.put(UContent.f3504ae, "1.0.0");
            if (m11135r()) {
                jSONObject.put(UContent.f3506ag, "1");
                if (sharedPreferences != null) {
                    sharedPreferences.edit().putLong(f3758m, 0L).commit();
                }
            }
            jSONObject.put(UContent.f3536l, m11141l());
            jSONObject.put(UContent.f3537m, m11140m());
            if (sharedPreferences != null) {
                String string = sharedPreferences.getString("vers_name", "");
                if (!TextUtils.isEmpty(string)) {
                    String format = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(System.currentTimeMillis()));
                    if (TextUtils.isEmpty(imprintProperty)) {
                        jSONObject.put(UContent.f3536l, sharedPreferences.getString("vers_pre_version", "0"));
                        jSONObject.put(UContent.f3537m, sharedPreferences.getString("vers_date", format));
                    }
                    sharedPreferences.edit().putString("pre_version", string).putString("cur_version", DeviceConfig.getAppVersionName(f3756a)).putString("pre_date", format).remove("vers_name").remove("vers_code").remove("vers_date").remove("vers_pre_version").commit();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject;
    }

    /* renamed from: l */
    private String m11141l() {
        String str = null;
        try {
            str = UMEnvelopeBuild.imprintProperty(f3756a, "pr_ve", null);
            if (TextUtils.isEmpty(str)) {
                if (!TextUtils.isEmpty(this.f3767d)) {
                    return this.f3767d;
                }
                if (this.f3766c == null) {
                    this.f3766c = PreferenceWrapper.getDefault(f3756a);
                }
                String string = this.f3766c.getString("pre_version", "");
                String appVersionName = DeviceConfig.getAppVersionName(f3756a);
                if (TextUtils.isEmpty(string)) {
                    this.f3766c.edit().putString("pre_version", "0").putString("cur_version", appVersionName).commit();
                    str = "0";
                } else {
                    String string2 = this.f3766c.getString("cur_version", "");
                    if (!appVersionName.equals(string2)) {
                        this.f3766c.edit().putString("pre_version", string2).putString("cur_version", appVersionName).commit();
                        str = string2;
                    } else {
                        str = string;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        this.f3767d = str;
        return str;
    }

    /* renamed from: m */
    private String m11140m() {
        String str = null;
        try {
            str = UMEnvelopeBuild.imprintProperty(f3756a, "ud_da", null);
            if (TextUtils.isEmpty(str)) {
                if (!TextUtils.isEmpty(this.f3768e)) {
                    return this.f3768e;
                }
                if (this.f3766c == null) {
                    this.f3766c = PreferenceWrapper.getDefault(f3756a);
                }
                String string = this.f3766c.getString("pre_date", "");
                if (TextUtils.isEmpty(string)) {
                    string = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(System.currentTimeMillis()));
                    this.f3766c.edit().putString("pre_date", string).commit();
                } else {
                    String format = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(System.currentTimeMillis()));
                    if (!string.equals(format)) {
                        this.f3766c.edit().putString("pre_date", format).commit();
                        str = format;
                    }
                }
                str = string;
            }
        } catch (Throwable unused) {
        }
        this.f3768e = str;
        return str;
    }

    /* renamed from: n */
    private void m11139n() {
        try {
            this.f3772i = 0;
            this.f3773j = 0;
            this.f3774k = System.currentTimeMillis();
            PreferenceWrapper.getDefault(f3756a).edit().putLong(f3760o, System.currentTimeMillis()).putInt(f3761p, 0).commit();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: o */
    private boolean m11138o() {
        try {
            if (!TextUtils.isEmpty(SessionTracker.m11094a().m11087b())) {
                m11166b(f3756a);
            }
            if (this.f3770g.length() <= 0) {
                return false;
            }
            for (int i = 0; i < this.f3770g.length(); i++) {
                JSONObject optJSONObject = this.f3770g.optJSONObject(i);
                if (optJSONObject != null && optJSONObject.length() > 0) {
                    String optString = optJSONObject.optString("__i");
                    if (TextUtils.isEmpty(optString) || f3764t.equals(optString)) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable unused) {
            return true;
        }
    }

    /* renamed from: p */
    private void m11137p() {
        if (this.f3770g.length() > 0) {
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < this.f3770g.length(); i++) {
                try {
                    JSONObject jSONObject = this.f3770g.getJSONObject(i);
                    if (jSONObject == null || jSONObject.length() <= 0) {
                        jSONArray.put(jSONObject);
                    } else {
                        String optString = jSONObject.optString("__i");
                        boolean isEmpty = TextUtils.isEmpty(optString);
                        String str = f3764t;
                        if (isEmpty || str.equals(optString)) {
                            String b = SessionTracker.m11094a().m11087b();
                            if (!TextUtils.isEmpty(b)) {
                                str = b;
                            }
                            jSONObject.put("__i", str);
                        }
                        jSONArray.put(jSONObject);
                    }
                } catch (Throwable unused) {
                }
            }
            this.f3770g = jSONArray;
        }
    }

    /* renamed from: q */
    private void m11136q() {
        Context context;
        SharedPreferences sharedPreferences;
        try {
            if (m11135r() && (context = f3756a) != null && (sharedPreferences = PreferenceWrapper.getDefault(context)) != null && sharedPreferences.getLong(f3757l, 0L) == 0) {
                sharedPreferences.edit().putLong(f3757l, System.currentTimeMillis()).commit();
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: r */
    private boolean m11135r() {
        SharedPreferences sharedPreferences;
        try {
            Context context = f3756a;
            if (context == null || (sharedPreferences = PreferenceWrapper.getDefault(context)) == null) {
                return false;
            }
            return sharedPreferences.getLong(f3758m, -1L) != 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: b */
    public JSONObject m11167b(long j) {
        if (TextUtils.isEmpty(SessionIdManager.m11068a().m11057d(UMGlobalContext.getAppContext(f3756a)))) {
            return null;
        }
        JSONObject b = UMStoreManager.m11220a(UMGlobalContext.getAppContext(f3756a)).m11203b(false);
        String[] a = InternalConfig.m11252a(f3756a);
        if (a != null && !TextUtils.isEmpty(a[0]) && !TextUtils.isEmpty(a[1])) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(UContent.f3479L, a[0]);
                jSONObject.put(UContent.f3480M, a[1]);
                if (jSONObject.length() > 0) {
                    b.put(UContent.f3478K, jSONObject);
                }
            } catch (Throwable unused) {
            }
        }
        int a2 = DefconProcesser.m11118a().m11117a(f3756a);
        if (b.length() == 1 && b.optJSONObject(UContent.f3478K) != null && a2 != 3) {
            return null;
        }
        DefconProcesser.m11118a().m11113b(b, f3756a);
        if (b.length() <= 0 && a2 != 3) {
            return null;
        }
        JSONObject j2 = m11143j();
        if (j2 != null) {
            m11171a(j2);
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            if (a2 == 3) {
                jSONObject3.put("analytics", new JSONObject());
            } else if (b.length() > 0) {
                jSONObject3.put("analytics", b);
            }
            if (j2 != null && j2.length() > 0) {
                jSONObject2.put("header", j2);
            }
            if (jSONObject3.length() > 0) {
                jSONObject2.put("content", jSONObject3);
            }
            return m11163b(jSONObject2, j);
        } catch (Throwable unused2) {
            return jSONObject2;
        }
    }

    /* renamed from: b */
    public void m11168b() {
    }

    /* renamed from: c */
    public void m11161c() {
        m11166b(f3756a);
        m11157d();
        m11169a(true);
    }

    /* renamed from: d */
    public void m11157d() {
        try {
            if (this.f3770g.length() > 0) {
                UMStoreManager.m11220a(f3756a).m11214a(this.f3770g);
                this.f3770g = new JSONArray();
            }
            PreferenceWrapper.getDefault(f3756a).edit().putLong(f3759n, this.f3774k).putInt(f3762q, this.f3772i).putInt(f3763r, this.f3773j).commit();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: f */
    public long m11150f() {
        SharedPreferences sharedPreferences;
        try {
            Context context = f3756a;
            if (context == null || (sharedPreferences = PreferenceWrapper.getDefault(context)) == null) {
                return 0L;
            }
            long j = sharedPreferences.getLong(f3757l, 0L);
            if (j == 0) {
                try {
                    long currentTimeMillis = System.currentTimeMillis();
                    sharedPreferences.edit().putLong(f3757l, currentTimeMillis).commit();
                    return currentTimeMillis;
                } catch (Throwable unused) {
                }
            }
            return j;
        } catch (Throwable unused2) {
            return 0L;
        }
    }

    private CoreProtocolImpl() {
        this.f3765b = null;
        this.f3766c = null;
        this.f3767d = null;
        this.f3768e = null;
        this.f3769f = 10;
        this.f3770g = new JSONArray();
        this.f3771h = 5000;
        this.f3772i = 0;
        this.f3773j = 0;
        this.f3774k = 0L;
        this.f3775s = 28800000L;
        this.f3776u = false;
        this.f3777v = false;
        this.f3778w = new Object();
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f3756a);
            this.f3774k = sharedPreferences.getLong(f3759n, 0L);
            this.f3772i = sharedPreferences.getInt(f3762q, 0);
            this.f3773j = sharedPreferences.getInt(f3763r, 0);
            this.f3765b = new C0637c();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: g */
    private void m11147g(Object obj) {
        try {
            m11166b(f3756a);
            m11157d();
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject != null && jSONObject.length() > 0) {
                String string = jSONObject.getString(UContent.f3479L);
                String string2 = jSONObject.getString("uid");
                long j = jSONObject.getLong("ts");
                String[] a = InternalConfig.m11252a(f3756a);
                if (a == null || !string.equals(a[0]) || !string2.equals(a[1])) {
                    SessionTracker.m11094a().m11092a(f3756a, j);
                    String c = SessionIdManager.m11068a().m11058c(f3756a);
                    boolean b = SessionTracker.m11094a().m11085b(f3756a, j);
                    InternalConfig.m11251a(f3756a, string, string2);
                    UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> onProfileSignIn: force generate new session: session id = " + c);
                    SessionTracker.m11094a().m11091a(f3756a, j, true);
                    if (b) {
                        SessionTracker.m11094a().m11081c(f3756a, j);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* compiled from: CoreProtocolImpl.java */
    /* renamed from: com.umeng.analytics.pro.k$c */
    /* loaded from: classes.dex */
    public static class C0637c {

        /* renamed from: a */
        private ReportPolicy.ReportStrategy f3801a = null;

        /* renamed from: b */
        private int f3802b = -1;

        /* renamed from: c */
        private int f3803c = -1;

        /* renamed from: d */
        private int f3804d = -1;

        /* renamed from: e */
        private int f3805e = -1;

        /* renamed from: f */
        private ABTest f3806f;

        public C0637c() {
            this.f3806f = null;
            this.f3806f = ABTest.getService(CoreProtocolImpl.f3756a);
        }

        /* renamed from: a */
        public void m11133a() {
            try {
                int[] a = m11131a(-1, -1);
                this.f3802b = a[0];
                this.f3803c = a[1];
            } catch (Throwable unused) {
            }
        }

        /* renamed from: b */
        public void m11130b() {
            int i;
            ReportPolicy.ReportStrategy reportStrategy;
            Defcon service = Defcon.getService(CoreProtocolImpl.f3756a);
            if (service.isOpen()) {
                ReportPolicy.ReportStrategy reportStrategy2 = this.f3801a;
                if ((reportStrategy2 instanceof ReportPolicy.DefconPolicy) && reportStrategy2.isValid()) {
                    reportStrategy = this.f3801a;
                } else {
                    reportStrategy = new ReportPolicy.DefconPolicy(StatTracer.getInstance(CoreProtocolImpl.f3756a), service);
                }
                this.f3801a = reportStrategy;
            } else {
                boolean z = Integer.valueOf(UMEnvelopeBuild.imprintProperty(CoreProtocolImpl.f3756a, "integrated_test", CoreProtocolImpl.f3764t)).intValue() == 1;
                if (UMConfigure.isDebugLog() && z && !MLog.DEBUG) {
                    UMLog.mutlInfo(UMLogAnalytics.f3656K, 3, "\\|", null, null);
                }
                if (MLog.DEBUG && z) {
                    this.f3801a = new ReportPolicy.DebugPolicy(StatTracer.getInstance(CoreProtocolImpl.f3756a));
                } else if (!this.f3806f.isInTest() || !"RPT".equals(this.f3806f.getTestName())) {
                    int i2 = this.f3804d;
                    int i3 = this.f3805e;
                    int i4 = this.f3802b;
                    if (i4 != -1) {
                        i3 = this.f3803c;
                        i2 = i4;
                    }
                    this.f3801a = m11129b(i2, i3);
                } else {
                    if (this.f3806f.getTestPolicy() == 6) {
                        if (Integer.valueOf(UMEnvelopeBuild.imprintProperty(CoreProtocolImpl.f3756a, "test_report_interval", CoreProtocolImpl.f3764t)).intValue() != -1) {
                            i = m11132a(90000);
                        } else {
                            i = this.f3803c;
                            if (i <= 0) {
                                i = this.f3805e;
                            }
                        }
                    } else {
                        i = 0;
                    }
                    this.f3801a = m11129b(this.f3806f.getTestPolicy(), i);
                }
            }
            if (UMConfigure.isDebugLog()) {
                try {
                    ReportPolicy.ReportStrategy reportStrategy3 = this.f3801a;
                    if (reportStrategy3 instanceof ReportPolicy.ReportAtLaunch) {
                        UMLog.mutlInfo(UMLogAnalytics.f3654I, 3, "", null, null);
                    } else if (reportStrategy3 instanceof ReportPolicy.ReportByInterval) {
                        UMLog.mutlInfo(UMLogAnalytics.f3655J, 3, "", new String[]{"@"}, new String[]{String.valueOf(((ReportPolicy.ReportByInterval) reportStrategy3).getReportInterval() / 1000)});
                    } else if (reportStrategy3 instanceof ReportPolicy.DebugPolicy) {
                        UMLog.mutlInfo(UMLogAnalytics.f3657L, 3, "", null, null);
                    } else if (reportStrategy3 instanceof ReportPolicy.ReportQuasiRealtime) {
                        String[] strArr = {String.valueOf(((ReportPolicy.ReportQuasiRealtime) reportStrategy3).getReportInterval() / 1000)};
                        UMLog uMLog = UMConfigure.umDebugLog;
                        UMLog.mutlInfo(UMLogAnalytics.f3658M, 3, "", new String[]{"@"}, strArr);
                    } else {
                        boolean z2 = reportStrategy3 instanceof ReportPolicy.DefconPolicy;
                    }
                } catch (Throwable unused) {
                }
            }
        }

        /* renamed from: c */
        public ReportPolicy.ReportStrategy m11128c() {
            m11130b();
            return this.f3801a;
        }

        /* renamed from: a */
        public int[] m11131a(int i, int i2) {
            int intValue = Integer.valueOf(UMEnvelopeBuild.imprintProperty(CoreProtocolImpl.f3756a, "report_policy", CoreProtocolImpl.f3764t)).intValue();
            int intValue2 = Integer.valueOf(UMEnvelopeBuild.imprintProperty(CoreProtocolImpl.f3756a, "report_interval", CoreProtocolImpl.f3764t)).intValue();
            if (intValue == -1 || !ReportPolicy.isValid(intValue)) {
                return new int[]{i, i2};
            }
            if (6 == intValue) {
                if (intValue2 == -1 || intValue2 < 90 || intValue2 > 86400) {
                    intValue2 = 90;
                }
                return new int[]{intValue, intValue2 * IjkMediaCodecInfo.RANK_MAX};
            } else if (11 != intValue) {
                return new int[]{i, i2};
            } else {
                if (intValue2 == -1 || intValue2 < 15 || intValue2 > 3600) {
                    intValue2 = 15;
                }
                return new int[]{intValue, intValue2 * IjkMediaCodecInfo.RANK_MAX};
            }
        }

        /* renamed from: a */
        public int m11132a(int i) {
            int intValue = Integer.valueOf(UMEnvelopeBuild.imprintProperty(CoreProtocolImpl.f3756a, "test_report_interval", CoreProtocolImpl.f3764t)).intValue();
            return (intValue == -1 || intValue < 90 || intValue > 86400) ? i : intValue * IjkMediaCodecInfo.RANK_MAX;
        }

        /* renamed from: b */
        private ReportPolicy.ReportStrategy m11129b(int i, int i2) {
            if (i == 0) {
                ReportPolicy.ReportStrategy reportStrategy = this.f3801a;
                return reportStrategy instanceof ReportPolicy.ReportRealtime ? reportStrategy : new ReportPolicy.ReportRealtime();
            } else if (i == 1) {
                ReportPolicy.ReportStrategy reportStrategy2 = this.f3801a;
                return reportStrategy2 instanceof ReportPolicy.ReportAtLaunch ? reportStrategy2 : new ReportPolicy.ReportAtLaunch();
            } else if (i == 4) {
                ReportPolicy.ReportStrategy reportStrategy3 = this.f3801a;
                return reportStrategy3 instanceof ReportPolicy.ReportDaily ? reportStrategy3 : new ReportPolicy.ReportDaily(StatTracer.getInstance(CoreProtocolImpl.f3756a));
            } else if (i == 5) {
                ReportPolicy.ReportStrategy reportStrategy4 = this.f3801a;
                return reportStrategy4 instanceof ReportPolicy.ReportWifiOnly ? reportStrategy4 : new ReportPolicy.ReportWifiOnly(CoreProtocolImpl.f3756a);
            } else if (i == 6) {
                ReportPolicy.ReportStrategy reportStrategy5 = this.f3801a;
                if (!(reportStrategy5 instanceof ReportPolicy.ReportByInterval)) {
                    return new ReportPolicy.ReportByInterval(StatTracer.getInstance(CoreProtocolImpl.f3756a), i2);
                }
                ((ReportPolicy.ReportByInterval) reportStrategy5).setReportInterval(i2);
                return reportStrategy5;
            } else if (i == 8) {
                ReportPolicy.ReportStrategy reportStrategy6 = this.f3801a;
                return reportStrategy6 instanceof ReportPolicy.SmartPolicy ? reportStrategy6 : new ReportPolicy.SmartPolicy(StatTracer.getInstance(CoreProtocolImpl.f3756a));
            } else if (i != 11) {
                ReportPolicy.ReportStrategy reportStrategy7 = this.f3801a;
                return reportStrategy7 instanceof ReportPolicy.ReportAtLaunch ? reportStrategy7 : new ReportPolicy.ReportAtLaunch();
            } else {
                ReportPolicy.ReportStrategy reportStrategy8 = this.f3801a;
                if (reportStrategy8 instanceof ReportPolicy.ReportQuasiRealtime) {
                    ((ReportPolicy.ReportQuasiRealtime) reportStrategy8).setReportInterval(i2);
                    return reportStrategy8;
                }
                ReportPolicy.ReportQuasiRealtime reportQuasiRealtime = new ReportPolicy.ReportQuasiRealtime();
                reportQuasiRealtime.setReportInterval(i2);
                return reportQuasiRealtime;
            }
        }
    }

    /* renamed from: c */
    private boolean m11158c(boolean z) {
        if (m11135r()) {
            return true;
        }
        if (this.f3765b == null) {
            this.f3765b = new C0637c();
        }
        this.f3765b.m11133a();
        ReportPolicy.ReportStrategy c = this.f3765b.m11128c();
        StringBuilder T = outline.m3646T("Report policy : ");
        T.append(c.getClass().getSimpleName());
        MLog.m10370d(T.toString());
        boolean shouldSendMessage = c.shouldSendMessage(z);
        if (shouldSendMessage) {
            if (((c instanceof ReportPolicy.ReportByInterval) || (c instanceof ReportPolicy.DebugPolicy) || (c instanceof ReportPolicy.ReportQuasiRealtime)) && m11138o()) {
                m11157d();
            }
            if ((c instanceof ReportPolicy.DefconPolicy) && m11138o()) {
                m11157d();
            }
        }
        return shouldSendMessage;
    }

    /* renamed from: a */
    public void m11178a() {
        if (f3756a != null) {
            synchronized (this.f3778w) {
                if (this.f3776u) {
                    UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> network is now available, rebuild instant session data packet.");
                    Context context = f3756a;
                    UMWorkDispatch.sendEvent(context, C0635a.f3790l, CoreProtocol.getInstance(context), null);
                }
            }
            synchronized (this.f3778w) {
                if (this.f3777v) {
                    Context context2 = f3756a;
                    UMWorkDispatch.sendEvent(context2, C0635a.f3791m, CoreProtocol.getInstance(context2), null);
                }
            }
        }
    }

    /* compiled from: CoreProtocolImpl.java */
    /* renamed from: com.umeng.analytics.pro.k$d */
    /* loaded from: classes.dex */
    public static class C0638d {

        /* renamed from: a */
        private Map<String, Object> f3807a;

        /* renamed from: b */
        private String f3808b;

        /* renamed from: c */
        private String f3809c;

        /* renamed from: d */
        private long f3810d;

        private C0638d() {
            this.f3807a = null;
            this.f3808b = null;
            this.f3809c = null;
            this.f3810d = 0L;
        }

        /* renamed from: a */
        public Map<String, Object> m11127a() {
            return this.f3807a;
        }

        /* renamed from: b */
        public String m11126b() {
            return this.f3809c;
        }

        /* renamed from: c */
        public String m11125c() {
            return this.f3808b;
        }

        /* renamed from: d */
        public long m11124d() {
            return this.f3810d;
        }

        public C0638d(String str, Map<String, Object> map, String str2, long j) {
            this.f3807a = null;
            this.f3808b = null;
            this.f3809c = null;
            this.f3810d = 0L;
            this.f3807a = map;
            this.f3808b = str;
            this.f3810d = j;
            this.f3809c = str2;
        }
    }

    /* renamed from: f */
    private void m11149f(Object obj) {
        try {
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject != null && jSONObject.length() > 0) {
                long j = jSONObject.getLong("ts");
                m11166b(f3756a);
                m11157d();
                String[] a = InternalConfig.m11252a(f3756a);
                if (a != null && !TextUtils.isEmpty(a[0]) && !TextUtils.isEmpty(a[1])) {
                    SessionTracker.m11094a().m11092a(f3756a, j);
                    String c = SessionIdManager.m11068a().m11058c(f3756a);
                    UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> onProfileSignIn: force generate new session: session id = " + c);
                    boolean b = SessionTracker.m11094a().m11085b(f3756a, j);
                    InternalConfig.m11250b(f3756a);
                    SessionTracker.m11094a().m11091a(f3756a, j, true);
                    if (b) {
                        SessionTracker.m11094a().m11081c(f3756a, j);
                    }
                }
            }
        } catch (Throwable th) {
            if (MLog.DEBUG) {
                MLog.m10362e(" Excepthon  in  onProfileSignOff", th);
            }
        }
    }

    /* renamed from: d */
    private void m11155d(JSONObject jSONObject) {
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        try {
            if (jSONObject.getJSONObject("header").has(UContent.f3524ay)) {
                if (jSONObject.has("content")) {
                    jSONObject = jSONObject.getJSONObject("content");
                }
                if (jSONObject.has("analytics")) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("analytics");
                    if (jSONObject2.has(UContent.f3538n) && (optJSONObject2 = jSONObject2.getJSONArray(UContent.f3538n).optJSONObject(0)) != null) {
                        String optString = optJSONObject2.optString("id");
                        if (!TextUtils.isEmpty(optString)) {
                            UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> removeAllInstantData: really delete instant session data");
                            UMStoreManager.m11220a(f3756a).m11207b(optString);
                        }
                    }
                }
                UMStoreManager.m11220a(f3756a).m11208b();
                UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> removeAllInstantData: send INSTANT_SESSION_START_CONTINUE event because OVERSIZE.");
                Context context = f3756a;
                UMWorkDispatch.sendEvent(context, C0635a.f3790l, CoreProtocol.getInstance(context), null);
                return;
            }
            if (jSONObject.has("content")) {
                jSONObject = jSONObject.getJSONObject("content");
            }
            if (jSONObject.has("analytics") && (optJSONObject = jSONObject.optJSONObject("analytics")) != null && optJSONObject.length() > 0 && optJSONObject.has(UContent.f3538n)) {
                UMStoreManager.m11220a(f3756a).m11209a(true, false);
            }
            UMStoreManager.m11220a(f3756a).m11208b();
        } catch (Exception unused) {
        }
    }

    /* renamed from: h */
    private void m11145h(Object obj) {
        try {
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject != null && jSONObject.length() > 0 && jSONObject.has("__ii")) {
                String optString = jSONObject.optString("__ii");
                jSONObject.remove("__ii");
                if (!TextUtils.isEmpty(optString)) {
                    UMStoreManager.m11220a(f3756a).m11218a(optString, obj.toString(), 2);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: e */
    private void m11151e(JSONObject jSONObject) {
        JSONObject optJSONObject;
        try {
            if (jSONObject.getJSONObject("header").has(UContent.f3524ay)) {
                if (jSONObject.has("content")) {
                    jSONObject = jSONObject.getJSONObject("content");
                }
                if (!jSONObject.has("analytics")) {
                    return;
                }
                if (jSONObject.getJSONObject("analytics").has(UContent.f3538n)) {
                    UMStoreManager.m11220a(f3756a).m11192i();
                    UMStoreManager.m11220a(f3756a).m11193h();
                    UMStoreManager.m11220a(f3756a).m11202b(true, false);
                    UMStoreManager.m11220a(f3756a).m11221a();
                    return;
                }
                UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> Error, Should not go to this branch.");
                return;
            }
            if (jSONObject.has("content")) {
                jSONObject = jSONObject.getJSONObject("content");
            }
            if (jSONObject.has("analytics") && (optJSONObject = jSONObject.optJSONObject("analytics")) != null && optJSONObject.length() > 0) {
                if (optJSONObject.has(UContent.f3538n)) {
                    UMStoreManager.m11220a(f3756a).m11202b(true, false);
                }
                if (optJSONObject.has(UContent.f3485R) || optJSONObject.has(UContent.f3486S)) {
                    UMStoreManager.m11220a(f3756a).m11193h();
                }
                if (optJSONObject.has("error")) {
                    UMStoreManager.m11220a(f3756a).m11192i();
                }
            }
            UMStoreManager.m11220a(f3756a).m11221a();
        } catch (Exception unused) {
        }
    }

    /* renamed from: c */
    private void m11159c(JSONObject jSONObject) {
        String str;
        JSONObject jSONObject2;
        if (jSONObject != null) {
            try {
                if (jSONObject.length() > 0) {
                    JSONObject jSONObject3 = new JSONObject();
                    if (jSONObject.has("analytics")) {
                        JSONObject jSONObject4 = jSONObject.getJSONObject("analytics");
                        if (jSONObject4.has(UContent.f3485R)) {
                            str = "version_code";
                            jSONObject3.put(UContent.f3485R, jSONObject4.getJSONArray(UContent.f3485R));
                        } else {
                            str = "version_code";
                        }
                        if (jSONObject4.has(UContent.f3486S)) {
                            jSONObject3.put(UContent.f3486S, jSONObject4.getJSONArray(UContent.f3486S));
                        }
                        if (jSONObject4.has("error")) {
                            jSONObject3.put("error", jSONObject4.getJSONArray("error"));
                        }
                        if (jSONObject4.has(UContent.f3538n)) {
                            JSONArray jSONArray = jSONObject4.getJSONArray(UContent.f3538n);
                            JSONArray jSONArray2 = new JSONArray();
                            for (int i = 0; i < jSONArray.length(); i++) {
                                JSONObject jSONObject5 = jSONArray.getJSONObject(i);
                                if (jSONObject5 != null && jSONObject5.length() > 0) {
                                    if (jSONObject5.has(UContent.f3544t)) {
                                        jSONObject5.remove(UContent.f3544t);
                                    }
                                    jSONArray2.put(jSONObject5);
                                }
                            }
                            jSONObject3.put(UContent.f3538n, jSONArray2);
                        }
                        if (jSONObject4.has(UContent.f3475H)) {
                            jSONObject3.put(UContent.f3475H, jSONObject4.getJSONObject(UContent.f3475H));
                        }
                        if (jSONObject4.has(UContent.f3478K)) {
                            jSONObject3.put(UContent.f3478K, jSONObject4.getJSONObject(UContent.f3478K));
                        }
                    } else {
                        str = "version_code";
                    }
                    if (jSONObject.has("dplus")) {
                        jSONObject3.put("dplus", jSONObject.getJSONObject("dplus"));
                    }
                    if (jSONObject.has("header") && jSONObject.has("header") && (jSONObject2 = jSONObject.getJSONObject("header")) != null && jSONObject2.length() > 0) {
                        if (jSONObject2.has("sdk_version")) {
                            jSONObject3.put("sdk_version", jSONObject2.getString("sdk_version"));
                        }
                        if (jSONObject2.has("device_id")) {
                            jSONObject3.put("device_id", jSONObject2.getString("device_id"));
                        }
                        if (jSONObject2.has("device_model")) {
                            jSONObject3.put("device_model", jSONObject2.getString("device_model"));
                        }
                        String str2 = str;
                        if (jSONObject2.has(str2)) {
                            jSONObject3.put("version", jSONObject2.getInt(str2));
                        }
                        if (jSONObject2.has("appkey")) {
                            jSONObject3.put("appkey", jSONObject2.getString("appkey"));
                        }
                        if (jSONObject2.has("channel")) {
                            jSONObject3.put("channel", jSONObject2.getString("channel"));
                        }
                    }
                    if (jSONObject3.length() > 0) {
                        MLog.m10370d("constructMessage:" + jSONObject3.toString());
                        UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "constructMessage: " + jSONObject3.toString());
                    }
                }
            } catch (Throwable th) {
                MLog.m10360e(th);
            }
        }
    }

    /* renamed from: a */
    public void m11173a(Object obj, int i) {
        try {
            switch (i) {
                case C0635a.f3779a /* 4097 */:
                    if (UMGlobalContext.getInstance().isMainProcess(f3756a)) {
                        if (obj != null) {
                            m11152e(obj);
                        }
                        if (!f3764t.equals(((JSONObject) obj).optString("__i"))) {
                            m11169a(false);
                            return;
                        }
                        return;
                    }
                    UMProcessDBHelper.getInstance(f3756a).insertEventsInSubProcess(UMFrUtils.getSubProcessName(f3756a), new JSONArray().put(obj));
                    return;
                case C0635a.f3780b /* 4098 */:
                    if (obj != null) {
                        m11152e(obj);
                    }
                    if (!f3764t.equals(((JSONObject) obj).optString("__i"))) {
                        m11169a(false);
                        return;
                    }
                    return;
                case C0635a.f3781c /* 4099 */:
                    ViewPageTracker.m11077a(f3756a);
                    return;
                case C0635a.f3782d /* 4100 */:
                    AutoViewPageTracker.m11185a(f3756a);
                    return;
                case C0635a.f3783e /* 4101 */:
                    UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> PROFILE_SIGNIN");
                    m11172a((Object) null, true);
                    m11147g(obj);
                    return;
                case C0635a.f3784f /* 4102 */:
                    UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> PROFILE_SIGNOFF");
                    m11172a((Object) null, true);
                    m11149f(obj);
                    return;
                case C0635a.f3785g /* 4103 */:
                    UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> START_SESSION");
                    SessionTracker.m11094a().m11090a(f3756a, obj);
                    synchronized (this.f3778w) {
                        this.f3777v = true;
                    }
                    return;
                case C0635a.f3786h /* 4104 */:
                    SessionTracker.m11094a().m11080c(f3756a, obj);
                    return;
                case C0635a.f3787i /* 4105 */:
                    m11157d();
                    return;
                case C0635a.f3788j /* 4106 */:
                    m11145h(obj);
                    return;
                default:
                    switch (i) {
                        case C0635a.f3789k /* 4352 */:
                            UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> INSTANT_SESSION_START");
                            SessionTracker.m11094a().m11084b(f3756a, obj);
                            synchronized (this.f3778w) {
                                this.f3776u = true;
                            }
                            return;
                        case C0635a.f3790l /* 4353 */:
                            m11172a(obj, true);
                            return;
                        case C0635a.f3791m /* 4354 */:
                            m11161c();
                            return;
                        default:
                            switch (i) {
                                case C0635a.f3794p /* 8195 */:
                                    InternalAgent.m11307a().m11291a(obj);
                                    return;
                                case C0635a.f3795q /* 8196 */:
                                    InternalAgent.m11307a().m11256m();
                                    return;
                                case C0635a.f3796r /* 8197 */:
                                    InternalAgent.m11307a().m11258k();
                                    return;
                                default:
                                    switch (i) {
                                        case C0635a.f3797s /* 8199 */:
                                        case C0635a.f3798t /* 8200 */:
                                            InternalAgent.m11307a().m11281b(obj);
                                            return;
                                        case C0635a.f3799u /* 8201 */:
                                            InternalAgent.m11307a().m11281b((Object) null);
                                            return;
                                        default:
                                            return;
                                    }
                            }
                    }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    private JSONObject m11163b(JSONObject jSONObject, long j) {
        try {
            if (DataSpliter.m11119a(jSONObject) <= j) {
                return jSONObject;
            }
            jSONObject = null;
            UMStoreManager.m11220a(f3756a).m11209a(true, false);
            UMStoreManager.m11220a(f3756a).m11208b();
            UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> Instant session packet overload !!! ");
            return null;
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    /* renamed from: b */
    private void m11164b(JSONObject jSONObject) {
        try {
            if (!UMStoreManager.m11220a(f3756a).m11196e()) {
                JSONObject g = UMStoreManager.m11220a(f3756a).m11194g();
                if (g != null) {
                    String optString = g.optString("__av");
                    String optString2 = g.optString("__vc");
                    if (TextUtils.isEmpty(optString)) {
                        jSONObject.put("app_version", UMUtils.getAppVersionName(f3756a));
                    } else {
                        jSONObject.put("app_version", optString);
                    }
                    if (TextUtils.isEmpty(optString2)) {
                        jSONObject.put("version_code", UMUtils.getAppVersionCode(f3756a));
                    } else {
                        jSONObject.put("version_code", optString2);
                    }
                }
            } else {
                jSONObject.put("app_version", UMUtils.getAppVersionName(f3756a));
                jSONObject.put("version_code", UMUtils.getAppVersionCode(f3756a));
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: d */
    public void m11156d(Object obj) {
        m11136q();
        m11141l();
        m11140m();
        m11169a(true);
    }

    /* renamed from: d */
    private boolean m11154d(boolean z) {
        if (this.f3765b == null) {
            this.f3765b = new C0637c();
        }
        ReportPolicy.ReportStrategy c = this.f3765b.m11128c();
        if (!(c instanceof ReportPolicy.DefconPolicy)) {
            return true;
        }
        if (z) {
            return ((ReportPolicy.DefconPolicy) c).shouldSendMessageByInstant();
        }
        return c.shouldSendMessage(false);
    }

    /* renamed from: e */
    public void m11153e() {
        if (m11154d(false)) {
            m11144i();
        }
    }

    /* renamed from: b */
    public JSONObject m11162b(boolean z) {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        JSONObject jSONObject = null;
        try {
            jSONObject = UMStoreManager.m11220a(f3756a).m11211a(z);
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            } else {
                try {
                    if (jSONObject.has(UContent.f3538n)) {
                        JSONArray jSONArray3 = jSONObject.getJSONArray(UContent.f3538n);
                        JSONArray jSONArray4 = new JSONArray();
                        int i = 0;
                        while (i < jSONArray3.length()) {
                            JSONObject jSONObject2 = (JSONObject) jSONArray3.get(i);
                            JSONArray optJSONArray = jSONObject2.optJSONArray(UContent.f3543s);
                            JSONArray optJSONArray2 = jSONObject2.optJSONArray(UContent.f3544t);
                            if (optJSONArray == null && optJSONArray2 != null) {
                                jSONObject2.put(UContent.f3543s, optJSONArray2);
                                jSONObject2.remove(UContent.f3544t);
                            }
                            if (!(optJSONArray == null || optJSONArray2 == null)) {
                                ArrayList arrayList = new ArrayList();
                                for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                                    arrayList.add((JSONObject) optJSONArray.get(i2));
                                }
                                for (int i3 = 0; i3 < optJSONArray2.length(); i3++) {
                                    arrayList.add((JSONObject) optJSONArray2.get(i3));
                                }
                                JSONArraySortUtil jSONArraySortUtil = new JSONArraySortUtil();
                                jSONArraySortUtil.setCompareKey(UContent.f3547w);
                                Collections.sort(arrayList, jSONArraySortUtil);
                                JSONArray jSONArray5 = new JSONArray();
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    jSONArray5.put((JSONObject) it.next());
                                }
                                jSONObject2.put(UContent.f3543s, jSONArray5);
                                jSONObject2.remove(UContent.f3544t);
                            }
                            if (jSONObject2.has(UContent.f3543s)) {
                                JSONArray optJSONArray3 = jSONObject2.optJSONArray(UContent.f3543s);
                                int i4 = 0;
                                while (i4 < optJSONArray3.length()) {
                                    JSONObject jSONObject3 = optJSONArray3.getJSONObject(i4);
                                    if (jSONObject3.has(UContent.f3547w)) {
                                        jSONArray2 = jSONArray3;
                                        jSONObject3.put("ts", jSONObject3.getLong(UContent.f3547w));
                                        jSONObject3.remove(UContent.f3547w);
                                    } else {
                                        jSONArray2 = jSONArray3;
                                    }
                                    i4++;
                                    jSONArray3 = jSONArray2;
                                }
                                jSONArray = jSONArray3;
                                jSONObject2.put(UContent.f3543s, optJSONArray3);
                                jSONObject2.put(UContent.f3549y, optJSONArray3.length());
                            } else {
                                jSONArray = jSONArray3;
                                jSONObject2.put(UContent.f3549y, 0);
                            }
                            jSONArray4.put(jSONObject2);
                            i++;
                            jSONArray3 = jSONArray;
                        }
                        jSONObject.put(UContent.f3538n, jSONArray4);
                    }
                } catch (Exception e) {
                    MLog.m10364e("merge pages error");
                    e.printStackTrace();
                }
            }
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f3756a);
            if (sharedPreferences != null) {
                String string = sharedPreferences.getString("userlevel", "");
                if (!TextUtils.isEmpty(string)) {
                    jSONObject.put("userlevel", string);
                }
            }
            String[] a = InternalConfig.m11252a(f3756a);
            if (a != null && !TextUtils.isEmpty(a[0]) && !TextUtils.isEmpty(a[1])) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put(UContent.f3479L, a[0]);
                jSONObject4.put(UContent.f3480M, a[1]);
                if (jSONObject4.length() > 0) {
                    jSONObject.put(UContent.f3478K, jSONObject4);
                }
            }
            if (ABTest.getService(f3756a).isInTest()) {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put(ABTest.getService(f3756a).getTestName(), ABTest.getService(f3756a).getGroupInfo());
                jSONObject.put(UContent.f3477J, jSONObject5);
            }
            DefconProcesser.m11118a().m11116a(jSONObject, f3756a);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* renamed from: a */
    public void m11169a(boolean z) {
        if (!m11158c(z)) {
            return;
        }
        if (this.f3765b.m11128c() instanceof ReportPolicy.ReportQuasiRealtime) {
            if (z) {
                if (UMEnvelopeBuild.isOnline(f3756a)) {
                    UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> send session start in policy ReportQuasiRealtime.");
                    m11144i();
                }
            } else if (UMEnvelopeBuild.isReadyBuild(f3756a, UMLogDataProtocol.UMBusinessType.U_APP)) {
                UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> send normal data in policy ReportQuasiRealtime.");
                m11144i();
            }
        } else if (UMEnvelopeBuild.isReadyBuild(f3756a, UMLogDataProtocol.UMBusinessType.U_APP)) {
            m11144i();
        }
    }

    /* renamed from: c */
    public void m11160c(Object obj) {
        m11166b(f3756a);
        m11157d();
        if (m11154d(false)) {
            m11144i();
        }
    }

    /* renamed from: a */
    public JSONObject m11177a(long j) {
        if (TextUtils.isEmpty(SessionIdManager.m11068a().m11057d(f3756a))) {
            return null;
        }
        JSONObject b = m11162b(false);
        int a = DefconProcesser.m11118a().m11117a(f3756a);
        if (b.length() <= 0) {
            if (a != 3) {
                return null;
            }
        } else if (b.length() == 1) {
            if (b.optJSONObject(UContent.f3478K) != null && a != 3) {
                return null;
            }
            if (!TextUtils.isEmpty(b.optString("userlevel")) && a != 3) {
                return null;
            }
        } else if (b.length() == 2 && b.optJSONObject(UContent.f3478K) != null && !TextUtils.isEmpty(b.optString("userlevel")) && a != 3) {
            return null;
        }
        JSONObject k = m11142k();
        if (k != null) {
            m11164b(k);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (a == 3) {
                jSONObject2.put("analytics", new JSONObject());
            } else if (b.length() > 0) {
                jSONObject2.put("analytics", b);
            }
            if (k != null && k.length() > 0) {
                jSONObject.put("header", k);
            }
            if (jSONObject2.length() > 0) {
                jSONObject.put("content", jSONObject2);
            }
            return m11170a(jSONObject, j);
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    /* renamed from: a */
    private void m11171a(JSONObject jSONObject) {
        JSONObject f;
        if (!UMStoreManager.m11220a(UMGlobalContext.getAppContext(f3756a)).m11201c() && (f = UMStoreManager.m11220a(UMGlobalContext.getAppContext(f3756a)).m11195f()) != null) {
            String optString = f.optString("__av");
            String optString2 = f.optString("__vc");
            try {
                if (TextUtils.isEmpty(optString)) {
                    jSONObject.put("app_version", UMUtils.getAppVersionName(f3756a));
                } else {
                    jSONObject.put("app_version", optString);
                }
                if (TextUtils.isEmpty(optString2)) {
                    jSONObject.put("version_code", UMUtils.getAppVersionCode(f3756a));
                } else {
                    jSONObject.put("version_code", optString2);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: b */
    public void m11165b(Object obj) {
        if (obj != null) {
            try {
                JSONObject jSONObject = (JSONObject) obj;
                if (jSONObject.length() > 0) {
                    if (!jSONObject.has("exception")) {
                        m11155d(jSONObject);
                    } else if (101 != jSONObject.getInt("exception")) {
                        m11155d(jSONObject);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    private JSONObject m11170a(JSONObject jSONObject, long j) {
        try {
            if (DataSpliter.m11119a(jSONObject) <= j) {
                return jSONObject;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("header");
            jSONObject2.put(UContent.f3524ay, DataSpliter.m11119a(jSONObject));
            jSONObject.put("header", jSONObject2);
            return DataSpliter.m11121a(f3756a, j, jSONObject);
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    /* renamed from: b */
    public void m11166b(Context context) {
        try {
            UMStoreManager.m11220a(context).m11198d();
            m11137p();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private boolean m11176a(long j, int i) {
        if (j == 0) {
            return true;
        }
        if (System.currentTimeMillis() - j <= 28800000) {
            return i < 5000;
        }
        m11139n();
        return true;
    }

    /* renamed from: a */
    public void m11174a(Object obj) {
        if (obj != null) {
            try {
                JSONObject jSONObject = (JSONObject) obj;
                if (jSONObject.length() > 0) {
                    if (!jSONObject.has("exception")) {
                        m11151e(jSONObject);
                    } else if (101 != jSONObject.getInt("exception")) {
                        m11151e(jSONObject);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public void m11172a(Object obj, boolean z) {
        if (z) {
            if (m11154d(true)) {
                m11146h();
            }
        } else if (UMEnvelopeBuild.isOnline(f3756a) && m11154d(true)) {
            m11146h();
        }
    }
}
