package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.C6419b;
import com.umeng.analytics.C6422c;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.process.UMProcessDBHelper;
import com.umeng.common.C6614b;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.C6694b;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.common.ReportPolicy;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.statistics.internal.StatTracer;
import com.umeng.commonsdk.statistics.noise.ABTest;
import com.umeng.commonsdk.statistics.noise.Defcon;
import com.umeng.commonsdk.utils.C6774b;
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
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.umeng.analytics.pro.o */
/* loaded from: classes.dex */
public class C6553o {

    /* renamed from: a */
    private static Context f24561a = null;

    /* renamed from: l */
    private static final String f24562l = "first_activate_time";

    /* renamed from: m */
    private static final String f24563m = "ana_is_f";

    /* renamed from: n */
    private static final String f24564n = "thtstart";

    /* renamed from: o */
    private static final String f24565o = "dstk_last_time";

    /* renamed from: p */
    private static final String f24566p = "dstk_cnt";

    /* renamed from: q */
    private static final String f24567q = "gkvc";

    /* renamed from: r */
    private static final String f24568r = "ekvc";

    /* renamed from: t */
    private static final String f24569t = "-1";

    /* renamed from: x */
    private static final String f24570x = "com.umeng.umcrash.UMCrashUtils";

    /* renamed from: y */
    private static Class<?> f24571y;

    /* renamed from: z */
    private static Method f24572z;

    /* renamed from: b */
    private C6557c f24573b;

    /* renamed from: c */
    private SharedPreferences f24574c;

    /* renamed from: d */
    private String f24575d;

    /* renamed from: e */
    private String f24576e;

    /* renamed from: f */
    private int f24577f;

    /* renamed from: g */
    private JSONArray f24578g;

    /* renamed from: h */
    private final int f24579h;

    /* renamed from: i */
    private int f24580i;

    /* renamed from: j */
    private int f24581j;

    /* renamed from: k */
    private long f24582k;

    /* renamed from: s */
    private final long f24583s;

    /* renamed from: u */
    private boolean f24584u;

    /* renamed from: v */
    private boolean f24585v;

    /* renamed from: w */
    private Object f24586w;

    /* renamed from: com.umeng.analytics.pro.o$a */
    /* loaded from: classes.dex */
    public static class C6555a {

        /* renamed from: A */
        public static final int f24587A = 8211;

        /* renamed from: B */
        public static final int f24588B = 8212;

        /* renamed from: C */
        public static final int f24589C = 8213;

        /* renamed from: D */
        public static final int f24590D = 8214;

        /* renamed from: E */
        public static final int f24591E = 8215;

        /* renamed from: a */
        public static final int f24592a = 4097;

        /* renamed from: b */
        public static final int f24593b = 4098;

        /* renamed from: c */
        public static final int f24594c = 4099;

        /* renamed from: d */
        public static final int f24595d = 4100;

        /* renamed from: e */
        public static final int f24596e = 4101;

        /* renamed from: f */
        public static final int f24597f = 4102;

        /* renamed from: g */
        public static final int f24598g = 4103;

        /* renamed from: h */
        public static final int f24599h = 4104;

        /* renamed from: i */
        public static final int f24600i = 4105;

        /* renamed from: j */
        public static final int f24601j = 4106;

        /* renamed from: k */
        public static final int f24602k = 4352;

        /* renamed from: l */
        public static final int f24603l = 4353;

        /* renamed from: m */
        public static final int f24604m = 4354;

        /* renamed from: n */
        public static final int f24605n = 4355;

        /* renamed from: o */
        public static final int f24606o = 4356;

        /* renamed from: p */
        public static final int f24607p = 8193;

        /* renamed from: q */
        public static final int f24608q = 8194;

        /* renamed from: r */
        public static final int f24609r = 8195;

        /* renamed from: s */
        public static final int f24610s = 8196;

        /* renamed from: t */
        public static final int f24611t = 8197;

        /* renamed from: u */
        public static final int f24612u = 8199;

        /* renamed from: v */
        public static final int f24613v = 8200;

        /* renamed from: w */
        public static final int f24614w = 8201;

        /* renamed from: x */
        public static final int f24615x = 8208;

        /* renamed from: y */
        public static final int f24616y = 8209;

        /* renamed from: z */
        public static final int f24617z = 8210;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.analytics.pro.o$b */
    /* loaded from: classes.dex */
    public static class C6556b {

        /* renamed from: a */
        private static final C6553o f24618a = new C6553o();

        private C6556b() {
        }
    }

    /* renamed from: com.umeng.analytics.pro.o$c */
    /* loaded from: classes.dex */
    public static class C6557c {

        /* renamed from: a */
        private ReportPolicy.ReportStrategy f24619a = null;

        /* renamed from: b */
        private int f24620b = -1;

        /* renamed from: c */
        private int f24621c = -1;

        /* renamed from: d */
        private int f24622d = -1;

        /* renamed from: e */
        private int f24623e = -1;

        /* renamed from: f */
        private ABTest f24624f;

        public C6557c() {
            this.f24624f = null;
            this.f24624f = ABTest.getService(C6553o.f24561a);
        }

