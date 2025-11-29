package com.tencent.bugly.crashreport.biz;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.bugly.crashreport.biz.C3878a;
import com.tencent.bugly.crashreport.common.info.C3888a;
import com.tencent.bugly.crashreport.common.strategy.C3891a;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.proguard.C3969w;
import com.tencent.bugly.proguard.C3971x;
import com.tencent.bugly.proguard.C3975z;
import com.tencent.qcloud.core.util.IOUtils;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.crashreport.biz.b */
/* loaded from: classes.dex */
public class C3884b {

    /* renamed from: a */
    public static C3878a f18039a = null;

    /* renamed from: b */
    private static boolean f18040b = false;

    /* renamed from: c */
    private static int f18041c = 10;

    /* renamed from: d */
    private static long f18042d = 300000;

    /* renamed from: e */
    private static long f18043e = 30000;

    /* renamed from: f */
    private static long f18044f = 0;

    /* renamed from: g */
    private static int f18045g = 0;

    /* renamed from: h */
    private static long f18046h = 0;

    /* renamed from: i */
    private static long f18047i = 0;

    /* renamed from: j */
    private static long f18048j = 0;

    /* renamed from: k */
    private static Application.ActivityLifecycleCallbacks f18049k = null;

    /* renamed from: l */
    private static Class<?> f18050l = null;

    /* renamed from: m */
    private static boolean f18051m = true;

    /* renamed from: a */
    static /* synthetic */ String m6294a(String str, String str2) {
        return C3975z.m5846a() + "  " + str + "  " + str2 + IOUtils.LINE_SEPARATOR_UNIX;
    }

    /* renamed from: g */
    static /* synthetic */ int m6284g() {
        int i = f18045g;
        f18045g = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0068 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0069  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m6288c(android.content.Context r14, com.tencent.bugly.BuglyStrategy r15) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.biz.C3884b.m6288c(android.content.Context, com.tencent.bugly.BuglyStrategy):void");
    }

    /* renamed from: a */
    public static void m6296a(final Context context, final BuglyStrategy buglyStrategy) {
        long j;
        if (!f18040b) {
            f18051m = C3888a.m6262a(context).f18103e;
            f18039a = new C3878a(context, f18051m);
            f18040b = true;
            if (buglyStrategy != null) {
                f18050l = buglyStrategy.getUserInfoActivity();
                j = buglyStrategy.getAppReportDelay();
            } else {
                j = 0;
            }
            if (j <= 0) {
                m6288c(context, buglyStrategy);
            } else {
                C3969w.m5879a().m5877a(new Runnable() { // from class: com.tencent.bugly.crashreport.biz.b.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C3884b.m6288c(context, buglyStrategy);
                    }
                }, j);
            }
        }
    }

    /* renamed from: a */
    public static void m6298a(long j) {
        if (j < 0) {
            j = C3891a.m6196a().m6186c().f18142o;
        }
        f18044f = j;
    }

    /* renamed from: a */
    public static void m6295a(StrategyBean strategyBean, boolean z) {
        C3969w a;
        C3878a aVar = f18039a;
        if (!(aVar == null || z || (a = C3969w.m5879a()) == null)) {
            a.m5878a(new C3878a.RunnableC38802());
        }
        if (strategyBean != null) {
            if (strategyBean.f18142o > 0) {
                f18043e = strategyBean.f18142o;
            }
            if (strategyBean.f18147t > 0) {
                f18041c = strategyBean.f18147t;
            }
            if (strategyBean.f18148u > 0) {
                f18042d = strategyBean.f18148u;
            }
        }
    }

    /* renamed from: a */
    public static void m6299a() {
        C3878a aVar = f18039a;
        if (aVar != null) {
            aVar.m6309a(2, false, 0L);
        }
    }

    /* renamed from: a */
    public static void m6297a(Context context) {
        if (f18040b && context != null) {
            Application application = null;
            if (Build.VERSION.SDK_INT >= 14) {
                if (context.getApplicationContext() instanceof Application) {
                    application = (Application) context.getApplicationContext();
                }
                if (application != null) {
                    try {
                        if (f18049k != null) {
                            application.unregisterActivityLifecycleCallbacks(f18049k);
                        }
                    } catch (Exception e) {
                        if (!C3971x.m5870a(e)) {
                            e.printStackTrace();
                        }
                    }
                }
            }
            f18040b = false;
        }
    }
}
