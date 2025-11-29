package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.C6788b;
import com.umeng.analytics.C6791c;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.process.UMProcessDBHelper;
import com.umeng.common.C6983b;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.C7063b;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.common.ReportPolicy;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.statistics.internal.StatTracer;
import com.umeng.commonsdk.statistics.noise.ABTest;
import com.umeng.commonsdk.statistics.noise.Defcon;
import com.umeng.commonsdk.utils.C7143b;
import com.umeng.commonsdk.utils.JSONArraySortUtil;
import com.umeng.commonsdk.utils.UMUtils;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.umeng.analytics.pro.o */
/* loaded from: classes2.dex */
public class C6922o {

    /* renamed from: a */
    private static Context f27480a = null;

    /* renamed from: l */
    private static final String f27481l = "first_activate_time";

    /* renamed from: m */
    private static final String f27482m = "ana_is_f";

    /* renamed from: n */
    private static final String f27483n = "thtstart";

    /* renamed from: o */
    private static final String f27484o = "dstk_last_time";

    /* renamed from: p */
    private static final String f27485p = "dstk_cnt";

    /* renamed from: q */
    private static final String f27486q = "gkvc";

    /* renamed from: r */
    private static final String f27487r = "ekvc";

    /* renamed from: t */
    private static final String f27488t = "-1";

    /* renamed from: x */
    private static final String f27489x = "com.umeng.umcrash.UMCrashUtils";

    /* renamed from: y */
    private static Class<?> f27490y;

    /* renamed from: z */
    private static Method f27491z;

    /* renamed from: b */
    private C6926c f27492b;

    /* renamed from: c */
    private SharedPreferences f27493c;

    /* renamed from: d */
    private String f27494d;

    /* renamed from: e */
    private String f27495e;

    /* renamed from: f */
    private int f27496f;

    /* renamed from: g */
    private JSONArray f27497g;

    /* renamed from: h */
    private final int f27498h;

    /* renamed from: i */
    private int f27499i;

    /* renamed from: j */
    private int f27500j;

    /* renamed from: k */
    private long f27501k;

    /* renamed from: s */
    private final long f27502s;

    /* renamed from: u */
    private boolean f27503u;

    /* renamed from: v */
    private boolean f27504v;

    /* renamed from: w */
    private Object f27505w;

    /* renamed from: com.umeng.analytics.pro.o$a */
    /* loaded from: classes2.dex */
    public static class C6924a {

        /* renamed from: A */
        public static final int f27506A = 8211;

        /* renamed from: B */
        public static final int f27507B = 8212;

        /* renamed from: C */
        public static final int f27508C = 8213;

        /* renamed from: D */
        public static final int f27509D = 8214;

        /* renamed from: E */
        public static final int f27510E = 8215;

        /* renamed from: a */
        public static final int f27511a = 4097;

        /* renamed from: b */
        public static final int f27512b = 4098;

        /* renamed from: c */
        public static final int f27513c = 4099;

        /* renamed from: d */
        public static final int f27514d = 4100;

        /* renamed from: e */
        public static final int f27515e = 4101;

        /* renamed from: f */
        public static final int f27516f = 4102;

        /* renamed from: g */
        public static final int f27517g = 4103;

        /* renamed from: h */
        public static final int f27518h = 4104;

        /* renamed from: i */
        public static final int f27519i = 4105;

        /* renamed from: j */
        public static final int f27520j = 4106;

        /* renamed from: k */
        public static final int f27521k = 4352;

        /* renamed from: l */
        public static final int f27522l = 4353;

        /* renamed from: m */
        public static final int f27523m = 4354;

        /* renamed from: n */
        public static final int f27524n = 4355;

        /* renamed from: o */
        public static final int f27525o = 4356;

        /* renamed from: p */
        public static final int f27526p = 8193;

        /* renamed from: q */
        public static final int f27527q = 8194;

        /* renamed from: r */
        public static final int f27528r = 8195;

        /* renamed from: s */
        public static final int f27529s = 8196;

        /* renamed from: t */
        public static final int f27530t = 8197;

        /* renamed from: u */
        public static final int f27531u = 8199;

        /* renamed from: v */
        public static final int f27532v = 8200;

        /* renamed from: w */
        public static final int f27533w = 8201;

        /* renamed from: x */
        public static final int f27534x = 8208;

        /* renamed from: y */
        public static final int f27535y = 8209;

        /* renamed from: z */
        public static final int f27536z = 8210;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.analytics.pro.o$b */
    /* loaded from: classes2.dex */
    public static class C6925b {

        /* renamed from: a */
        private static final C6922o f27537a = new C6922o();

        private C6925b() {
        }
    }

    /* renamed from: com.umeng.analytics.pro.o$c */
    /* loaded from: classes2.dex */
    public static class C6926c {

        /* renamed from: a */
        private ReportPolicy.ReportStrategy f27538a = null;

        /* renamed from: b */
        private int f27539b = -1;

        /* renamed from: c */
        private int f27540c = -1;

        /* renamed from: d */
        private int f27541d = -1;

        /* renamed from: e */
        private int f27542e = -1;

        /* renamed from: f */
        private ABTest f27543f;

        public C6926c() {
            this.f27543f = null;
            this.f27543f = ABTest.getService(C6922o.f27480a);
        }

        /* renamed from: b */
        private ReportPolicy.ReportStrategy m3680b(int i, int i2) {
            if (i == 0) {
                ReportPolicy.ReportStrategy reportStrategy = this.f27538a;
                return reportStrategy instanceof ReportPolicy.ReportRealtime ? reportStrategy : new ReportPolicy.ReportRealtime();
            } else if (i == 1) {
                ReportPolicy.ReportStrategy reportStrategy2 = this.f27538a;
                return reportStrategy2 instanceof ReportPolicy.ReportAtLaunch ? reportStrategy2 : new ReportPolicy.ReportAtLaunch();
            } else if (i == 4) {
                ReportPolicy.ReportStrategy reportStrategy3 = this.f27538a;
                return reportStrategy3 instanceof ReportPolicy.ReportDaily ? reportStrategy3 : new ReportPolicy.ReportDaily(StatTracer.getInstance(C6922o.f27480a));
            } else if (i == 5) {
                ReportPolicy.ReportStrategy reportStrategy4 = this.f27538a;
                return reportStrategy4 instanceof ReportPolicy.ReportWifiOnly ? reportStrategy4 : new ReportPolicy.ReportWifiOnly(C6922o.f27480a);
            } else if (i == 6) {
                ReportPolicy.ReportStrategy reportStrategy5 = this.f27538a;
                if (!(reportStrategy5 instanceof ReportPolicy.ReportByInterval)) {
                    return new ReportPolicy.ReportByInterval(StatTracer.getInstance(C6922o.f27480a), i2);
                }
                ((ReportPolicy.ReportByInterval) reportStrategy5).setReportInterval(i2);
                return reportStrategy5;
            } else if (i == 8) {
                ReportPolicy.ReportStrategy reportStrategy6 = this.f27538a;
                return reportStrategy6 instanceof ReportPolicy.SmartPolicy ? reportStrategy6 : new ReportPolicy.SmartPolicy(StatTracer.getInstance(C6922o.f27480a));
            } else if (i != 11) {
                ReportPolicy.ReportStrategy reportStrategy7 = this.f27538a;
                return reportStrategy7 instanceof ReportPolicy.ReportAtLaunch ? reportStrategy7 : new ReportPolicy.ReportAtLaunch();
            } else {
                ReportPolicy.ReportStrategy reportStrategy8 = this.f27538a;
                if (reportStrategy8 instanceof ReportPolicy.ReportQuasiRealtime) {
                    ((ReportPolicy.ReportQuasiRealtime) reportStrategy8).setReportInterval(i2);
                    return reportStrategy8;
                }
                ReportPolicy.ReportQuasiRealtime reportQuasiRealtime = new ReportPolicy.ReportQuasiRealtime();
                reportQuasiRealtime.setReportInterval(i2);
                return reportQuasiRealtime;
            }
        }

        /* renamed from: a */
        public int m3683a(int i) {
            int intValue = Integer.valueOf(UMEnvelopeBuild.imprintProperty(C6922o.f27480a, "test_report_interval", C6922o.f27488t)).intValue();
            return (intValue == -1 || intValue < 90 || intValue > 86400) ? i : intValue * IjkMediaCodecInfo.RANK_MAX;
        }

