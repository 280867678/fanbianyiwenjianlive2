package com.tencent.wxop.stat;

import android.content.Context;
import com.blankj.utilcode.p116a.C3550e;
import com.tencent.wxop.stat.common.C13394b;
import com.tencent.wxop.stat.common.C13397e;
import com.tencent.wxop.stat.common.C13404l;
import com.tencent.wxop.stat.common.C13409q;
import com.tencent.wxop.stat.common.StatConstants;
import com.tencent.wxop.stat.common.StatLogger;
import com.tencent.wxop.stat.event.C13413a;
import com.tencent.wxop.stat.event.C13415c;
import com.tencent.wxop.stat.event.C13420h;
import com.tencent.wxop.stat.event.C13423k;
import com.xiaomi.mipush.sdk.C16737c;
import java.lang.Thread;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class StatServiceImpl {

    /* renamed from: d */
    private static C13397e f46725d;

    /* renamed from: e */
    private static volatile Map<C13415c, Long> f46726e = new ConcurrentHashMap();

    /* renamed from: f */
    private static volatile Map<String, Properties> f46727f = new ConcurrentHashMap();

    /* renamed from: g */
    private static volatile Map<Integer, Integer> f46728g = new ConcurrentHashMap(10);

    /* renamed from: h */
    private static volatile long f46729h = 0;

    /* renamed from: i */
    private static volatile long f46730i = 0;

    /* renamed from: j */
    private static volatile long f46731j = 0;

    /* renamed from: k */
    private static String f46732k = "";

    /* renamed from: l */
    private static volatile int f46733l = 0;

    /* renamed from: m */
    private static volatile String f46734m = "";

    /* renamed from: n */
    private static volatile String f46735n = "";

    /* renamed from: o */
    private static Map<String, Long> f46736o = new ConcurrentHashMap();

    /* renamed from: p */
    private static Map<String, Long> f46737p = new ConcurrentHashMap();

    /* renamed from: q */
    private static StatLogger f46738q = C13404l.m26245b();

    /* renamed from: r */
    private static Thread.UncaughtExceptionHandler f46739r = null;

    /* renamed from: s */
    private static volatile boolean f46740s = true;

    /* renamed from: a */
    static volatile int f46722a = 0;

    /* renamed from: b */
    static volatile long f46723b = 0;

    /* renamed from: t */
    private static Context f46741t = null;

    /* renamed from: c */
    static volatile long f46724c = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m26375a(Context context, boolean z, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        long currentTimeMillis = System.currentTimeMillis();
        boolean z2 = z && currentTimeMillis - f46730i >= ((long) StatConfig.getSessionTimoutMillis());
        f46730i = currentTimeMillis;
        if (f46731j == 0) {
            f46731j = C13404l.m26242c();
        }
        if (currentTimeMillis >= f46731j) {
            f46731j = C13404l.m26242c();
            if (C13381au.m26324a(context).m26306b(context).m26278d() != 1) {
                C13381au.m26324a(context).m26306b(context).m26281a(1);
            }
            StatConfig.m26386b(0);
            f46722a = 0;
            f46732k = C13404l.m26255a(0);
            z2 = true;
        }
        String str = f46732k;
        if (C13404l.m26249a(statSpecifyReportedInfo)) {
            str = statSpecifyReportedInfo.getAppKey() + f46732k;
        }
        if (!f46737p.containsKey(str)) {
            z2 = true;
        }
        if (z2) {
            if (C13404l.m26249a(statSpecifyReportedInfo)) {
                m26377a(context, statSpecifyReportedInfo);
            } else if (StatConfig.m26383c() < StatConfig.getMaxDaySessionNumbers()) {
                C13404l.m26216v(context);
                m26377a(context, (StatSpecifyReportedInfo) null);
            } else {
                f46738q.m26287e("Exceed StatConfig.getMaxDaySessionNumbers().");
            }
            f46737p.put(str, 1L);
        }
        if (f46740s) {
            testSpeed(context);
            f46740s = false;
        }
        return f46733l;
    }

    /* renamed from: a */
    static synchronized void m26379a(Context context) {
        synchronized (StatServiceImpl.class) {
            if (context != null) {
                if (f46725d == null) {
                    if (m26371b(context)) {
                        Context applicationContext = context.getApplicationContext();
                        f46741t = applicationContext;
                        f46725d = new C13397e();
                        f46732k = C13404l.m26255a(0);
                        f46729h = System.currentTimeMillis() + StatConfig.f46699i;
                        f46725d.m26273a(new RunnableC13430l(applicationContext));
                    }
                }
            }
        }
    }

    /* renamed from: a */
    static void m26377a(Context context, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        if (m26367c(context) != null) {
            if (StatConfig.isDebugEnable()) {
                f46738q.m26288d("start new session.");
            }
            if (statSpecifyReportedInfo == null || f46733l == 0) {
                f46733l = C13404l.m26256a();
            }
            StatConfig.m26396a(0);
            StatConfig.m26387b();
            new C13377aq(new C13423k(context, f46733l, m26372b(), statSpecifyReportedInfo)).m26335a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m26376a(Context context, Throwable th) {
        if (StatConfig.isEnableStatService()) {
            Context context2 = getContext(context);
            if (context2 == null) {
                f46738q.error("The Context of StatService.reportSdkSelfException() can not be null!");
            } else if (m26367c(context2) != null) {
                f46725d.m26273a(new RunnableC13435q(context2, th));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m26381a() {
        if (f46722a < 2) {
            return false;
        }
        f46723b = System.currentTimeMillis();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m26374a(String str) {
        return str == null || str.length() == 0;
    }

    /* renamed from: b */
    static JSONObject m26372b() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (StatConfig.f46692b.f46973d != 0) {
                jSONObject2.put("v", StatConfig.f46692b.f46973d);
            }
            jSONObject.put(Integer.toString(StatConfig.f46692b.f46970a), jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            if (StatConfig.f46691a.f46973d != 0) {
                jSONObject3.put("v", StatConfig.f46691a.f46973d);
            }
            jSONObject.put(Integer.toString(StatConfig.f46691a.f46970a), jSONObject3);
        } catch (JSONException e) {
            f46738q.m26286e((Throwable) e);
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m26370b(Context context, StatAccount statAccount, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        try {
            new C13377aq(new C13413a(context, m26375a(context, false, statSpecifyReportedInfo), statAccount, statSpecifyReportedInfo)).m26335a();
        } catch (Throwable th) {
            f46738q.m26286e(th);
            m26376a(context, th);
        }
    }

    /* renamed from: b */
    static boolean m26371b(Context context) {
        boolean z;
        long a = C13409q.m26204a(context, StatConfig.f46693c, 0L);
        long b = C13404l.m26243b(StatConstants.VERSION);
        boolean z2 = false;
        if (b <= a) {
            StatLogger statLogger = f46738q;
            statLogger.error("MTA is disable for current version:" + b + ",wakeup version:" + a);
            z = false;
        } else {
            z = true;
        }
        long a2 = C13409q.m26204a(context, StatConfig.f46694d, 0L);
        if (a2 > System.currentTimeMillis()) {
            StatLogger statLogger2 = f46738q;
            statLogger2.error("MTA is disable for current time:" + System.currentTimeMillis() + ",wakeup time:" + a2);
        } else {
            z2 = z;
        }
        StatConfig.setEnableStatService(z2);
        return z2;
    }

    /* renamed from: c */
    static C13397e m26367c(Context context) {
        if (f46725d == null) {
            synchronized (StatServiceImpl.class) {
                if (f46725d == null) {
                    m26379a(context);
                }
            }
        }
        return f46725d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static void m26368c() {
        f46722a = 0;
        f46723b = 0L;
    }

    public static void commitEvents(Context context, int i) {
        StatLogger statLogger;
        String str;
        if (StatConfig.isEnableStatService()) {
            if (StatConfig.isDebugEnable()) {
                StatLogger statLogger2 = f46738q;
                statLogger2.m26285i("commitEvents, maxNumber=" + i);
            }
            Context context2 = getContext(context);
            if (context2 == null) {
                statLogger = f46738q;
                str = "The Context of StatService.commitEvents() can not be null!";
            } else if (i < -1 || i == 0) {
                statLogger = f46738q;
                str = "The maxNumber of StatService.commitEvents() should be -1 or bigger than 0.";
            } else if (C13360a.m26352a(f46741t).m26344f() && m26367c(context2) != null) {
                f46725d.m26273a(new RunnableC13364ad(context2, i));
                return;
            } else {
                return;
            }
            statLogger.error(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static void m26365d() {
        f46722a++;
        f46723b = System.currentTimeMillis();
        flushDataToDB(f46741t);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static void m26364d(Context context) {
        if (StatConfig.isEnableStatService()) {
            Context context2 = getContext(context);
            if (context2 == null) {
                f46738q.error("The Context of StatService.sendNetworkDetector() can not be null!");
                return;
            }
            try {
                C13427i.m26159b(context2).m26162a(new C13420h(context2), new C13438t());
            } catch (Throwable th) {
                f46738q.m26286e(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static void m26362e(Context context) {
        f46724c = System.currentTimeMillis() + (StatConfig.getSendPeriodMinutes() * C3550e.f10643c);
        C13409q.m26201b(context, "last_period_ts", f46724c);
        commitEvents(context, -1);
    }

    public static void flushDataToDB(Context context) {
        if (StatConfig.isEnableStatService() && StatConfig.f46703m > 0) {
            Context context2 = getContext(context);
            if (context2 == null) {
                f46738q.error("The Context of StatService.testSpeed() can not be null!");
            } else {
                C13381au.m26324a(context2).m26301c();
            }
        }
    }

    public static Properties getCommonKeyValueForKVEvent(String str) {
        return f46727f.get(str);
    }

    public static Context getContext(Context context) {
        return context != null ? context : f46741t;
    }

    public static void onLowMemory(Context context) {
        if (StatConfig.isEnableStatService() && m26367c(getContext(context)) != null) {
            f46725d.m26273a(new RunnableC13433o(context));
        }
    }

    public static void onPause(Context context, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        if (StatConfig.isEnableStatService() && m26367c(context) != null) {
            f46725d.m26273a(new RunnableC13431m(context, statSpecifyReportedInfo));
        }
    }

    public static void onResume(Context context, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        if (StatConfig.isEnableStatService() && m26367c(context) != null) {
            f46725d.m26273a(new RunnableC13370aj(context, statSpecifyReportedInfo));
        }
    }

    public static void onStop(Context context, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        if (StatConfig.isEnableStatService()) {
            Context context2 = getContext(context);
            if (m26367c(context2) != null) {
                f46725d.m26273a(new RunnableC13432n(context2));
            }
        }
    }

    public static void reportAccount(Context context, StatAccount statAccount, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        if (StatConfig.isEnableStatService()) {
            Context context2 = getContext(context);
            if (context2 == null) {
                f46738q.m26287e("context is null in reportAccount.");
            } else if (m26367c(context2) != null) {
                f46725d.m26273a(new RunnableC13372al(statAccount, context2, statSpecifyReportedInfo));
            }
        }
    }

    public static void reportAppMonitorStat(Context context, StatAppMonitor statAppMonitor, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        StatLogger statLogger;
        String str;
        if (StatConfig.isEnableStatService()) {
            Context context2 = getContext(context);
            if (context2 == null) {
                statLogger = f46738q;
                str = "The Context of StatService.reportAppMonitorStat() can not be null!";
            } else if (statAppMonitor == null) {
                statLogger = f46738q;
                str = "The StatAppMonitor of StatService.reportAppMonitorStat() can not be null!";
            } else if (statAppMonitor.getInterfaceName() == null) {
                statLogger = f46738q;
                str = "The interfaceName of StatAppMonitor on StatService.reportAppMonitorStat() can not be null!";
            } else {
                StatAppMonitor clone = statAppMonitor.clone();
                if (m26367c(context2) != null) {
                    f46725d.m26273a(new RunnableC13361aa(context2, statSpecifyReportedInfo, clone));
                    return;
                }
                return;
            }
            statLogger.error(str);
        }
    }

    public static void reportError(Context context, String str, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        if (StatConfig.isEnableStatService()) {
            Context context2 = getContext(context);
            if (context2 == null) {
                f46738q.error("The Context of StatService.reportError() can not be null!");
            } else if (m26367c(context2) != null) {
                f46725d.m26273a(new RunnableC13434p(str, context2, statSpecifyReportedInfo));
            }
        }
    }

    public static void reportException(Context context, Throwable th, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        if (StatConfig.isEnableStatService()) {
            Context context2 = getContext(context);
            if (context2 == null) {
                f46738q.error("The Context of StatService.reportException() can not be null!");
            } else if (m26367c(context2) != null) {
                f46725d.m26273a(new RunnableC13436r(th, context2, statSpecifyReportedInfo));
            }
        }
    }

    public static void reportGameUser(Context context, StatGameUser statGameUser, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        if (StatConfig.isEnableStatService()) {
            Context context2 = getContext(context);
            if (context2 == null) {
                f46738q.error("The Context of StatService.reportGameUser() can not be null!");
            } else if (m26367c(context2) != null) {
                f46725d.m26273a(new RunnableC13373am(statGameUser, context2, statSpecifyReportedInfo));
            }
        }
    }

    public static void reportQQ(Context context, String str, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        if (StatConfig.isEnableStatService()) {
            Context context2 = getContext(context);
            if (context2 == null) {
                f46738q.error("context is null in reportQQ()");
            } else if (m26367c(context2) != null) {
                f46725d.m26273a(new RunnableC13371ak(str, context2, statSpecifyReportedInfo));
            }
        }
    }

    public static void setCommonKeyValueForKVEvent(String str, Properties properties) {
        if (!C13404l.m26240c(str)) {
            f46738q.m26287e("event_id or commonProp for setCommonKeyValueForKVEvent is invalid.");
        } else if (properties == null || properties.size() <= 0) {
            f46727f.remove(str);
        } else {
            f46727f.put(str, (Properties) properties.clone());
        }
    }

    public static void setContext(Context context) {
        if (context != null) {
            f46741t = context.getApplicationContext();
        }
    }

    public static void setEnvAttributes(Context context, Map<String, String> map) {
        if (map == null || map.size() > 512) {
            f46738q.error("The map in setEnvAttributes can't be null or its size can't exceed 512.");
            return;
        }
        try {
            C13394b.m26276a(context, map);
        } catch (JSONException e) {
            f46738q.m26286e((Throwable) e);
        }
    }

    public static void startNewSession(Context context, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        if (StatConfig.isEnableStatService()) {
            Context context2 = getContext(context);
            if (context2 == null) {
                f46738q.error("The Context of StatService.startNewSession() can not be null!");
            } else if (m26367c(context2) != null) {
                f46725d.m26273a(new RunnableC13369ai(context2, statSpecifyReportedInfo));
            }
        }
    }

    public static boolean startStatService(Context context, String str, String str2, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        try {
            if (!StatConfig.isEnableStatService()) {
                f46738q.error("MTA StatService is disable.");
                return false;
            }
            if (StatConfig.isDebugEnable()) {
                f46738q.m26288d("MTA SDK version, current: " + StatConstants.VERSION + " ,required: " + str2);
            }
            if (!(context == null || str2 == null)) {
                if (C13404l.m26243b(StatConstants.VERSION) < C13404l.m26243b(str2)) {
                    f46738q.error(("MTA SDK version conflicted, current: " + StatConstants.VERSION + ",required: " + str2) + ". please delete the current SDK and download the latest one. official website: http://mta.qq.com/ or http://mta.oa.com/");
                    StatConfig.setEnableStatService(false);
                    return false;
                }
                String installChannel = StatConfig.getInstallChannel(context);
                if (installChannel == null || installChannel.length() == 0) {
                    StatConfig.setInstallChannel(C16737c.f52603s);
                }
                if (str != null) {
                    StatConfig.setAppKey(context, str);
                }
                if (m26367c(context) == null) {
                    return true;
                }
                f46725d.m26273a(new RunnableC13374an(context, statSpecifyReportedInfo));
                return true;
            }
            f46738q.error("Context or mtaSdkVersion in StatService.startStatService() is null, please check it!");
            StatConfig.setEnableStatService(false);
            return false;
        } catch (Throwable th) {
            f46738q.m26286e(th);
            return false;
        }
    }

    public static void stopSession() {
        f46730i = 0L;
    }

    public static void testSpeed(Context context) {
        if (StatConfig.isEnableStatService()) {
            Context context2 = getContext(context);
            if (context2 == null) {
                f46738q.error("The Context of StatService.testSpeed() can not be null!");
            } else if (m26367c(context2) != null) {
                f46725d.m26273a(new RunnableC13365ae(context2));
            }
        }
    }

    public static void testSpeed(Context context, Map<String, Integer> map, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        StatLogger statLogger;
        String str;
        if (StatConfig.isEnableStatService()) {
            Context context2 = getContext(context);
            if (context2 == null) {
                statLogger = f46738q;
                str = "The Context of StatService.testSpeed() can not be null!";
            } else if (map == null || map.size() == 0) {
                statLogger = f46738q;
                str = "The domainMap of StatService.testSpeed() can not be null or empty!";
            } else {
                HashMap hashMap = new HashMap(map);
                if (m26367c(context2) != null) {
                    f46725d.m26273a(new RunnableC13366af(context2, hashMap, statSpecifyReportedInfo));
                    return;
                }
                return;
            }
            statLogger.error(str);
        }
    }

    public static void trackBeginPage(Context context, String str, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        if (StatConfig.isEnableStatService()) {
            Context context2 = getContext(context);
            if (context2 == null || str == null || str.length() == 0) {
                f46738q.error("The Context or pageName of StatService.trackBeginPage() can not be null or empty!");
                return;
            }
            String str2 = new String(str);
            if (m26367c(context2) != null) {
                f46725d.m26273a(new RunnableC13441w(str2, context2, statSpecifyReportedInfo));
            }
        }
    }

    public static void trackCustomBeginEvent(Context context, String str, StatSpecifyReportedInfo statSpecifyReportedInfo, String... strArr) {
        if (StatConfig.isEnableStatService()) {
            Context context2 = getContext(context);
            if (context2 == null) {
                f46738q.error("The Context of StatService.trackCustomBeginEvent() can not be null!");
                return;
            }
            C13415c cVar = new C13415c(str, strArr, null);
            if (m26367c(context2) != null) {
                f46725d.m26273a(new RunnableC13440v(str, cVar, context2));
            }
        }
    }

    public static void trackCustomBeginKVEvent(Context context, String str, Properties properties, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        if (StatConfig.isEnableStatService()) {
            Context context2 = getContext(context);
            if (context2 == null) {
                f46738q.error("The Context of StatService.trackCustomBeginEvent() can not be null!");
                return;
            }
            C13415c cVar = new C13415c(str, null, properties);
            if (m26367c(context2) != null) {
                f46725d.m26273a(new RunnableC13443y(str, cVar, context2));
            }
        }
    }

    public static void trackCustomEndEvent(Context context, String str, StatSpecifyReportedInfo statSpecifyReportedInfo, String... strArr) {
        if (StatConfig.isEnableStatService()) {
            Context context2 = getContext(context);
            if (context2 == null) {
                f46738q.error("The Context of StatService.trackCustomEndEvent() can not be null!");
                return;
            }
            C13415c cVar = new C13415c(str, strArr, null);
            if (m26367c(context2) != null) {
                f46725d.m26273a(new RunnableC13442x(str, cVar, context2, statSpecifyReportedInfo));
            }
        }
    }

    public static void trackCustomEndKVEvent(Context context, String str, Properties properties, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        if (StatConfig.isEnableStatService()) {
            Context context2 = getContext(context);
            if (context2 == null) {
                f46738q.error("The Context of StatService.trackCustomEndEvent() can not be null!");
                return;
            }
            C13415c cVar = new C13415c(str, null, properties);
            if (m26367c(context2) != null) {
                f46725d.m26273a(new RunnableC13444z(str, cVar, context2, statSpecifyReportedInfo));
            }
        }
    }

    public static void trackCustomEvent(Context context, String str, StatSpecifyReportedInfo statSpecifyReportedInfo, String... strArr) {
        StatLogger statLogger;
        String str2;
        if (StatConfig.isEnableStatService()) {
            Context context2 = getContext(context);
            if (context2 == null) {
                statLogger = f46738q;
                str2 = "The Context of StatService.trackCustomEvent() can not be null!";
            } else if (m26374a(str)) {
                statLogger = f46738q;
                str2 = "The event_id of StatService.trackCustomEvent() can not be null or empty.";
            } else {
                C13415c cVar = new C13415c(str, strArr, null);
                if (m26367c(context2) != null) {
                    f46725d.m26273a(new RunnableC13437s(context2, statSpecifyReportedInfo, cVar));
                    return;
                }
                return;
            }
            statLogger.error(str2);
        }
    }

    public static void trackCustomKVEvent(Context context, String str, Properties properties, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        StatLogger statLogger;
        String str2;
        if (StatConfig.isEnableStatService()) {
            Context context2 = getContext(context);
            if (context2 == null) {
                statLogger = f46738q;
                str2 = "The Context of StatService.trackCustomEvent() can not be null!";
            } else if (m26374a(str)) {
                statLogger = f46738q;
                str2 = "The event_id of StatService.trackCustomEvent() can not be null or empty.";
            } else {
                C13415c cVar = new C13415c(str, null, properties);
                if (m26367c(context2) != null) {
                    f46725d.m26273a(new RunnableC13439u(context2, statSpecifyReportedInfo, cVar));
                    return;
                }
                return;
            }
            statLogger.error(str2);
        }
    }

    public static void trackCustomKVTimeIntervalEvent(Context context, String str, Properties properties, int i, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        StatLogger statLogger;
        String str2;
        if (StatConfig.isEnableStatService()) {
            Context context2 = getContext(context);
            if (context2 == null) {
                statLogger = f46738q;
                str2 = "The Context of StatService.trackCustomEndEvent() can not be null!";
            } else if (m26374a(str)) {
                statLogger = f46738q;
                str2 = "The event_id of StatService.trackCustomEndEvent() can not be null or empty.";
            } else {
                C13415c cVar = new C13415c(str, null, properties);
                if (m26367c(context2) != null) {
                    f46725d.m26273a(new RunnableC13363ac(context2, statSpecifyReportedInfo, cVar, i));
                    return;
                }
                return;
            }
            statLogger.error(str2);
        }
    }

    public static void trackCustomTimeIntervalEvent(Context context, int i, String str, String... strArr) {
        StatLogger statLogger;
        String str2;
        if (StatConfig.isEnableStatService()) {
            if (i <= 0) {
                statLogger = f46738q;
                str2 = "The intervalSecond of StatService.trackCustomTimeIntervalEvent() can must bigger than 0!";
            } else {
                Context context2 = getContext(context);
                if (context2 == null) {
                    statLogger = f46738q;
                    str2 = "The Context of StatService.trackCustomTimeIntervalEvent() can not be null!";
                } else if (m26367c(context2) != null) {
                    f46725d.m26273a(new RunnableC13362ab());
                    return;
                } else {
                    return;
                }
            }
            statLogger.error(str2);
        }
    }

    public static void trackEndPage(Context context, String str, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        if (StatConfig.isEnableStatService()) {
            Context context2 = getContext(context);
            if (context2 == null || str == null || str.length() == 0) {
                f46738q.error("The Context or pageName of StatService.trackEndPage() can not be null or empty!");
                return;
            }
            String str2 = new String(str);
            if (m26367c(context2) != null) {
                f46725d.m26273a(new RunnableC13368ah(context2, str2, statSpecifyReportedInfo));
            }
        }
    }
}
