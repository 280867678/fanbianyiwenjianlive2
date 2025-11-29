package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.C6446b;
import com.umeng.analytics.C6449c;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.process.UMProcessDBHelper;
import com.umeng.common.C6641b;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.C6721b;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.common.ReportPolicy;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.statistics.internal.StatTracer;
import com.umeng.commonsdk.statistics.noise.ABTest;
import com.umeng.commonsdk.statistics.noise.Defcon;
import com.umeng.commonsdk.utils.C6801b;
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
/* loaded from: classes.dex */
public class C6580o {

    /* renamed from: a */
    private static Context f26722a = null;

    /* renamed from: l */
    private static final String f26723l = "first_activate_time";

    /* renamed from: m */
    private static final String f26724m = "ana_is_f";

    /* renamed from: n */
    private static final String f26725n = "thtstart";

    /* renamed from: o */
    private static final String f26726o = "dstk_last_time";

    /* renamed from: p */
    private static final String f26727p = "dstk_cnt";

    /* renamed from: q */
    private static final String f26728q = "gkvc";

    /* renamed from: r */
    private static final String f26729r = "ekvc";

    /* renamed from: t */
    private static final String f26730t = "-1";

    /* renamed from: x */
    private static final String f26731x = "com.umeng.umcrash.UMCrashUtils";

    /* renamed from: y */
    private static Class<?> f26732y;

    /* renamed from: z */
    private static Method f26733z;

    /* renamed from: b */
    private C6584c f26734b;

    /* renamed from: c */
    private SharedPreferences f26735c;

    /* renamed from: d */
    private String f26736d;

    /* renamed from: e */
    private String f26737e;

    /* renamed from: f */
    private int f26738f;

    /* renamed from: g */
    private JSONArray f26739g;

    /* renamed from: h */
    private final int f26740h;

    /* renamed from: i */
    private int f26741i;

    /* renamed from: j */
    private int f26742j;

    /* renamed from: k */
    private long f26743k;

    /* renamed from: s */
    private final long f26744s;

    /* renamed from: u */
    private boolean f26745u;

    /* renamed from: v */
    private boolean f26746v;

    /* renamed from: w */
    private Object f26747w;

    /* renamed from: com.umeng.analytics.pro.o$a */
    /* loaded from: classes.dex */
    public static class C6582a {

        /* renamed from: A */
        public static final int f26748A = 8211;

        /* renamed from: B */
        public static final int f26749B = 8212;

        /* renamed from: C */
        public static final int f26750C = 8213;

        /* renamed from: D */
        public static final int f26751D = 8214;

        /* renamed from: E */
        public static final int f26752E = 8215;

        /* renamed from: a */
        public static final int f26753a = 4097;

        /* renamed from: b */
        public static final int f26754b = 4098;

        /* renamed from: c */
        public static final int f26755c = 4099;

        /* renamed from: d */
        public static final int f26756d = 4100;

        /* renamed from: e */
        public static final int f26757e = 4101;

        /* renamed from: f */
        public static final int f26758f = 4102;

        /* renamed from: g */
        public static final int f26759g = 4103;

        /* renamed from: h */
        public static final int f26760h = 4104;

        /* renamed from: i */
        public static final int f26761i = 4105;

        /* renamed from: j */
        public static final int f26762j = 4106;

        /* renamed from: k */
        public static final int f26763k = 4352;

        /* renamed from: l */
        public static final int f26764l = 4353;

        /* renamed from: m */
        public static final int f26765m = 4354;

        /* renamed from: n */
        public static final int f26766n = 4355;

        /* renamed from: o */
        public static final int f26767o = 4356;

        /* renamed from: p */
        public static final int f26768p = 8193;

        /* renamed from: q */
        public static final int f26769q = 8194;

        /* renamed from: r */
        public static final int f26770r = 8195;

        /* renamed from: s */
        public static final int f26771s = 8196;

        /* renamed from: t */
        public static final int f26772t = 8197;

        /* renamed from: u */
        public static final int f26773u = 8199;

        /* renamed from: v */
        public static final int f26774v = 8200;

        /* renamed from: w */
        public static final int f26775w = 8201;

        /* renamed from: x */
        public static final int f26776x = 8208;

        /* renamed from: y */
        public static final int f26777y = 8209;

        /* renamed from: z */
        public static final int f26778z = 8210;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.analytics.pro.o$b */
    /* loaded from: classes.dex */
    public static class C6583b {

        /* renamed from: a */
        private static final C6580o f26779a = new C6580o();

        private C6583b() {
        }
    }

    /* renamed from: com.umeng.analytics.pro.o$c */
    /* loaded from: classes.dex */
    public static class C6584c {

        /* renamed from: a */
        private ReportPolicy.ReportStrategy f26780a = null;

        /* renamed from: b */
        private int f26781b = -1;

        /* renamed from: c */
        private int f26782c = -1;

        /* renamed from: d */
        private int f26783d = -1;

        /* renamed from: e */
        private int f26784e = -1;

        /* renamed from: f */
        private ABTest f26785f;

        public C6584c() {
            this.f26785f = null;
            this.f26785f = ABTest.getService(C6580o.f26722a);
        }