        /* renamed from: b */
        private ReportPolicy.ReportStrategy m28702b(int i, int i2) {
            if (i == 0) {
                ReportPolicy.ReportStrategy reportStrategy = this.f24619a;
                return reportStrategy instanceof ReportPolicy.ReportRealtime ? reportStrategy : new ReportPolicy.ReportRealtime();
            } else if (i == 1) {
                ReportPolicy.ReportStrategy reportStrategy2 = this.f24619a;
                return reportStrategy2 instanceof ReportPolicy.ReportAtLaunch ? reportStrategy2 : new ReportPolicy.ReportAtLaunch();
            } else if (i == 4) {
                ReportPolicy.ReportStrategy reportStrategy3 = this.f24619a;
                return reportStrategy3 instanceof ReportPolicy.ReportDaily ? reportStrategy3 : new ReportPolicy.ReportDaily(StatTracer.getInstance(C6553o.f24561a));
            } else if (i == 5) {
                ReportPolicy.ReportStrategy reportStrategy4 = this.f24619a;
                return reportStrategy4 instanceof ReportPolicy.ReportWifiOnly ? reportStrategy4 : new ReportPolicy.ReportWifiOnly(C6553o.f24561a);
            } else if (i == 6) {
                ReportPolicy.ReportStrategy reportStrategy5 = this.f24619a;
                if (!(reportStrategy5 instanceof ReportPolicy.ReportByInterval)) {
                    return new ReportPolicy.ReportByInterval(StatTracer.getInstance(C6553o.f24561a), i2);
                }
                ((ReportPolicy.ReportByInterval) reportStrategy5).setReportInterval(i2);
                return reportStrategy5;
            } else if (i == 8) {
                ReportPolicy.ReportStrategy reportStrategy6 = this.f24619a;
                return reportStrategy6 instanceof ReportPolicy.SmartPolicy ? reportStrategy6 : new ReportPolicy.SmartPolicy(StatTracer.getInstance(C6553o.f24561a));
            } else if (i != 11) {
                ReportPolicy.ReportStrategy reportStrategy7 = this.f24619a;
                return reportStrategy7 instanceof ReportPolicy.ReportAtLaunch ? reportStrategy7 : new ReportPolicy.ReportAtLaunch();
            } else {
                ReportPolicy.ReportStrategy reportStrategy8 = this.f24619a;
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
        public int mo23823a(int i) {
            int intValue = Integer.valueOf(UMEnvelopeBuild.imprintProperty(C6553o.f24561a, "test_report_interval", C6553o.f24569t)).intValue();
            return (intValue == -1 || intValue < 90 || intValue > 86400) ? i : intValue * IjkMediaCodecInfo.RANK_MAX;
        }

        /* renamed from: a */
        public void mo23824a() {
            try {
                int[] mo23825a = mo23825a(-1, -1);
                this.f24620b = mo23825a[0];
                this.f24621c = mo23825a[1];
            } catch (Throwable unused) {
            }
        }

        /* renamed from: a */
        public int[] mo23825a(int i, int i2) {
            int intValue = Integer.valueOf(UMEnvelopeBuild.imprintProperty(C6553o.f24561a, "report_policy", C6553o.f24569t)).intValue();
            int intValue2 = Integer.valueOf(UMEnvelopeBuild.imprintProperty(C6553o.f24561a, "report_interval", C6553o.f24569t)).intValue();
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
        protected void mo23826b() {
            ReportPolicy.ReportStrategy m28702b;
            int i;
            String str;
            Defcon service = Defcon.getService(C6553o.f24561a);
            if (service.isOpen()) {
                ReportPolicy.ReportStrategy reportStrategy = this.f24619a;
                m28702b = (reportStrategy instanceof ReportPolicy.DefconPolicy) && reportStrategy.isValid() ? this.f24619a : new ReportPolicy.DefconPolicy(StatTracer.getInstance(C6553o.f24561a), service);
            } else {
                boolean z = Integer.valueOf(UMEnvelopeBuild.imprintProperty(C6553o.f24561a, "integrated_test", C6553o.f24569t)).intValue() == 1;
                if (UMConfigure.isDebugLog() && z && !MLog.DEBUG) {
                    UMLog.mutlInfo(C6545j.f24474K, 3, "\\|", null, null);
                }
                if (MLog.DEBUG && z) {
                    m28702b = new ReportPolicy.DebugPolicy(StatTracer.getInstance(C6553o.f24561a));
                } else if (!this.f24624f.isInTest() || !"RPT".equals(this.f24624f.getTestName())) {
                    int i2 = this.f24622d;
                    int i3 = this.f24623e;
                    int i4 = this.f24620b;
                    if (i4 != -1) {
                        i3 = this.f24621c;
                        i2 = i4;
                    }
                    m28702b = m28702b(i2, i3);
                } else {
                    if (this.f24624f.getTestPolicy() == 6) {
                        if (Integer.valueOf(UMEnvelopeBuild.imprintProperty(C6553o.f24561a, "test_report_interval", C6553o.f24569t)).intValue() != -1) {
                            i = mo23823a(90000);
                        } else {
                            i = this.f24621c;
                            if (i <= 0) {
                                i = this.f24623e;
                            }
                        }
                    } else {
                        i = 0;
                    }
                    m28702b = m28702b(this.f24624f.getTestPolicy(), i);
                }
            }
            this.f24619a = m28702b;
            if (UMConfigure.isDebugLog()) {
                try {
                    ReportPolicy.ReportStrategy reportStrategy2 = this.f24619a;
                    if (reportStrategy2 instanceof ReportPolicy.ReportAtLaunch) {
                        str = C6545j.f24472I;
                    } else if (reportStrategy2 instanceof ReportPolicy.ReportByInterval) {
                        UMLog.mutlInfo(C6545j.f24473J, 3, "", new String[]{"@"}, new String[]{String.valueOf(((ReportPolicy.ReportByInterval) reportStrategy2).getReportInterval() / 1000)});
                        return;
                    } else if (!(reportStrategy2 instanceof ReportPolicy.DebugPolicy)) {
                        if (!(reportStrategy2 instanceof ReportPolicy.ReportQuasiRealtime)) {
                            boolean z2 = reportStrategy2 instanceof ReportPolicy.DefconPolicy;
                            return;
                        }
                        String[] strArr = {String.valueOf(((ReportPolicy.ReportQuasiRealtime) reportStrategy2).getReportInterval() / 1000)};
                        UMLog uMLog = UMConfigure.umDebugLog;
                        UMLog.mutlInfo(C6545j.f24476M, 3, "", new String[]{"@"}, strArr);
                        return;
                    } else {
                        str = C6545j.f24475L;
                    }
                    UMLog.mutlInfo(str, 3, "", null, null);
                } catch (Throwable unused) {
                }
            }
        }

        /* renamed from: c */
        public ReportPolicy.ReportStrategy mo23827c() {
            mo23826b();
            return this.f24619a;
        }
    }

    /* renamed from: com.umeng.analytics.pro.o$d */
    /* loaded from: classes.dex */
    public static class C6558d {

        /* renamed from: a */
        private Map<String, Object> f24625a;

        /* renamed from: b */
        private String f24626b;

        /* renamed from: c */
        private String f24627c;

        /* renamed from: d */
        private long f24628d;

        private C6558d() {
            this.f24625a = null;
            this.f24626b = null;
            this.f24627c = null;
            this.f24628d = 0L;
        }

        public C6558d(String str, Map<String, Object> map, String str2, long j) {
            this.f24625a = null;
            this.f24626b = null;
            this.f24627c = null;
            this.f24628d = 0L;
            this.f24625a = map;
            this.f24626b = str;
            this.f24628d = j;
            this.f24627c = str2;
        }

        /* renamed from: a */
        public Map<String, Object> mo23828a() {
            return this.f24625a;
        }

        /* renamed from: b */
        public String mo23829b() {
            return this.f24627c;
        }

        /* renamed from: c */
        public String mo23830c() {
            return this.f24626b;
        }

        /* renamed from: d */
        public long mo23831d() {
            return this.f24628d;
        }
    }

    static {
        m28671h();
    }

    private C6553o() {
        this.f24573b = null;
        this.f24574c = null;
        this.f24575d = null;
        this.f24576e = null;
        this.f24577f = 10;
        this.f24578g = new JSONArray();
        this.f24579h = 5000;
        this.f24580i = 0;
        this.f24581j = 0;
        this.f24582k = 0L;
        this.f24583s = 28800000L;
        this.f24584u = false;
        this.f24585v = false;
        this.f24586w = new Object();
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f24561a);
            this.f24582k = sharedPreferences.getLong(f24564n, 0L);
            this.f24580i = sharedPreferences.getInt(f24567q, 0);
            this.f24581j = sharedPreferences.getInt(f24568r, 0);
            this.f24573b = new C6557c();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static C6553o m28652a(Context context) {
        if (f24561a == null && context != null) {
            f24561a = context.getApplicationContext();
        }
        return C6556b.f24618a;
    }

    /* renamed from: a */
    private JSONObject m28653a(JSONObject jSONObject, long j) {
        try {
            if (C6560q.m28715a(jSONObject) <= j) {
                return jSONObject;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("header");
            jSONObject2.put(C6520d.f24311aB, C6560q.m28715a(jSONObject));
            jSONObject.put("header", jSONObject2);
            return C6560q.m28716a(f24561a, j, jSONObject);
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    /* renamed from: a */
    private void m28654a(String str, String str2) {
        Method method;
        Class<?> cls = f24571y;
        if (cls == null || (method = f24572z) == null) {
            return;
        }
        try {
            method.invoke(cls, str, str2);
        } catch (Throwable unused) {
            UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> reflect call setPuidAndProvider method of crash lib failed.");
        }
    }

    /* renamed from: a */
    private boolean m28655a(long j, int i) {
        if (j != 0) {
            if (System.currentTimeMillis() - j <= 28800000) {
                return i < 5000;
            }
            m28679o();
            return true;
        }
        return true;
    }

    /* renamed from: a */
    private boolean m28656a(JSONArray jSONArray) {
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
    private boolean m28657a(JSONObject jSONObject) {
        JSONArray optJSONArray = jSONObject.optJSONArray("ekv");
        int length = optJSONArray.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            try {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i2);
                Iterator<String> keys = optJSONObject.keys();
                while (keys.hasNext()) {
                    JSONArray optJSONArray2 = optJSONObject.optJSONArray(keys.next());
                    if (optJSONArray2 != null && m28656a(optJSONArray2)) {
                        i++;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return i >= length;
    }

    /* renamed from: b */
    private JSONObject m28658b(JSONObject jSONObject, long j) {
        try {
            if (C6560q.m28715a(jSONObject) <= j) {
                return jSONObject;
            }
            jSONObject = null;
            C6541i.m28583a(f24561a).mo23767a(true, false);
            C6541i.m28583a(f24561a).mo23771b();
            UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> Instant session packet overload !!! ");
            return null;
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    /* renamed from: b */
    private void m28659b(JSONObject jSONObject) {
        JSONObject mo23779f;
        if (C6541i.m28583a(UMGlobalContext.getAppContext(f24561a)).mo23775c() || (mo23779f = C6541i.m28583a(UMGlobalContext.getAppContext(f24561a)).mo23779f()) == null) {
            return;
        }
        String optString = mo23779f.optString("__av");
        String optString2 = mo23779f.optString("__vc");
        try {
            if (TextUtils.isEmpty(optString)) {
                jSONObject.put(C6694b.m29082a("app_version"), UMUtils.getAppVersionName(f24561a));
            } else {
                jSONObject.put(C6694b.m29082a("app_version"), optString);
            }
            if (TextUtils.isEmpty(optString2)) {
                jSONObject.put(C6694b.m29082a("version_code"), UMUtils.getAppVersionCode(f24561a));
            } else {
                jSONObject.put(C6694b.m29082a("version_code"), optString2);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    private void m28660c(JSONObject jSONObject) {
        Context context;
        String str;
        try {
            if (!C6541i.m28583a(f24561a).mo23778e()) {
                JSONObject mo23780g = C6541i.m28583a(f24561a).mo23780g();
                if (mo23780g == null) {
                    return;
                }
                String optString = mo23780g.optString("__av");
                str = mo23780g.optString("__vc");
                if (TextUtils.isEmpty(optString)) {
                    optString = UMUtils.getAppVersionName(f24561a);
                }
                jSONObject.put("app_version", optString);
                if (TextUtils.isEmpty(str)) {
                    context = f24561a;
                }
                jSONObject.put("version_code", str);
            }
            jSONObject.put("app_version", UMUtils.getAppVersionName(f24561a));
            context = f24561a;
            str = UMUtils.getAppVersionCode(context);
            jSONObject.put("version_code", str);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    private boolean m28661c(boolean z) {
        if (!m28683s() && !AnalyticsConfig.isRealTimeDebugMode()) {
            if (this.f24573b == null) {
                this.f24573b = new C6557c();
            }
            this.f24573b.mo23824a();
            ReportPolicy.ReportStrategy mo23827c = this.f24573b.mo23827c();
            boolean shouldSendMessage = mo23827c.shouldSendMessage(z);
            if (shouldSendMessage) {
                if (((mo23827c instanceof ReportPolicy.ReportByInterval) || (mo23827c instanceof ReportPolicy.DebugPolicy) || (mo23827c instanceof ReportPolicy.ReportQuasiRealtime)) && m28680p()) {
                    mo23819d();
                }
                if ((mo23827c instanceof ReportPolicy.DefconPolicy) && m28680p()) {
                    mo23819d();
                }
                if (UMConfigure.isDebugLog()) {
                    MLog.m29096d("数据发送策略 : " + mo23827c.getClass().getSimpleName());
                }
            }
            return shouldSendMessage;
        }
        return true;
    }

    /* renamed from: d */
    private void m28662d(JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.length() <= 0) {
                return;
            }
            JSONObject jSONObject3 = new JSONObject();
            if (jSONObject.has(C6694b.m29082a("analytics"))) {
                JSONObject jSONObject4 = jSONObject.getJSONObject(C6694b.m29082a("analytics"));
                if (jSONObject4.has("ekv")) {
                    jSONObject3.put("ekv", jSONObject4.getJSONArray("ekv"));
                    if (jSONObject3.length() > 0) {
                        MLog.m29096d(AnalyticsConfig.isRealTimeDebugMode() ? "[埋点验证模式]事件:" + jSONObject3.toString() : "事件:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has(C6520d.f24302T)) {
                    jSONObject3.put(C6520d.f24302T, jSONObject4.getJSONArray(C6520d.f24302T));
                    if (jSONObject3.length() > 0) {
                        MLog.m29096d(AnalyticsConfig.isRealTimeDebugMode() ? "[埋点验证模式]游戏事件:" + jSONObject3.toString() : "游戏事件:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has("error")) {
                    jSONObject3.put("error", jSONObject4.getJSONArray("error"));
                    if (jSONObject3.length() > 0) {
                        MLog.m29096d(AnalyticsConfig.isRealTimeDebugMode() ? "[埋点验证模式]错误:" + jSONObject3.toString() : "错误:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has(C6520d.f24356n)) {
                    JSONArray jSONArray = jSONObject4.getJSONArray(C6520d.f24356n);
                    JSONArray jSONArray2 = new JSONArray();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject5 = jSONArray.getJSONObject(i);
                        if (jSONObject5 != null && jSONObject5.length() > 0) {
                            if (jSONObject5.has(C6520d.f24363u)) {
                                jSONObject5.remove(C6520d.f24363u);
                            }
                            jSONArray2.put(jSONObject5);
                        }
                    }
                    jSONObject3.put(C6520d.f24356n, jSONArray2);
                    if (jSONObject3.length() > 0) {
                        MLog.m29096d(AnalyticsConfig.isRealTimeDebugMode() ? "[埋点验证模式]会话:" + jSONObject3.toString() : "会话:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has(C6520d.f24291I)) {
                    jSONObject3.put(C6520d.f24291I, jSONObject4.getJSONObject(C6520d.f24291I));
                }
                if (jSONObject4.has(C6520d.f24294L)) {
                    jSONObject3.put(C6520d.f24294L, jSONObject4.getJSONObject(C6520d.f24294L));
                    if (jSONObject3.length() > 0) {
                        MLog.m29096d(AnalyticsConfig.isRealTimeDebugMode() ? "[埋点验证模式]账号:" + jSONObject3.toString() : "账号:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
            }
            if (jSONObject.has("dplus")) {
                jSONObject3.put("dplus", jSONObject.getJSONObject("dplus"));
            }
            if (jSONObject.has(C6694b.m29082a("header")) && (jSONObject2 = jSONObject.getJSONObject(C6694b.m29082a("header"))) != null && jSONObject2.length() > 0) {
                if (jSONObject2.has(C6694b.m29082a("sdk_version"))) {
                    jSONObject3.put("sdk_version", jSONObject2.getString(C6694b.m29082a("sdk_version")));
                }
                if (jSONObject2.has(C6694b.m29082a("device_id"))) {
                    jSONObject3.put("device_id", jSONObject2.getString(C6694b.m29082a("device_id")));
                }
                if (jSONObject2.has(C6694b.m29082a("device_model"))) {
                    jSONObject3.put("device_model", jSONObject2.getString(C6694b.m29082a("device_model")));
                }
                if (jSONObject2.has(C6694b.m29082a("version_code"))) {
                    jSONObject3.put("version", jSONObject2.getInt(C6694b.m29082a("version_code")));
                }
                if (jSONObject2.has(C6694b.m29082a("appkey"))) {
                    jSONObject3.put("appkey", jSONObject2.getString(C6694b.m29082a("appkey")));
                }
                if (jSONObject2.has(C6694b.m29082a("channel"))) {
                    jSONObject3.put("channel", jSONObject2.getString(C6694b.m29082a("channel")));
                }
                if (jSONObject3.length() > 0) {
                    MLog.m29096d("基础信息:" + jSONObject3.toString());
                    jSONObject3 = new JSONObject();
                }
            }
            jSONObject3.length();
        } catch (Throwable th) {
            MLog.m29106e(th);
        }
    }

    /* renamed from: d */
    private boolean m28663d(boolean z) {
        if (this.f24573b == null) {
            this.f24573b = new C6557c();
        }
        ReportPolicy.ReportStrategy mo23827c = this.f24573b.mo23827c();
        if (mo23827c instanceof ReportPolicy.DefconPolicy) {
            return z ? ((ReportPolicy.DefconPolicy) mo23827c).shouldSendMessageByInstant() : mo23827c.shouldSendMessage(false);
        }
        return true;
    }

    /* renamed from: e */
    private void m28664e(Object obj) {
        try {
            JSONObject jSONObject = (JSONObject) obj;
            if (2050 == jSONObject.getInt("__t")) {
                if (!m28655a(this.f24582k, this.f24580i)) {
                    return;
                }
                this.f24580i++;
            } else if (2049 == jSONObject.getInt("__t")) {
                if (!m28655a(this.f24582k, this.f24581j)) {
                    return;
                }
                this.f24581j++;
            }
            if (AnalyticsConfig.isRealTimeDebugMode()) {
                if (this.f24578g == null) {
                    this.f24578g = new JSONArray();
                }
                this.f24578g.put(jSONObject);
                C6541i.m28583a(f24561a).mo23765a(this.f24578g);
                this.f24578g = new JSONArray();
                return;
            }
            if (this.f24578g.length() >= this.f24577f) {
                UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>>*** 超过10个事件，事件落库。");
                C6541i.m28583a(f24561a).mo23765a(this.f24578g);
                this.f24578g = new JSONArray();
            }
            if (this.f24582k == 0) {
                this.f24582k = System.currentTimeMillis();
            }
            this.f24578g.put(jSONObject);
        } catch (Throwable th) {
            MLog.m29106e(th);
        }
    }

    /* renamed from: e */
    private void m28665e(JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.length() <= 0) {
                return;
            }
            JSONObject jSONObject3 = new JSONObject();
            if (jSONObject.has(C6694b.m29082a("analytics"))) {
                JSONObject jSONObject4 = jSONObject.getJSONObject(C6694b.m29082a("analytics"));
                if (jSONObject4.has(C6520d.f24356n)) {
                    JSONArray jSONArray = jSONObject4.getJSONArray(C6520d.f24356n);
                    JSONArray jSONArray2 = new JSONArray();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject5 = jSONArray.getJSONObject(i);
                        if (jSONObject5 != null && jSONObject5.length() > 0) {
                            jSONArray2.put(jSONObject5);
                        }
                    }
                    jSONObject3.put(C6520d.f24356n, jSONArray2);
                    if (jSONObject3.length() > 0) {
                        MLog.m29096d("本次启动会话:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has(C6520d.f24294L)) {
                    jSONObject3.put(C6520d.f24294L, jSONObject4.getJSONObject(C6520d.f24294L));
                    if (jSONObject3.length() > 0) {
                        MLog.m29096d("本次启动账号:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
            }
            if (jSONObject.has(C6694b.m29082a("header")) && jSONObject.has(C6694b.m29082a("header")) && (jSONObject2 = jSONObject.getJSONObject(C6694b.m29082a("header"))) != null && jSONObject2.length() > 0) {
                if (jSONObject2.has(C6694b.m29082a("sdk_version"))) {
                    jSONObject3.put("sdk_version", jSONObject2.getString(C6694b.m29082a("sdk_version")));
                }
                if (jSONObject2.has(C6694b.m29082a("device_id"))) {
                    jSONObject3.put("device_id", jSONObject2.getString(C6694b.m29082a("device_id")));
                }
                if (jSONObject2.has(C6694b.m29082a("device_model"))) {
                    jSONObject3.put("device_model", jSONObject2.getString(C6694b.m29082a("device_model")));
                }
                if (jSONObject2.has(C6694b.m29082a("version_code"))) {
                    jSONObject3.put("version", jSONObject2.getInt(C6694b.m29082a("version_code")));
                }
                if (jSONObject2.has(C6694b.m29082a("appkey"))) {
                    jSONObject3.put("appkey", jSONObject2.getString(C6694b.m29082a("appkey")));
                }
                if (jSONObject2.has(C6694b.m29082a("channel"))) {
                    jSONObject3.put("channel", jSONObject2.getString(C6694b.m29082a("channel")));
                }
                if (jSONObject3.length() > 0) {
                    MLog.m29096d("本次启动基础信息:" + jSONObject3.toString());
                    jSONObject3 = new JSONObject();
                }
            }
            jSONObject3.length();
        } catch (Throwable th) {
            MLog.m29106e(th);
        }
    }

    /* renamed from: f */
    private void m28666f(Object obj) {
        try {
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject != null && jSONObject.length() > 0) {
                long j = jSONObject.getLong("ts");
                mo23815b(f24561a);
                mo23819d();
                String[] m28076a = C6422c.m28076a(f24561a);
                if (m28076a == null || TextUtils.isEmpty(m28076a[0]) || TextUtils.isEmpty(m28076a[1])) {
                    return;
                }
                C6568u.m28742a().mo23842a(f24561a, j);
                String mo23868c = C6574y.m28778a().mo23868c(f24561a);
                UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> onProfileSignIn: force generate new session: session id = " + mo23868c);
                boolean mo23849b = C6568u.m28742a().mo23849b(f24561a, j, false);
                C6422c.m28077b(f24561a);
                C6568u.m28742a().mo23841a(f24561a, j, true);
                if (!mo23849b) {
                    return;
                }
                C6568u.m28742a().mo23847b(f24561a, j);
            }
        } catch (Throwable th) {
            if (!MLog.DEBUG) {
                return;
            }
            MLog.m29104e(" Excepthon  in  onProfileSignOff", th);
        }
    }

    /* renamed from: f */
    private void m28667f(JSONObject jSONObject) {
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        try {
            if (!jSONObject.getJSONObject(C6694b.m29082a("header")).has(C6520d.f24311aB)) {
                if (jSONObject.has("content")) {
                    jSONObject = jSONObject.getJSONObject("content");
                }
                if (jSONObject.has(C6694b.m29082a("analytics")) && (optJSONObject = jSONObject.optJSONObject(C6694b.m29082a("analytics"))) != null && optJSONObject.length() > 0 && optJSONObject.has(C6520d.f24356n)) {
                    C6541i.m28583a(f24561a).mo23767a(true, false);
                }
                C6541i.m28583a(f24561a).mo23771b();
                return;
            }
            if (jSONObject.has("content")) {
                jSONObject = jSONObject.getJSONObject("content");
            }
            if (jSONObject.has(C6694b.m29082a("analytics"))) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(C6694b.m29082a("analytics"));
                if (jSONObject2.has(C6520d.f24356n) && (optJSONObject2 = jSONObject2.getJSONArray(C6520d.f24356n).optJSONObject(0)) != null) {
                    String optString = optJSONObject2.optString("id");
                    if (!TextUtils.isEmpty(optString)) {
                        UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> removeAllInstantData: really delete instant session data");
                        C6541i.m28583a(f24561a).mo23772b(optString);
                    }
                }
            }
            C6541i.m28583a(f24561a).mo23771b();
            UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> removeAllInstantData: send INSTANT_SESSION_START_CONTINUE event because OVERSIZE.");
            Context context = f24561a;
            UMWorkDispatch.sendEvent(context, C6555a.f24603l, CoreProtocol.getInstance(context), null);
        } catch (Exception unused) {
        }
    }

    /* renamed from: g */
    private void m28669g(Object obj) {
        try {
            mo23815b(f24561a);
            mo23819d();
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject != null && jSONObject.length() > 0) {
                String string = jSONObject.getString(C6520d.f24295M);
                String string2 = jSONObject.getString("uid");
                long j = jSONObject.getLong("ts");
                String[] m28076a = C6422c.m28076a(f24561a);
                if (m28076a != null && string.equals(m28076a[0]) && string2.equals(m28076a[1])) {
                    return;
                }
                C6568u.m28742a().mo23842a(f24561a, j);
                String mo23868c = C6574y.m28778a().mo23868c(f24561a);
                boolean mo23849b = C6568u.m28742a().mo23849b(f24561a, j, false);
                C6422c.m28075a(f24561a, string, string2);
                UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> onProfileSignIn: force generate new session: session id = " + mo23868c);
                C6568u.m28742a().mo23841a(f24561a, j, true);
                if (!mo23849b) {
                    return;
                }
                C6568u.m28742a().mo23847b(f24561a, j);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: g */
    private void m28670g(JSONObject jSONObject) {
        Context context;
        JSONObject optJSONObject;
        try {
            if (jSONObject.getJSONObject(C6694b.m29082a("header")).has(C6520d.f24311aB)) {
                if (jSONObject.has("content")) {
                    jSONObject = jSONObject.getJSONObject("content");
                }
                if (!jSONObject.has(C6694b.m29082a("analytics"))) {
                    return;
                }
                if (!jSONObject.getJSONObject(C6694b.m29082a("analytics")).has(C6520d.f24356n)) {
                    UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> Error, Should not go to this branch.");
                    return;
                }
                C6541i.m28583a(f24561a).mo23782i();
                C6541i.m28583a(f24561a).mo23781h();
                C6541i.m28583a(f24561a).mo23773b(true, false);
                context = f24561a;
            } else {
                if (jSONObject.has("content")) {
                    jSONObject = jSONObject.getJSONObject("content");
                }
                if (jSONObject.has(C6694b.m29082a("analytics")) && (optJSONObject = jSONObject.optJSONObject(C6694b.m29082a("analytics"))) != null && optJSONObject.length() > 0) {
                    if (optJSONObject.has(C6520d.f24356n)) {
                        C6541i.m28583a(f24561a).mo23773b(true, false);
                    }
                    if (optJSONObject.has("ekv") || optJSONObject.has(C6520d.f24302T)) {
                        C6541i.m28583a(f24561a).mo23781h();
                    }
                    if (optJSONObject.has("error")) {
                        C6541i.m28583a(f24561a).mo23782i();
                    }
                }
                context = f24561a;
            }
            C6541i.m28583a(context).mo23764a();
        } catch (Exception unused) {
        }
    }

    /* renamed from: h */
    private static void m28671h() {
        try {
            Class<?> cls = Class.forName(f24570x);
            f24571y = cls;
            Method declaredMethod = cls.getDeclaredMethod("setPuidAndProvider", String.class, String.class);
            if (declaredMethod == null) {
                return;
            }
            f24572z = declaredMethod;
        } catch (Throwable unused) {
        }
    }

    /* renamed from: h */
    private void m28672h(Object obj) {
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
            C6541i.m28583a(f24561a).mo23768a(optString, obj.toString(), 2);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: i */
    private void m28673i() {
        JSONObject mo23812b = mo23812b(UMEnvelopeBuild.maxDataSpace(f24561a));
        if (mo23812b == null || mo23812b.length() < 1) {
            return;
        }
        JSONObject jSONObject = (JSONObject) mo23812b.opt("header");
        JSONObject jSONObject2 = (JSONObject) mo23812b.opt("content");
        if (f24561a == null || jSONObject == null || jSONObject2 == null) {
            return;
        }
        UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> constructInstantMessage: request build envelope.");
        JSONObject buildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(f24561a, jSONObject, jSONObject2);
        if (buildEnvelopeWithExtHeader == null) {
            return;
        }
        try {
            if (buildEnvelopeWithExtHeader.has("exception")) {
                UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "Build envelope error code: " + buildEnvelopeWithExtHeader.getInt("exception"));
            }
        } catch (Throwable unused) {
        }
        if (UMConfigure.isDebugLog()) {
            m28665e(buildEnvelopeWithExtHeader);
        }
        mo23816b((Object) buildEnvelopeWithExtHeader);
    }

    /* renamed from: j */
    private void m28674j() {
        JSONObject buildEnvelopeWithExtHeader;
        JSONObject mo23806a = mo23806a(UMEnvelopeBuild.maxDataSpace(f24561a));
        if (mo23806a == null || mo23806a.length() < 1) {
            return;
        }
        JSONObject jSONObject = (JSONObject) mo23806a.opt("header");
        JSONObject jSONObject2 = (JSONObject) mo23806a.opt("content");
        Context context = f24561a;
        if (context == null || jSONObject == null || jSONObject2 == null || (buildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(context, jSONObject, jSONObject2)) == null) {
            return;
        }
        try {
            if (buildEnvelopeWithExtHeader.has("exception")) {
                UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "Build envelope error code: " + buildEnvelopeWithExtHeader.getInt("exception"));
            }
        } catch (Throwable unused) {
        }
        if (UMConfigure.isDebugLog()) {
            m28662d(buildEnvelopeWithExtHeader);
        }
        mo23808a((Object) buildEnvelopeWithExtHeader);
    }

    /* renamed from: k */
    private JSONObject m28675k() {
        JSONObject m28676l = m28676l();
        if (m28676l != null) {
            try {
                m28676l.put("st", SdkVersion.MINI_VERSION);
            } catch (Throwable unused) {
            }
        }
        return m28676l;
    }

    /* renamed from: l */
    private JSONObject m28676l() {
        String m29082a;
        JSONObject jSONObject = new JSONObject();
        try {
            if (AnalyticsConfig.mWrapperType != null && AnalyticsConfig.mWrapperVersion != null) {
                jSONObject.put(C6694b.m29082a("wrapper_version"), AnalyticsConfig.mWrapperVersion);
                jSONObject.put(C6694b.m29082a("wrapper_type"), AnalyticsConfig.mWrapperType);
            }
            int verticalType = AnalyticsConfig.getVerticalType(f24561a);
            jSONObject.put(C6694b.m29082a(C6520d.f24351i), verticalType);
            String str = "9.4.7";
            if (verticalType == 1) {
                String gameSdkVersion = AnalyticsConfig.getGameSdkVersion(f24561a);
                if (!TextUtils.isEmpty(gameSdkVersion)) {
                    str = gameSdkVersion;
                }
                m29082a = C6694b.m29082a("sdk_version");
            } else {
                m29082a = C6694b.m29082a("sdk_version");
            }
            jSONObject.put(m29082a, str);
            String MD5 = HelperUtils.MD5(AnalyticsConfig.getSecretKey(f24561a));
            if (!TextUtils.isEmpty(MD5)) {
                jSONObject.put(C6694b.m29082a("secret"), MD5);
            }
            String imprintProperty = UMEnvelopeBuild.imprintProperty(f24561a, "pr_ve", null);
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f24561a);
            String imprintProperty2 = UMEnvelopeBuild.imprintProperty(f24561a, C6520d.f24331an, "");
            if (!TextUtils.isEmpty(imprintProperty2)) {
                if (AnalyticsConfig.CLEAR_EKV_BL) {
                    jSONObject.put(C6694b.m29082a(C6520d.f24333ap), "");
                } else {
                    jSONObject.put(C6694b.m29082a(C6520d.f24333ap), imprintProperty2);
                }
            }
            String imprintProperty3 = UMEnvelopeBuild.imprintProperty(f24561a, C6520d.f24332ao, "");
            if (!TextUtils.isEmpty(imprintProperty3)) {
                if (AnalyticsConfig.CLEAR_EKV_WL) {
                    jSONObject.put(C6694b.m29082a(C6520d.f24334aq), "");
                } else {
                    jSONObject.put(C6694b.m29082a(C6520d.f24334aq), imprintProperty3);
                }
            }
            jSONObject.put(C6694b.m29082a(C6520d.f24325ah), "1.0.0");
            if (m28683s()) {
                jSONObject.put(C6694b.m29082a(C6520d.f24327aj), SdkVersion.MINI_VERSION);
                if (sharedPreferences != null) {
                    sharedPreferences.edit().putLong(f24563m, 0L).commit();
                }
            }
            jSONObject.put(C6694b.m29082a(C6520d.f24354l), m28677m());
            jSONObject.put(C6694b.m29082a(C6520d.f24355m), m28678n());
            if (sharedPreferences != null) {
                String string = sharedPreferences.getString("vers_name", "");
                if (!TextUtils.isEmpty(string)) {
                    String format = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(System.currentTimeMillis()));
                    if (TextUtils.isEmpty(imprintProperty)) {
                        jSONObject.put(C6694b.m29082a(C6520d.f24354l), sharedPreferences.getString("vers_pre_version", "0"));
                        jSONObject.put(C6694b.m29082a(C6520d.f24355m), sharedPreferences.getString("vers_date", format));
                    }
                    sharedPreferences.edit().putString("pre_version", string).putString("cur_version", DeviceConfig.getAppVersionName(f24561a)).putString("pre_date", format).remove("vers_name").remove("vers_code").remove("vers_date").remove("vers_pre_version").commit();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject;
    }

    /* renamed from: m */
    private String m28677m() {
        String str = null;
        try {
            str = UMEnvelopeBuild.imprintProperty(f24561a, "pr_ve", null);
            if (TextUtils.isEmpty(str)) {
                if (!TextUtils.isEmpty(this.f24575d)) {
                    return this.f24575d;
                }
                if (this.f24574c == null) {
                    this.f24574c = PreferenceWrapper.getDefault(f24561a);
                }
                String string = this.f24574c.getString("pre_version", "");
                String appVersionName = DeviceConfig.getAppVersionName(f24561a);
                if (TextUtils.isEmpty(string)) {
                    this.f24574c.edit().putString("pre_version", "0").putString("cur_version", appVersionName).commit();
                    str = "0";
                } else {
                    String string2 = this.f24574c.getString("cur_version", "");
                    if (!appVersionName.equals(string2)) {
                        this.f24574c.edit().putString("pre_version", string2).putString("cur_version", appVersionName).commit();
                        str = string2;
                    } else {
                        str = string;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        this.f24575d = str;
        return str;
    }

    /* renamed from: n */
    private String m28678n() {
        String str = null;
        try {
            str = UMEnvelopeBuild.imprintProperty(f24561a, "ud_da", null);
            if (TextUtils.isEmpty(str)) {
                if (!TextUtils.isEmpty(this.f24576e)) {
                    return this.f24576e;
                }
                if (this.f24574c == null) {
                    this.f24574c = PreferenceWrapper.getDefault(f24561a);
                }
                String string = this.f24574c.getString("pre_date", "");
                if (TextUtils.isEmpty(string)) {
                    string = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(System.currentTimeMillis()));
                    this.f24574c.edit().putString("pre_date", string).commit();
                } else {
                    String format = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(System.currentTimeMillis()));
                    if (!string.equals(format)) {
                        this.f24574c.edit().putString("pre_date", format).commit();
                        str = format;
                    }
                }
                str = string;
            }
        } catch (Throwable unused) {
        }
        this.f24576e = str;
        return str;
    }

    /* renamed from: o */
    private void m28679o() {
        try {
            this.f24580i = 0;
            this.f24581j = 0;
            this.f24582k = System.currentTimeMillis();
            PreferenceWrapper.getDefault(f24561a).edit().putLong(f24565o, System.currentTimeMillis()).putInt(f24566p, 0).commit();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: p */
    private boolean m28680p() {
        try {
            if (!TextUtils.isEmpty(C6568u.m28742a().mo23846b())) {
                mo23815b(f24561a);
            }
            if (this.f24578g.length() <= 0) {
                return false;
            }
            for (int i = 0; i < this.f24578g.length(); i++) {
                JSONObject optJSONObject = this.f24578g.optJSONObject(i);
                if (optJSONObject != null && optJSONObject.length() > 0) {
                    String optString = optJSONObject.optString("__i");
                    if (TextUtils.isEmpty(optString) || f24569t.equals(optString)) {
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
    private void m28681q() {
        if (this.f24578g.length() > 0) {
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < this.f24578g.length(); i++) {
                try {
                    JSONObject jSONObject = this.f24578g.getJSONObject(i);
                    if (jSONObject != null && jSONObject.length() > 0) {
                        String optString = jSONObject.optString("__i");
                        boolean isEmpty = TextUtils.isEmpty(optString);
                        String str = f24569t;
                        if (isEmpty || str.equals(optString)) {
                            String mo23846b = C6568u.m28742a().mo23846b();
                            if (!TextUtils.isEmpty(mo23846b)) {
                                str = mo23846b;
                            }
                            jSONObject.put("__i", str);
                        }
                    }
                    jSONArray.put(jSONObject);
                } catch (Throwable unused) {
                }
            }
            this.f24578g = jSONArray;
        }
    }

    /* renamed from: r */
    private void m28682r() {
        Context context;
        SharedPreferences sharedPreferences;
        try {
            if (!m28683s() || (context = f24561a) == null || (sharedPreferences = PreferenceWrapper.getDefault(context)) == null || sharedPreferences.getLong(f24562l, 0L) != 0) {
                return;
            }
            sharedPreferences.edit().putLong(f24562l, System.currentTimeMillis()).commit();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: s */
    private boolean m28683s() {
        SharedPreferences sharedPreferences;
        try {
            Context context = f24561a;
            if (context == null || (sharedPreferences = PreferenceWrapper.getDefault(context)) == null) {
                return false;
            }
            return sharedPreferences.getLong(f24563m, -1L) != 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00cb A[Catch: all -> 0x00d4, TryCatch #0 {all -> 0x00d4, blocks: (B:14:0x009f, B:17:0x00a8, B:18:0x00ad, B:20:0x00ba, B:22:0x00c0, B:23:0x00c5, B:25:0x00cb, B:26:0x00d0, B:29:0x00b1), top: B:13:0x009f }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JSONObject mo23806a(long j) {
        if (TextUtils.isEmpty(C6574y.m28778a().mo23869d(f24561a))) {
            return null;
        }
        JSONObject mo23813b = mo23813b(false);
        int mo23834a = C6561r.m28717a().mo23834a(f24561a);
        if (mo23813b.length() > 0) {
            if (mo23813b.length() == 1) {
                if (mo23813b.optJSONObject(C6520d.f24294L) != null && mo23834a != 3) {
                    return null;
                }
                if (!TextUtils.isEmpty(mo23813b.optString("userlevel")) && mo23834a != 3) {
                    return null;
                }
            } else if (mo23813b.length() == 2 && mo23813b.optJSONObject(C6520d.f24294L) != null && !TextUtils.isEmpty(mo23813b.optString("userlevel")) && mo23834a != 3) {
                return null;
            }
            String optString = mo23813b.optString(C6520d.f24356n);
            String optString2 = mo23813b.optString(C6520d.f24302T);
            String optString3 = mo23813b.optString("ekv");
            if (TextUtils.isEmpty(optString) && TextUtils.isEmpty(optString2) && !TextUtils.isEmpty(optString3) && m28657a(mo23813b)) {
                return null;
            }
        } else if (mo23834a != 3) {
            return null;
        }
        JSONObject m28676l = m28676l();
        if (m28676l != null) {
            m28660c(m28676l);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (mo23834a != 3) {
                if (mo23813b.length() > 0) {
                }
                if (m28676l != null && m28676l.length() > 0) {
                    jSONObject.put("header", m28676l);
                }
                if (jSONObject2.length() > 0) {
                    jSONObject.put("content", jSONObject2);
                }
                return m28653a(jSONObject, j);
            }
            mo23813b = new JSONObject();
            jSONObject2.put("analytics", mo23813b);
            if (m28676l != null) {
                jSONObject.put("header", m28676l);
            }
            if (jSONObject2.length() > 0) {
            }
            return m28653a(jSONObject, j);
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    /* renamed from: a */
    public void mo23807a() {
        if (f24561a != null) {
            synchronized (this.f24586w) {
                if (this.f24584u) {
                    UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> network is now available, rebuild instant session data packet.");
                    Context context = f24561a;
                    UMWorkDispatch.sendEvent(context, C6555a.f24603l, CoreProtocol.getInstance(context), null);
                }
            }
            synchronized (this.f24586w) {
                if (this.f24585v) {
                    Context context2 = f24561a;
                    UMWorkDispatch.sendEvent(context2, C6555a.f24604m, CoreProtocol.getInstance(context2), null);
                }
            }
        }
    }

    /* renamed from: a */
    public void mo23808a(Object obj) {
        if (obj != null) {
            try {
                JSONObject jSONObject = (JSONObject) obj;
                if (jSONObject.length() <= 0) {
                    return;
                }
                if (jSONObject.has("exception") && 101 == jSONObject.getInt("exception")) {
                    return;
                }
                m28670g(jSONObject);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public void mo23809a(Object obj, int i) {
        UMProcessDBHelper uMProcessDBHelper;
        String subProcessName;
        JSONArray jSONArray;
        if (!AnalyticsConfig.enable) {
            return;
        }
        try {
            switch (i) {
                case C6555a.f24592a /* 4097 */:
                    if (!UMUtils.isMainProgress(f24561a)) {
                        uMProcessDBHelper = UMProcessDBHelper.getInstance(f24561a);
                        subProcessName = UMFrUtils.getSubProcessName(f24561a);
                        jSONArray = new JSONArray();
                        uMProcessDBHelper.insertEventsInSubProcess(subProcessName, jSONArray.put(obj));
                        return;
                    }
                    if (obj != null) {
                        m28664e(obj);
                    }
                    if (f24569t.equals(((JSONObject) obj).optString("__i"))) {
                        return;
                    }
                    mo23811a(false);
                    return;
                case C6555a.f24593b /* 4098 */:
                    if (obj != null) {
                        m28664e(obj);
                    }
                    if (f24569t.equals(((JSONObject) obj).optString("__i"))) {
                        return;
                    }
                    mo23811a(false);
                    return;
                case C6555a.f24594c /* 4099 */:
                    C6571v.m28762a(f24561a);
                    return;
                case C6555a.f24595d /* 4100 */:
                    C6547l.m28630c(f24561a);
                    return;
                case C6555a.f24596e /* 4101 */:
                    UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> PROFILE_SIGNIN");
                    mo23810a((Object) null, true);
                    m28669g(obj);
                    return;
                case C6555a.f24597f /* 4102 */:
                    UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> PROFILE_SIGNOFF");
                    mo23810a((Object) null, true);
                    m28666f(obj);
                    return;
                case C6555a.f24598g /* 4103 */:
                    UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> START_SESSION");
                    C6568u.m28742a().mo23843a(f24561a, obj);
                    synchronized (this.f24586w) {
                        this.f24585v = true;
                    }
                    return;
                case C6555a.f24599h /* 4104 */:
                    C6568u.m28742a().mo23852c(f24561a, obj);
                    return;
                case C6555a.f24600i /* 4105 */:
                    mo23819d();
                    return;
                case C6555a.f24601j /* 4106 */:
                    m28672h(obj);
                    return;
                default:
                    switch (i) {
                        case 4352:
                            UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> INSTANT_SESSION_START");
                            C6568u.m28742a().mo23848b(f24561a, obj);
                            synchronized (this.f24586w) {
                                this.f24584u = true;
                            }
                            return;
                        case C6555a.f24603l /* 4353 */:
                            mo23810a(obj, true);
                            return;
                        case C6555a.f24604m /* 4354 */:
                            mo23817c();
                            return;
                        case C6555a.f24605n /* 4355 */:
                            if (UMUtils.isMainProgress(f24561a)) {
                                if (obj == null) {
                                    return;
                                }
                                m28664e(obj);
                                mo23819d();
                                return;
                            }
                            uMProcessDBHelper = UMProcessDBHelper.getInstance(f24561a);
                            subProcessName = UMFrUtils.getSubProcessName(f24561a);
                            jSONArray = new JSONArray();
                            uMProcessDBHelper.insertEventsInSubProcess(subProcessName, jSONArray.put(obj));
                            return;
                        case C6555a.f24606o /* 4356 */:
                            if (obj == null || f24571y == null || f24572z == null) {
                                return;
                            }
                            UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> PROFILE_CHANGE_NOTIFY");
                            String str = "";
                            String str2 = "";
                            if (!(obj instanceof JSONObject)) {
                                return;
                            }
                            JSONObject jSONObject = (JSONObject) obj;
                            if (jSONObject.has("uid") && jSONObject.has(C6520d.f24295M)) {
                                str = jSONObject.getString(C6520d.f24295M);
                                str2 = jSONObject.getString("uid");
                            }
                            m28654a(str2, str);
                            return;
                        default:
                            switch (i) {
                                case C6555a.f24609r /* 8195 */:
                                    C6419b.m28020a().mo23454a(obj);
                                    return;
                                case C6555a.f24610s /* 8196 */:
                                    C6419b.m28020a().mo23485m();
                                    return;
                                case C6555a.f24611t /* 8197 */:
                                    C6419b.m28020a().mo23483k();
                                    return;
                                default:
                                    switch (i) {
                                        case C6555a.f24612u /* 8199 */:
                                        case C6555a.f24613v /* 8200 */:
                                            C6419b.m28020a().mo23463b(obj);
                                            return;
                                        case C6555a.f24614w /* 8201 */:
                                            C6419b.m28020a().mo23463b((Object) null);
                                            return;
                                        default:
                                            switch (i) {
                                                case C6555a.f24615x /* 8208 */:
                                                    UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> receive DELAY_BUILD_ENVELOPE event.");
                                                    Context context = f24561a;
                                                    UMWorkDispatch.sendEvent(context, C6555a.f24616y, CoreProtocol.getInstance(context), null);
                                                    Context context2 = f24561a;
                                                    UMWorkDispatch.sendEvent(context2, C6555a.f24604m, CoreProtocol.getInstance(context2), null);
                                                    return;
                                                case C6555a.f24616y /* 8209 */:
                                                    mo23810a(obj, false);
                                                    return;
                                                case C6555a.f24617z /* 8210 */:
                                                    UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> recv BUILD_ENVELOPE_IMMEDIATELY.");
                                                    if (!UMUtils.isMainProgress(f24561a) || (this.f24573b.mo23827c() instanceof ReportPolicy.ReportQuasiRealtime)) {
                                                        return;
                                                    }
                                                    mo23811a(true);
                                                    return;
                                                default:
                                                    switch (i) {
                                                        case C6555a.f24589C /* 8213 */:
                                                            if (!FieldManager.allow(C6774b.f25344E)) {
                                                                return;
                                                            }
                                                            if (DeviceConfig.getGlobleActivity(f24561a) != null) {
                                                                C6568u.m28745b(f24561a);
                                                            }
                                                            Context context3 = f24561a;
                                                            UMWorkDispatch.sendEventEx(context3, C6555a.f24589C, CoreProtocol.getInstance(context3), null, 5000L);
                                                            return;
                                                        case C6555a.f24590D /* 8214 */:
                                                            if (obj == null || !(obj instanceof JSONObject)) {
                                                                return;
                                                            }
                                                            String optString = ((JSONObject) obj).optString(AnalyticsConfig.RTD_START_TIME);
                                                            String optString2 = ((JSONObject) obj).optString(AnalyticsConfig.RTD_PERIOD);
                                                            String optString3 = ((JSONObject) obj).optString("debugkey");
                                                            if (TextUtils.isEmpty(optString) || TextUtils.isEmpty(optString2) || TextUtils.isEmpty(optString3)) {
                                                                return;
                                                            }
                                                            C6614b.m28855a(f24561a, AnalyticsConfig.RTD_SP_FILE, AnalyticsConfig.RTD_START_TIME, optString);
                                                            C6614b.m28855a(f24561a, AnalyticsConfig.RTD_SP_FILE, AnalyticsConfig.RTD_PERIOD, optString2);
                                                            C6614b.m28855a(f24561a, AnalyticsConfig.RTD_SP_FILE, "debugkey", optString3);
                                                            return;
                                                        case C6555a.f24591E /* 8215 */:
                                                            C6614b.m28854a(f24561a, AnalyticsConfig.RTD_SP_FILE);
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
    public void mo23810a(Object obj, boolean z) {
        if (z) {
            if (!m28663d(true)) {
                return;
            }
        } else if (!UMEnvelopeBuild.isOnline(f24561a) || !m28663d(true)) {
            return;
        }
        m28673i();
    }

    /* renamed from: a */
    public void mo23811a(boolean z) {
        String str;
        if (m28661c(z)) {
            if (this.f24573b.mo23827c() instanceof ReportPolicy.ReportQuasiRealtime) {
                if (z) {
                    if (!UMEnvelopeBuild.isOnline(f24561a)) {
                        return;
                    }
                    str = "--->>> send session start in policy ReportQuasiRealtime.";
                } else if (!UMEnvelopeBuild.isReadyBuild(f24561a, UMLogDataProtocol.UMBusinessType.U_APP)) {
                    return;
                } else {
                    str = "--->>> send normal data in policy ReportQuasiRealtime.";
                }
            } else if (!UMEnvelopeBuild.isReadyBuild(f24561a, UMLogDataProtocol.UMBusinessType.U_APP)) {
                return;
            } else {
                str = "--->>> constructMessage()";
            }
            UMRTLog.m28909i(UMRTLog.RTLOG_TAG, str);
            m28674j();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00c4 A[Catch: all -> 0x00cd, TryCatch #0 {all -> 0x00cd, blocks: (B:34:0x00a1, B:35:0x00a6, B:37:0x00b3, B:39:0x00b9, B:40:0x00be, B:42:0x00c4, B:43:0x00c9, B:46:0x00aa), top: B:32:0x009f }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JSONObject mo23812b(long j) {
        if (TextUtils.isEmpty(C6574y.m28778a().mo23869d(UMGlobalContext.getAppContext(f24561a)))) {
            return null;
        }
        JSONObject mo23770b = C6541i.m28583a(UMGlobalContext.getAppContext(f24561a)).mo23770b(false);
        String[] m28076a = C6422c.m28076a(f24561a);
        if (m28076a != null && !TextUtils.isEmpty(m28076a[0]) && !TextUtils.isEmpty(m28076a[1])) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(C6520d.f24295M, m28076a[0]);
                jSONObject.put(C6520d.f24296N, m28076a[1]);
                if (jSONObject.length() > 0) {
                    mo23770b.put(C6520d.f24294L, jSONObject);
                }
            } catch (Throwable unused) {
            }
        }
        int mo23834a = C6561r.m28717a().mo23834a(f24561a);
        if (mo23770b.length() == 1 && mo23770b.optJSONObject(C6520d.f24294L) != null && mo23834a != 3) {
            return null;
        }
        C6561r.m28717a().mo23836b(mo23770b, f24561a);
        if (mo23770b.length() <= 0 && mo23834a != 3) {
            return null;
        }
        JSONObject m28675k = m28675k();
        if (m28675k != null) {
            m28659b(m28675k);
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            if (mo23834a != 3) {
                if (mo23770b.length() > 0) {
                }
                if (m28675k != null && m28675k.length() > 0) {
                    jSONObject2.put("header", m28675k);
                }
                if (jSONObject3.length() > 0) {
                    jSONObject2.put("content", jSONObject3);
                }
                return m28658b(jSONObject2, j);
            }
            mo23770b = new JSONObject();
            jSONObject3.put("analytics", mo23770b);
            if (m28675k != null) {
                jSONObject2.put("header", m28675k);
            }
            if (jSONObject3.length() > 0) {
            }
            return m28658b(jSONObject2, j);
        } catch (Throwable unused2) {
            return jSONObject2;
        }
    }

    /* renamed from: b */
    public JSONObject mo23813b(boolean z) {
        JSONArray jSONArray;
        int i;
        JSONArray jSONArray2;
        JSONObject jSONObject = null;
        try {
            jSONObject = C6541i.m28583a(f24561a).mo23763a(z);
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            } else {
                try {
                    if (jSONObject.has(C6520d.f24356n)) {
                        JSONArray jSONArray3 = jSONObject.getJSONArray(C6520d.f24356n);
                        JSONArray jSONArray4 = new JSONArray();
                        int i2 = 0;
                        while (i2 < jSONArray3.length()) {
                            JSONObject jSONObject2 = (JSONObject) jSONArray3.get(i2);
                            JSONArray optJSONArray = jSONObject2.optJSONArray(C6520d.f24362t);
                            JSONArray optJSONArray2 = jSONObject2.optJSONArray(C6520d.f24363u);
                            if (optJSONArray == null && optJSONArray2 != null) {
                                jSONObject2.put(C6520d.f24362t, optJSONArray2);
                                jSONObject2.remove(C6520d.f24363u);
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
                                jSONArraySortUtil.setCompareKey(C6520d.f24366x);
                                Collections.sort(arrayList, jSONArraySortUtil);
                                JSONArray jSONArray5 = new JSONArray();
                                for (JSONObject jSONObject3 : arrayList) {
                                    jSONArray5.put(jSONObject3);
                                }
                                jSONObject2.put(C6520d.f24362t, jSONArray5);
                                jSONObject2.remove(C6520d.f24363u);
                            }
                            if (jSONObject2.has(C6520d.f24362t)) {
                                JSONArray optJSONArray3 = jSONObject2.optJSONArray(C6520d.f24362t);
                                int i5 = 0;
                                while (i5 < optJSONArray3.length()) {
                                    JSONObject jSONObject4 = optJSONArray3.getJSONObject(i5);
                                    if (jSONObject4.has(C6520d.f24366x)) {
                                        jSONArray2 = jSONArray3;
                                        jSONObject4.put("ts", jSONObject4.getLong(C6520d.f24366x));
                                        jSONObject4.remove(C6520d.f24366x);
                                    } else {
                                        jSONArray2 = jSONArray3;
                                    }
                                    i5++;
                                    jSONArray3 = jSONArray2;
                                }
                                jSONArray = jSONArray3;
                                jSONObject2.put(C6520d.f24362t, optJSONArray3);
                                i = optJSONArray3.length();
                            } else {
                                jSONArray = jSONArray3;
                                i = 0;
                            }
                            jSONObject2.put(C6520d.f24368z, i);
                            jSONArray4.put(jSONObject2);
                            i2++;
                            jSONArray3 = jSONArray;
                        }
                        jSONObject.put(C6520d.f24356n, jSONArray4);
                    }
                } catch (Exception e) {
                    MLog.m29102e("merge pages error");
                    e.printStackTrace();
                }
            }
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f24561a);
            if (sharedPreferences != null) {
                String string = sharedPreferences.getString("userlevel", "");
                if (!TextUtils.isEmpty(string)) {
                    jSONObject.put("userlevel", string);
                }
            }
            String[] m28076a = C6422c.m28076a(f24561a);
            if (m28076a != null && !TextUtils.isEmpty(m28076a[0]) && !TextUtils.isEmpty(m28076a[1])) {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put(C6520d.f24295M, m28076a[0]);
                jSONObject5.put(C6520d.f24296N, m28076a[1]);
                if (jSONObject5.length() > 0) {
                    jSONObject.put(C6520d.f24294L, jSONObject5);
                }
            }
            if (ABTest.getService(f24561a).isInTest()) {
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put(ABTest.getService(f24561a).getTestName(), ABTest.getService(f24561a).getGroupInfo());
                jSONObject.put(C6520d.f24293K, jSONObject6);
            }
            C6561r.m28717a().mo23835a(jSONObject, f24561a);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* renamed from: b */
    public void mo23814b() {
    }

    /* renamed from: b */
    public void mo23815b(Context context) {
        try {
            C6541i.m28583a(context).mo23777d();
            m28681q();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public void mo23816b(Object obj) {
        if (obj != null) {
            try {
                JSONObject jSONObject = (JSONObject) obj;
                if (jSONObject.length() <= 0) {
                    return;
                }
                if (jSONObject.has("exception") && 101 == jSONObject.getInt("exception")) {
                    return;
                }
                m28667f(jSONObject);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: c */
    public void mo23817c() {
        mo23815b(f24561a);
        mo23819d();
        mo23811a(true);
    }

    /* renamed from: c */
    public void mo23818c(Object obj) {
        mo23815b(f24561a);
        mo23819d();
        if (m28663d(false)) {
            m28674j();
        }
    }

    /* renamed from: d */
    public void mo23819d() {
        try {
            if (this.f24578g.length() > 0) {
                UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>>*** flushMemoryData: 事件落库。");
                C6541i.m28583a(f24561a).mo23765a(this.f24578g);
                this.f24578g = new JSONArray();
            }
            PreferenceWrapper.getDefault(f24561a).edit().putLong(f24564n, this.f24582k).putInt(f24567q, this.f24580i).putInt(f24568r, this.f24581j).commit();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: d */
    public void mo23820d(Object obj) {
        m28682r();
        m28677m();
        m28678n();
        mo23811a(true);
    }

    /* renamed from: e */
    public void mo23821e() {
        if (m28663d(false)) {
            m28674j();
        }
    }

    /* renamed from: f */
    public long mo23822f() {
        SharedPreferences sharedPreferences;
        try {
            Context context = f24561a;
            if (context == null || (sharedPreferences = PreferenceWrapper.getDefault(context)) == null) {
                return 0L;
            }
            long j = sharedPreferences.getLong(f24562l, 0L);
            if (j == 0) {
                try {
                    long currentTimeMillis = System.currentTimeMillis();
                    sharedPreferences.edit().putLong(f24562l, currentTimeMillis).commit();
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
