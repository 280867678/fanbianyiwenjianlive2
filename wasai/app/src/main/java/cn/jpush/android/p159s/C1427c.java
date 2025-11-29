package cn.jpush.android.p159s;

import android.app.Activity;
import android.content.Context;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.p141ad.C1320a;
import cn.jpush.android.p156p.C1405a;
import cn.jpush.android.p156p.C1406b;
import cn.jpush.android.p157q.C1408b;
import java.lang.ref.WeakReference;

/* renamed from: cn.jpush.android.s.c */
/* loaded from: classes.dex */
public class C1427c {

    /* renamed from: a */
    private static int f6966a = 0;

    /* renamed from: b */
    private static WeakReference<Activity> f6967b = null;

    /* renamed from: c */
    private static Activity f6968c = null;

    /* renamed from: d */
    private static boolean f6969d = false;

    /* renamed from: e */
    private static long f6970e;

    /* renamed from: a */
    public static Activity m18071a(Context context) {
        return JPushConstants.SDK_VERSION_CODE < 369 ? C1405a.m18219a(context) : m18068b(context);
    }

    /* renamed from: a */
    public static void m18073a() {
        if (f6966a == 0) {
            Logger.m18398d("InAppActivityLifeCallback", "need sync activity task count");
            f6966a++;
        }
    }

    /* renamed from: b */
    public static long m18070b() {
        return JPushConstants.SDK_VERSION_CODE < 369 ? C1405a.m18221a() : f6970e;
    }

    /* renamed from: b */
    private static Activity m18068b(Context context) {
        if (f6968c != null) {
            Logger.m18397dd("InAppActivityLifeCallback", "use LifeCycle activity");
            return f6968c;
        }
        Activity activity = null;
        try {
            if (f6967b != null) {
                Logger.m18398d("InAppActivityLifeCallback", "mActivity is null, try to user weakActivity: " + f6967b);
                Activity activity2 = f6967b.get();
                if (activity2 != null) {
                    try {
                        Logger.m18397dd("InAppActivityLifeCallback", "use weak activity");
                    } catch (Throwable unused) {
                        activity = activity2;
                    }
                }
                activity = activity2;
            }
            if (activity == null) {
                activity = C1320a.m18626s(context);
                if (activity != null) {
                    Logger.m18397dd("InAppActivityLifeCallback", "use current stack activity");
                    f6967b = new WeakReference<>(activity);
                    if (!f6969d) {
                        Logger.m18398d("InAppActivityLifeCallback", "init activity lifecycle for getting current stack activity");
                        f6969d = true;
                        JPushConstants.init(context);
                    }
                } else {
                    Logger.m18398d("InAppActivityLifeCallback", "current stack activity is null");
                }
            }
        } catch (Throwable unused2) {
        }
        return activity;
    }

    /* renamed from: a */
    public void m18072a(Activity activity) {
        f6968c = activity;
    }

    /* renamed from: b */
    public void m18069b(Activity activity) {
        if (activity != null) {
            try {
                Logger.m18398d("InAppActivityLifeCallback", "[onActivityStarted], activity: " + activity.getClass().getCanonicalName() + ", activityTaskCount: " + f6966a);
                m18072a(activity);
                if (JPushConstants.getAppContext(activity) != null) {
                    if (f6966a == 0) {
                        Logger.m18398d("InAppActivityLifeCallback", "is foreground, change foreground state");
                        f6970e = System.currentTimeMillis();
                        C1406b.m18216a(activity.getApplicationContext(), C1320a.m18675a(activity) ? 2 : 1);
                    }
                    f6966a++;
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: c */
    public void m18067c(Activity activity) {
        m18072a(activity);
        if (activity != null) {
            C1408b.m18203a().m18181b(activity.getApplicationContext(), activity.getClass().getCanonicalName());
        }
    }

    /* renamed from: d */
    public void m18066d(Activity activity) {
        try {
            if (f6968c != null && activity != null) {
                Logger.m18398d("InAppActivityLifeCallback", "[onActivityPaused], mActivityName: " + f6968c.getClass().getCanonicalName() + ", activityName: " + activity.getClass().getCanonicalName());
                if (f6968c.getClass().getCanonicalName() != null && f6968c.getClass().getCanonicalName().equals(activity.getClass().getCanonicalName())) {
                    f6968c = null;
                }
                f6967b = new WeakReference<>(activity);
                C1408b.m18203a().m18195a(activity.getApplicationContext(), activity.getClass().getCanonicalName());
            }
        } catch (Throwable th) {
            Logger.m18388w("InAppActivityLifeCallback", " onActivityDestroyed error: " + th.getMessage());
        }
    }

    /* renamed from: e */
    public void m18065e(Activity activity) {
        if (activity != null) {
            try {
                Logger.m18398d("InAppActivityLifeCallback", "[onActivityStopped], activity: " + activity.getClass().getCanonicalName() + ", activityTaskCount: " + f6966a);
                Context appContext = JPushConstants.getAppContext(activity);
                if (appContext != null) {
                    if (f6966a > 0) {
                        f6966a--;
                    }
                    if (f6966a == 0) {
                        Logger.m18398d("InAppActivityLifeCallback", "is not Foreground, change to foreground state");
                        C1406b.m18216a(appContext, 0);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: f */
    public void m18064f(Activity activity) {
        Logger.m18398d("InAppActivityLifeCallback", "[onActivityDestroyed]");
        if (activity != null) {
            try {
                C1408b.m18203a().m18176c(activity.getApplicationContext(), activity.getClass().getCanonicalName());
            } catch (Throwable unused) {
            }
        }
    }
}
