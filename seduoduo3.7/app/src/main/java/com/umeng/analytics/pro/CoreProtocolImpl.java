package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.lody.virtual.server.p371pm.VUserManagerService;
import com.tencent.smtt.sdk.TbsReaderView;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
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
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.umeng.analytics.pro.k */
/* loaded from: classes2.dex */
public class CoreProtocolImpl {

    /* renamed from: a */
    public static Context f34205a;

    /* renamed from: b */
    public C4972c f34206b;

    /* renamed from: c */
    public SharedPreferences f34207c;

    /* renamed from: d */
    public String f34208d;

    /* renamed from: e */
    public String f34209e;

    /* renamed from: f */
    public int f34210f;

    /* renamed from: g */
    public JSONArray f34211g;

    /* renamed from: h */
    public final int f34212h;

    /* renamed from: i */
    public int f34213i;

    /* renamed from: j */
    public int f34214j;

    /* renamed from: k */
    public long f34215k;

    /* renamed from: l */
    public final long f34216l;

    /* renamed from: m */
    public boolean f34217m;

    /* renamed from: n */
    public boolean f34218n;

    /* renamed from: o */
    public Object f34219o;

    /* compiled from: CoreProtocolImpl.java */
    /* renamed from: com.umeng.analytics.pro.k$a */
    /* loaded from: classes2.dex */
    public static class C4970a {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CoreProtocolImpl.java */
    /* renamed from: com.umeng.analytics.pro.k$b */
    /* loaded from: classes2.dex */
    public static class C4971b {

        /* renamed from: a */
        public static final CoreProtocolImpl f34220a = new CoreProtocolImpl();
    }

    /* compiled from: CoreProtocolImpl.java */
    /* renamed from: com.umeng.analytics.pro.k$d */
    /* loaded from: classes2.dex */
    public static class C4973d {

        /* renamed from: a */
        public Map<String, Object> f34227a = null;

        /* renamed from: b */
        public String f34228b = null;

        /* renamed from: c */
        public String f34229c = null;

        /* renamed from: d */
        public long f34230d = 0;
    }

    /* renamed from: a */
    public static CoreProtocolImpl m7294a(Context context) {
        if (f34205a == null && context != null) {
            f34205a = context.getApplicationContext();
        }
        return C4971b.f34220a;
    }

