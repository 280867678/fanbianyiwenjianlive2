package com.tencent.wxop.stat;

import android.content.Context;
import com.blankj.utilcode.p116a.C3550e;
import com.google.android.exoplayer2.extractor.p200d.C6115a;
import com.one.cucumber.constants.C8899c;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.p352a.p353a.p354a.p355a.C12165g;
import com.tencent.wxop.stat.common.C13404l;
import com.tencent.wxop.stat.common.C13409q;
import com.tencent.wxop.stat.common.StatConstants;
import com.tencent.wxop.stat.common.StatLogger;
import com.xiaomi.mipush.sdk.C16737c;
import java.net.URI;
import java.util.Iterator;
import org.fourthline.cling.support.messagebox.parser.MessageElement;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class StatConfig {

    /* renamed from: B */
    private static String f46673B;

    /* renamed from: C */
    private static String f46674C;

    /* renamed from: p */
    private static StatLogger f46706p = C13404l.m26245b();

    /* renamed from: a */
    static C13424f f46691a = new C13424f(2);

    /* renamed from: b */
    static C13424f f46692b = new C13424f(1);

    /* renamed from: q */
    private static StatReportStrategy f46707q = StatReportStrategy.APP_LAUNCH;

    /* renamed from: r */
    private static boolean f46708r = false;

    /* renamed from: s */
    private static boolean f46709s = true;

    /* renamed from: t */
    private static int f46710t = BuglyStrategy.C12196a.MAX_USERDATA_VALUE_LENGTH;

    /* renamed from: u */
    private static int f46711u = C6115a.f18327b;

    /* renamed from: v */
    private static int f46712v = 30;

    /* renamed from: w */
    private static int f46713w = 10;

    /* renamed from: x */
    private static int f46714x = 100;

    /* renamed from: y */
    private static int f46715y = 30;

    /* renamed from: z */
    private static int f46716z = 1;

    /* renamed from: c */
    static String f46693c = "__HIBERNATE__";

    /* renamed from: d */
    static String f46694d = "__HIBERNATE__TIME";

    /* renamed from: e */
    static String f46695e = "__MTA_KILL__";

    /* renamed from: A */
    private static String f46672A = null;

    /* renamed from: D */
    private static String f46675D = "mta_channel";

    /* renamed from: f */
    static String f46696f = "";

    /* renamed from: E */
    private static int f46676E = 180;

    /* renamed from: g */
    static boolean f46697g = false;

    /* renamed from: h */
    static int f46698h = 100;

    /* renamed from: i */
    static long f46699i = 10000;

    /* renamed from: F */
    private static int f46677F = 1024;

    /* renamed from: j */
    static boolean f46700j = true;

    /* renamed from: G */
    private static long f46678G = 0;

    /* renamed from: H */
    private static long f46679H = C16737c.f52584N;
    public static boolean isAutoExceptionCaught = true;

    /* renamed from: k */
    static volatile String f46701k = StatConstants.MTA_SERVER;

    /* renamed from: I */
    private static volatile String f46680I = StatConstants.MTA_REPORT_FULL_URL;

    /* renamed from: J */
    private static int f46681J = 0;

    /* renamed from: K */
    private static volatile int f46682K = 0;

    /* renamed from: L */
    private static int f46683L = 20;

    /* renamed from: M */
    private static int f46684M = 0;

    /* renamed from: N */
    private static boolean f46685N = false;

    /* renamed from: O */
    private static int f46686O = 4096;

    /* renamed from: P */
    private static boolean f46687P = false;

    /* renamed from: Q */
    private static String f46688Q = null;

    /* renamed from: R */
    private static boolean f46689R = false;

    /* renamed from: S */
    private static AbstractC13425g f46690S = null;

    /* renamed from: l */
    static boolean f46702l = true;

    /* renamed from: m */
    static int f46703m = 0;

    /* renamed from: n */
    static long f46704n = 10000;

    /* renamed from: o */
    static int f46705o = 512;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m26397a() {
        return f46712v;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m26390a(String str, String str2) {
        String string;
        try {
            string = f46692b.f46971b.getString(str);
        } catch (Throwable unused) {
            StatLogger statLogger = f46706p;
            statLogger.m26283w("can't find custom key:" + str);
        }
        return string != null ? string : str2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static synchronized void m26396a(int i) {
        synchronized (StatConfig.class) {
            f46682K = i;
        }
    }

    /* renamed from: a */
    static void m26394a(long j) {
        C13409q.m26201b(C13427i.m26164a(), f46693c, j);
        setEnableStatService(false);
        f46706p.warn("MTA is disable for current SDK version");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m26393a(Context context, C13424f fVar) {
        if (fVar.f46970a == f46692b.f46970a) {
            f46692b = fVar;
            m26389a(fVar.f46971b);
            if (!f46692b.f46971b.isNull("iplist")) {
                C13360a.m26352a(context).m26350a(f46692b.f46971b.getString("iplist"));
            }
        } else if (fVar.f46970a == f46691a.f46970a) {
            f46691a = fVar;
        }
    }

    /* renamed from: a */
    static void m26392a(Context context, C13424f fVar, JSONObject jSONObject) {
        boolean z = false;
        try {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (next.equalsIgnoreCase("v")) {
                    int i = jSONObject.getInt(next);
                    if (fVar.f46973d != i) {
                        z = true;
                    }
                    fVar.f46973d = i;
                } else if (next.equalsIgnoreCase(C8899c.C8901b.f28958c)) {
                    String string = jSONObject.getString(C8899c.C8901b.f28958c);
                    if (string.length() > 0) {
                        fVar.f46971b = new JSONObject(string);
                    }
                } else if (next.equalsIgnoreCase(MessageElement.XPATH_PREFIX)) {
                    fVar.f46972c = jSONObject.getString(MessageElement.XPATH_PREFIX);
                }
            }
            if (z) {
                C13381au a = C13381au.m26324a(C13427i.m26164a());
                if (a != null) {
                    a.m26315a(fVar);
                }
                if (fVar.f46970a == f46692b.f46970a) {
                    m26389a(fVar.f46971b);
                    m26384b(fVar.f46971b);
                }
            }
            m26393a(context, fVar);
        } catch (Throwable th) {
            f46706p.m26286e(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m26391a(Context context, JSONObject jSONObject) {
        JSONObject jSONObject2;
        C13424f fVar;
        try {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (next.equalsIgnoreCase(Integer.toString(f46692b.f46970a))) {
                    jSONObject2 = jSONObject.getJSONObject(next);
                    fVar = f46692b;
                } else if (next.equalsIgnoreCase(Integer.toString(f46691a.f46970a))) {
                    jSONObject2 = jSONObject.getJSONObject(next);
                    fVar = f46691a;
                } else if (next.equalsIgnoreCase("rs")) {
                    StatReportStrategy statReportStrategy = StatReportStrategy.getStatReportStrategy(jSONObject.getInt(next));
                    if (statReportStrategy != null) {
                        f46707q = statReportStrategy;
                        if (isDebugEnable()) {
                            StatLogger statLogger = f46706p;
                            statLogger.m26288d("Change to ReportStrategy:" + statReportStrategy.name());
                        }
                    }
                } else {
                    return;
                }
                m26392a(context, fVar, jSONObject2);
            }
        } catch (JSONException e) {
            f46706p.m26286e((Throwable) e);
        }
    }

    /* renamed from: a */
    static void m26389a(JSONObject jSONObject) {
        try {
            StatReportStrategy statReportStrategy = StatReportStrategy.getStatReportStrategy(jSONObject.getInt("rs"));
            if (statReportStrategy != null) {
                setStatSendStrategy(statReportStrategy);
            }
        } catch (JSONException unused) {
            if (isDebugEnable()) {
                f46706p.m26285i("rs not found.");
            }
        }
    }

    /* renamed from: a */
    static boolean m26395a(int i, int i2, int i3) {
        return i >= i2 && i <= i3;
    }

    /* renamed from: a */
    static boolean m26388a(JSONObject jSONObject, String str, String str2) {
        if (jSONObject.isNull(str)) {
            return false;
        }
        String optString = jSONObject.optString(str);
        return C13404l.m26240c(str2) && C13404l.m26240c(optString) && str2.equalsIgnoreCase(optString);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m26387b() {
        f46684M++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m26386b(int i) {
        if (i >= 0) {
            f46684M = i;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0040 A[Catch: Exception -> 0x01b1, TryCatch #0 {Exception -> 0x01b1, blocks: (B:3:0x0004, B:5:0x0010, B:8:0x001c, B:10:0x0023, B:12:0x002b, B:13:0x002d, B:14:0x0032, B:16:0x0036, B:19:0x0040, B:21:0x0046, B:22:0x005e, B:23:0x0077, B:25:0x0080, B:26:0x0088, B:28:0x0092, B:29:0x00a8, B:31:0x00b4, B:32:0x00cc, B:34:0x00e2, B:35:0x00f8, B:38:0x0110, B:39:0x0124, B:41:0x013a, B:42:0x014e, B:44:0x0162, B:45:0x0182, B:47:0x018e, B:50:0x01a9), top: B:55:0x0004 }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void m26385b(android.content.Context r8, org.json.JSONObject r9) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.wxop.stat.StatConfig.m26385b(android.content.Context, org.json.JSONObject):void");
    }

    /* renamed from: b */
    static void m26384b(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() != 0) {
            try {
                m26385b(C13427i.m26164a(), jSONObject);
                String string = jSONObject.getString(f46693c);
                if (isDebugEnable()) {
                    StatLogger statLogger = f46706p;
                    statLogger.m26288d("hibernateVer:" + string + ", current version:2.0.4");
                }
                long b = C13404l.m26243b(string);
                if (C13404l.m26243b(StatConstants.VERSION) <= b) {
                    m26394a(b);
                }
            } catch (JSONException unused) {
                f46706p.m26288d("__HIBERNATE__ not found.");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static int m26383c() {
        return f46684M;
    }

    public static synchronized String getAppKey(Context context) {
        String str;
        synchronized (StatConfig.class) {
            str = f46673B;
        }
        return str;
    }

    public static int getCurSessionStatReportCount() {
        return f46682K;
    }

    public static AbstractC13425g getCustomLogger() {
        return f46690S;
    }

    public static String getCustomProperty(String str) {
        try {
            return f46691a.f46971b.getString(str);
        } catch (Throwable th) {
            f46706p.m26286e(th);
            return null;
        }
    }

    public static String getCustomProperty(String str, String str2) {
        String string;
        try {
            string = f46691a.f46971b.getString(str);
        } catch (Throwable th) {
            f46706p.m26286e(th);
        }
        return string != null ? string : str2;
    }

    public static String getCustomUserId(Context context) {
        if (context == null) {
            f46706p.error("Context for getCustomUid is null.");
            return null;
        }
        if (f46688Q == null) {
            f46688Q = C13409q.m26203a(context, "MTA_CUSTOM_UID", "");
        }
        return f46688Q;
    }

    public static long getFlushDBSpaceMS() {
        return f46704n;
    }

    public static synchronized String getInstallChannel(Context context) {
        String str;
        synchronized (StatConfig.class) {
            str = f46674C;
        }
        return str;
    }

    public static String getLocalMidOnly(Context context) {
        return context != null ? C12165g.m31143C(context).m31140p().m31151a() : "0";
    }

    public static int getMaxBatchReportCount() {
        return f46715y;
    }

    public static int getMaxDaySessionNumbers() {
        return f46683L;
    }

    public static int getMaxImportantDataSendRetryCount() {
        return f46714x;
    }

    public static int getMaxParallelTimmingEvents() {
        return f46677F;
    }

    public static int getMaxReportEventLength() {
        return f46686O;
    }

    public static int getMaxSendRetryCount() {
        return f46713w;
    }

    public static int getMaxSessionStatReportCount() {
        return f46681J;
    }

    public static int getMaxStoreEventCount() {
        return f46711u;
    }

    public static String getMid(Context context) {
        return getLocalMidOnly(context);
    }

    public static long getMsPeriodForMethodsCalledLimitClear() {
        return f46699i;
    }

    public static int getNumEventsCachedInMemory() {
        return f46703m;
    }

    public static int getNumEventsCommitPerSec() {
        return f46716z;
    }

    public static int getNumOfMethodsCalledLimit() {
        return f46698h;
    }

    public static String getQQ(Context context) {
        return C13409q.m26203a(context, "mta.acc.qq", f46696f);
    }

    public static int getReportCompressedSize() {
        return f46705o;
    }

    public static int getSendPeriodMinutes() {
        return f46676E;
    }

    public static int getSessionTimoutMillis() {
        return f46710t;
    }

    public static String getStatReportHost() {
        return f46701k;
    }

    public static String getStatReportUrl() {
        return f46680I;
    }

    public static StatReportStrategy getStatSendStrategy() {
        return f46707q;
    }

    public static boolean isAutoExceptionCaught() {
        return isAutoExceptionCaught;
    }

    public static boolean isDebugEnable() {
        return f46708r;
    }

    public static boolean isEnableConcurrentProcess() {
        return f46687P;
    }

    public static boolean isEnableSmartReporting() {
        return f46700j;
    }

    public static boolean isEnableStatService() {
        return f46709s;
    }

    public static boolean isReportEventsByOrder() {
        return f46702l;
    }

    public static boolean isXGProMode() {
        return f46689R;
    }

    public static void setAppKey(Context context, String str) {
        StatLogger statLogger;
        String str2;
        if (context == null) {
            statLogger = f46706p;
            str2 = "ctx in StatConfig.setAppKey() is null";
        } else if (str == null || str.length() > 256) {
            statLogger = f46706p;
            str2 = "appkey in StatConfig.setAppKey() is null or exceed 256 bytes";
        } else {
            f46673B = str;
            return;
        }
        statLogger.error(str2);
    }

    public static void setAppKey(String str) {
        StatLogger statLogger;
        String str2;
        if (str == null) {
            statLogger = f46706p;
            str2 = "appkey in StatConfig.setAppKey() is null";
        } else if (str.length() > 256) {
            statLogger = f46706p;
            str2 = "The length of appkey cann't exceed 256 bytes.";
        } else {
            f46673B = str;
            return;
        }
        statLogger.error(str2);
    }

    public static void setAutoExceptionCaught(boolean z) {
        isAutoExceptionCaught = z;
    }

    public static void setCustomLogger(AbstractC13425g gVar) {
        f46690S = gVar;
    }

    public static void setCustomUserId(Context context, String str) {
        if (context == null) {
            f46706p.error("Context for setCustomUid is null.");
            return;
        }
        C13409q.m26200b(context, "MTA_CUSTOM_UID", str);
        f46688Q = str;
    }

    public static void setDebugEnable(boolean z) {
        f46708r = z;
        C13404l.m26245b().setDebugEnable(z);
    }

    public static void setEnableConcurrentProcess(boolean z) {
        f46687P = z;
    }

    public static void setEnableSmartReporting(boolean z) {
        f46700j = z;
    }

    public static void setEnableStatService(boolean z) {
        f46709s = z;
        if (!z) {
            f46706p.warn("!!!!!!MTA StatService has been disabled!!!!!!");
        }
    }

    public static void setFlushDBSpaceMS(long j) {
        if (j > 0) {
            f46704n = j;
        }
    }

    public static void setInstallChannel(Context context, String str) {
        if (str.length() > 128) {
            f46706p.error("the length of installChannel can not exceed the range of 128 bytes.");
        } else {
            f46674C = str;
        }
    }

    public static void setInstallChannel(String str) {
        f46674C = str;
    }

    public static void setMaxBatchReportCount(int i) {
        if (!m26395a(i, 2, 1000)) {
            f46706p.error("setMaxBatchReportCount can not exceed the range of [2,1000].");
        } else {
            f46715y = i;
        }
    }

    public static void setMaxDaySessionNumbers(int i) {
        if (i <= 0) {
            f46706p.m26287e("maxDaySessionNumbers must be greater than 0.");
        } else {
            f46683L = i;
        }
    }

    public static void setMaxImportantDataSendRetryCount(int i) {
        if (i > 100) {
            f46714x = i;
        }
    }

    public static void setMaxParallelTimmingEvents(int i) {
        if (!m26395a(i, 1, 4096)) {
            f46706p.error("setMaxParallelTimmingEvents can not exceed the range of [1, 4096].");
        } else {
            f46677F = i;
        }
    }

    public static void setMaxReportEventLength(int i) {
        if (i <= 0) {
            f46706p.error("maxReportEventLength on setMaxReportEventLength() must greater than 0.");
        } else {
            f46686O = i;
        }
    }

    public static void setMaxSendRetryCount(int i) {
        if (!m26395a(i, 1, 1000)) {
            f46706p.error("setMaxSendRetryCount can not exceed the range of [1,1000].");
        } else {
            f46713w = i;
        }
    }

    public static void setMaxSessionStatReportCount(int i) {
        if (i < 0) {
            f46706p.error("maxSessionStatReportCount cannot be less than 0.");
        } else {
            f46681J = i;
        }
    }

    public static void setMaxStoreEventCount(int i) {
        if (!m26395a(i, 0, 500000)) {
            f46706p.error("setMaxStoreEventCount can not exceed the range of [0, 500000].");
        } else {
            f46711u = i;
        }
    }

    public static void setNumEventsCachedInMemory(int i) {
        if (i >= 0) {
            f46703m = i;
        }
    }

    public static void setNumEventsCommitPerSec(int i) {
        if (i > 0) {
            f46716z = i;
        }
    }

    public static void setNumOfMethodsCalledLimit(int i, long j) {
        f46698h = i;
        if (j >= 1000) {
            f46699i = j;
        }
    }

    public static void setQQ(Context context, String str) {
        C13409q.m26200b(context, "mta.acc.qq", str);
        f46696f = str;
    }

    public static void setReportCompressedSize(int i) {
        if (i > 0) {
            f46705o = i;
        }
    }

    public static void setReportEventsByOrder(boolean z) {
        f46702l = z;
    }

    public static void setSendPeriodMinutes(int i) {
        if (!m26395a(i, 1, 10080)) {
            f46706p.error("setSendPeriodMinutes can not exceed the range of [1, 7*24*60] minutes.");
        } else {
            f46676E = i;
        }
    }

    public static void setSessionTimoutMillis(int i) {
        if (!m26395a(i, 1000, (int) C3550e.f10645e)) {
            f46706p.error("setSessionTimoutMillis can not exceed the range of [1000, 24 * 60 * 60 * 1000].");
        } else {
            f46710t = i;
        }
    }

    public static void setStatReportUrl(String str) {
        if (str == null || str.length() == 0) {
            f46706p.error("statReportUrl cannot be null or empty.");
            return;
        }
        f46680I = str;
        try {
            f46701k = new URI(f46680I).getHost();
        } catch (Exception e) {
            f46706p.m26283w(e);
        }
        if (isDebugEnable()) {
            StatLogger statLogger = f46706p;
            statLogger.m26285i("url:" + f46680I + ", domain:" + f46701k);
        }
    }

    public static void setStatSendStrategy(StatReportStrategy statReportStrategy) {
        f46707q = statReportStrategy;
        if (statReportStrategy != StatReportStrategy.PERIOD) {
            StatServiceImpl.f46724c = 0L;
        }
        if (isDebugEnable()) {
            StatLogger statLogger = f46706p;
            statLogger.m26288d("Change to statSendStrategy: " + statReportStrategy);
        }
    }

    public static void setXGProMode(boolean z) {
        f46689R = z;
    }
}