        /* renamed from: a */
        public void m3684a() {
            try {
                int[] m3682a = m3682a(-1, -1);
                this.f27539b = m3682a[0];
                this.f27540c = m3682a[1];
            } catch (Throwable unused) {
            }
        }

        /* renamed from: a */
        public int[] m3682a(int i, int i2) {
            int intValue = Integer.valueOf(UMEnvelopeBuild.imprintProperty(C6922o.f27480a, "report_policy", C6922o.f27488t)).intValue();
            int intValue2 = Integer.valueOf(UMEnvelopeBuild.imprintProperty(C6922o.f27480a, "report_interval", C6922o.f27488t)).intValue();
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

        /* renamed from: b */
        protected void m3681b() {
            ReportPolicy.ReportStrategy m3680b;
            int i;
            String str;
            Defcon service = Defcon.getService(C6922o.f27480a);
            if (service.isOpen()) {
                ReportPolicy.ReportStrategy reportStrategy = this.f27538a;
                m3680b = (reportStrategy instanceof ReportPolicy.DefconPolicy) && reportStrategy.isValid() ? this.f27538a : new ReportPolicy.DefconPolicy(StatTracer.getInstance(C6922o.f27480a), service);
            } else {
                boolean z = Integer.valueOf(UMEnvelopeBuild.imprintProperty(C6922o.f27480a, "integrated_test", C6922o.f27488t)).intValue() == 1;
                if (UMConfigure.isDebugLog() && z && !MLog.DEBUG) {
                    UMLog.mutlInfo(C6914j.f27393K, 3, "\\|", null, null);
                }
                if (MLog.DEBUG && z) {
                    m3680b = new ReportPolicy.DebugPolicy(StatTracer.getInstance(C6922o.f27480a));
                } else if (!this.f27543f.isInTest() || !"RPT".equals(this.f27543f.getTestName())) {
                    int i2 = this.f27541d;
                    int i3 = this.f27542e;
                    int i4 = this.f27539b;
                    if (i4 != -1) {
                        i3 = this.f27540c;
                        i2 = i4;
                    }
                    m3680b = m3680b(i2, i3);
                } else {
                    if (this.f27543f.getTestPolicy() == 6) {
                        if (Integer.valueOf(UMEnvelopeBuild.imprintProperty(C6922o.f27480a, "test_report_interval", C6922o.f27488t)).intValue() != -1) {
                            i = m3683a(90000);
                        } else {
                            i = this.f27540c;
                            if (i <= 0) {
                                i = this.f27542e;
                            }
                        }
                    } else {
                        i = 0;
                    }
                    m3680b = m3680b(this.f27543f.getTestPolicy(), i);
                }
            }
            this.f27538a = m3680b;
            if (UMConfigure.isDebugLog()) {
                try {
                    ReportPolicy.ReportStrategy reportStrategy2 = this.f27538a;
                    if (reportStrategy2 instanceof ReportPolicy.ReportAtLaunch) {
                        str = C6914j.f27391I;
                    } else if (reportStrategy2 instanceof ReportPolicy.ReportByInterval) {
                        UMLog.mutlInfo(C6914j.f27392J, 3, "", new String[]{"@"}, new String[]{String.valueOf(((ReportPolicy.ReportByInterval) reportStrategy2).getReportInterval() / 1000)});
                        return;
                    } else if (!(reportStrategy2 instanceof ReportPolicy.DebugPolicy)) {
                        if (!(reportStrategy2 instanceof ReportPolicy.ReportQuasiRealtime)) {
                            boolean z2 = reportStrategy2 instanceof ReportPolicy.DefconPolicy;
                            return;
                        }
                        String[] strArr = {String.valueOf(((ReportPolicy.ReportQuasiRealtime) reportStrategy2).getReportInterval() / 1000)};
                        UMLog uMLog = UMConfigure.umDebugLog;
                        UMLog.mutlInfo(C6914j.f27395M, 3, "", new String[]{"@"}, strArr);
                        return;
                    } else {
                        str = C6914j.f27394L;
                    }
                    UMLog.mutlInfo(str, 3, "", null, null);
                } catch (Throwable unused) {
                }
            }
        }

        /* renamed from: c */
        public ReportPolicy.ReportStrategy m3679c() {
            m3681b();
            return this.f27538a;
        }
    }

    /* renamed from: com.umeng.analytics.pro.o$d */
    /* loaded from: classes2.dex */
    public static class C6927d {

        /* renamed from: a */
        private Map<String, Object> f27544a;

        /* renamed from: b */
        private String f27545b;

        /* renamed from: c */
        private String f27546c;

        /* renamed from: d */
        private long f27547d;

        private C6927d() {
            this.f27544a = null;
            this.f27545b = null;
            this.f27546c = null;
            this.f27547d = 0L;
        }

        public C6927d(String str, Map<String, Object> map, String str2, long j) {
            this.f27544a = null;
            this.f27545b = null;
            this.f27546c = null;
            this.f27547d = 0L;
            this.f27544a = map;
            this.f27545b = str;
            this.f27547d = j;
            this.f27546c = str2;
        }

        /* renamed from: a */
        public Map<String, Object> m3678a() {
            return this.f27544a;
        }

        /* renamed from: b */
        public String m3677b() {
            return this.f27546c;
        }

        /* renamed from: c */
        public String m3676c() {
            return this.f27545b;
        }

        /* renamed from: d */
        public long m3675d() {
            return this.f27547d;
        }
    }

    static {
        m3698h();
    }

    private C6922o() {
        this.f27492b = null;
        this.f27493c = null;
        this.f27494d = null;
        this.f27495e = null;
        this.f27496f = 10;
        this.f27497g = new JSONArray();
        this.f27498h = 5000;
        this.f27499i = 0;
        this.f27500j = 0;
        this.f27501k = 0L;
        this.f27502s = 28800000L;
        this.f27503u = false;
        this.f27504v = false;
        this.f27505w = new Object();
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f27480a);
            this.f27501k = sharedPreferences.getLong(f27483n, 0L);
            this.f27499i = sharedPreferences.getInt(f27486q, 0);
            this.f27500j = sharedPreferences.getInt(f27487r, 0);
            this.f27492b = new C6926c();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static C6922o m3731a(Context context) {
        if (f27480a == null && context != null) {
            f27480a = context.getApplicationContext();
        }
        return C6925b.f27537a;
    }