    /* renamed from: b */
    public JSONObject m7286b(long j) {
        if (TextUtils.isEmpty(SessionIdManager.m7204a().m7196d(UMGlobalContext.m6796a(f34205a)))) {
            return null;
        }
        JSONObject b = UMStoreManager.m7337a(UMGlobalContext.m6796a(f34205a)).m7321b(false);
        String[] a = InternalConfig.m7367a(f34205a);
        if (a != null && !TextUtils.isEmpty(a[0]) && !TextUtils.isEmpty(a[1])) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("provider", a[0]);
                jSONObject.put("puid", a[1]);
                if (jSONObject.length() > 0) {
                    b.put("active_user", jSONObject);
                }
            } catch (Throwable unused) {
            }
        }
        int a2 = DefconProcesser.m7242a().m7241a(f34205a);
        if (b.length() == 1 && b.optJSONObject("active_user") != null && a2 != 3) {
            return null;
        }
        DefconProcesser.m7242a().m7237b(b, f34205a);
        if (b.length() <= 0 && a2 != 3) {
            return null;
        }
        JSONObject i = m7263i();
        if (i != null) {
            m7290a(i);
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            if (a2 == 3) {
                jSONObject3.put("analytics", new JSONObject());
            } else if (b != null && b.length() > 0) {
                jSONObject3.put("analytics", b);
            }
            if (i != null && i.length() > 0) {
                jSONObject2.put(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER, i);
            }
            if (jSONObject3.length() > 0) {
                jSONObject2.put("content", jSONObject3);
            }
            return m7282b(jSONObject2, j);
        } catch (Throwable unused2) {
            return jSONObject2;
        }
    }

    /* renamed from: b */
    public void m7287b() {
    }

    /* renamed from: c */
    public void m7280c() {
        m7285b(f34205a);
        m7276d();
        m7288a(true);
    }

    /* renamed from: d */
    public void m7276d() {
        try {
            if (this.f34211g.length() > 0) {
                UMStoreManager.m7337a(f34205a).m7331a(this.f34211g);
                this.f34211g = new JSONArray();
            }
            PreferenceWrapper.m6519a(f34205a).edit().putLong("thtstart", this.f34215k).putInt("gkvc", this.f34213i).putInt("ekvc", this.f34214j).commit();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: e */
    public final void m7271e(Object obj) {
        try {
            JSONObject jSONObject = (JSONObject) obj;
            if (2050 == jSONObject.getInt("__t")) {
                if (m7295a(this.f34215k, this.f34213i)) {
                    this.f34213i++;
                } else {
                    return;
                }
            } else if (2049 == jSONObject.getInt("__t")) {
                if (m7295a(this.f34215k, this.f34214j)) {
                    this.f34214j++;
                } else {
                    return;
                }
            }
            if (this.f34211g.length() >= this.f34210f) {
                UMStoreManager.m7337a(f34205a).m7331a(this.f34211g);
                this.f34211g = new JSONArray();
            }
            if (this.f34215k == 0) {
                this.f34215k = System.currentTimeMillis();
            }
            this.f34211g.put(jSONObject);
        } catch (Throwable th) {
            MLog.m6628a(th);
        }
    }

    /* renamed from: g */
    public final void m7267g() {
        JSONObject b = m7286b(UMEnvelopeBuild.m7096d(f34205a));
        if (b != null && b.length() >= 1) {
            JSONObject jSONObject = (JSONObject) b.opt(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER);
            JSONObject jSONObject2 = (JSONObject) b.opt("content");
            if (f34205a != null && jSONObject != null && jSONObject2 != null) {
                UMRTLog.m7104c("MobclickRT", "--->>> constructInstantMessage: request build envelope.");
                JSONObject a = UMEnvelopeBuild.m7099a(f34205a, jSONObject, jSONObject2);
                if (a != null) {
                    try {
                        if (a.has("exception")) {
                            UMRTLog.m7104c("MobclickRT", "Build envelope error code: " + a.getInt("exception"));
                        }
                    } catch (Throwable unused) {
                    }
                    m7284b((Object) a);
                }
            }
        }
    }

    /* renamed from: h */
    public final void m7265h() {
        JSONObject a;
        JSONObject a2 = m7296a(UMEnvelopeBuild.m7096d(f34205a));
        if (a2 != null && a2.length() >= 1) {
            JSONObject jSONObject = (JSONObject) a2.opt(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER);
            JSONObject jSONObject2 = (JSONObject) a2.opt("content");
            Context context = f34205a;
            if (context != null && jSONObject != null && jSONObject2 != null && (a = UMEnvelopeBuild.m7099a(context, jSONObject, jSONObject2)) != null) {
                try {
                    if (a.has("exception")) {
                        UMRTLog.m7104c("MobclickRT", "Build envelope error code: " + a.getInt("exception"));
                    }
                } catch (Throwable unused) {
                }
                m7278c(a);
                m7293a((Object) a);
            }
        }
    }

    /* renamed from: i */
    public final JSONObject m7263i() {
        JSONObject j = m7262j();
        if (j != null) {
            try {
                j.put("st", "1");
            } catch (Throwable unused) {
            }
        }
        return j;
    }

    /* renamed from: j */
    public final JSONObject m7262j() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!(AnalyticsConfig.f34016b == null || AnalyticsConfig.f34017c == null)) {
                jSONObject.put("wrapper_version", AnalyticsConfig.f34017c);
                jSONObject.put("wrapper_type", AnalyticsConfig.f34016b);
            }
            jSONObject.put("vertical_type", AnalyticsConfig.m7388b(f34205a));
            jSONObject.put("sdk_version", "8.1.3");
            String a = HelperUtils.m6639a(AnalyticsConfig.m7389a(f34205a));
            if (!TextUtils.isEmpty(a)) {
                jSONObject.put("secret", a);
            }
            String a2 = UMEnvelopeBuild.m7100a(f34205a, "pr_ve", (String) null);
            SharedPreferences a3 = PreferenceWrapper.m6519a(f34205a);
            String a4 = UMEnvelopeBuild.m7100a(f34205a, "ekv_bl_ver", "");
            if (!TextUtils.isEmpty(a4)) {
                if (AnalyticsConfig.f34023i) {
                    jSONObject.put("$ekv_bl_ver", "");
                } else {
                    jSONObject.put("$ekv_bl_ver", a4);
                }
            }
            String a5 = UMEnvelopeBuild.m7100a(f34205a, "ekv_wl_ver", "");
            if (!TextUtils.isEmpty(a5)) {
                if (AnalyticsConfig.f34024j) {
                    jSONObject.put("$ekv_wl_ver", "");
                } else {
                    jSONObject.put("$ekv_wl_ver", a5);
                }
            }
            jSONObject.put("pro_ver", "1.0.0");
            if (m7255q()) {
                jSONObject.put("atm", "1");
                if (a3 != null) {
                    a3.edit().putLong("ana_is_f", 0L).commit();
                }
            }
            jSONObject.put("$pr_ve", m7261k());
            jSONObject.put("$ud_da", m7260l());
            if (a3 != null) {
                String string = a3.getString("vers_name", "");
                if (!TextUtils.isEmpty(string)) {
                    String format = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(System.currentTimeMillis()));
                    if (TextUtils.isEmpty(a2)) {
                        jSONObject.put("$pr_ve", a3.getString("vers_pre_version", "0"));
                        jSONObject.put("$ud_da", a3.getString("vers_date", format));
                    }
                    a3.edit().putString("pre_version", string).putString("cur_version", DeviceConfig.m6664g(f34205a)).putString("pre_date", format).remove("vers_name").remove("vers_code").remove("vers_date").remove("vers_pre_version").commit();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject;
    }

    /* renamed from: k */
    public final String m7261k() {
        String str;
        String str2 = null;
        try {
            str2 = UMEnvelopeBuild.m7100a(f34205a, "pr_ve", (String) null);
        } catch (Throwable unused) {
        }
        if (TextUtils.isEmpty(str2)) {
            if (!TextUtils.isEmpty(this.f34208d)) {
                return this.f34208d;
            }
            if (this.f34207c == null) {
                this.f34207c = PreferenceWrapper.m6519a(f34205a);
            }
            String string = this.f34207c.getString("pre_version", "");
            String g = DeviceConfig.m6664g(f34205a);
            if (TextUtils.isEmpty(string)) {
                this.f34207c.edit().putString("pre_version", "0").putString("cur_version", g).commit();
                str = "0";
            } else {
                str = this.f34207c.getString("cur_version", "");
                if (!g.equals(str)) {
                    this.f34207c.edit().putString("pre_version", str).putString("cur_version", g).commit();
                } else {
                    str = string;
                }
            }
            this.f34208d = str;
            return str;
        }
        str = str2;
        this.f34208d = str;
        return str;
    }

    /* renamed from: l */
    public final String m7260l() {
        String str;
        String str2 = null;
        try {
            str2 = UMEnvelopeBuild.m7100a(f34205a, "ud_da", (String) null);
        } catch (Throwable unused) {
        }
        if (TextUtils.isEmpty(str2)) {
            if (!TextUtils.isEmpty(this.f34209e)) {
                return this.f34209e;
            }
            if (this.f34207c == null) {
                this.f34207c = PreferenceWrapper.m6519a(f34205a);
            }
            str = this.f34207c.getString("pre_date", "");
            if (TextUtils.isEmpty(str)) {
                str = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(System.currentTimeMillis()));
                this.f34207c.edit().putString("pre_date", str).commit();
            } else {
                String format = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(System.currentTimeMillis()));
                if (!str.equals(format)) {
                    this.f34207c.edit().putString("pre_date", format).commit();
                    str = format;
                }
            }
            this.f34209e = str;
            return str;
        }
        str = str2;
        this.f34209e = str;
        return str;
    }

    /* renamed from: m */
    public final void m7259m() {
        try {
            this.f34213i = 0;
            this.f34214j = 0;
            this.f34215k = System.currentTimeMillis();
            PreferenceWrapper.m6519a(f34205a).edit().putLong("dstk_last_time", System.currentTimeMillis()).putInt("dstk_cnt", 0).commit();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: n */
    public final boolean m7258n() {
        try {
            if (!TextUtils.isEmpty(SessionTracker.m7229a().m7222b())) {
                m7285b(f34205a);
            }
            if (this.f34211g.length() <= 0) {
                return false;
            }
            for (int i = 0; i < this.f34211g.length(); i++) {
                JSONObject optJSONObject = this.f34211g.optJSONObject(i);
                if (optJSONObject != null && optJSONObject.length() > 0) {
                    String optString = optJSONObject.optString("__i");
                    if (TextUtils.isEmpty(optString) || "-1".equals(optString)) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable unused) {
            return true;
        }
    }

    /* renamed from: o */
    public final void m7257o() {
        if (this.f34211g.length() > 0) {
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < this.f34211g.length(); i++) {
                try {
                    JSONObject jSONObject = this.f34211g.getJSONObject(i);
                    if (jSONObject == null || jSONObject.length() <= 0) {
                        jSONArray.put(jSONObject);
                    } else {
                        String optString = jSONObject.optString("__i");
                        if (TextUtils.isEmpty(optString) || "-1".equals(optString)) {
                            String b = SessionTracker.m7229a().m7222b();
                            if (TextUtils.isEmpty(b)) {
                                b = "-1";
                            }
                            jSONObject.put("__i", b);
                        }
                        jSONArray.put(jSONObject);
                    }
                } catch (Throwable unused) {
                }
            }
            this.f34211g = jSONArray;
        }
    }

    /* renamed from: p */
    public final void m7256p() {
        SharedPreferences a;
        try {
            if (m7255q() && f34205a != null && (a = PreferenceWrapper.m6519a(f34205a)) != null && a.getLong("first_activate_time", 0L) == 0) {
                a.edit().putLong("first_activate_time", System.currentTimeMillis()).commit();
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: q */
    public final boolean m7255q() {
        SharedPreferences a;
        try {
            if (f34205a == null || (a = PreferenceWrapper.m6519a(f34205a)) == null) {
                return false;
            }
            return a.getLong("ana_is_f", -1L) != 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    public CoreProtocolImpl() {
        this.f34206b = null;
        this.f34207c = null;
        this.f34208d = null;
        this.f34209e = null;
        this.f34210f = 10;
        this.f34211g = new JSONArray();
        this.f34212h = TbsReaderView.ReaderCallback.GET_BAR_ANIMATING;
        this.f34213i = 0;
        this.f34214j = 0;
        this.f34215k = 0L;
        this.f34216l = 28800000L;
        this.f34217m = false;
        this.f34218n = false;
        this.f34219o = new Object();
        try {
            SharedPreferences a = PreferenceWrapper.m6519a(f34205a);
            this.f34215k = a.getLong("thtstart", 0L);
            this.f34213i = a.getInt("gkvc", 0);
            this.f34214j = a.getInt("ekvc", 0);
            this.f34206b = new C4972c();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: f */
    public final void m7268f(Object obj) {
        try {
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject != null && jSONObject.length() > 0) {
                long j = jSONObject.getLong("ts");
                m7285b(f34205a);
                m7276d();
                String[] a = InternalConfig.m7367a(f34205a);
                if (a != null && !TextUtils.isEmpty(a[0]) && !TextUtils.isEmpty(a[1])) {
                    SessionTracker.m7229a().m7227a(f34205a, j);
                    String c = SessionIdManager.m7204a().m7197c(f34205a);
                    UMRTLog.m7104c("MobclickRT", "--->>> onProfileSignIn: force generate new session: session id = " + c);
                    boolean b = SessionTracker.m7229a().m7220b(f34205a, j);
                    InternalConfig.m7365b(f34205a);
                    SessionTracker.m7229a().m7226a(f34205a, j, true);
                    if (b) {
                        SessionTracker.m7229a().m7216c(f34205a, j);
                    }
                }
            }
        } catch (Throwable th) {
            if (MLog.f34760a) {
                MLog.m6630a(" Excepthon  in  onProfileSignOff", th);
            }
        }
    }

    /* compiled from: CoreProtocolImpl.java */
    /* renamed from: com.umeng.analytics.pro.k$c */
    /* loaded from: classes2.dex */
    public static class C4972c {

        /* renamed from: a */
        public ReportPolicy.ReportStrategy f34221a = null;

        /* renamed from: b */
        public int f34222b = -1;

        /* renamed from: c */
        public int f34223c = -1;

        /* renamed from: d */
        public int f34224d = -1;

        /* renamed from: e */
        public int f34225e = -1;

        /* renamed from: f */
        public ABTest f34226f;

        public C4972c() {
            this.f34226f = null;
            this.f34226f = ABTest.m6489a(CoreProtocolImpl.f34205a);
        }

        /* renamed from: a */
        public void m7253a() {
            try {
                int[] a = m7251a(-1, -1);
                this.f34222b = a[0];
                this.f34223c = a[1];
            } catch (Throwable unused) {
            }
        }

        /* renamed from: b */
        public void m7250b() {
            int i;
            ReportPolicy.ReportStrategy reportStrategy;
            Defcon a = Defcon.m6479a(CoreProtocolImpl.f34205a);
            if (a.m6478b()) {
                ReportPolicy.ReportStrategy reportStrategy2 = this.f34221a;
                if ((reportStrategy2 instanceof ReportPolicy.DefconPolicy) && reportStrategy2.mo6610a()) {
                    reportStrategy = this.f34221a;
                } else {
                    reportStrategy = new ReportPolicy.DefconPolicy(StatTracer.m6518a(CoreProtocolImpl.f34205a), a);
                }
                this.f34221a = reportStrategy;
            } else {
                boolean z = Integer.valueOf(UMEnvelopeBuild.m7100a(CoreProtocolImpl.f34205a, "integrated_test", "-1")).intValue() == 1;
                if (UMConfigure.m7137a() && z && !MLog.f34760a) {
                    UMLog.m7116a(UMLogAnalytics.f34114G, 3, "\\|", null, null);
                }
                if (MLog.f34760a && z) {
                    this.f34221a = new ReportPolicy.DebugPolicy(StatTracer.m6518a(CoreProtocolImpl.f34205a));
                } else if (!this.f34226f.m6482d() || !"RPT".equals(this.f34226f.m6486b())) {
                    int i2 = this.f34224d;
                    int i3 = this.f34225e;
                    int i4 = this.f34222b;
                    if (i4 != -1) {
                        i3 = this.f34223c;
                        i2 = i4;
                    }
                    this.f34221a = m7249b(i2, i3);
                } else {
                    if (this.f34226f.m6483c() == 6) {
                        if (Integer.valueOf(UMEnvelopeBuild.m7100a(CoreProtocolImpl.f34205a, "test_report_interval", "-1")).intValue() != -1) {
                            i = m7252a(90000);
                        } else {
                            i = this.f34223c;
                            if (i <= 0) {
                                i = this.f34225e;
                            }
                        }
                    } else {
                        i = 0;
                    }
                    this.f34221a = m7249b(this.f34226f.m6483c(), i);
                }
            }
            if (UMConfigure.m7137a()) {
                try {
                    if (this.f34221a instanceof ReportPolicy.ReportAtLaunch) {
                        UMLog.m7116a(UMLogAnalytics.f34110E, 3, "", null, null);
                    } else if (this.f34221a instanceof ReportPolicy.ReportByInterval) {
                        UMLog.m7116a(UMLogAnalytics.f34112F, 3, "", new String[]{"@"}, new String[]{String.valueOf(((ReportPolicy.ReportByInterval) this.f34221a).m6613b() / 1000)});
                    } else if (this.f34221a instanceof ReportPolicy.DebugPolicy) {
                        UMLog.m7116a(UMLogAnalytics.f34116H, 3, "", null, null);
                    } else if (this.f34221a instanceof ReportPolicy.ReportQuasiRealtime) {
                        String[] strArr = {String.valueOf(((ReportPolicy.ReportQuasiRealtime) this.f34221a).m6611b() / 1000)};
                        UMLog uMLog = UMConfigure.f34296b;
                        UMLog.m7116a(UMLogAnalytics.f34118I, 3, "", new String[]{"@"}, strArr);
                    } else {
                        boolean z2 = this.f34221a instanceof ReportPolicy.DefconPolicy;
                    }
                } catch (Throwable unused) {
                }
            }
        }

        /* renamed from: c */
        public ReportPolicy.ReportStrategy m7248c() {
            m7250b();
            return this.f34221a;
        }

        /* renamed from: a */
        public int[] m7251a(int i, int i2) {
            int intValue = Integer.valueOf(UMEnvelopeBuild.m7100a(CoreProtocolImpl.f34205a, "report_policy", "-1")).intValue();
            int intValue2 = Integer.valueOf(UMEnvelopeBuild.m7100a(CoreProtocolImpl.f34205a, "report_interval", "-1")).intValue();
            if (intValue == -1 || !ReportPolicy.m6616a(intValue)) {
                return new int[]{i, i2};
            }
            if (6 == intValue) {
                int i3 = 90;
                if (intValue2 != -1 && intValue2 >= 90 && intValue2 <= 86400) {
                    i3 = intValue2;
                }
                return new int[]{intValue, i3 * 1000};
            } else if (11 != intValue) {
                return new int[]{i, i2};
            } else {
                int i4 = 15;
                if (intValue2 != -1 && intValue2 >= 15 && intValue2 <= 3600) {
                    i4 = intValue2;
                }
                return new int[]{intValue, i4 * 1000};
            }
        }

        /* renamed from: a */
        public int m7252a(int i) {
            int intValue = Integer.valueOf(UMEnvelopeBuild.m7100a(CoreProtocolImpl.f34205a, "test_report_interval", "-1")).intValue();
            return (intValue == -1 || intValue < 90 || intValue > 86400) ? i : intValue * 1000;
        }

        /* renamed from: b */
        public final ReportPolicy.ReportStrategy m7249b(int i, int i2) {
            if (i == 0) {
                ReportPolicy.ReportStrategy reportStrategy = this.f34221a;
                return reportStrategy instanceof ReportPolicy.ReportRealtime ? reportStrategy : new ReportPolicy.ReportRealtime();
            } else if (i == 1) {
                ReportPolicy.ReportStrategy reportStrategy2 = this.f34221a;
                return reportStrategy2 instanceof ReportPolicy.ReportAtLaunch ? reportStrategy2 : new ReportPolicy.ReportAtLaunch();
            } else if (i == 4) {
                ReportPolicy.ReportStrategy reportStrategy3 = this.f34221a;
                return reportStrategy3 instanceof ReportPolicy.ReportDaily ? reportStrategy3 : new ReportPolicy.ReportDaily(StatTracer.m6518a(CoreProtocolImpl.f34205a));
            } else if (i == 5) {
                ReportPolicy.ReportStrategy reportStrategy4 = this.f34221a;
                return reportStrategy4 instanceof ReportPolicy.ReportWifiOnly ? reportStrategy4 : new ReportPolicy.ReportWifiOnly(CoreProtocolImpl.f34205a);
            } else if (i == 6) {
                ReportPolicy.ReportStrategy reportStrategy5 = this.f34221a;
                if (!(reportStrategy5 instanceof ReportPolicy.ReportByInterval)) {
                    return new ReportPolicy.ReportByInterval(StatTracer.m6518a(CoreProtocolImpl.f34205a), i2);
                }
                ((ReportPolicy.ReportByInterval) reportStrategy5).m6614a(i2);
                return reportStrategy5;
            } else if (i == 8) {
                ReportPolicy.ReportStrategy reportStrategy6 = this.f34221a;
                return reportStrategy6 instanceof ReportPolicy.SmartPolicy ? reportStrategy6 : new ReportPolicy.SmartPolicy(StatTracer.m6518a(CoreProtocolImpl.f34205a));
            } else if (i != 11) {
                ReportPolicy.ReportStrategy reportStrategy7 = this.f34221a;
                return reportStrategy7 instanceof ReportPolicy.ReportAtLaunch ? reportStrategy7 : new ReportPolicy.ReportAtLaunch();
            } else {
                ReportPolicy.ReportStrategy reportStrategy8 = this.f34221a;
                if (reportStrategy8 instanceof ReportPolicy.ReportQuasiRealtime) {
                    ((ReportPolicy.ReportQuasiRealtime) reportStrategy8).m6612a(i2);
                    return reportStrategy8;
                }
                ReportPolicy.ReportQuasiRealtime reportQuasiRealtime = new ReportPolicy.ReportQuasiRealtime();
                reportQuasiRealtime.m6612a(i2);
                return reportQuasiRealtime;
            }
        }
    }

    /* renamed from: a */
    public void m7297a() {
        if (f34205a != null) {
            synchronized (this.f34219o) {
                if (this.f34217m) {
                    UMRTLog.m7104c("MobclickRT", "--->>> network is now available, rebuild instant session data packet.");
                    UMWorkDispatch.m7065a(f34205a, 4353, CoreProtocol.m7387a(f34205a), null);
                }
            }
            synchronized (this.f34219o) {
                if (this.f34218n) {
                    UMWorkDispatch.m7065a(f34205a, 4354, CoreProtocol.m7387a(f34205a), null);
                }
            }
        }
    }

    /* renamed from: c */
    public final boolean m7277c(boolean z) {
        if (m7255q()) {
            return true;
        }
        if (this.f34206b == null) {
            this.f34206b = new C4972c();
        }
        this.f34206b.m7253a();
        ReportPolicy.ReportStrategy c = this.f34206b.m7248c();
        MLog.m6632a("Report policy : " + c.getClass().getSimpleName());
        boolean a = c.mo6609a(z);
        if (a) {
            if (((c instanceof ReportPolicy.ReportByInterval) || (c instanceof ReportPolicy.DebugPolicy) || (c instanceof ReportPolicy.ReportQuasiRealtime)) && m7258n()) {
                m7276d();
            }
            if ((c instanceof ReportPolicy.DefconPolicy) && m7258n()) {
                m7276d();
            }
        }
        return a;
    }

    /* renamed from: d */
    public final void m7274d(JSONObject jSONObject) {
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        try {
            if (jSONObject.getJSONObject(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER).has("eof")) {
                if (jSONObject.has("content")) {
                    jSONObject = jSONObject.getJSONObject("content");
                }
                if (jSONObject.has("analytics")) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("analytics");
                    if (jSONObject2.has("sessions") && (optJSONObject2 = jSONObject2.getJSONArray("sessions").optJSONObject(0)) != null) {
                        String optString = optJSONObject2.optString(VUserManagerService.ATTR_ID);
                        if (!TextUtils.isEmpty(optString)) {
                            UMRTLog.m7104c("MobclickRT", "--->>> removeAllInstantData: really delete instant session data");
                            UMStoreManager.m7337a(f34205a).m7325b(optString);
                        }
                    }
                }
                UMStoreManager.m7337a(f34205a).m7326b();
                UMRTLog.m7104c("MobclickRT", "--->>> removeAllInstantData: send INSTANT_SESSION_START_CONTINUE event because OVERSIZE.");
                UMWorkDispatch.m7065a(f34205a, 4353, CoreProtocol.m7387a(f34205a), null);
                return;
            }
            if (jSONObject.has("content")) {
                jSONObject = jSONObject.getJSONObject("content");
            }
            if (jSONObject.has("analytics") && (optJSONObject = jSONObject.optJSONObject("analytics")) != null && optJSONObject.length() > 0 && optJSONObject.has("sessions")) {
                UMStoreManager.m7337a(f34205a).m7327a(true, false);
            }
            UMStoreManager.m7337a(f34205a).m7326b();
        } catch (Exception unused) {
        }
    }

    /* renamed from: g */
    public final void m7266g(Object obj) {
        try {
            m7285b(f34205a);
            m7276d();
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject != null && jSONObject.length() > 0) {
                String string = jSONObject.getString("provider");
                String string2 = jSONObject.getString("uid");
                long j = jSONObject.getLong("ts");
                String[] a = InternalConfig.m7367a(f34205a);
                if (a == null || !string.equals(a[0]) || !string2.equals(a[1])) {
                    SessionTracker.m7229a().m7227a(f34205a, j);
                    String c = SessionIdManager.m7204a().m7197c(f34205a);
                    boolean b = SessionTracker.m7229a().m7220b(f34205a, j);
                    InternalConfig.m7366a(f34205a, string, string2);
                    UMRTLog.m7104c("MobclickRT", "--->>> onProfileSignIn: force generate new session: session id = " + c);
                    SessionTracker.m7229a().m7226a(f34205a, j, true);
                    if (b) {
                        SessionTracker.m7229a().m7216c(f34205a, j);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: h */
    public final void m7264h(Object obj) {
        try {
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject != null && jSONObject.length() > 0 && jSONObject.has("__ii")) {
                String optString = jSONObject.optString("__ii");
                jSONObject.remove("__ii");
                if (!TextUtils.isEmpty(optString)) {
                    UMStoreManager.m7337a(f34205a).m7335a(optString, obj.toString(), 2);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: e */
    public final void m7270e(JSONObject jSONObject) {
        JSONObject optJSONObject;
        try {
            if (jSONObject.getJSONObject(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER).has("eof")) {
                if (jSONObject.has("content")) {
                    jSONObject = jSONObject.getJSONObject("content");
                }
                if (!jSONObject.has("analytics")) {
                    return;
                }
                if (jSONObject.getJSONObject("analytics").has("sessions")) {
                    UMStoreManager.m7337a(f34205a).m7310i();
                    UMStoreManager.m7337a(f34205a).m7311h();
                    UMStoreManager.m7337a(f34205a).m7320b(true, false);
                    UMStoreManager.m7337a(f34205a).m7338a();
                    return;
                }
                UMRTLog.m7104c("MobclickRT", "--->>> Error, Should not go to this branch.");
                return;
            }
            if (jSONObject.has("content")) {
                jSONObject = jSONObject.getJSONObject("content");
            }
            if (jSONObject.has("analytics") && (optJSONObject = jSONObject.optJSONObject("analytics")) != null && optJSONObject.length() > 0) {
                if (optJSONObject.has("sessions")) {
                    UMStoreManager.m7337a(f34205a).m7320b(true, false);
                }
                if (optJSONObject.has("ekv") || optJSONObject.has("gkv")) {
                    UMStoreManager.m7337a(f34205a).m7311h();
                }
                if (optJSONObject.has(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR)) {
                    UMStoreManager.m7337a(f34205a).m7310i();
                }
            }
            UMStoreManager.m7337a(f34205a).m7338a();
        } catch (Exception unused) {
        }
    }

    /* renamed from: c */
    public final void m7278c(JSONObject jSONObject) {
        String str;
        JSONObject jSONObject2;
        JSONArray jSONArray;
        if (jSONObject != null) {
            try {
                if (jSONObject.length() > 0) {
                    JSONObject jSONObject3 = new JSONObject();
                    if (jSONObject.has("analytics")) {
                        JSONObject jSONObject4 = jSONObject.getJSONObject("analytics");
                        if (jSONObject4.has("ekv")) {
                            str = "appkey";
                            jSONObject3.put("ekv", jSONObject4.getJSONArray("ekv"));
                        } else {
                            str = "appkey";
                        }
                        if (jSONObject4.has("gkv")) {
                            jSONObject3.put("gkv", jSONObject4.getJSONArray("gkv"));
                        }
                        if (jSONObject4.has(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR)) {
                            jSONObject3.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR, jSONObject4.getJSONArray(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR));
                        }
                        if (jSONObject4.has("sessions")) {
                            JSONArray jSONArray2 = jSONObject4.getJSONArray("sessions");
                            JSONArray jSONArray3 = new JSONArray();
                            int i = 0;
                            while (i < jSONArray2.length()) {
                                JSONObject jSONObject5 = jSONArray2.getJSONObject(i);
                                if (jSONObject5 == null || jSONObject5.length() <= 0) {
                                    jSONArray = jSONArray2;
                                } else {
                                    jSONArray = jSONArray2;
                                    if (jSONObject5.has("autopages")) {
                                        jSONObject5.remove("autopages");
                                    }
                                    jSONArray3.put(jSONObject5);
                                }
                                i++;
                                jSONArray2 = jSONArray;
                            }
                            jSONObject3.put("sessions", jSONArray3);
                        }
                        if (jSONObject4.has("activate_msg")) {
                            jSONObject3.put("activate_msg", jSONObject4.getJSONObject("activate_msg"));
                        }
                        if (jSONObject4.has("active_user")) {
                            jSONObject3.put("active_user", jSONObject4.getJSONObject("active_user"));
                        }
                    } else {
                        str = "appkey";
                    }
                    if (jSONObject.has("dplus")) {
                        jSONObject3.put("dplus", jSONObject.getJSONObject("dplus"));
                    }
                    if (jSONObject.has(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER) && jSONObject.has(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER) && (jSONObject2 = jSONObject.getJSONObject(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER)) != null && jSONObject2.length() > 0) {
                        if (jSONObject2.has("sdk_version")) {
                            jSONObject3.put("sdk_version", jSONObject2.getString("sdk_version"));
                        }
                        if (jSONObject2.has("device_id")) {
                            jSONObject3.put("device_id", jSONObject2.getString("device_id"));
                        }
                        if (jSONObject2.has("device_model")) {
                            jSONObject3.put("device_model", jSONObject2.getString("device_model"));
                        }
                        if (jSONObject2.has("version_code")) {
                            jSONObject3.put(VUserManagerService.ATTR_USER_VERSION, jSONObject2.getInt("version_code"));
                        }
                        String str2 = str;
                        if (jSONObject2.has(str2)) {
                            jSONObject3.put(str2, jSONObject2.getString(str2));
                        }
                        if (jSONObject2.has("channel")) {
                            jSONObject3.put("channel", jSONObject2.getString("channel"));
                        }
                    }
                    if (jSONObject3.length() > 0) {
                        MLog.m6632a("constructMessage:" + jSONObject3.toString());
                        UMRTLog.m7104c("MobclickRT", "constructMessage: " + jSONObject3.toString());
                    }
                }
            } catch (Throwable th) {
                MLog.m6628a(th);
            }
        }
    }

    /* renamed from: a */
    public void m7292a(Object obj, int i) {
        try {
            switch (i) {
                case 4097:
                    if (UMGlobalContext.m6794b().m6793b(f34205a)) {
                        if (obj != null) {
                            m7271e(obj);
                        }
                        if (!"-1".equals(((JSONObject) obj).optString("__i"))) {
                            m7288a(false);
                            return;
                        }
                        return;
                    }
                    UMProcessDBHelper.m7163a(f34205a).m7150c(UMFrUtils.m7080h(f34205a), new JSONArray().put(obj));
                    return;
                case 4098:
                    if (obj != null) {
                        m7271e(obj);
                    }
                    if (!"-1".equals(((JSONObject) obj).optString("__i"))) {
                        m7288a(false);
                        return;
                    }
                    return;
                case 4099:
                    ViewPageTracker.m7212a(f34205a);
                    return;
                case 4100:
                    AutoViewPageTracker.m7304a(f34205a);
                    return;
                case 4101:
                    UMRTLog.m7104c("MobclickRT", "--->>> PROFILE_SIGNIN");
                    m7291a((Object) null, true);
                    m7266g(obj);
                    return;
                case 4102:
                    UMRTLog.m7104c("MobclickRT", "--->>> PROFILE_SIGNOFF");
                    m7291a((Object) null, true);
                    m7268f(obj);
                    return;
                case 4103:
                    UMRTLog.m7104c("MobclickRT", "--->>> START_SESSION");
                    SessionTracker.m7229a().m7225a(f34205a, obj);
                    synchronized (this.f34219o) {
                        this.f34218n = true;
                    }
                    return;
                case 4104:
                    SessionTracker.m7229a().m7215c(f34205a, obj);
                    return;
                case 4105:
                    m7276d();
                    return;
                case 4106:
                    m7264h(obj);
                    return;
                default:
                    switch (i) {
                        case 4352:
                            UMRTLog.m7104c("MobclickRT", "--->>> INSTANT_SESSION_START");
                            SessionTracker.m7229a().m7219b(f34205a, obj);
                            synchronized (this.f34219o) {
                                this.f34217m = true;
                            }
                            return;
                        case 4353:
                            m7291a(obj, true);
                            return;
                        case 4354:
                            m7280c();
                            return;
                        default:
                            switch (i) {
                                case 8195:
                                    InternalAgent.m7383a().m7381a(obj);
                                    return;
                                case 8196:
                                    InternalAgent.m7383a().m7371g();
                                    return;
                                case 8197:
                                    InternalAgent.m7383a().m7372f();
                                    return;
                                default:
                                    switch (i) {
                                        case 8199:
                                        case 8200:
                                            InternalAgent.m7383a().m7378b(obj);
                                            return;
                                        case 8201:
                                            InternalAgent.m7383a().m7378b((Object) null);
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
    public final JSONObject m7282b(JSONObject jSONObject, long j) {
        try {
            if (DataSpliter.m7243a(jSONObject) <= j) {
                return jSONObject;
            }
            jSONObject = null;
            UMStoreManager.m7337a(f34205a).m7327a(true, false);
            UMStoreManager.m7337a(f34205a).m7326b();
            UMRTLog.m7104c("MobclickRT", "--->>> Instant session packet overload !!! ");
            return null;
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    /* renamed from: b */
    public final void m7283b(JSONObject jSONObject) {
        try {
            if (!UMStoreManager.m7337a(f34205a).m7314e()) {
                JSONObject g = UMStoreManager.m7337a(f34205a).m7312g();
                if (g != null) {
                    String optString = g.optString("__av");
                    String optString2 = g.optString("__vc");
                    if (TextUtils.isEmpty(optString)) {
                        jSONObject.put("app_version", UMUtils.m6327b(f34205a));
                    } else {
                        jSONObject.put("app_version", optString);
                    }
                    if (TextUtils.isEmpty(optString2)) {
                        jSONObject.put("version_code", UMUtils.m6331a(f34205a));
                    } else {
                        jSONObject.put("version_code", optString2);
                    }
                }
            } else {
                jSONObject.put("app_version", UMUtils.m6327b(f34205a));
                jSONObject.put("version_code", UMUtils.m6331a(f34205a));
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: d */
    public void m7275d(Object obj) {
        m7256p();
        m7261k();
        m7260l();
        m7288a(true);
    }

    /* renamed from: d */
    public final boolean m7273d(boolean z) {
        if (this.f34206b == null) {
            this.f34206b = new C4972c();
        }
        ReportPolicy.ReportStrategy c = this.f34206b.m7248c();
        if (!(c instanceof ReportPolicy.DefconPolicy)) {
            return true;
        }
        if (z) {
            return ((ReportPolicy.DefconPolicy) c).m6615b();
        }
        return c.mo6609a(false);
    }

    /* renamed from: e */
    public void m7272e() {
        if (m7273d(false)) {
            m7265h();
        }
    }

    /* renamed from: b */
    public JSONObject m7281b(boolean z) {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        JSONObject jSONObject = null;
        try {
            jSONObject = UMStoreManager.m7337a(f34205a).m7328a(z);
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            } else {
                try {
                    if (jSONObject.has("sessions")) {
                        JSONArray jSONArray3 = jSONObject.getJSONArray("sessions");
                        JSONArray jSONArray4 = new JSONArray();
                        int i = 0;
                        while (i < jSONArray3.length()) {
                            JSONObject jSONObject2 = (JSONObject) jSONArray3.get(i);
                            JSONArray optJSONArray = jSONObject2.optJSONArray("pages");
                            JSONArray optJSONArray2 = jSONObject2.optJSONArray("autopages");
                            if (optJSONArray == null && optJSONArray2 != null) {
                                jSONObject2.put("pages", optJSONArray2);
                                jSONObject2.remove("autopages");
                            }
                            if (!(optJSONArray == null || optJSONArray2 == null)) {
                                ArrayList<JSONObject> arrayList = new ArrayList();
                                for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                                    arrayList.add((JSONObject) optJSONArray.get(i2));
                                }
                                for (int i3 = 0; i3 < optJSONArray2.length(); i3++) {
                                    arrayList.add((JSONObject) optJSONArray2.get(i3));
                                }
                                JSONArraySortUtil jSONArraySortUtil = new JSONArraySortUtil();
                                jSONArraySortUtil.m6333a("page_start");
                                Collections.sort(arrayList, jSONArraySortUtil);
                                JSONArray jSONArray5 = new JSONArray();
                                for (JSONObject jSONObject3 : arrayList) {
                                    jSONArray5.put(jSONObject3);
                                }
                                jSONObject2.put("pages", jSONArray5);
                                jSONObject2.remove("autopages");
                            }
                            if (jSONObject2.has("pages")) {
                                JSONArray optJSONArray3 = jSONObject2.optJSONArray("pages");
                                int i4 = 0;
                                while (i4 < optJSONArray3.length()) {
                                    JSONObject jSONObject4 = optJSONArray3.getJSONObject(i4);
                                    if (jSONObject4.has("page_start")) {
                                        jSONArray2 = jSONArray3;
                                        jSONObject4.put("ts", jSONObject4.getLong("page_start"));
                                        jSONObject4.remove("page_start");
                                    } else {
                                        jSONArray2 = jSONArray3;
                                    }
                                    i4++;
                                    jSONArray3 = jSONArray2;
                                }
                                jSONArray = jSONArray3;
                                jSONObject2.put("pages", optJSONArray3);
                                jSONObject2.put("$page_num", optJSONArray3.length());
                            } else {
                                jSONArray = jSONArray3;
                                jSONObject2.put("$page_num", 0);
                            }
                            jSONArray4.put(jSONObject2);
                            i++;
                            jSONArray3 = jSONArray;
                        }
                        jSONObject.put("sessions", jSONArray4);
                    }
                } catch (Exception e) {
                    MLog.m6627b("merge pages error");
                    e.printStackTrace();
                }
            }
            SharedPreferences a = PreferenceWrapper.m6519a(f34205a);
            if (a != null) {
                String string = a.getString("userlevel", "");
                if (!TextUtils.isEmpty(string)) {
                    jSONObject.put("userlevel", string);
                }
            }
            String[] a2 = InternalConfig.m7367a(f34205a);
            if (a2 != null && !TextUtils.isEmpty(a2[0]) && !TextUtils.isEmpty(a2[1])) {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("provider", a2[0]);
                jSONObject5.put("puid", a2[1]);
                if (jSONObject5.length() > 0) {
                    jSONObject.put("active_user", jSONObject5);
                }
            }
            if (ABTest.m6489a(f34205a).m6482d()) {
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put(ABTest.m6489a(f34205a).m6486b(), ABTest.m6489a(f34205a).m6490a());
                jSONObject.put("group_info", jSONObject6);
            }
            DefconProcesser.m7242a().m7240a(jSONObject, f34205a);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* renamed from: a */
    public void m7288a(boolean z) {
        if (!m7277c(z)) {
            return;
        }
        if (this.f34206b.m7248c() instanceof ReportPolicy.ReportQuasiRealtime) {
            if (z) {
                if (UMEnvelopeBuild.m7102a(f34205a)) {
                    UMRTLog.m7104c("MobclickRT", "--->>> send session start in policy ReportQuasiRealtime.");
                    m7265h();
                }
            } else if (UMEnvelopeBuild.m7101a(f34205a, UMLogDataProtocol.UMBusinessType.U_APP)) {
                UMRTLog.m7104c("MobclickRT", "--->>> send normal data in policy ReportQuasiRealtime.");
                m7265h();
            }
        } else if (UMEnvelopeBuild.m7101a(f34205a, UMLogDataProtocol.UMBusinessType.U_APP)) {
            m7265h();
        }
    }

    /* renamed from: c */
    public void m7279c(Object obj) {
        m7285b(f34205a);
        m7276d();
        if (m7273d(false)) {
            m7265h();
        }
    }

    /* renamed from: a */
    public JSONObject m7296a(long j) {
        if (TextUtils.isEmpty(SessionIdManager.m7204a().m7196d(f34205a))) {
            return null;
        }
        JSONObject b = m7281b(false);
        int a = DefconProcesser.m7242a().m7241a(f34205a);
        if (b.length() <= 0) {
            if (a != 3) {
                return null;
            }
        } else if (b.length() == 1) {
            if (b.optJSONObject("active_user") != null && a != 3) {
                return null;
            }
            if (!TextUtils.isEmpty(b.optString("userlevel")) && a != 3) {
                return null;
            }
        } else if (b.length() == 2 && b.optJSONObject("active_user") != null && !TextUtils.isEmpty(b.optString("userlevel")) && a != 3) {
            return null;
        }
        JSONObject j2 = m7262j();
        if (j2 != null) {
            m7283b(j2);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (a == 3) {
                jSONObject2.put("analytics", new JSONObject());
            } else if (b != null && b.length() > 0) {
                jSONObject2.put("analytics", b);
            }
            if (j2 != null && j2.length() > 0) {
                jSONObject.put(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER, j2);
            }
            if (jSONObject2.length() > 0) {
                jSONObject.put("content", jSONObject2);
            }
            return m7289a(jSONObject, j);
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    /* renamed from: a */
    public final void m7290a(JSONObject jSONObject) {
        JSONObject f;
        if (!UMStoreManager.m7337a(UMGlobalContext.m6796a(f34205a)).m7319c() && (f = UMStoreManager.m7337a(UMGlobalContext.m6796a(f34205a)).m7313f()) != null) {
            String optString = f.optString("__av");
            String optString2 = f.optString("__vc");
            try {
                if (TextUtils.isEmpty(optString)) {
                    jSONObject.put("app_version", UMUtils.m6327b(f34205a));
                } else {
                    jSONObject.put("app_version", optString);
                }
                if (TextUtils.isEmpty(optString2)) {
                    jSONObject.put("version_code", UMUtils.m6331a(f34205a));
                } else {
                    jSONObject.put("version_code", optString2);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: b */
    public void m7284b(Object obj) {
        if (obj != null) {
            try {
                JSONObject jSONObject = (JSONObject) obj;
                if (jSONObject.length() > 0) {
                    if (!jSONObject.has("exception")) {
                        m7274d(jSONObject);
                    } else if (101 != jSONObject.getInt("exception")) {
                        m7274d(jSONObject);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public final JSONObject m7289a(JSONObject jSONObject, long j) {
        try {
            if (DataSpliter.m7243a(jSONObject) <= j) {
                return jSONObject;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER);
            jSONObject2.put("eof", DataSpliter.m7243a(jSONObject));
            jSONObject.put(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER, jSONObject2);
            return DataSpliter.m7245a(f34205a, j, jSONObject);
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    /* renamed from: b */
    public void m7285b(Context context) {
        try {
            UMStoreManager.m7337a(context).m7316d();
            m7257o();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public final boolean m7295a(long j, int i) {
        if (j == 0) {
            return true;
        }
        if (System.currentTimeMillis() - j <= 28800000) {
            return i < 5000;
        }
        m7259m();
        return true;
    }

    /* renamed from: a */
    public void m7293a(Object obj) {
        if (obj != null) {
            try {
                JSONObject jSONObject = (JSONObject) obj;
                if (jSONObject.length() > 0) {
                    if (!jSONObject.has("exception")) {
                        m7270e(jSONObject);
                    } else if (101 != jSONObject.getInt("exception")) {
                        m7270e(jSONObject);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public void m7291a(Object obj, boolean z) {
        if (z) {
            if (m7273d(true)) {
                m7267g();
            }
        } else if (UMEnvelopeBuild.m7102a(f34205a) && m7273d(true)) {
            m7267g();
        }
    }
}
