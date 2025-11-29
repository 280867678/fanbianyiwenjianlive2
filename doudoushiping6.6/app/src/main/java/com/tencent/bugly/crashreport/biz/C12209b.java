package com.tencent.bugly.crashreport.biz;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.bugly.crashreport.biz.C12203a;
import com.tencent.bugly.crashreport.common.info.C12213a;
import com.tencent.bugly.crashreport.common.strategy.C12216a;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.proguard.C12294w;
import com.tencent.bugly.proguard.C12296x;
import com.tencent.bugly.proguard.C12300z;
import com.tomatolive.library.utils.ConstantUtils;

/* renamed from: com.tencent.bugly.crashreport.biz.b */
/* loaded from: classes5.dex */
public class C12209b {

    /* renamed from: a */
    public static C12203a f41361a = null;

    /* renamed from: b */
    private static boolean f41362b = false;

    /* renamed from: c */
    private static int f41363c = 10;

    /* renamed from: d */
    private static long f41364d = 300000;

    /* renamed from: e */
    private static long f41365e = 30000;

    /* renamed from: f */
    private static long f41366f = 0;

    /* renamed from: g */
    private static int f41367g = 0;

    /* renamed from: h */
    private static long f41368h = 0;

    /* renamed from: i */
    private static long f41369i = 0;

    /* renamed from: j */
    private static long f41370j = 0;

    /* renamed from: k */
    private static Application.ActivityLifecycleCallbacks f41371k = null;

    /* renamed from: l */
    private static Class<?> f41372l = null;

    /* renamed from: m */
    private static boolean f41373m = true;

    /* renamed from: a */
    static /* synthetic */ String m31044a(String str, String str2) {
        return C12300z.m30551a() + ConstantUtils.PLACEHOLDER_STR_TWO + str + ConstantUtils.PLACEHOLDER_STR_TWO + str2 + "\n";
    }

    /* renamed from: g */
    static /* synthetic */ int m31034g() {
        int i = f41367g;
        f41367g = i + 1;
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
    public static void m31038c(android.content.Context r14, com.tencent.bugly.BuglyStrategy r15) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.biz.C12209b.m31038c(android.content.Context, com.tencent.bugly.BuglyStrategy):void");
    }

    /* renamed from: a */
    public static void m31046a(final Context context, final BuglyStrategy buglyStrategy) {
        long j;
        if (!f41362b) {
            f41373m = C12213a.m30993a(context).f41438e;
            f41361a = new C12203a(context, f41373m);
            f41362b = true;
            if (buglyStrategy != null) {
                f41372l = buglyStrategy.getUserInfoActivity();
                j = buglyStrategy.getAppReportDelay();
            } else {
                j = 0;
            }
            if (j <= 0) {
                m31038c(context, buglyStrategy);
            } else {
                C12294w.m30584a().m30582a(new Runnable() { // from class: com.tencent.bugly.crashreport.biz.b.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C12209b.m31038c(context, buglyStrategy);
                    }
                }, j);
            }
        }
    }

    /* renamed from: a */
    public static void m31048a(long j) {
        if (j < 0) {
            j = C12216a.m30917a().m30907c().f41481q;
        }
        f41366f = j;
    }

    /* renamed from: a */
    public static void m31045a(StrategyBean strategyBean, boolean z) {
        C12294w a;
        C12203a aVar = f41361a;
        if (!(aVar == null || z || (a = C12294w.m30584a()) == null)) {
            a.m30583a(new C12203a.RunnableC122052());
        }
        if (strategyBean != null) {
            if (strategyBean.f41481q > 0) {
                f41365e = strategyBean.f41481q;
            }
            if (strategyBean.f41487w > 0) {
                f41363c = strategyBean.f41487w;
            }
            if (strategyBean.f41488x > 0) {
                f41364d = strategyBean.f41488x;
            }
        }
    }

    /* renamed from: a */
    public static void m31049a() {
        C12203a aVar = f41361a;
        if (aVar != null) {
            aVar.m31059a(2, false, 0L);
        }
    }

    /* renamed from: a */
    public static void m31047a(Context context) {
        if (f41362b && context != null) {
            Application application = null;
            if (Build.VERSION.SDK_INT >= 14) {
                if (context.getApplicationContext() instanceof Application) {
                    application = (Application) context.getApplicationContext();
                }
                if (application != null) {
                    try {
                        if (f41371k != null) {
                            application.unregisterActivityLifecycleCallbacks(f41371k);
                        }
                    } catch (Exception e) {
                        if (!C12296x.m30575a(e)) {
                            e.printStackTrace();
                        }
                    }
                }
            }
            f41362b = false;
        }
    }
}