    /* renamed from: a */
    private JSONObject m3724a(JSONObject jSONObject, long j) {
        try {
            if (C6929q.m3670a(jSONObject) <= j) {
                return jSONObject;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("header");
            jSONObject2.put(C6889d.f27230aB, C6929q.m3670a(jSONObject));
            jSONObject.put("header", jSONObject2);
            return C6929q.m3672a(f27480a, j, jSONObject);
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    /* renamed from: a */
    private void m3727a(String str, String str2) {
        Method method;
        Class<?> cls = f27490y;
        if (cls == null || (method = f27491z) == null) {
            return;
        }
        try {
            method.invoke(cls, str, str2);
        } catch (Throwable unused) {
            UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> reflect call setPuidAndProvider method of crash lib failed.");
        }
    }

    /* renamed from: a */
    private boolean m3732a(long j, int i) {
        if (j != 0) {
            if (System.currentTimeMillis() - j <= 28800000) {
                return i < 5000;
            }
            m3690o();
            return true;
        }
        return true;
    }

    /* renamed from: a */
    private boolean m3726a(JSONArray jSONArray) {
        int length = jSONArray.length();
        List asList = Arrays.asList("$$_onUMengEnterForeground", "$$_onUMengEnterBackground", "$$_onUMengEnterForegroundInitError");
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            try {
                JSONObject optJSONObject = jSONArray.optJSONObject(i2);
                if (optJSONObject != null && asList.contains(optJSONObject.optString("id"))) {
                    i++;
                }
            } catch (Throwable unused) {
            }
        }
        return i >= length;
    }

    /* renamed from: a */
    private boolean m3725a(JSONObject jSONObject) {
        JSONArray optJSONArray = jSONObject.optJSONArray("ekv");
        int length = optJSONArray.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            try {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i2);
                Iterator<String> keys = optJSONObject.keys();
                while (keys.hasNext()) {
                    JSONArray optJSONArray2 = optJSONObject.optJSONArray(keys.next());
                    if (optJSONArray2 != null && m3726a(optJSONArray2)) {
                        i++;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return i >= length;
    }

    /* renamed from: b */
    private JSONObject m3717b(JSONObject jSONObject, long j) {
        try {
            if (C6929q.m3670a(jSONObject) <= j) {
                return jSONObject;
            }
            jSONObject = null;
            C6910i.m3802a(f27480a).m3790a(true, false);
            C6910i.m3802a(f27480a).m3789b();
            UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> Instant session packet overload !!! ");
            return null;
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    /* renamed from: b */
    private void m3718b(JSONObject jSONObject) {
        JSONObject m3775f;
        if (C6910i.m3802a(UMGlobalContext.getAppContext(f27480a)).m3781c() || (m3775f = C6910i.m3802a(UMGlobalContext.getAppContext(f27480a)).m3775f()) == null) {
            return;
        }
        String optString = m3775f.optString("__av");
        String optString2 = m3775f.optString("__vc");
        try {
            if (TextUtils.isEmpty(optString)) {
                jSONObject.put(C7063b.m3308a("app_version"), UMUtils.getAppVersionName(f27480a));
            } else {
                jSONObject.put(C7063b.m3308a("app_version"), optString);
            }
            if (TextUtils.isEmpty(optString2)) {
                jSONObject.put(C7063b.m3308a("version_code"), UMUtils.getAppVersionCode(f27480a));
            } else {
                jSONObject.put(C7063b.m3308a("version_code"), optString2);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    private void m3713c(JSONObject jSONObject) {
        Context context;
        String str;
        try {
            if (!C6910i.m3802a(f27480a).m3776e()) {
                JSONObject m3774g = C6910i.m3802a(f27480a).m3774g();
                if (m3774g == null) {
                    return;
                }
                String optString = m3774g.optString("__av");
                str = m3774g.optString("__vc");
                if (TextUtils.isEmpty(optString)) {
                    optString = UMUtils.getAppVersionName(f27480a);
                }
                jSONObject.put("app_version", optString);
                if (TextUtils.isEmpty(str)) {
                    context = f27480a;
                }
                jSONObject.put("version_code", str);
            }
            jSONObject.put("app_version", UMUtils.getAppVersionName(f27480a));
            context = f27480a;
            str = UMUtils.getAppVersionCode(context);
            jSONObject.put("version_code", str);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    private boolean m3712c(boolean z) {
        if (!m3686s() && !AnalyticsConfig.isRealTimeDebugMode()) {
            if (this.f27492b == null) {
                this.f27492b = new C6926c();
            }
            this.f27492b.m3684a();
            ReportPolicy.ReportStrategy m3679c = this.f27492b.m3679c();
            boolean shouldSendMessage = m3679c.shouldSendMessage(z);
            if (shouldSendMessage) {
                if (((m3679c instanceof ReportPolicy.ReportByInterval) || (m3679c instanceof ReportPolicy.DebugPolicy) || (m3679c instanceof ReportPolicy.ReportQuasiRealtime)) && m3689p()) {
                    m3711d();
                }
                if ((m3679c instanceof ReportPolicy.DefconPolicy) && m3689p()) {
                    m3711d();
                }
                if (UMConfigure.isDebugLog()) {
                    MLog.m3299d("数据发送策略 : " + m3679c.getClass().getSimpleName());
                }
            }
            return shouldSendMessage;
        }
        return true;
    }

    /* renamed from: d */
    private void m3709d(JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.length() <= 0) {
                return;
            }
            JSONObject jSONObject3 = new JSONObject();
            if (jSONObject.has(C7063b.m3308a("analytics"))) {
                JSONObject jSONObject4 = jSONObject.getJSONObject(C7063b.m3308a("analytics"));
                if (jSONObject4.has("ekv")) {
                    jSONObject3.put("ekv", jSONObject4.getJSONArray("ekv"));
                    if (jSONObject3.length() > 0) {
                        MLog.m3299d(AnalyticsConfig.isRealTimeDebugMode() ? "[埋点验证模式]事件:" + jSONObject3.toString() : "事件:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has(C6889d.f27221T)) {
                    jSONObject3.put(C6889d.f27221T, jSONObject4.getJSONArray(C6889d.f27221T));
                    if (jSONObject3.length() > 0) {
                        MLog.m3299d(AnalyticsConfig.isRealTimeDebugMode() ? "[埋点验证模式]游戏事件:" + jSONObject3.toString() : "游戏事件:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has("error")) {
                    jSONObject3.put("error", jSONObject4.getJSONArray("error"));
                    if (jSONObject3.length() > 0) {
                        MLog.m3299d(AnalyticsConfig.isRealTimeDebugMode() ? "[埋点验证模式]错误:" + jSONObject3.toString() : "错误:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has(C6889d.f27275n)) {
                    JSONArray jSONArray = jSONObject4.getJSONArray(C6889d.f27275n);
                    JSONArray jSONArray2 = new JSONArray();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject5 = jSONArray.getJSONObject(i);
                        if (jSONObject5 != null && jSONObject5.length() > 0) {
                            if (jSONObject5.has(C6889d.f27282u)) {
                                jSONObject5.remove(C6889d.f27282u);
                            }
                            jSONArray2.put(jSONObject5);
                        }
                    }
                    jSONObject3.put(C6889d.f27275n, jSONArray2);
                    if (jSONObject3.length() > 0) {
                        MLog.m3299d(AnalyticsConfig.isRealTimeDebugMode() ? "[埋点验证模式]会话:" + jSONObject3.toString() : "会话:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has(C6889d.f27210I)) {
                    jSONObject3.put(C6889d.f27210I, jSONObject4.getJSONObject(C6889d.f27210I));
                }
                if (jSONObject4.has(C6889d.f27213L)) {
                    jSONObject3.put(C6889d.f27213L, jSONObject4.getJSONObject(C6889d.f27213L));
                    if (jSONObject3.length() > 0) {
                        MLog.m3299d(AnalyticsConfig.isRealTimeDebugMode() ? "[埋点验证模式]账号:" + jSONObject3.toString() : "账号:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
            }
            if (jSONObject.has("dplus")) {
                jSONObject3.put("dplus", jSONObject.getJSONObject("dplus"));
            }
            if (jSONObject.has(C7063b.m3308a("header")) && (jSONObject2 = jSONObject.getJSONObject(C7063b.m3308a("header"))) != null && jSONObject2.length() > 0) {
                if (jSONObject2.has(C7063b.m3308a("sdk_version"))) {
                    jSONObject3.put("sdk_version", jSONObject2.getString(C7063b.m3308a("sdk_version")));
                }
                if (jSONObject2.has(C7063b.m3308a("device_id"))) {
                    jSONObject3.put("device_id", jSONObject2.getString(C7063b.m3308a("device_id")));
                }
                if (jSONObject2.has(C7063b.m3308a("device_model"))) {
                    jSONObject3.put("device_model", jSONObject2.getString(C7063b.m3308a("device_model")));
                }
                if (jSONObject2.has(C7063b.m3308a("version_code"))) {
                    jSONObject3.put("version", jSONObject2.getInt(C7063b.m3308a("version_code")));
                }
                if (jSONObject2.has(C7063b.m3308a("appkey"))) {
                    jSONObject3.put("appkey", jSONObject2.getString(C7063b.m3308a("appkey")));
                }
                if (jSONObject2.has(C7063b.m3308a("channel"))) {
                    jSONObject3.put("channel", jSONObject2.getString(C7063b.m3308a("channel")));
                }
                if (jSONObject3.length() > 0) {
                    MLog.m3299d("基础信息:" + jSONObject3.toString());
                    jSONObject3 = new JSONObject();
                }
            }
            jSONObject3.length();
        } catch (Throwable th) {
            MLog.m3289e(th);
        }
    }

    /* renamed from: d */
    private boolean m3708d(boolean z) {
        if (this.f27492b == null) {
            this.f27492b = new C6926c();
        }
        ReportPolicy.ReportStrategy m3679c = this.f27492b.m3679c();
        if (m3679c instanceof ReportPolicy.DefconPolicy) {
            return z ? ((ReportPolicy.DefconPolicy) m3679c).shouldSendMessageByInstant() : m3679c.shouldSendMessage(false);
        }
        return true;
    }

    /* renamed from: e */
    private void m3706e(Object obj) {
        try {
            JSONObject jSONObject = (JSONObject) obj;
            if (2050 == jSONObject.getInt("__t")) {
                if (!m3732a(this.f27501k, this.f27499i)) {
                    return;
                }
                this.f27499i++;
            } else if (2049 == jSONObject.getInt("__t")) {
                if (!m3732a(this.f27501k, this.f27500j)) {
                    return;
                }
                this.f27500j++;
            }
            if (AnalyticsConfig.isRealTimeDebugMode()) {
                if (this.f27497g == null) {
                    this.f27497g = new JSONArray();
                }
                this.f27497g.put(jSONObject);
                C6910i.m3802a(f27480a).m3795a(this.f27497g);
                this.f27497g = new JSONArray();
                return;
            }
            if (this.f27497g.length() >= this.f27496f) {
                UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>>*** 超过10个事件，事件落库。");
                C6910i.m3802a(f27480a).m3795a(this.f27497g);
                this.f27497g = new JSONArray();
            }
            if (this.f27501k == 0) {
                this.f27501k = System.currentTimeMillis();
            }
            this.f27497g.put(jSONObject);
        } catch (Throwable th) {
            MLog.m3289e(th);
        }
    }

    /* renamed from: e */
    private void m3705e(JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.length() <= 0) {
                return;
            }
            JSONObject jSONObject3 = new JSONObject();
            if (jSONObject.has(C7063b.m3308a("analytics"))) {
                JSONObject jSONObject4 = jSONObject.getJSONObject(C7063b.m3308a("analytics"));
                if (jSONObject4.has(C6889d.f27275n)) {
                    JSONArray jSONArray = jSONObject4.getJSONArray(C6889d.f27275n);
                    JSONArray jSONArray2 = new JSONArray();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject5 = jSONArray.getJSONObject(i);
                        if (jSONObject5 != null && jSONObject5.length() > 0) {
                            jSONArray2.put(jSONObject5);
                        }
                    }
                    jSONObject3.put(C6889d.f27275n, jSONArray2);
                    if (jSONObject3.length() > 0) {
                        MLog.m3299d("本次启动会话:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has(C6889d.f27213L)) {
                    jSONObject3.put(C6889d.f27213L, jSONObject4.getJSONObject(C6889d.f27213L));
                    if (jSONObject3.length() > 0) {
                        MLog.m3299d("本次启动账号:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
            }
            if (jSONObject.has(C7063b.m3308a("header")) && jSONObject.has(C7063b.m3308a("header")) && (jSONObject2 = jSONObject.getJSONObject(C7063b.m3308a("header"))) != null && jSONObject2.length() > 0) {
                if (jSONObject2.has(C7063b.m3308a("sdk_version"))) {
                    jSONObject3.put("sdk_version", jSONObject2.getString(C7063b.m3308a("sdk_version")));
                }
                if (jSONObject2.has(C7063b.m3308a("device_id"))) {
                    jSONObject3.put("device_id", jSONObject2.getString(C7063b.m3308a("device_id")));
                }
                if (jSONObject2.has(C7063b.m3308a("device_model"))) {
                    jSONObject3.put("device_model", jSONObject2.getString(C7063b.m3308a("device_model")));
                }
                if (jSONObject2.has(C7063b.m3308a("version_code"))) {
                    jSONObject3.put("version", jSONObject2.getInt(C7063b.m3308a("version_code")));
                }
                if (jSONObject2.has(C7063b.m3308a("appkey"))) {
                    jSONObject3.put("appkey", jSONObject2.getString(C7063b.m3308a("appkey")));
                }
                if (jSONObject2.has(C7063b.m3308a("channel"))) {
                    jSONObject3.put("channel", jSONObject2.getString(C7063b.m3308a("channel")));
                }
                if (jSONObject3.length() > 0) {
                    MLog.m3299d("本次启动基础信息:" + jSONObject3.toString());
                    jSONObject3 = new JSONObject();
                }
            }
            jSONObject3.length();
        } catch (Throwable th) {
            MLog.m3289e(th);
        }
    }

    /* renamed from: f */
    private void m3703f(Object obj) {
        try {
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject != null && jSONObject.length() > 0) {
                long j = jSONObject.getLong("ts");
                m3720b(f27480a);
                m3711d();
                String[] m4160a = C6791c.m4160a(f27480a);
                if (m4160a == null || TextUtils.isEmpty(m4160a[0]) || TextUtils.isEmpty(m4160a[1])) {
                    return;
                }
                C6937u.m3645a().m3643a(f27480a, j);
                String m3606c = C6943y.m3616a().m3606c(f27480a);
                UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> onProfileSignIn: force generate new session: session id = " + m3606c);
                boolean m3635b = C6937u.m3645a().m3635b(f27480a, j, false);
                C6791c.m4158b(f27480a);
                C6937u.m3645a().m3642a(f27480a, j, true);
                if (!m3635b) {
                    return;
                }
                C6937u.m3645a().m3636b(f27480a, j);
            }
        } catch (Throwable th) {
            if (!MLog.DEBUG) {
                return;
            }
            MLog.m3291e(" Excepthon  in  onProfileSignOff", th);
        }
    }

    /* renamed from: f */
    private void m3702f(JSONObject jSONObject) {
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        try {
            if (!jSONObject.getJSONObject(C7063b.m3308a("header")).has(C6889d.f27230aB)) {
                if (jSONObject.has("content")) {
                    jSONObject = jSONObject.getJSONObject("content");
                }
                if (jSONObject.has(C7063b.m3308a("analytics")) && (optJSONObject = jSONObject.optJSONObject(C7063b.m3308a("analytics"))) != null && optJSONObject.length() > 0 && optJSONObject.has(C6889d.f27275n)) {
                    C6910i.m3802a(f27480a).m3790a(true, false);
                }
                C6910i.m3802a(f27480a).m3789b();
                return;
            }
            if (jSONObject.has("content")) {
                jSONObject = jSONObject.getJSONObject("content");
            }
            if (jSONObject.has(C7063b.m3308a("analytics"))) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(C7063b.m3308a("analytics"));
                if (jSONObject2.has(C6889d.f27275n) && (optJSONObject2 = jSONObject2.getJSONArray(C6889d.f27275n).optJSONObject(0)) != null) {
                    String optString = optJSONObject2.optString("id");
                    if (!TextUtils.isEmpty(optString)) {
                        UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> removeAllInstantData: really delete instant session data");
                        C6910i.m3802a(f27480a).m3788b(optString);
                    }
                }
            }
            C6910i.m3802a(f27480a).m3789b();
            UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> removeAllInstantData: send INSTANT_SESSION_START_CONTINUE event because OVERSIZE.");
            Context context = f27480a;
            UMWorkDispatch.sendEvent(context, C6924a.f27522l, CoreProtocol.getInstance(context), null);
        } catch (Exception unused) {
        }
    }

    /* renamed from: g */
    private void m3700g(Object obj) {
        try {
            m3720b(f27480a);
            m3711d();
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject != null && jSONObject.length() > 0) {
                String string = jSONObject.getString(C6889d.f27214M);
                String string2 = jSONObject.getString("uid");
                long j = jSONObject.getLong("ts");
                String[] m4160a = C6791c.m4160a(f27480a);
                if (m4160a != null && string.equals(m4160a[0]) && string2.equals(m4160a[1])) {
                    return;
                }
                C6937u.m3645a().m3643a(f27480a, j);
                String m3606c = C6943y.m3616a().m3606c(f27480a);
                boolean m3635b = C6937u.m3645a().m3635b(f27480a, j, false);
                C6791c.m4159a(f27480a, string, string2);
                UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> onProfileSignIn: force generate new session: session id = " + m3606c);
                C6937u.m3645a().m3642a(f27480a, j, true);
                if (!m3635b) {
                    return;
                }
                C6937u.m3645a().m3636b(f27480a, j);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: g */
    private void m3699g(JSONObject jSONObject) {
        Context context;
        JSONObject optJSONObject;
        try {
            if (jSONObject.getJSONObject(C7063b.m3308a("header")).has(C6889d.f27230aB)) {
                if (jSONObject.has("content")) {
                    jSONObject = jSONObject.getJSONObject("content");
                }
                if (!jSONObject.has(C7063b.m3308a("analytics"))) {
                    return;
                }
                if (!jSONObject.getJSONObject(C7063b.m3308a("analytics")).has(C6889d.f27275n)) {
                    UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> Error, Should not go to this branch.");
                    return;
                }
                C6910i.m3802a(f27480a).m3772i();
                C6910i.m3802a(f27480a).m3773h();
                C6910i.m3802a(f27480a).m3782b(true, false);
                context = f27480a;
            } else {
                if (jSONObject.has("content")) {
                    jSONObject = jSONObject.getJSONObject("content");
                }
                if (jSONObject.has(C7063b.m3308a("analytics")) && (optJSONObject = jSONObject.optJSONObject(C7063b.m3308a("analytics"))) != null && optJSONObject.length() > 0) {
                    if (optJSONObject.has(C6889d.f27275n)) {
                        C6910i.m3802a(f27480a).m3782b(true, false);
                    }
                    if (optJSONObject.has("ekv") || optJSONObject.has(C6889d.f27221T)) {
                        C6910i.m3802a(f27480a).m3773h();
                    }
                    if (optJSONObject.has("error")) {
                        C6910i.m3802a(f27480a).m3772i();
                    }
                }
                context = f27480a;
            }
            C6910i.m3802a(context).m3803a();
        } catch (Exception unused) {
        }
    }

    /* renamed from: h */
    private static void m3698h() {
        try {
            Class<?> cls = Class.forName(f27489x);
            f27490y = cls;
            Method declaredMethod = cls.getDeclaredMethod("setPuidAndProvider", String.class, String.class);
            if (declaredMethod == null) {
                return;
            }
            f27491z = declaredMethod;
        } catch (Throwable unused) {
        }
    }

    /* renamed from: h */
    private void m3697h(Object obj) {
        try {
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject == null || jSONObject.length() <= 0 || !jSONObject.has("__ii")) {
                return;
            }
            String optString = jSONObject.optString("__ii");
            jSONObject.remove("__ii");
            if (TextUtils.isEmpty(optString)) {
                return;
            }
            C6910i.m3802a(f27480a).m3799a(optString, obj.toString(), 2);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: i */
    private void m3696i() {
        JSONObject m3721b = m3721b(UMEnvelopeBuild.maxDataSpace(f27480a));
        if (m3721b == null || m3721b.length() < 1) {
            return;
        }
        JSONObject jSONObject = (JSONObject) m3721b.opt("header");
        JSONObject jSONObject2 = (JSONObject) m3721b.opt("content");
        if (f27480a == null || jSONObject == null || jSONObject2 == null) {
            return;
        }
        UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> constructInstantMessage: request build envelope.");
        JSONObject buildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(f27480a, jSONObject, jSONObject2);
        if (buildEnvelopeWithExtHeader == null) {
            return;
        }
        try {
            if (buildEnvelopeWithExtHeader.has("exception")) {
                UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "Build envelope error code: " + buildEnvelopeWithExtHeader.getInt("exception"));
            }
        } catch (Throwable unused) {
        }
        if (UMConfigure.isDebugLog()) {
            m3705e(buildEnvelopeWithExtHeader);
        }
        m3719b((Object) buildEnvelopeWithExtHeader);
    }

    /* renamed from: j */
    private void m3695j() {
        JSONObject buildEnvelopeWithExtHeader;
        JSONObject m3733a = m3733a(UMEnvelopeBuild.maxDataSpace(f27480a));
        if (m3733a == null || m3733a.length() < 1) {
            return;
        }
        JSONObject jSONObject = (JSONObject) m3733a.opt("header");
        JSONObject jSONObject2 = (JSONObject) m3733a.opt("content");
        Context context = f27480a;
        if (context == null || jSONObject == null || jSONObject2 == null || (buildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(context, jSONObject, jSONObject2)) == null) {
            return;
        }
        try {
            if (buildEnvelopeWithExtHeader.has("exception")) {
                UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "Build envelope error code: " + buildEnvelopeWithExtHeader.getInt("exception"));
            }
        } catch (Throwable unused) {
        }
        if (UMConfigure.isDebugLog()) {
            m3709d(buildEnvelopeWithExtHeader);
        }
        m3730a((Object) buildEnvelopeWithExtHeader);
    }

    /* renamed from: k */
    private JSONObject m3694k() {
        JSONObject m3693l = m3693l();
        if (m3693l != null) {
            try {
                m3693l.put("st", SdkVersion.MINI_VERSION);
            } catch (Throwable unused) {
            }
        }
        return m3693l;
    }

    /* renamed from: l */
    private JSONObject m3693l() {
        String m3308a;
        JSONObject jSONObject = new JSONObject();
        try {
            if (AnalyticsConfig.mWrapperType != null && AnalyticsConfig.mWrapperVersion != null) {
                jSONObject.put(C7063b.m3308a("wrapper_version"), AnalyticsConfig.mWrapperVersion);
                jSONObject.put(C7063b.m3308a("wrapper_type"), AnalyticsConfig.mWrapperType);
            }
            int verticalType = AnalyticsConfig.getVerticalType(f27480a);
            jSONObject.put(C7063b.m3308a(C6889d.f27270i), verticalType);
            String str = "9.4.7";
            if (verticalType == 1) {
                String gameSdkVersion = AnalyticsConfig.getGameSdkVersion(f27480a);
                if (!TextUtils.isEmpty(gameSdkVersion)) {
                    str = gameSdkVersion;
                }
                m3308a = C7063b.m3308a("sdk_version");
            } else {
                m3308a = C7063b.m3308a("sdk_version");
            }
            jSONObject.put(m3308a, str);
            String MD5 = HelperUtils.MD5(AnalyticsConfig.getSecretKey(f27480a));
            if (!TextUtils.isEmpty(MD5)) {
                jSONObject.put(C7063b.m3308a("secret"), MD5);
            }
            String imprintProperty = UMEnvelopeBuild.imprintProperty(f27480a, "pr_ve", null);
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f27480a);
            String imprintProperty2 = UMEnvelopeBuild.imprintProperty(f27480a, C6889d.f27250an, "");
            if (!TextUtils.isEmpty(imprintProperty2)) {
                if (AnalyticsConfig.CLEAR_EKV_BL) {
                    jSONObject.put(C7063b.m3308a(C6889d.f27252ap), "");
                } else {
                    jSONObject.put(C7063b.m3308a(C6889d.f27252ap), imprintProperty2);
                }
            }
            String imprintProperty3 = UMEnvelopeBuild.imprintProperty(f27480a, C6889d.f27251ao, "");
            if (!TextUtils.isEmpty(imprintProperty3)) {
                if (AnalyticsConfig.CLEAR_EKV_WL) {
                    jSONObject.put(C7063b.m3308a(C6889d.f27253aq), "");
                } else {
                    jSONObject.put(C7063b.m3308a(C6889d.f27253aq), imprintProperty3);
                }
            }
            jSONObject.put(C7063b.m3308a(C6889d.f27244ah), "1.0.0");
            if (m3686s()) {
                jSONObject.put(C7063b.m3308a(C6889d.f27246aj), SdkVersion.MINI_VERSION);
                if (sharedPreferences != null) {
                    sharedPreferences.edit().putLong(f27482m, 0L).commit();
                }
            }
            jSONObject.put(C7063b.m3308a(C6889d.f27273l), m3692m());
            jSONObject.put(C7063b.m3308a(C6889d.f27274m), m3691n());
            if (sharedPreferences != null) {
                String string = sharedPreferences.getString("vers_name", "");
                if (!TextUtils.isEmpty(string)) {
                    String format = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(System.currentTimeMillis()));
                    if (TextUtils.isEmpty(imprintProperty)) {
                        jSONObject.put(C7063b.m3308a(C6889d.f27273l), sharedPreferences.getString("vers_pre_version", "0"));
                        jSONObject.put(C7063b.m3308a(C6889d.f27274m), sharedPreferences.getString("vers_date", format));
                    }
                    sharedPreferences.edit().putString("pre_version", string).putString("cur_version", DeviceConfig.getAppVersionName(f27480a)).putString("pre_date", format).remove("vers_name").remove("vers_code").remove("vers_date").remove("vers_pre_version").commit();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject;
    }

    /* renamed from: m */
    private String m3692m() {
        String str = null;
        try {
            str = UMEnvelopeBuild.imprintProperty(f27480a, "pr_ve", null);
            if (TextUtils.isEmpty(str)) {
                if (!TextUtils.isEmpty(this.f27494d)) {
                    return this.f27494d;
                }
                if (this.f27493c == null) {
                    this.f27493c = PreferenceWrapper.getDefault(f27480a);
                }
                String string = this.f27493c.getString("pre_version", "");
                String appVersionName = DeviceConfig.getAppVersionName(f27480a);
                if (TextUtils.isEmpty(string)) {
                    this.f27493c.edit().putString("pre_version", "0").putString("cur_version", appVersionName).commit();
                    str = "0";
                } else {
                    String string2 = this.f27493c.getString("cur_version", "");
                    if (!appVersionName.equals(string2)) {
                        this.f27493c.edit().putString("pre_version", string2).putString("cur_version", appVersionName).commit();
                        str = string2;
                    } else {
                        str = string;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        this.f27494d = str;
        return str;
    }

    /* renamed from: n */
    private String m3691n() {
        String str = null;
        try {
            str = UMEnvelopeBuild.imprintProperty(f27480a, "ud_da", null);
            if (TextUtils.isEmpty(str)) {
                if (!TextUtils.isEmpty(this.f27495e)) {
                    return this.f27495e;
                }
                if (this.f27493c == null) {
                    this.f27493c = PreferenceWrapper.getDefault(f27480a);
                }
                String string = this.f27493c.getString("pre_date", "");
                if (TextUtils.isEmpty(string)) {
                    string = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(System.currentTimeMillis()));
                    this.f27493c.edit().putString("pre_date", string).commit();
                } else {
                    String format = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(System.currentTimeMillis()));
                    if (!string.equals(format)) {
                        this.f27493c.edit().putString("pre_date", format).commit();
                        str = format;
                    }
                }
                str = string;
            }
        } catch (Throwable unused) {
        }
        this.f27495e = str;
        return str;
    }

    /* renamed from: o */
    private void m3690o() {
        try {
            this.f27499i = 0;
            this.f27500j = 0;
            this.f27501k = System.currentTimeMillis();
            PreferenceWrapper.getDefault(f27480a).edit().putLong(f27484o, System.currentTimeMillis()).putInt(f27485p, 0).commit();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: p */
    private boolean m3689p() {
        try {
            if (!TextUtils.isEmpty(C6937u.m3645a().m3638b())) {
                m3720b(f27480a);
            }
            if (this.f27497g.length() <= 0) {
                return false;
            }
            for (int i = 0; i < this.f27497g.length(); i++) {
                JSONObject optJSONObject = this.f27497g.optJSONObject(i);
                if (optJSONObject != null && optJSONObject.length() > 0) {
                    String optString = optJSONObject.optString("__i");
                    if (TextUtils.isEmpty(optString) || f27488t.equals(optString)) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable unused) {
            return true;
        }
    }

    /* renamed from: q */
    private void m3688q() {
        if (this.f27497g.length() > 0) {
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < this.f27497g.length(); i++) {
                try {
                    JSONObject jSONObject = this.f27497g.getJSONObject(i);
                    if (jSONObject != null && jSONObject.length() > 0) {
                        String optString = jSONObject.optString("__i");
                        boolean isEmpty = TextUtils.isEmpty(optString);
                        String str = f27488t;
                        if (isEmpty || str.equals(optString)) {
                            String m3638b = C6937u.m3645a().m3638b();
                            if (!TextUtils.isEmpty(m3638b)) {
                                str = m3638b;
                            }
                            jSONObject.put("__i", str);
                        }
                    }
                    jSONArray.put(jSONObject);
                } catch (Throwable unused) {
                }
            }
            this.f27497g = jSONArray;
        }
    }

    /* renamed from: r */
    private void m3687r() {
        Context context;
        SharedPreferences sharedPreferences;
        try {
            if (!m3686s() || (context = f27480a) == null || (sharedPreferences = PreferenceWrapper.getDefault(context)) == null || sharedPreferences.getLong(f27481l, 0L) != 0) {
                return;
            }
            sharedPreferences.edit().putLong(f27481l, System.currentTimeMillis()).commit();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: s */
    private boolean m3686s() {
        SharedPreferences sharedPreferences;
        try {
            Context context = f27480a;
            if (context == null || (sharedPreferences = PreferenceWrapper.getDefault(context)) == null) {
                return false;
            }
            return sharedPreferences.getLong(f27482m, -1L) != 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00cb A[Catch: all -> 0x00d4, TryCatch #0 {all -> 0x00d4, blocks: (B:14:0x009f, B:17:0x00a8, B:18:0x00ad, B:20:0x00ba, B:22:0x00c0, B:23:0x00c5, B:25:0x00cb, B:26:0x00d0, B:29:0x00b1), top: B:13:0x009f }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JSONObject m3733a(long j) {
        if (TextUtils.isEmpty(C6943y.m3616a().m3605d(f27480a))) {
            return null;
        }
        JSONObject m3716b = m3716b(false);
        int m3668a = C6930r.m3669a().m3668a(f27480a);
        if (m3716b.length() > 0) {
            if (m3716b.length() == 1) {
                if (m3716b.optJSONObject(C6889d.f27213L) != null && m3668a != 3) {
                    return null;
                }
                if (!TextUtils.isEmpty(m3716b.optString("userlevel")) && m3668a != 3) {
                    return null;
                }
            } else if (m3716b.length() == 2 && m3716b.optJSONObject(C6889d.f27213L) != null && !TextUtils.isEmpty(m3716b.optString("userlevel")) && m3668a != 3) {
                return null;
            }
            String optString = m3716b.optString(C6889d.f27275n);
            String optString2 = m3716b.optString(C6889d.f27221T);
            String optString3 = m3716b.optString("ekv");
            if (TextUtils.isEmpty(optString) && TextUtils.isEmpty(optString2) && !TextUtils.isEmpty(optString3) && m3725a(m3716b)) {
                return null;
            }
        } else if (m3668a != 3) {
            return null;
        }
        JSONObject m3693l = m3693l();
        if (m3693l != null) {
            m3713c(m3693l);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (m3668a != 3) {
                if (m3716b.length() > 0) {
                }
                if (m3693l != null && m3693l.length() > 0) {
                    jSONObject.put("header", m3693l);
                }
                if (jSONObject2.length() > 0) {
                    jSONObject.put("content", jSONObject2);
                }
                return m3724a(jSONObject, j);
            }
            m3716b = new JSONObject();
            jSONObject2.put("analytics", m3716b);
            if (m3693l != null) {
                jSONObject.put("header", m3693l);
            }
            if (jSONObject2.length() > 0) {
            }
            return m3724a(jSONObject, j);
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    /* renamed from: a */
    public void m3734a() {
        if (f27480a != null) {
            synchronized (this.f27505w) {
                if (this.f27503u) {
                    UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> network is now available, rebuild instant session data packet.");
                    Context context = f27480a;
                    UMWorkDispatch.sendEvent(context, C6924a.f27522l, CoreProtocol.getInstance(context), null);
                }
            }
            synchronized (this.f27505w) {
                if (this.f27504v) {
                    Context context2 = f27480a;
                    UMWorkDispatch.sendEvent(context2, C6924a.f27523m, CoreProtocol.getInstance(context2), null);
                }
            }
        }
    }

    /* renamed from: a */
    public void m3730a(Object obj) {
        if (obj != null) {
            try {
                JSONObject jSONObject = (JSONObject) obj;
                if (jSONObject.length() <= 0) {
                    return;
                }
                if (jSONObject.has("exception") && 101 == jSONObject.getInt("exception")) {
                    return;
                }
                m3699g(jSONObject);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public void m3729a(Object obj, int i) {
        UMProcessDBHelper uMProcessDBHelper;
        String subProcessName;
        JSONArray jSONArray;
        if (!AnalyticsConfig.enable) {
            return;
        }
        try {
            switch (i) {
                case C6924a.f27511a /* 4097 */:
                    if (!UMUtils.isMainProgress(f27480a)) {
                        uMProcessDBHelper = UMProcessDBHelper.getInstance(f27480a);
                        subProcessName = UMFrUtils.getSubProcessName(f27480a);
                        jSONArray = new JSONArray();
                        uMProcessDBHelper.insertEventsInSubProcess(subProcessName, jSONArray.put(obj));
                        return;
                    }
                    if (obj != null) {
                        m3706e(obj);
                    }
                    if (f27488t.equals(((JSONObject) obj).optString("__i"))) {
                        return;
                    }
                    m3723a(false);
                    return;
                case C6924a.f27512b /* 4098 */:
                    if (obj != null) {
                        m3706e(obj);
                    }
                    if (f27488t.equals(((JSONObject) obj).optString("__i"))) {
                        return;
                    }
                    m3723a(false);
                    return;
                case C6924a.f27513c /* 4099 */:
                    C6940v.m3625a(f27480a);
                    return;
                case C6924a.f27514d /* 4100 */:
                    C6916l.m3753c(f27480a);
                    return;
                case C6924a.f27515e /* 4101 */:
                    UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> PROFILE_SIGNIN");
                    m3728a((Object) null, true);
                    m3700g(obj);
                    return;
                case C6924a.f27516f /* 4102 */:
                    UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> PROFILE_SIGNOFF");
                    m3728a((Object) null, true);
                    m3703f(obj);
                    return;
                case C6924a.f27517g /* 4103 */:
                    UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> START_SESSION");
                    C6937u.m3645a().m3641a(f27480a, obj);
                    synchronized (this.f27505w) {
                        this.f27504v = true;
                    }
                    return;
                case C6924a.f27518h /* 4104 */:
                    C6937u.m3645a().m3631c(f27480a, obj);
                    return;
                case C6924a.f27519i /* 4105 */:
                    m3711d();
                    return;
                case C6924a.f27520j /* 4106 */:
                    m3697h(obj);
                    return;
                default:
                    switch (i) {
                        case 4352:
                            UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> INSTANT_SESSION_START");
                            C6937u.m3645a().m3634b(f27480a, obj);
                            synchronized (this.f27505w) {
                                this.f27503u = true;
                            }
                            return;
                        case C6924a.f27522l /* 4353 */:
                            m3728a(obj, true);
                            return;
                        case C6924a.f27523m /* 4354 */:
                            m3715c();
                            return;
                        case C6924a.f27524n /* 4355 */:
                            if (UMUtils.isMainProgress(f27480a)) {
                                if (obj == null) {
                                    return;
                                }
                                m3706e(obj);
                                m3711d();
                                return;
                            }
                            uMProcessDBHelper = UMProcessDBHelper.getInstance(f27480a);
                            subProcessName = UMFrUtils.getSubProcessName(f27480a);
                            jSONArray = new JSONArray();
                            uMProcessDBHelper.insertEventsInSubProcess(subProcessName, jSONArray.put(obj));
                            return;
                        case C6924a.f27525o /* 4356 */:
                            if (obj == null || f27490y == null || f27491z == null) {
                                return;
                            }
                            UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> PROFILE_CHANGE_NOTIFY");
                            String str = "";
                            String str2 = "";
                            if (!(obj instanceof JSONObject)) {
                                return;
                            }
                            JSONObject jSONObject = (JSONObject) obj;
                            if (jSONObject.has("uid") && jSONObject.has(C6889d.f27214M)) {
                                str = jSONObject.getString(C6889d.f27214M);
                                str2 = jSONObject.getString("uid");
                            }
                            m3727a(str2, str);
                            return;
                        default:
                            switch (i) {
                                case C6924a.f27528r /* 8195 */:
                                    C6788b.m4213a().m4196a(obj);
                                    return;
                                case C6924a.f27529s /* 8196 */:
                                    C6788b.m4213a().m4162m();
                                    return;
                                case C6924a.f27530t /* 8197 */:
                                    C6788b.m4213a().m4164k();
                                    return;
                                default:
                                    switch (i) {
                                        case C6924a.f27531u /* 8199 */:
                                        case C6924a.f27532v /* 8200 */:
                                            C6788b.m4213a().m4187b(obj);
                                            return;
                                        case C6924a.f27533w /* 8201 */:
                                            C6788b.m4213a().m4187b((Object) null);
                                            return;
                                        default:
                                            switch (i) {
                                                case C6924a.f27534x /* 8208 */:
                                                    UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> receive DELAY_BUILD_ENVELOPE event.");
                                                    Context context = f27480a;
                                                    UMWorkDispatch.sendEvent(context, C6924a.f27535y, CoreProtocol.getInstance(context), null);
                                                    Context context2 = f27480a;
                                                    UMWorkDispatch.sendEvent(context2, C6924a.f27523m, CoreProtocol.getInstance(context2), null);
                                                    return;
                                                case C6924a.f27535y /* 8209 */:
                                                    m3728a(obj, false);
                                                    return;
                                                case C6924a.f27536z /* 8210 */:
                                                    UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> recv BUILD_ENVELOPE_IMMEDIATELY.");
                                                    if (!UMUtils.isMainProgress(f27480a) || (this.f27492b.m3679c() instanceof ReportPolicy.ReportQuasiRealtime)) {
                                                        return;
                                                    }
                                                    m3723a(true);
                                                    return;
                                                default:
                                                    switch (i) {
                                                        case C6924a.f27508C /* 8213 */:
                                                            if (!FieldManager.allow(C7143b.f28951E)) {
                                                                return;
                                                            }
                                                            if (DeviceConfig.getGlobleActivity(f27480a) != null) {
                                                                C6937u.m3637b(f27480a);
                                                            }
                                                            Context context3 = f27480a;
                                                            UMWorkDispatch.sendEventEx(context3, C6924a.f27508C, CoreProtocol.getInstance(context3), null, 5000L);
                                                            return;
                                                        case C6924a.f27509D /* 8214 */:
                                                            if (obj == null || !(obj instanceof JSONObject)) {
                                                                return;
                                                            }
                                                            String optString = ((JSONObject) obj).optString(AnalyticsConfig.RTD_START_TIME);
                                                            String optString2 = ((JSONObject) obj).optString(AnalyticsConfig.RTD_PERIOD);
                                                            String optString3 = ((JSONObject) obj).optString("debugkey");
                                                            if (TextUtils.isEmpty(optString) || TextUtils.isEmpty(optString2) || TextUtils.isEmpty(optString3)) {
                                                                return;
                                                            }
                                                            C6983b.m3536a(f27480a, AnalyticsConfig.RTD_SP_FILE, AnalyticsConfig.RTD_START_TIME, optString);
                                                            C6983b.m3536a(f27480a, AnalyticsConfig.RTD_SP_FILE, AnalyticsConfig.RTD_PERIOD, optString2);
                                                            C6983b.m3536a(f27480a, AnalyticsConfig.RTD_SP_FILE, "debugkey", optString3);
                                                            return;
                                                        case C6924a.f27510E /* 8215 */:
                                                            C6983b.m3538a(f27480a, AnalyticsConfig.RTD_SP_FILE);
                                                            return;
                                                        default:
                                                            return;
                                                    }
                                            }
                                    }
                            }
                    }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public void m3728a(Object obj, boolean z) {
        if (z) {
            if (!m3708d(true)) {
                return;
            }
        } else if (!UMEnvelopeBuild.isOnline(f27480a) || !m3708d(true)) {
            return;
        }
        m3696i();
    }

    /* renamed from: a */
    public void m3723a(boolean z) {
        String str;
        if (m3712c(z)) {
            if (this.f27492b.m3679c() instanceof ReportPolicy.ReportQuasiRealtime) {
                if (z) {
                    if (!UMEnvelopeBuild.isOnline(f27480a)) {
                        return;
                    }
                    str = "--->>> send session start in policy ReportQuasiRealtime.";
                } else if (!UMEnvelopeBuild.isReadyBuild(f27480a, UMLogDataProtocol.UMBusinessType.U_APP)) {
                    return;
                } else {
                    str = "--->>> send normal data in policy ReportQuasiRealtime.";
                }
            } else if (!UMEnvelopeBuild.isReadyBuild(f27480a, UMLogDataProtocol.UMBusinessType.U_APP)) {
                return;
            } else {
                str = "--->>> constructMessage()";
            }
            UMRTLog.m3487i(UMRTLog.RTLOG_TAG, str);
            m3695j();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00c4 A[Catch: all -> 0x00cd, TryCatch #0 {all -> 0x00cd, blocks: (B:34:0x00a1, B:35:0x00a6, B:37:0x00b3, B:39:0x00b9, B:40:0x00be, B:42:0x00c4, B:43:0x00c9, B:46:0x00aa), top: B:32:0x009f }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JSONObject m3721b(long j) {
        if (TextUtils.isEmpty(C6943y.m3616a().m3605d(UMGlobalContext.getAppContext(f27480a)))) {
            return null;
        }
        JSONObject m3783b = C6910i.m3802a(UMGlobalContext.getAppContext(f27480a)).m3783b(false);
        String[] m4160a = C6791c.m4160a(f27480a);
        if (m4160a != null && !TextUtils.isEmpty(m4160a[0]) && !TextUtils.isEmpty(m4160a[1])) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(C6889d.f27214M, m4160a[0]);
                jSONObject.put(C6889d.f27215N, m4160a[1]);
                if (jSONObject.length() > 0) {
                    m3783b.put(C6889d.f27213L, jSONObject);
                }
            } catch (Throwable unused) {
            }
        }
        int m3668a = C6930r.m3669a().m3668a(f27480a);
        if (m3783b.length() == 1 && m3783b.optJSONObject(C6889d.f27213L) != null && m3668a != 3) {
            return null;
        }
        C6930r.m3669a().m3664b(m3783b, f27480a);
        if (m3783b.length() <= 0 && m3668a != 3) {
            return null;
        }
        JSONObject m3694k = m3694k();
        if (m3694k != null) {
            m3718b(m3694k);
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            if (m3668a != 3) {
                if (m3783b.length() > 0) {
                }
                if (m3694k != null && m3694k.length() > 0) {
                    jSONObject2.put("header", m3694k);
                }
                if (jSONObject3.length() > 0) {
                    jSONObject2.put("content", jSONObject3);
                }
                return m3717b(jSONObject2, j);
            }
            m3783b = new JSONObject();
            jSONObject3.put("analytics", m3783b);
            if (m3694k != null) {
                jSONObject2.put("header", m3694k);
            }
            if (jSONObject3.length() > 0) {
            }
            return m3717b(jSONObject2, j);
        } catch (Throwable unused2) {
            return jSONObject2;
        }
    }

    /* renamed from: b */
    public JSONObject m3716b(boolean z) {
        JSONArray jSONArray;
        int i;
        JSONArray jSONArray2;
        JSONObject jSONObject = null;
        try {
            jSONObject = C6910i.m3802a(f27480a).m3792a(z);
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            } else {
                try {
                    if (jSONObject.has(C6889d.f27275n)) {
                        JSONArray jSONArray3 = jSONObject.getJSONArray(C6889d.f27275n);
                        JSONArray jSONArray4 = new JSONArray();
                        int i2 = 0;
                        while (i2 < jSONArray3.length()) {
                            JSONObject jSONObject2 = (JSONObject) jSONArray3.get(i2);
                            JSONArray optJSONArray = jSONObject2.optJSONArray(C6889d.f27281t);
                            JSONArray optJSONArray2 = jSONObject2.optJSONArray(C6889d.f27282u);
                            if (optJSONArray == null && optJSONArray2 != null) {
                                jSONObject2.put(C6889d.f27281t, optJSONArray2);
                                jSONObject2.remove(C6889d.f27282u);
                            }
                            if (optJSONArray != null && optJSONArray2 != null) {
                                ArrayList<JSONObject> arrayList = new ArrayList();
                                for (int i3 = 0; i3 < optJSONArray.length(); i3++) {
                                    arrayList.add((JSONObject) optJSONArray.get(i3));
                                }
                                for (int i4 = 0; i4 < optJSONArray2.length(); i4++) {
                                    arrayList.add((JSONObject) optJSONArray2.get(i4));
                                }
                                JSONArraySortUtil jSONArraySortUtil = new JSONArraySortUtil();
                                jSONArraySortUtil.setCompareKey(C6889d.f27285x);
                                Collections.sort(arrayList, jSONArraySortUtil);
                                JSONArray jSONArray5 = new JSONArray();
                                for (JSONObject jSONObject3 : arrayList) {
                                    jSONArray5.put(jSONObject3);
                                }
                                jSONObject2.put(C6889d.f27281t, jSONArray5);
                                jSONObject2.remove(C6889d.f27282u);
                            }
                            if (jSONObject2.has(C6889d.f27281t)) {
                                JSONArray optJSONArray3 = jSONObject2.optJSONArray(C6889d.f27281t);
                                int i5 = 0;
                                while (i5 < optJSONArray3.length()) {
                                    JSONObject jSONObject4 = optJSONArray3.getJSONObject(i5);
                                    if (jSONObject4.has(C6889d.f27285x)) {
                                        jSONArray2 = jSONArray3;
                                        jSONObject4.put("ts", jSONObject4.getLong(C6889d.f27285x));
                                        jSONObject4.remove(C6889d.f27285x);
                                    } else {
                                        jSONArray2 = jSONArray3;
                                    }
                                    i5++;
                                    jSONArray3 = jSONArray2;
                                }
                                jSONArray = jSONArray3;
                                jSONObject2.put(C6889d.f27281t, optJSONArray3);
                                i = optJSONArray3.length();
                            } else {
                                jSONArray = jSONArray3;
                                i = 0;
                            }
                            jSONObject2.put(C6889d.f27287z, i);
                            jSONArray4.put(jSONObject2);
                            i2++;
                            jSONArray3 = jSONArray;
                        }
                        jSONObject.put(C6889d.f27275n, jSONArray4);
                    }
                } catch (Exception e) {
                    MLog.m3293e("merge pages error");
                    e.printStackTrace();
                }
            }
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f27480a);
            if (sharedPreferences != null) {
                String string = sharedPreferences.getString("userlevel", "");
                if (!TextUtils.isEmpty(string)) {
                    jSONObject.put("userlevel", string);
                }
            }
            String[] m4160a = C6791c.m4160a(f27480a);
            if (m4160a != null && !TextUtils.isEmpty(m4160a[0]) && !TextUtils.isEmpty(m4160a[1])) {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put(C6889d.f27214M, m4160a[0]);
                jSONObject5.put(C6889d.f27215N, m4160a[1]);
                if (jSONObject5.length() > 0) {
                    jSONObject.put(C6889d.f27213L, jSONObject5);
                }
            }
            if (ABTest.getService(f27480a).isInTest()) {
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put(ABTest.getService(f27480a).getTestName(), ABTest.getService(f27480a).getGroupInfo());
                jSONObject.put(C6889d.f27212K, jSONObject6);
            }
            C6930r.m3669a().m3667a(jSONObject, f27480a);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* renamed from: b */
    public void m3722b() {
    }

    /* renamed from: b */
    public void m3720b(Context context) {
        try {
            C6910i.m3802a(context).m3778d();
            m3688q();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public void m3719b(Object obj) {
        if (obj != null) {
            try {
                JSONObject jSONObject = (JSONObject) obj;
                if (jSONObject.length() <= 0) {
                    return;
                }
                if (jSONObject.has("exception") && 101 == jSONObject.getInt("exception")) {
                    return;
                }
                m3702f(jSONObject);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: c */
    public void m3715c() {
        m3720b(f27480a);
        m3711d();
        m3723a(true);
    }

    /* renamed from: c */
    public void m3714c(Object obj) {
        m3720b(f27480a);
        m3711d();
        if (m3708d(false)) {
            m3695j();
        }
    }

    /* renamed from: d */
    public void m3711d() {
        try {
            if (this.f27497g.length() > 0) {
                UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>>*** flushMemoryData: 事件落库。");
                C6910i.m3802a(f27480a).m3795a(this.f27497g);
                this.f27497g = new JSONArray();
            }
            PreferenceWrapper.getDefault(f27480a).edit().putLong(f27483n, this.f27501k).putInt(f27486q, this.f27499i).putInt(f27487r, this.f27500j).commit();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: d */
    public void m3710d(Object obj) {
        m3687r();
        m3692m();
        m3691n();
        m3723a(true);
    }

    /* renamed from: e */
    public void m3707e() {
        if (m3708d(false)) {
            m3695j();
        }
    }

    /* renamed from: f */
    public long m3704f() {
        SharedPreferences sharedPreferences;
        try {
            Context context = f27480a;
            if (context == null || (sharedPreferences = PreferenceWrapper.getDefault(context)) == null) {
                return 0L;
            }
            long j = sharedPreferences.getLong(f27481l, 0L);
            if (j == 0) {
                try {
                    long currentTimeMillis = System.currentTimeMillis();
                    sharedPreferences.edit().putLong(f27481l, currentTimeMillis).commit();
                    return currentTimeMillis;
                } catch (Throwable unused) {
                }
            }
            return j;
        } catch (Throwable unused2) {
            return 0L;
        }
    }
}