        /* renamed from: b */
        private ReportPolicy.ReportStrategy m3551b(int i, int i2) {
            if (i == 0) {
                ReportPolicy.ReportStrategy reportStrategy = this.f26780a;
                return reportStrategy instanceof ReportPolicy.ReportRealtime ? reportStrategy : new ReportPolicy.ReportRealtime();
            } else if (i == 1) {
                ReportPolicy.ReportStrategy reportStrategy2 = this.f26780a;
                return reportStrategy2 instanceof ReportPolicy.ReportAtLaunch ? reportStrategy2 : new ReportPolicy.ReportAtLaunch();
            } else if (i == 4) {
                ReportPolicy.ReportStrategy reportStrategy3 = this.f26780a;
                return reportStrategy3 instanceof ReportPolicy.ReportDaily ? reportStrategy3 : new ReportPolicy.ReportDaily(StatTracer.getInstance(C6580o.f26722a));
            } else if (i == 5) {
                ReportPolicy.ReportStrategy reportStrategy4 = this.f26780a;
                return reportStrategy4 instanceof ReportPolicy.ReportWifiOnly ? reportStrategy4 : new ReportPolicy.ReportWifiOnly(C6580o.f26722a);
            } else if (i == 6) {
                ReportPolicy.ReportStrategy reportStrategy5 = this.f26780a;
                if (!(reportStrategy5 instanceof ReportPolicy.ReportByInterval)) {
                    return new ReportPolicy.ReportByInterval(StatTracer.getInstance(C6580o.f26722a), i2);
                }
                ((ReportPolicy.ReportByInterval) reportStrategy5).setReportInterval(i2);
                return reportStrategy5;
            } else if (i == 8) {
                ReportPolicy.ReportStrategy reportStrategy6 = this.f26780a;
                return reportStrategy6 instanceof ReportPolicy.SmartPolicy ? reportStrategy6 : new ReportPolicy.SmartPolicy(StatTracer.getInstance(C6580o.f26722a));
            } else if (i != 11) {
                ReportPolicy.ReportStrategy reportStrategy7 = this.f26780a;
                return reportStrategy7 instanceof ReportPolicy.ReportAtLaunch ? reportStrategy7 : new ReportPolicy.ReportAtLaunch();
            } else {
                ReportPolicy.ReportStrategy reportStrategy8 = this.f26780a;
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
        public int m3554a(int i) {
            int intValue = Integer.valueOf(UMEnvelopeBuild.imprintProperty(C6580o.f26722a, "test_report_interval", C6580o.f26730t)).intValue();
            return (intValue == -1 || intValue < 90 || intValue > 86400) ? i : intValue * IjkMediaCodecInfo.RANK_MAX;
        }

        /* renamed from: a */
        public void m3555a() {
            try {
                int[] m3553a = m3553a(-1, -1);
                this.f26781b = m3553a[0];
                this.f26782c = m3553a[1];
            } catch (Throwable unused) {
            }
        }

        /* renamed from: a */
        public int[] m3553a(int i, int i2) {
            int intValue = Integer.valueOf(UMEnvelopeBuild.imprintProperty(C6580o.f26722a, "report_policy", C6580o.f26730t)).intValue();
            int intValue2 = Integer.valueOf(UMEnvelopeBuild.imprintProperty(C6580o.f26722a, "report_interval", C6580o.f26730t)).intValue();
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
        protected void m3552b() {
            ReportPolicy.ReportStrategy m3551b;
            int i;
            String str;
            Defcon service = Defcon.getService(C6580o.f26722a);
            if (service.isOpen()) {
                ReportPolicy.ReportStrategy reportStrategy = this.f26780a;
                m3551b = (reportStrategy instanceof ReportPolicy.DefconPolicy) && reportStrategy.isValid() ? this.f26780a : new ReportPolicy.DefconPolicy(StatTracer.getInstance(C6580o.f26722a), service);
            } else {
                boolean z = Integer.valueOf(UMEnvelopeBuild.imprintProperty(C6580o.f26722a, "integrated_test", C6580o.f26730t)).intValue() == 1;
                if (UMConfigure.isDebugLog() && z && !MLog.DEBUG) {
                    UMLog.mutlInfo(C6572j.f26635K, 3, "\\|", null, null);
                }
                if (MLog.DEBUG && z) {
                    m3551b = new ReportPolicy.DebugPolicy(StatTracer.getInstance(C6580o.f26722a));
                } else if (!this.f26785f.isInTest() || !"RPT".equals(this.f26785f.getTestName())) {
                    int i2 = this.f26783d;
                    int i3 = this.f26784e;
                    int i4 = this.f26781b;
                    if (i4 != -1) {
                        i3 = this.f26782c;
                        i2 = i4;
                    }
                    m3551b = m3551b(i2, i3);
                } else {
                    if (this.f26785f.getTestPolicy() == 6) {
                        if (Integer.valueOf(UMEnvelopeBuild.imprintProperty(C6580o.f26722a, "test_report_interval", C6580o.f26730t)).intValue() != -1) {
                            i = m3554a(90000);
                        } else {
                            i = this.f26782c;
                            if (i <= 0) {
                                i = this.f26784e;
                            }
                        }
                    } else {
                        i = 0;
                    }
                    m3551b = m3551b(this.f26785f.getTestPolicy(), i);
                }
            }
            this.f26780a = m3551b;
            if (UMConfigure.isDebugLog()) {
                try {
                    ReportPolicy.ReportStrategy reportStrategy2 = this.f26780a;
                    if (reportStrategy2 instanceof ReportPolicy.ReportAtLaunch) {
                        str = C6572j.f26633I;
                    } else if (reportStrategy2 instanceof ReportPolicy.ReportByInterval) {
                        UMLog.mutlInfo(C6572j.f26634J, 3, "", new String[]{"@"}, new String[]{String.valueOf(((ReportPolicy.ReportByInterval) reportStrategy2).getReportInterval() / 1000)});
                        return;
                    } else if (!(reportStrategy2 instanceof ReportPolicy.DebugPolicy)) {
                        if (!(reportStrategy2 instanceof ReportPolicy.ReportQuasiRealtime)) {
                            boolean z2 = reportStrategy2 instanceof ReportPolicy.DefconPolicy;
                            return;
                        }
                        String[] strArr = {String.valueOf(((ReportPolicy.ReportQuasiRealtime) reportStrategy2).getReportInterval() / 1000)};
                        UMLog uMLog = UMConfigure.umDebugLog;
                        UMLog.mutlInfo(C6572j.f26637M, 3, "", new String[]{"@"}, strArr);
                        return;
                    } else {
                        str = C6572j.f26636L;
                    }
                    UMLog.mutlInfo(str, 3, "", null, null);
                } catch (Throwable unused) {
                }
            }
        }

        /* renamed from: c */
        public ReportPolicy.ReportStrategy m3550c() {
            m3552b();
            return this.f26780a;
        }
    }

    /* renamed from: com.umeng.analytics.pro.o$d */
    /* loaded from: classes.dex */
    public static class C6585d {

        /* renamed from: a */
        private Map<String, Object> f26786a;

        /* renamed from: b */
        private String f26787b;

        /* renamed from: c */
        private String f26788c;

        /* renamed from: d */
        private long f26789d;

        private C6585d() {
            this.f26786a = null;
            this.f26787b = null;
            this.f26788c = null;
            this.f26789d = 0L;
        }

        public C6585d(String str, Map<String, Object> map, String str2, long j) {
            this.f26786a = null;
            this.f26787b = null;
            this.f26788c = null;
            this.f26789d = 0L;
            this.f26786a = map;
            this.f26787b = str;
            this.f26789d = j;
            this.f26788c = str2;
        }

        /* renamed from: a */
        public Map<String, Object> m3549a() {
            return this.f26786a;
        }

        /* renamed from: b */
        public String m3548b() {
            return this.f26788c;
        }

        /* renamed from: c */
        public String m3547c() {
            return this.f26787b;
        }

        /* renamed from: d */
        public long m3546d() {
            return this.f26789d;
        }
    }

    static {
        m3569h();
    }

    private C6580o() {
        this.f26734b = null;
        this.f26735c = null;
        this.f26736d = null;
        this.f26737e = null;
        this.f26738f = 10;
        this.f26739g = new JSONArray();
        this.f26740h = 5000;
        this.f26741i = 0;
        this.f26742j = 0;
        this.f26743k = 0L;
        this.f26744s = 28800000L;
        this.f26745u = false;
        this.f26746v = false;
        this.f26747w = new Object();
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f26722a);
            this.f26743k = sharedPreferences.getLong(f26725n, 0L);
            this.f26741i = sharedPreferences.getInt(f26728q, 0);
            this.f26742j = sharedPreferences.getInt(f26729r, 0);
            this.f26734b = new C6584c();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static C6580o m3602a(Context context) {
        if (f26722a == null && context != null) {
            f26722a = context.getApplicationContext();
        }
        return C6583b.f26779a;
    }

    /* renamed from: a */
    private JSONObject m3595a(JSONObject jSONObject, long j) {
        try {
            if (C6587q.m3541a(jSONObject) <= j) {
                return jSONObject;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("header");
            jSONObject2.put(C6547d.f26472aB, C6587q.m3541a(jSONObject));
            jSONObject.put("header", jSONObject2);
            return C6587q.m3543a(f26722a, j, jSONObject);
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    /* renamed from: a */
    private void m3598a(String str, String str2) {
        Method method;
        Class<?> cls = f26732y;
        if (cls == null || (method = f26733z) == null) {
            return;
        }
        try {
            method.invoke(cls, str, str2);
        } catch (Throwable unused) {
            UMRTLog.m3359e(UMRTLog.RTLOG_TAG, "--->>> reflect call setPuidAndProvider method of crash lib failed.");
        }
    }

    /* renamed from: a */
    private boolean m3603a(long j, int i) {
        if (j != 0) {
            if (System.currentTimeMillis() - j <= 28800000) {
                return i < 5000;
            }
            m3561o();
            return true;
        }
        return true;
    }

    /* renamed from: a */
    private boolean m3597a(JSONArray jSONArray) {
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
    private boolean m3596a(JSONObject jSONObject) {
        JSONArray optJSONArray = jSONObject.optJSONArray("ekv");
        int length = optJSONArray.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            try {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i2);
                Iterator<String> keys = optJSONObject.keys();
                while (keys.hasNext()) {
                    JSONArray optJSONArray2 = optJSONObject.optJSONArray(keys.next());
                    if (optJSONArray2 != null && m3597a(optJSONArray2)) {
                        i++;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return i >= length;
    }

    /* renamed from: b */
    private JSONObject m3588b(JSONObject jSONObject, long j) {
        try {
            if (C6587q.m3541a(jSONObject) <= j) {
                return jSONObject;
            }
            jSONObject = null;
            C6568i.m3673a(f26722a).m3661a(true, false);
            C6568i.m3673a(f26722a).m3660b();
            UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> Instant session packet overload !!! ");
            return null;
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    /* renamed from: b */
    private void m3589b(JSONObject jSONObject) {
        JSONObject m3646f;
        if (C6568i.m3673a(UMGlobalContext.getAppContext(f26722a)).m3652c() || (m3646f = C6568i.m3673a(UMGlobalContext.getAppContext(f26722a)).m3646f()) == null) {
            return;
        }
        String optString = m3646f.optString("__av");
        String optString2 = m3646f.optString("__vc");
        try {
            if (TextUtils.isEmpty(optString)) {
                jSONObject.put(C6721b.m3179a("app_version"), UMUtils.getAppVersionName(f26722a));
            } else {
                jSONObject.put(C6721b.m3179a("app_version"), optString);
            }
            if (TextUtils.isEmpty(optString2)) {
                jSONObject.put(C6721b.m3179a("version_code"), UMUtils.getAppVersionCode(f26722a));
            } else {
                jSONObject.put(C6721b.m3179a("version_code"), optString2);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    private void m3584c(JSONObject jSONObject) {
        Context context;
        String str;
        try {
            if (!C6568i.m3673a(f26722a).m3647e()) {
                JSONObject m3645g = C6568i.m3673a(f26722a).m3645g();
                if (m3645g == null) {
                    return;
                }
                String optString = m3645g.optString("__av");
                str = m3645g.optString("__vc");
                if (TextUtils.isEmpty(optString)) {
                    optString = UMUtils.getAppVersionName(f26722a);
                }
                jSONObject.put("app_version", optString);
                if (TextUtils.isEmpty(str)) {
                    context = f26722a;
                }
                jSONObject.put("version_code", str);
            }
            jSONObject.put("app_version", UMUtils.getAppVersionName(f26722a));
            context = f26722a;
            str = UMUtils.getAppVersionCode(context);
            jSONObject.put("version_code", str);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    private boolean m3583c(boolean z) {
        if (!m3557s() && !AnalyticsConfig.isRealTimeDebugMode()) {
            if (this.f26734b == null) {
                this.f26734b = new C6584c();
            }
            this.f26734b.m3555a();
            ReportPolicy.ReportStrategy m3550c = this.f26734b.m3550c();
            boolean shouldSendMessage = m3550c.shouldSendMessage(z);
            if (shouldSendMessage) {
                if (((m3550c instanceof ReportPolicy.ReportByInterval) || (m3550c instanceof ReportPolicy.DebugPolicy) || (m3550c instanceof ReportPolicy.ReportQuasiRealtime)) && m3560p()) {
                    m3582d();
                }
                if ((m3550c instanceof ReportPolicy.DefconPolicy) && m3560p()) {
                    m3582d();
                }
                if (UMConfigure.isDebugLog()) {
                    MLog.m3170d("数据发送策略 : " + m3550c.getClass().getSimpleName());
                }
            }
            return shouldSendMessage;
        }
        return true;
    }

    /* renamed from: d */
    private void m3580d(JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.length() <= 0) {
                return;
            }
            JSONObject jSONObject3 = new JSONObject();
            if (jSONObject.has(C6721b.m3179a("analytics"))) {
                JSONObject jSONObject4 = jSONObject.getJSONObject(C6721b.m3179a("analytics"));
                if (jSONObject4.has("ekv")) {
                    jSONObject3.put("ekv", jSONObject4.getJSONArray("ekv"));
                    if (jSONObject3.length() > 0) {
                        MLog.m3170d(AnalyticsConfig.isRealTimeDebugMode() ? "[埋点验证模式]事件:" + jSONObject3.toString() : "事件:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has(C6547d.f26463T)) {
                    jSONObject3.put(C6547d.f26463T, jSONObject4.getJSONArray(C6547d.f26463T));
                    if (jSONObject3.length() > 0) {
                        MLog.m3170d(AnalyticsConfig.isRealTimeDebugMode() ? "[埋点验证模式]游戏事件:" + jSONObject3.toString() : "游戏事件:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has("error")) {
                    jSONObject3.put("error", jSONObject4.getJSONArray("error"));
                    if (jSONObject3.length() > 0) {
                        MLog.m3170d(AnalyticsConfig.isRealTimeDebugMode() ? "[埋点验证模式]错误:" + jSONObject3.toString() : "错误:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has(C6547d.f26517n)) {
                    JSONArray jSONArray = jSONObject4.getJSONArray(C6547d.f26517n);
                    JSONArray jSONArray2 = new JSONArray();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject5 = jSONArray.getJSONObject(i);
                        if (jSONObject5 != null && jSONObject5.length() > 0) {
                            if (jSONObject5.has(C6547d.f26524u)) {
                                jSONObject5.remove(C6547d.f26524u);
                            }
                            jSONArray2.put(jSONObject5);
                        }
                    }
                    jSONObject3.put(C6547d.f26517n, jSONArray2);
                    if (jSONObject3.length() > 0) {
                        MLog.m3170d(AnalyticsConfig.isRealTimeDebugMode() ? "[埋点验证模式]会话:" + jSONObject3.toString() : "会话:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has(C6547d.f26452I)) {
                    jSONObject3.put(C6547d.f26452I, jSONObject4.getJSONObject(C6547d.f26452I));
                }
                if (jSONObject4.has(C6547d.f26455L)) {
                    jSONObject3.put(C6547d.f26455L, jSONObject4.getJSONObject(C6547d.f26455L));
                    if (jSONObject3.length() > 0) {
                        MLog.m3170d(AnalyticsConfig.isRealTimeDebugMode() ? "[埋点验证模式]账号:" + jSONObject3.toString() : "账号:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
            }
            if (jSONObject.has("dplus")) {
                jSONObject3.put("dplus", jSONObject.getJSONObject("dplus"));
            }
            if (jSONObject.has(C6721b.m3179a("header")) && (jSONObject2 = jSONObject.getJSONObject(C6721b.m3179a("header"))) != null && jSONObject2.length() > 0) {
                if (jSONObject2.has(C6721b.m3179a("sdk_version"))) {
                    jSONObject3.put("sdk_version", jSONObject2.getString(C6721b.m3179a("sdk_version")));
                }
                if (jSONObject2.has(C6721b.m3179a("device_id"))) {
                    jSONObject3.put("device_id", jSONObject2.getString(C6721b.m3179a("device_id")));
                }
                if (jSONObject2.has(C6721b.m3179a("device_model"))) {
                    jSONObject3.put("device_model", jSONObject2.getString(C6721b.m3179a("device_model")));
                }
                if (jSONObject2.has(C6721b.m3179a("version_code"))) {
                    jSONObject3.put("version", jSONObject2.getInt(C6721b.m3179a("version_code")));
                }
                if (jSONObject2.has(C6721b.m3179a("appkey"))) {
                    jSONObject3.put("appkey", jSONObject2.getString(C6721b.m3179a("appkey")));
                }
                if (jSONObject2.has(C6721b.m3179a("channel"))) {
                    jSONObject3.put("channel", jSONObject2.getString(C6721b.m3179a("channel")));
                }
                if (jSONObject3.length() > 0) {
                    MLog.m3170d("基础信息:" + jSONObject3.toString());
                    jSONObject3 = new JSONObject();
                }
            }
            jSONObject3.length();
        } catch (Throwable th) {
            MLog.m3160e(th);
        }
    }

    /* renamed from: d */
    private boolean m3579d(boolean z) {
        if (this.f26734b == null) {
            this.f26734b = new C6584c();
        }
        ReportPolicy.ReportStrategy m3550c = this.f26734b.m3550c();
        if (m3550c instanceof ReportPolicy.DefconPolicy) {
            return z ? ((ReportPolicy.DefconPolicy) m3550c).shouldSendMessageByInstant() : m3550c.shouldSendMessage(false);
        }
        return true;
    }

    /* renamed from: e */
    private void m3577e(Object obj) {
        try {
            JSONObject jSONObject = (JSONObject) obj;
            if (2050 == jSONObject.getInt("__t")) {
                if (!m3603a(this.f26743k, this.f26741i)) {
                    return;
                }
                this.f26741i++;
            } else if (2049 == jSONObject.getInt("__t")) {
                if (!m3603a(this.f26743k, this.f26742j)) {
                    return;
                }
                this.f26742j++;
            }
            if (AnalyticsConfig.isRealTimeDebugMode()) {
                if (this.f26739g == null) {
                    this.f26739g = new JSONArray();
                }
                this.f26739g.put(jSONObject);
                C6568i.m3673a(f26722a).m3666a(this.f26739g);
                this.f26739g = new JSONArray();
                return;
            }
            if (this.f26739g.length() >= this.f26738f) {
                UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>>*** 超过10个事件，事件落库。");
                C6568i.m3673a(f26722a).m3666a(this.f26739g);
                this.f26739g = new JSONArray();
            }
            if (this.f26743k == 0) {
                this.f26743k = System.currentTimeMillis();
            }
            this.f26739g.put(jSONObject);
        } catch (Throwable th) {
            MLog.m3160e(th);
        }
    }

    /* renamed from: e */
    private void m3576e(JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.length() <= 0) {
                return;
            }
            JSONObject jSONObject3 = new JSONObject();
            if (jSONObject.has(C6721b.m3179a("analytics"))) {
                JSONObject jSONObject4 = jSONObject.getJSONObject(C6721b.m3179a("analytics"));
                if (jSONObject4.has(C6547d.f26517n)) {
                    JSONArray jSONArray = jSONObject4.getJSONArray(C6547d.f26517n);
                    JSONArray jSONArray2 = new JSONArray();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject5 = jSONArray.getJSONObject(i);
                        if (jSONObject5 != null && jSONObject5.length() > 0) {
                            jSONArray2.put(jSONObject5);
                        }
                    }
                    jSONObject3.put(C6547d.f26517n, jSONArray2);
                    if (jSONObject3.length() > 0) {
                        MLog.m3170d("本次启动会话:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has(C6547d.f26455L)) {
                    jSONObject3.put(C6547d.f26455L, jSONObject4.getJSONObject(C6547d.f26455L));
                    if (jSONObject3.length() > 0) {
                        MLog.m3170d("本次启动账号:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
            }
            if (jSONObject.has(C6721b.m3179a("header")) && jSONObject.has(C6721b.m3179a("header")) && (jSONObject2 = jSONObject.getJSONObject(C6721b.m3179a("header"))) != null && jSONObject2.length() > 0) {
                if (jSONObject2.has(C6721b.m3179a("sdk_version"))) {
                    jSONObject3.put("sdk_version", jSONObject2.getString(C6721b.m3179a("sdk_version")));
                }
                if (jSONObject2.has(C6721b.m3179a("device_id"))) {
                    jSONObject3.put("device_id", jSONObject2.getString(C6721b.m3179a("device_id")));
                }
                if (jSONObject2.has(C6721b.m3179a("device_model"))) {
                    jSONObject3.put("device_model", jSONObject2.getString(C6721b.m3179a("device_model")));
                }
                if (jSONObject2.has(C6721b.m3179a("version_code"))) {
                    jSONObject3.put("version", jSONObject2.getInt(C6721b.m3179a("version_code")));
                }
                if (jSONObject2.has(C6721b.m3179a("appkey"))) {
                    jSONObject3.put("appkey", jSONObject2.getString(C6721b.m3179a("appkey")));
                }
                if (jSONObject2.has(C6721b.m3179a("channel"))) {
                    jSONObject3.put("channel", jSONObject2.getString(C6721b.m3179a("channel")));
                }
                if (jSONObject3.length() > 0) {
                    MLog.m3170d("本次启动基础信息:" + jSONObject3.toString());
                    jSONObject3 = new JSONObject();
                }
            }
            jSONObject3.length();
        } catch (Throwable th) {
            MLog.m3160e(th);
        }
    }

    /* renamed from: f */
    private void m3574f(Object obj) {
        try {
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject != null && jSONObject.length() > 0) {
                long j = jSONObject.getLong("ts");
                m3591b(f26722a);
                m3582d();
                String[] m4031a = C6449c.m4031a(f26722a);
                if (m4031a == null || TextUtils.isEmpty(m4031a[0]) || TextUtils.isEmpty(m4031a[1])) {
                    return;
                }
                C6595u.m3516a().m3514a(f26722a, j);
                String m3477c = C6601y.m3487a().m3477c(f26722a);
                UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> onProfileSignIn: force generate new session: session id = " + m3477c);
                boolean m3506b = C6595u.m3516a().m3506b(f26722a, j, false);
                C6449c.m4029b(f26722a);
                C6595u.m3516a().m3513a(f26722a, j, true);
                if (!m3506b) {
                    return;
                }
                C6595u.m3516a().m3507b(f26722a, j);
            }
        } catch (Throwable th) {
            if (!MLog.DEBUG) {
                return;
            }
            MLog.m3162e(" Excepthon  in  onProfileSignOff", th);
        }
    }

    /* renamed from: f */
    private void m3573f(JSONObject jSONObject) {
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        try {
            if (!jSONObject.getJSONObject(C6721b.m3179a("header")).has(C6547d.f26472aB)) {
                if (jSONObject.has("content")) {
                    jSONObject = jSONObject.getJSONObject("content");
                }
                if (jSONObject.has(C6721b.m3179a("analytics")) && (optJSONObject = jSONObject.optJSONObject(C6721b.m3179a("analytics"))) != null && optJSONObject.length() > 0 && optJSONObject.has(C6547d.f26517n)) {
                    C6568i.m3673a(f26722a).m3661a(true, false);
                }
                C6568i.m3673a(f26722a).m3660b();
                return;
            }
            if (jSONObject.has("content")) {
                jSONObject = jSONObject.getJSONObject("content");
            }
            if (jSONObject.has(C6721b.m3179a("analytics"))) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(C6721b.m3179a("analytics"));
                if (jSONObject2.has(C6547d.f26517n) && (optJSONObject2 = jSONObject2.getJSONArray(C6547d.f26517n).optJSONObject(0)) != null) {
                    String optString = optJSONObject2.optString("id");
                    if (!TextUtils.isEmpty(optString)) {
                        UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> removeAllInstantData: really delete instant session data");
                        C6568i.m3673a(f26722a).m3659b(optString);
                    }
                }
            }
            C6568i.m3673a(f26722a).m3660b();
            UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> removeAllInstantData: send INSTANT_SESSION_START_CONTINUE event because OVERSIZE.");
            Context context = f26722a;
            UMWorkDispatch.sendEvent(context, C6582a.f26764l, CoreProtocol.getInstance(context), null);
        } catch (Exception unused) {
        }
    }

    /* renamed from: g */
    private void m3571g(Object obj) {
        try {
            m3591b(f26722a);
            m3582d();
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject != null && jSONObject.length() > 0) {
                String string = jSONObject.getString(C6547d.f26456M);
                String string2 = jSONObject.getString("uid");
                long j = jSONObject.getLong("ts");
                String[] m4031a = C6449c.m4031a(f26722a);
                if (m4031a != null && string.equals(m4031a[0]) && string2.equals(m4031a[1])) {
                    return;
                }
                C6595u.m3516a().m3514a(f26722a, j);
                String m3477c = C6601y.m3487a().m3477c(f26722a);
                boolean m3506b = C6595u.m3516a().m3506b(f26722a, j, false);
                C6449c.m4030a(f26722a, string, string2);
                UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> onProfileSignIn: force generate new session: session id = " + m3477c);
                C6595u.m3516a().m3513a(f26722a, j, true);
                if (!m3506b) {
                    return;
                }
                C6595u.m3516a().m3507b(f26722a, j);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: g */
    private void m3570g(JSONObject jSONObject) {
        Context context;
        JSONObject optJSONObject;
        try {
            if (jSONObject.getJSONObject(C6721b.m3179a("header")).has(C6547d.f26472aB)) {
                if (jSONObject.has("content")) {
                    jSONObject = jSONObject.getJSONObject("content");
                }
                if (!jSONObject.has(C6721b.m3179a("analytics"))) {
                    return;
                }
                if (!jSONObject.getJSONObject(C6721b.m3179a("analytics")).has(C6547d.f26517n)) {
                    UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> Error, Should not go to this branch.");
                    return;
                }
                C6568i.m3673a(f26722a).m3643i();
                C6568i.m3673a(f26722a).m3644h();
                C6568i.m3673a(f26722a).m3653b(true, false);
                context = f26722a;
            } else {
                if (jSONObject.has("content")) {
                    jSONObject = jSONObject.getJSONObject("content");
                }
                if (jSONObject.has(C6721b.m3179a("analytics")) && (optJSONObject = jSONObject.optJSONObject(C6721b.m3179a("analytics"))) != null && optJSONObject.length() > 0) {
                    if (optJSONObject.has(C6547d.f26517n)) {
                        C6568i.m3673a(f26722a).m3653b(true, false);
                    }
                    if (optJSONObject.has("ekv") || optJSONObject.has(C6547d.f26463T)) {
                        C6568i.m3673a(f26722a).m3644h();
                    }
                    if (optJSONObject.has("error")) {
                        C6568i.m3673a(f26722a).m3643i();
                    }
                }
                context = f26722a;
            }
            C6568i.m3673a(context).m3674a();
        } catch (Exception unused) {
        }
    }

    /* renamed from: h */
    private static void m3569h() {
        try {
            Class<?> cls = Class.forName(f26731x);
            f26732y = cls;
            Method declaredMethod = cls.getDeclaredMethod("setPuidAndProvider", String.class, String.class);
            if (declaredMethod == null) {
                return;
            }
            f26733z = declaredMethod;
        } catch (Throwable unused) {
        }
    }

    /* renamed from: h */
    private void m3568h(Object obj) {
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
            C6568i.m3673a(f26722a).m3670a(optString, obj.toString(), 2);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: i */
    private void m3567i() {
        JSONObject m3592b = m3592b(UMEnvelopeBuild.maxDataSpace(f26722a));
        if (m3592b == null || m3592b.length() < 1) {
            return;
        }
        JSONObject jSONObject = (JSONObject) m3592b.opt("header");
        JSONObject jSONObject2 = (JSONObject) m3592b.opt("content");
        if (f26722a == null || jSONObject == null || jSONObject2 == null) {
            return;
        }
        UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> constructInstantMessage: request build envelope.");
        JSONObject buildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(f26722a, jSONObject, jSONObject2);
        if (buildEnvelopeWithExtHeader == null) {
            return;
        }
        try {
            if (buildEnvelopeWithExtHeader.has("exception")) {
                UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "Build envelope error code: " + buildEnvelopeWithExtHeader.getInt("exception"));
            }
        } catch (Throwable unused) {
        }
        if (UMConfigure.isDebugLog()) {
            m3576e(buildEnvelopeWithExtHeader);
        }
        m3590b((Object) buildEnvelopeWithExtHeader);
    }

    /* renamed from: j */
    private void m3566j() {
        JSONObject buildEnvelopeWithExtHeader;
        JSONObject m3604a = m3604a(UMEnvelopeBuild.maxDataSpace(f26722a));
        if (m3604a == null || m3604a.length() < 1) {
            return;
        }
        JSONObject jSONObject = (JSONObject) m3604a.opt("header");
        JSONObject jSONObject2 = (JSONObject) m3604a.opt("content");
        Context context = f26722a;
        if (context == null || jSONObject == null || jSONObject2 == null || (buildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(context, jSONObject, jSONObject2)) == null) {
            return;
        }
        try {
            if (buildEnvelopeWithExtHeader.has("exception")) {
                UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "Build envelope error code: " + buildEnvelopeWithExtHeader.getInt("exception"));
            }
        } catch (Throwable unused) {
        }
        if (UMConfigure.isDebugLog()) {
            m3580d(buildEnvelopeWithExtHeader);
        }
        m3601a((Object) buildEnvelopeWithExtHeader);
    }

    /* renamed from: k */
    private JSONObject m3565k() {
        JSONObject m3564l = m3564l();
        if (m3564l != null) {
            try {
                m3564l.put("st", SdkVersion.MINI_VERSION);
            } catch (Throwable unused) {
            }
        }
        return m3564l;
    }

    /* renamed from: l */
    private JSONObject m3564l() {
        String m3179a;
        JSONObject jSONObject = new JSONObject();
        try {
            if (AnalyticsConfig.mWrapperType != null && AnalyticsConfig.mWrapperVersion != null) {
                jSONObject.put(C6721b.m3179a("wrapper_version"), AnalyticsConfig.mWrapperVersion);
                jSONObject.put(C6721b.m3179a("wrapper_type"), AnalyticsConfig.mWrapperType);
            }
            int verticalType = AnalyticsConfig.getVerticalType(f26722a);
            jSONObject.put(C6721b.m3179a(C6547d.f26512i), verticalType);
            String str = "9.4.7";
            if (verticalType == 1) {
                String gameSdkVersion = AnalyticsConfig.getGameSdkVersion(f26722a);
                if (!TextUtils.isEmpty(gameSdkVersion)) {
                    str = gameSdkVersion;
                }
                m3179a = C6721b.m3179a("sdk_version");
            } else {
                m3179a = C6721b.m3179a("sdk_version");
            }
            jSONObject.put(m3179a, str);
            String MD5 = HelperUtils.MD5(AnalyticsConfig.getSecretKey(f26722a));
            if (!TextUtils.isEmpty(MD5)) {
                jSONObject.put(C6721b.m3179a("secret"), MD5);
            }
            String imprintProperty = UMEnvelopeBuild.imprintProperty(f26722a, "pr_ve", null);
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f26722a);
            String imprintProperty2 = UMEnvelopeBuild.imprintProperty(f26722a, C6547d.f26492an, "");
            if (!TextUtils.isEmpty(imprintProperty2)) {
                if (AnalyticsConfig.CLEAR_EKV_BL) {
                    jSONObject.put(C6721b.m3179a(C6547d.f26494ap), "");
                } else {
                    jSONObject.put(C6721b.m3179a(C6547d.f26494ap), imprintProperty2);
                }
            }
            String imprintProperty3 = UMEnvelopeBuild.imprintProperty(f26722a, C6547d.f26493ao, "");
            if (!TextUtils.isEmpty(imprintProperty3)) {
                if (AnalyticsConfig.CLEAR_EKV_WL) {
                    jSONObject.put(C6721b.m3179a(C6547d.f26495aq), "");
                } else {
                    jSONObject.put(C6721b.m3179a(C6547d.f26495aq), imprintProperty3);
                }
            }
            jSONObject.put(C6721b.m3179a(C6547d.f26486ah), "1.0.0");
            if (m3557s()) {
                jSONObject.put(C6721b.m3179a(C6547d.f26488aj), SdkVersion.MINI_VERSION);
                if (sharedPreferences != null) {
                    sharedPreferences.edit().putLong(f26724m, 0L).commit();
                }
            }
            jSONObject.put(C6721b.m3179a(C6547d.f26515l), m3563m());
            jSONObject.put(C6721b.m3179a(C6547d.f26516m), m3562n());
            if (sharedPreferences != null) {
                String string = sharedPreferences.getString("vers_name", "");
                if (!TextUtils.isEmpty(string)) {
                    String format = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(System.currentTimeMillis()));
                    if (TextUtils.isEmpty(imprintProperty)) {
                        jSONObject.put(C6721b.m3179a(C6547d.f26515l), sharedPreferences.getString("vers_pre_version", "0"));
                        jSONObject.put(C6721b.m3179a(C6547d.f26516m), sharedPreferences.getString("vers_date", format));
                    }
                    sharedPreferences.edit().putString("pre_version", string).putString("cur_version", DeviceConfig.getAppVersionName(f26722a)).putString("pre_date", format).remove("vers_name").remove("vers_code").remove("vers_date").remove("vers_pre_version").commit();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject;
    }

    /* renamed from: m */
    private String m3563m() {
        String str = null;
        try {
            str = UMEnvelopeBuild.imprintProperty(f26722a, "pr_ve", null);
            if (TextUtils.isEmpty(str)) {
                if (!TextUtils.isEmpty(this.f26736d)) {
                    return this.f26736d;
                }
                if (this.f26735c == null) {
                    this.f26735c = PreferenceWrapper.getDefault(f26722a);
                }
                String string = this.f26735c.getString("pre_version", "");
                String appVersionName = DeviceConfig.getAppVersionName(f26722a);
                if (TextUtils.isEmpty(string)) {
                    this.f26735c.edit().putString("pre_version", "0").putString("cur_version", appVersionName).commit();
                    str = "0";
                } else {
                    String string2 = this.f26735c.getString("cur_version", "");
                    if (!appVersionName.equals(string2)) {
                        this.f26735c.edit().putString("pre_version", string2).putString("cur_version", appVersionName).commit();
                        str = string2;
                    } else {
                        str = string;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        this.f26736d = str;
        return str;
    }

    /* renamed from: n */
    private String m3562n() {
        String str = null;
        try {
            str = UMEnvelopeBuild.imprintProperty(f26722a, "ud_da", null);
            if (TextUtils.isEmpty(str)) {
                if (!TextUtils.isEmpty(this.f26737e)) {
                    return this.f26737e;
                }
                if (this.f26735c == null) {
                    this.f26735c = PreferenceWrapper.getDefault(f26722a);
                }
                String string = this.f26735c.getString("pre_date", "");
                if (TextUtils.isEmpty(string)) {
                    string = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(System.currentTimeMillis()));
                    this.f26735c.edit().putString("pre_date", string).commit();
                } else {
                    String format = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(System.currentTimeMillis()));
                    if (!string.equals(format)) {
                        this.f26735c.edit().putString("pre_date", format).commit();
                        str = format;
                    }
                }
                str = string;
            }
        } catch (Throwable unused) {
        }
        this.f26737e = str;
        return str;
    }

    /* renamed from: o */
    private void m3561o() {
        try {
            this.f26741i = 0;
            this.f26742j = 0;
            this.f26743k = System.currentTimeMillis();
            PreferenceWrapper.getDefault(f26722a).edit().putLong(f26726o, System.currentTimeMillis()).putInt(f26727p, 0).commit();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: p */
    private boolean m3560p() {
        try {
            if (!TextUtils.isEmpty(C6595u.m3516a().m3509b())) {
                m3591b(f26722a);
            }
            if (this.f26739g.length() <= 0) {
                return false;
            }
            for (int i = 0; i < this.f26739g.length(); i++) {
                JSONObject optJSONObject = this.f26739g.optJSONObject(i);
                if (optJSONObject != null && optJSONObject.length() > 0) {
                    String optString = optJSONObject.optString("__i");
                    if (TextUtils.isEmpty(optString) || f26730t.equals(optString)) {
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
    private void m3559q() {
        if (this.f26739g.length() > 0) {
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < this.f26739g.length(); i++) {
                try {
                    JSONObject jSONObject = this.f26739g.getJSONObject(i);
                    if (jSONObject != null && jSONObject.length() > 0) {
                        String optString = jSONObject.optString("__i");
                        boolean isEmpty = TextUtils.isEmpty(optString);
                        String str = f26730t;
                        if (isEmpty || str.equals(optString)) {
                            String m3509b = C6595u.m3516a().m3509b();
                            if (!TextUtils.isEmpty(m3509b)) {
                                str = m3509b;
                            }
                            jSONObject.put("__i", str);
                        }
                    }
                    jSONArray.put(jSONObject);
                } catch (Throwable unused) {
                }
            }
            this.f26739g = jSONArray;
        }
    }

    /* renamed from: r */
    private void m3558r() {
        Context context;
        SharedPreferences sharedPreferences;
        try {
            if (!m3557s() || (context = f26722a) == null || (sharedPreferences = PreferenceWrapper.getDefault(context)) == null || sharedPreferences.getLong(f26723l, 0L) != 0) {
                return;
            }
            sharedPreferences.edit().putLong(f26723l, System.currentTimeMillis()).commit();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: s */
    private boolean m3557s() {
        SharedPreferences sharedPreferences;
        try {
            Context context = f26722a;
            if (context == null || (sharedPreferences = PreferenceWrapper.getDefault(context)) == null) {
                return false;
            }
            return sharedPreferences.getLong(f26724m, -1L) != 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00cb A[Catch: all -> 0x00d4, TryCatch #0 {all -> 0x00d4, blocks: (B:14:0x009f, B:17:0x00a8, B:18:0x00ad, B:20:0x00ba, B:22:0x00c0, B:23:0x00c5, B:25:0x00cb, B:26:0x00d0, B:29:0x00b1), top: B:13:0x009f }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JSONObject m3604a(long j) {
        if (TextUtils.isEmpty(C6601y.m3487a().m3476d(f26722a))) {
            return null;
        }
        JSONObject m3587b = m3587b(false);
        int m3539a = C6588r.m3540a().m3539a(f26722a);
        if (m3587b.length() > 0) {
            if (m3587b.length() == 1) {
                if (m3587b.optJSONObject(C6547d.f26455L) != null && m3539a != 3) {
                    return null;
                }
                if (!TextUtils.isEmpty(m3587b.optString("userlevel")) && m3539a != 3) {
                    return null;
                }
            } else if (m3587b.length() == 2 && m3587b.optJSONObject(C6547d.f26455L) != null && !TextUtils.isEmpty(m3587b.optString("userlevel")) && m3539a != 3) {
                return null;
            }
            String optString = m3587b.optString(C6547d.f26517n);
            String optString2 = m3587b.optString(C6547d.f26463T);
            String optString3 = m3587b.optString("ekv");
            if (TextUtils.isEmpty(optString) && TextUtils.isEmpty(optString2) && !TextUtils.isEmpty(optString3) && m3596a(m3587b)) {
                return null;
            }
        } else if (m3539a != 3) {
            return null;
        }
        JSONObject m3564l = m3564l();
        if (m3564l != null) {
            m3584c(m3564l);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (m3539a != 3) {
                if (m3587b.length() > 0) {
                }
                if (m3564l != null && m3564l.length() > 0) {
                    jSONObject.put("header", m3564l);
                }
                if (jSONObject2.length() > 0) {
                    jSONObject.put("content", jSONObject2);
                }
                return m3595a(jSONObject, j);
            }
            m3587b = new JSONObject();
            jSONObject2.put("analytics", m3587b);
            if (m3564l != null) {
                jSONObject.put("header", m3564l);
            }
            if (jSONObject2.length() > 0) {
            }
            return m3595a(jSONObject, j);
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    /* renamed from: a */
    public void m3605a() {
        if (f26722a != null) {
            synchronized (this.f26747w) {
                if (this.f26745u) {
                    UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> network is now available, rebuild instant session data packet.");
                    Context context = f26722a;
                    UMWorkDispatch.sendEvent(context, C6582a.f26764l, CoreProtocol.getInstance(context), null);
                }
            }
            synchronized (this.f26747w) {
                if (this.f26746v) {
                    Context context2 = f26722a;
                    UMWorkDispatch.sendEvent(context2, C6582a.f26765m, CoreProtocol.getInstance(context2), null);
                }
            }
        }
    }

    /* renamed from: a */
    public void m3601a(Object obj) {
        if (obj != null) {
            try {
                JSONObject jSONObject = (JSONObject) obj;
                if (jSONObject.length() <= 0) {
                    return;
                }
                if (jSONObject.has("exception") && 101 == jSONObject.getInt("exception")) {
                    return;
                }
                m3570g(jSONObject);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public void m3600a(Object obj, int i) {
        UMProcessDBHelper uMProcessDBHelper;
        String subProcessName;
        JSONArray jSONArray;
        if (!AnalyticsConfig.enable) {
            return;
        }
        try {
            switch (i) {
                case C6582a.f26753a /* 4097 */:
                    if (!UMUtils.isMainProgress(f26722a)) {
                        uMProcessDBHelper = UMProcessDBHelper.getInstance(f26722a);
                        subProcessName = UMFrUtils.getSubProcessName(f26722a);
                        jSONArray = new JSONArray();
                        uMProcessDBHelper.insertEventsInSubProcess(subProcessName, jSONArray.put(obj));
                        return;
                    }
                    if (obj != null) {
                        m3577e(obj);
                    }
                    if (f26730t.equals(((JSONObject) obj).optString("__i"))) {
                        return;
                    }
                    m3594a(false);
                    return;
                case C6582a.f26754b /* 4098 */:
                    if (obj != null) {
                        m3577e(obj);
                    }
                    if (f26730t.equals(((JSONObject) obj).optString("__i"))) {
                        return;
                    }
                    m3594a(false);
                    return;
                case C6582a.f26755c /* 4099 */:
                    C6598v.m3496a(f26722a);
                    return;
                case C6582a.f26756d /* 4100 */:
                    C6574l.m3624c(f26722a);
                    return;
                case C6582a.f26757e /* 4101 */:
                    UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> PROFILE_SIGNIN");
                    m3599a((Object) null, true);
                    m3571g(obj);
                    return;
                case C6582a.f26758f /* 4102 */:
                    UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> PROFILE_SIGNOFF");
                    m3599a((Object) null, true);
                    m3574f(obj);
                    return;
                case C6582a.f26759g /* 4103 */:
                    UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> START_SESSION");
                    C6595u.m3516a().m3512a(f26722a, obj);
                    synchronized (this.f26747w) {
                        this.f26746v = true;
                    }
                    return;
                case C6582a.f26760h /* 4104 */:
                    C6595u.m3516a().m3502c(f26722a, obj);
                    return;
                case C6582a.f26761i /* 4105 */:
                    m3582d();
                    return;
                case C6582a.f26762j /* 4106 */:
                    m3568h(obj);
                    return;
                default:
                    switch (i) {
                        case 4352:
                            UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> INSTANT_SESSION_START");
                            C6595u.m3516a().m3505b(f26722a, obj);
                            synchronized (this.f26747w) {
                                this.f26745u = true;
                            }
                            return;
                        case C6582a.f26764l /* 4353 */:
                            m3599a(obj, true);
                            return;
                        case C6582a.f26765m /* 4354 */:
                            m3586c();
                            return;
                        case C6582a.f26766n /* 4355 */:
                            if (UMUtils.isMainProgress(f26722a)) {
                                if (obj == null) {
                                    return;
                                }
                                m3577e(obj);
                                m3582d();
                                return;
                            }
                            uMProcessDBHelper = UMProcessDBHelper.getInstance(f26722a);
                            subProcessName = UMFrUtils.getSubProcessName(f26722a);
                            jSONArray = new JSONArray();
                            uMProcessDBHelper.insertEventsInSubProcess(subProcessName, jSONArray.put(obj));
                            return;
                        case C6582a.f26767o /* 4356 */:
                            if (obj == null || f26732y == null || f26733z == null) {
                                return;
                            }
                            UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> PROFILE_CHANGE_NOTIFY");
                            String str = "";
                            String str2 = "";
                            if (!(obj instanceof JSONObject)) {
                                return;
                            }
                            JSONObject jSONObject = (JSONObject) obj;
                            if (jSONObject.has("uid") && jSONObject.has(C6547d.f26456M)) {
                                str = jSONObject.getString(C6547d.f26456M);
                                str2 = jSONObject.getString("uid");
                            }
                            m3598a(str2, str);
                            return;
                        default:
                            switch (i) {
                                case C6582a.f26770r /* 8195 */:
                                    C6446b.m4084a().m4067a(obj);
                                    return;
                                case C6582a.f26771s /* 8196 */:
                                    C6446b.m4084a().m4033m();
                                    return;
                                case C6582a.f26772t /* 8197 */:
                                    C6446b.m4084a().m4035k();
                                    return;
                                default:
                                    switch (i) {
                                        case C6582a.f26773u /* 8199 */:
                                        case C6582a.f26774v /* 8200 */:
                                            C6446b.m4084a().m4058b(obj);
                                            return;
                                        case C6582a.f26775w /* 8201 */:
                                            C6446b.m4084a().m4058b((Object) null);
                                            return;
                                        default:
                                            switch (i) {
                                                case C6582a.f26776x /* 8208 */:
                                                    UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> receive DELAY_BUILD_ENVELOPE event.");
                                                    Context context = f26722a;
                                                    UMWorkDispatch.sendEvent(context, C6582a.f26777y, CoreProtocol.getInstance(context), null);
                                                    Context context2 = f26722a;
                                                    UMWorkDispatch.sendEvent(context2, C6582a.f26765m, CoreProtocol.getInstance(context2), null);
                                                    return;
                                                case C6582a.f26777y /* 8209 */:
                                                    m3599a(obj, false);
                                                    return;
                                                case C6582a.f26778z /* 8210 */:
                                                    UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> recv BUILD_ENVELOPE_IMMEDIATELY.");
                                                    if (!UMUtils.isMainProgress(f26722a) || (this.f26734b.m3550c() instanceof ReportPolicy.ReportQuasiRealtime)) {
                                                        return;
                                                    }
                                                    m3594a(true);
                                                    return;
                                                default:
                                                    switch (i) {
                                                        case C6582a.f26750C /* 8213 */:
                                                            if (!FieldManager.allow(C6801b.f28193E)) {
                                                                return;
                                                            }
                                                            if (DeviceConfig.getGlobleActivity(f26722a) != null) {
                                                                C6595u.m3508b(f26722a);
                                                            }
                                                            Context context3 = f26722a;
                                                            UMWorkDispatch.sendEventEx(context3, C6582a.f26750C, CoreProtocol.getInstance(context3), null, 5000L);
                                                            return;
                                                        case C6582a.f26751D /* 8214 */:
                                                            if (obj == null || !(obj instanceof JSONObject)) {
                                                                return;
                                                            }
                                                            String optString = ((JSONObject) obj).optString(AnalyticsConfig.RTD_START_TIME);
                                                            String optString2 = ((JSONObject) obj).optString(AnalyticsConfig.RTD_PERIOD);
                                                            String optString3 = ((JSONObject) obj).optString("debugkey");
                                                            if (TextUtils.isEmpty(optString) || TextUtils.isEmpty(optString2) || TextUtils.isEmpty(optString3)) {
                                                                return;
                                                            }
                                                            C6641b.m3407a(f26722a, AnalyticsConfig.RTD_SP_FILE, AnalyticsConfig.RTD_START_TIME, optString);
                                                            C6641b.m3407a(f26722a, AnalyticsConfig.RTD_SP_FILE, AnalyticsConfig.RTD_PERIOD, optString2);
                                                            C6641b.m3407a(f26722a, AnalyticsConfig.RTD_SP_FILE, "debugkey", optString3);
                                                            return;
                                                        case C6582a.f26752E /* 8215 */:
                                                            C6641b.m3409a(f26722a, AnalyticsConfig.RTD_SP_FILE);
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
    public void m3599a(Object obj, boolean z) {
        if (z) {
            if (!m3579d(true)) {
                return;
            }
        } else if (!UMEnvelopeBuild.isOnline(f26722a) || !m3579d(true)) {
            return;
        }
        m3567i();
    }

    /* renamed from: a */
    public void m3594a(boolean z) {
        String str;
        if (m3583c(z)) {
            if (this.f26734b.m3550c() instanceof ReportPolicy.ReportQuasiRealtime) {
                if (z) {
                    if (!UMEnvelopeBuild.isOnline(f26722a)) {
                        return;
                    }
                    str = "--->>> send session start in policy ReportQuasiRealtime.";
                } else if (!UMEnvelopeBuild.isReadyBuild(f26722a, UMLogDataProtocol.UMBusinessType.U_APP)) {
                    return;
                } else {
                    str = "--->>> send normal data in policy ReportQuasiRealtime.";
                }
            } else if (!UMEnvelopeBuild.isReadyBuild(f26722a, UMLogDataProtocol.UMBusinessType.U_APP)) {
                return;
            } else {
                str = "--->>> constructMessage()";
            }
            UMRTLog.m3358i(UMRTLog.RTLOG_TAG, str);
            m3566j();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00c4 A[Catch: all -> 0x00cd, TryCatch #0 {all -> 0x00cd, blocks: (B:34:0x00a1, B:35:0x00a6, B:37:0x00b3, B:39:0x00b9, B:40:0x00be, B:42:0x00c4, B:43:0x00c9, B:46:0x00aa), top: B:32:0x009f }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JSONObject m3592b(long j) {
        if (TextUtils.isEmpty(C6601y.m3487a().m3476d(UMGlobalContext.getAppContext(f26722a)))) {
            return null;
        }
        JSONObject m3654b = C6568i.m3673a(UMGlobalContext.getAppContext(f26722a)).m3654b(false);
        String[] m4031a = C6449c.m4031a(f26722a);
        if (m4031a != null && !TextUtils.isEmpty(m4031a[0]) && !TextUtils.isEmpty(m4031a[1])) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(C6547d.f26456M, m4031a[0]);
                jSONObject.put(C6547d.f26457N, m4031a[1]);
                if (jSONObject.length() > 0) {
                    m3654b.put(C6547d.f26455L, jSONObject);
                }
            } catch (Throwable unused) {
            }
        }
        int m3539a = C6588r.m3540a().m3539a(f26722a);
        if (m3654b.length() == 1 && m3654b.optJSONObject(C6547d.f26455L) != null && m3539a != 3) {
            return null;
        }
        C6588r.m3540a().m3535b(m3654b, f26722a);
        if (m3654b.length() <= 0 && m3539a != 3) {
            return null;
        }
        JSONObject m3565k = m3565k();
        if (m3565k != null) {
            m3589b(m3565k);
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            if (m3539a != 3) {
                if (m3654b.length() > 0) {
                }
                if (m3565k != null && m3565k.length() > 0) {
                    jSONObject2.put("header", m3565k);
                }
                if (jSONObject3.length() > 0) {
                    jSONObject2.put("content", jSONObject3);
                }
                return m3588b(jSONObject2, j);
            }
            m3654b = new JSONObject();
            jSONObject3.put("analytics", m3654b);
            if (m3565k != null) {
                jSONObject2.put("header", m3565k);
            }
            if (jSONObject3.length() > 0) {
            }
            return m3588b(jSONObject2, j);
        } catch (Throwable unused2) {
            return jSONObject2;
        }
    }

    /* renamed from: b */
    public JSONObject m3587b(boolean z) {
        JSONArray jSONArray;
        int i;
        JSONArray jSONArray2;
        JSONObject jSONObject = null;
        try {
            jSONObject = C6568i.m3673a(f26722a).m3663a(z);
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            } else {
                try {
                    if (jSONObject.has(C6547d.f26517n)) {
                        JSONArray jSONArray3 = jSONObject.getJSONArray(C6547d.f26517n);
                        JSONArray jSONArray4 = new JSONArray();
                        int i2 = 0;
                        while (i2 < jSONArray3.length()) {
                            JSONObject jSONObject2 = (JSONObject) jSONArray3.get(i2);
                            JSONArray optJSONArray = jSONObject2.optJSONArray(C6547d.f26523t);
                            JSONArray optJSONArray2 = jSONObject2.optJSONArray(C6547d.f26524u);
                            if (optJSONArray == null && optJSONArray2 != null) {
                                jSONObject2.put(C6547d.f26523t, optJSONArray2);
                                jSONObject2.remove(C6547d.f26524u);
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
                                jSONArraySortUtil.setCompareKey(C6547d.f26527x);
                                Collections.sort(arrayList, jSONArraySortUtil);
                                JSONArray jSONArray5 = new JSONArray();
                                for (JSONObject jSONObject3 : arrayList) {
                                    jSONArray5.put(jSONObject3);
                                }
                                jSONObject2.put(C6547d.f26523t, jSONArray5);
                                jSONObject2.remove(C6547d.f26524u);
                            }
                            if (jSONObject2.has(C6547d.f26523t)) {
                                JSONArray optJSONArray3 = jSONObject2.optJSONArray(C6547d.f26523t);
                                int i5 = 0;
                                while (i5 < optJSONArray3.length()) {
                                    JSONObject jSONObject4 = optJSONArray3.getJSONObject(i5);
                                    if (jSONObject4.has(C6547d.f26527x)) {
                                        jSONArray2 = jSONArray3;
                                        jSONObject4.put("ts", jSONObject4.getLong(C6547d.f26527x));
                                        jSONObject4.remove(C6547d.f26527x);
                                    } else {
                                        jSONArray2 = jSONArray3;
                                    }
                                    i5++;
                                    jSONArray3 = jSONArray2;
                                }
                                jSONArray = jSONArray3;
                                jSONObject2.put(C6547d.f26523t, optJSONArray3);
                                i = optJSONArray3.length();
                            } else {
                                jSONArray = jSONArray3;
                                i = 0;
                            }
                            jSONObject2.put(C6547d.f26529z, i);
                            jSONArray4.put(jSONObject2);
                            i2++;
                            jSONArray3 = jSONArray;
                        }
                        jSONObject.put(C6547d.f26517n, jSONArray4);
                    }
                } catch (Exception e) {
                    MLog.m3164e("merge pages error");
                    e.printStackTrace();
                }
            }
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f26722a);
            if (sharedPreferences != null) {
                String string = sharedPreferences.getString("userlevel", "");
                if (!TextUtils.isEmpty(string)) {
                    jSONObject.put("userlevel", string);
                }
            }
            String[] m4031a = C6449c.m4031a(f26722a);
            if (m4031a != null && !TextUtils.isEmpty(m4031a[0]) && !TextUtils.isEmpty(m4031a[1])) {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put(C6547d.f26456M, m4031a[0]);
                jSONObject5.put(C6547d.f26457N, m4031a[1]);
                if (jSONObject5.length() > 0) {
                    jSONObject.put(C6547d.f26455L, jSONObject5);
                }
            }
            if (ABTest.getService(f26722a).isInTest()) {
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put(ABTest.getService(f26722a).getTestName(), ABTest.getService(f26722a).getGroupInfo());
                jSONObject.put(C6547d.f26454K, jSONObject6);
            }
            C6588r.m3540a().m3538a(jSONObject, f26722a);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* renamed from: b */
    public void m3593b() {
    }

    /* renamed from: b */
    public void m3591b(Context context) {
        try {
            C6568i.m3673a(context).m3649d();
            m3559q();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public void m3590b(Object obj) {
        if (obj != null) {
            try {
                JSONObject jSONObject = (JSONObject) obj;
                if (jSONObject.length() <= 0) {
                    return;
                }
                if (jSONObject.has("exception") && 101 == jSONObject.getInt("exception")) {
                    return;
                }
                m3573f(jSONObject);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: c */
    public void m3586c() {
        m3591b(f26722a);
        m3582d();
        m3594a(true);
    }

    /* renamed from: c */
    public void m3585c(Object obj) {
        m3591b(f26722a);
        m3582d();
        if (m3579d(false)) {
            m3566j();
        }
    }

    /* renamed from: d */
    public void m3582d() {
        try {
            if (this.f26739g.length() > 0) {
                UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>>*** flushMemoryData: 事件落库。");
                C6568i.m3673a(f26722a).m3666a(this.f26739g);
                this.f26739g = new JSONArray();
            }
            PreferenceWrapper.getDefault(f26722a).edit().putLong(f26725n, this.f26743k).putInt(f26728q, this.f26741i).putInt(f26729r, this.f26742j).commit();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: d */
    public void m3581d(Object obj) {
        m3558r();
        m3563m();
        m3562n();
        m3594a(true);
    }

    /* renamed from: e */
    public void m3578e() {
        if (m3579d(false)) {
            m3566j();
        }
    }

    /* renamed from: f */
    public long m3575f() {
        SharedPreferences sharedPreferences;
        try {
            Context context = f26722a;
            if (context == null || (sharedPreferences = PreferenceWrapper.getDefault(context)) == null) {
                return 0L;
            }
            long j = sharedPreferences.getLong(f26723l, 0L);
            if (j == 0) {
                try {
                    long currentTimeMillis = System.currentTimeMillis();
                    sharedPreferences.edit().putLong(f26723l, currentTimeMillis).commit();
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
