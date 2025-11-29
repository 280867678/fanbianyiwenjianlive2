package cn.jpush.android.p156p;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.p141ad.C1320a;
import cn.jpush.android.p157q.C1408b;
import java.lang.ref.WeakReference;

@TargetApi(14)
/* renamed from: cn.jpush.android.p.a */
/* loaded from: classes.dex */
public class C1405a implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private static int f6878a = 0;

    /* renamed from: b */
    private static WeakReference<Activity> f6879b = null;

    /* renamed from: c */
    private static Activity f6880c = null;

    /* renamed from: d */
    private static boolean f6881d = false;

    /* renamed from: e */
    private static long f6882e;

    /* renamed from: a */
    public static long m18221a() {
        return f6882e;
    }

    /* renamed from: a */
    public static Activity m18219a(Context context) {
        if (f6880c != null) {
            Logger.m18397dd("DyActivityLifeCallback", "use dLifeCycle activity");
            return f6880c;
        }
        Activity activity = null;
        try {
            if (f6879b != null) {
                Logger.m18398d("DyActivityLifeCallback", "mActivity is null, try to use weakActivity: " + f6879b);
                Activity activity2 = f6879b.get();
                if (activity2 != null) {
                    try {
                        Logger.m18397dd("DyActivityLifeCallback", "use weak activity");
                    } catch (Throwable unused) {
                        activity = activity2;
                    }
                }
                activity = activity2;
            }
            if (activity == null) {
                activity = C1320a.m18626s(context);
                if (activity != null) {
                    Logger.m18397dd("DyActivityLifeCallback", "use current stack activity");
                    f6879b = new WeakReference<>(activity);
                    if (!f6881d) {
                        Logger.m18398d("DyActivityLifeCallback", "init activity lifecycle for getting current stack activity");
                        f6881d = true;
                        C1406b.m18217a(context);
                    }
                } else {
                    Logger.m18398d("DyActivityLifeCallback", "current stack activity is null");
                }
            }
        } catch (Throwable unused2) {
        }
        return activity;
    }

    /* renamed from: b */
    public static void m18218b() {
        if (f6878a == 0) {
            Logger.m18398d("DyActivityLifeCallback", "need sync activity task count");
            f6878a++;
        }
    }

    /* renamed from: a */
    public void m18220a(Activity activity) {
        f6880c = activity;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        m18220a(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (activity != null) {
            try {
                C1408b.m18203a().m18176c(activity.getApplicationContext(), activity.getClass().getCanonicalName());
            } catch (Throwable unused) {
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        try {
            if (f6880c != null && activity != null) {
                Logger.m18398d("DyActivityLifeCallback", "[onActivityPaused], mActivityName: " + f6880c.getClass().getCanonicalName() + ", activityName: " + activity.getClass().getCanonicalName());
                if (f6880c.getClass().getCanonicalName() != null && f6880c.getClass().getCanonicalName().equals(activity.getClass().getCanonicalName())) {
                    f6880c = null;
                }
                f6879b = new WeakReference<>(activity);
                C1408b.m18203a().m18195a(activity.getApplicationContext(), activity.getClass().getCanonicalName());
            }
        } catch (Throwable th) {
            Logger.m18388w("DyActivityLifeCallback", " onActivityDestroyed error: " + th.getMessage());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        m18220a(activity);
        if (activity != null) {
            C1408b.m18203a().m18181b(activity.getApplicationContext(), activity.getClass().getCanonicalName());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        try {
            m18220a(activity);
            if (f6878a == 0) {
                Logger.m18398d("DyActivityLifeCallback", "is Foreground");
                f6882e = System.currentTimeMillis();
                C1406b.m18216a(activity.getApplicationContext(), C1320a.m18675a(activity) ? 2 : 1);
            }
            f6878a++;
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        try {
            if (f6878a > 0) {
                f6878a--;
            }
            if (f6878a == 0) {
                Logger.m18398d("DyActivityLifeCallback", "is not Foreground");
                C1406b.m18216a(JPushConstants.getAppContext(activity), 0);
            }
        } catch (Throwable unused) {
        }
    }
}
