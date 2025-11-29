package cn.jpush.android.p156p;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.ActivityLifeCallBack;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.p141ad.C1320a;
import cn.jpush.android.p144d.C1356d;
import cn.jpush.android.p157q.C1408b;
import cn.jpush.android.p159s.C1427c;
import cn.jpush.android.p161u.C1484b;

/* renamed from: cn.jpush.android.p.b */
/* loaded from: classes.dex */
public class C1406b {

    /* renamed from: a */
    public static int f6883a = 0;

    /* renamed from: b */
    public static boolean f6884b = false;

    /* renamed from: c */
    public static boolean f6885c = true;

    /* renamed from: d */
    private static boolean f6886d;

    /* renamed from: a */
    public static void m18217a(Context context) {
        m18207e(context);
    }

    /* renamed from: a */
    public static void m18216a(Context context, int i) {
        Logger.m18398d("DyPushConstants", "changeForegroundStat, userType: " + i);
        f6883a = i;
        f6884b = i > 0;
        Bundle bundle = new Bundle();
        bundle.putInt("user_type", i);
        JCoreHelper.runActionWithService(context, JPushConstants.SDK_TYPE, "change_foreground_dy", bundle);
        C1408b.m18203a().m18185b(context, i);
    }

    /* renamed from: a */
    public static void m18215a(Context context, Bundle bundle) {
    }

    /* renamed from: a */
    public static void m18214a(Context context, String str) {
        C1356d dVar = new C1356d();
        dVar.f6710bn = str;
        C1408b.m18192a(context, "cn.jpush.android.intent.SYNC_BLACK_LIST", dVar, true);
    }

    /* renamed from: a */
    public static void m18213a(Context context, String str, long j) {
        Logger.m18398d("DyPushConstants", "saveInAppInfo, content: " + str + ", displayTime: " + j);
        Bundle bundle = new Bundle();
        bundle.putString("type", "config_info");
        bundle.putString("content", str);
        bundle.putLong("display_time", j);
        JCoreHelper.runActionWithService(context, JPushConstants.SDK_TYPE, "save_config", bundle);
    }

    /* renamed from: a */
    public static void m18212a(Context context, String str, String str2) {
        Logger.m18398d("DyPushConstants", "[saveApkInstallPkgInfo]. messageId: " + str + ", packageName: " + str2);
        Bundle bundle = new Bundle();
        bundle.putString("type", "config_pkg_info");
        bundle.putString("message_id", str);
        bundle.putString("app_pkg_name", str2);
        JCoreHelper.runActionWithService(context, JPushConstants.SDK_TYPE, "save_config", bundle);
    }

    /* renamed from: a */
    public static void m18211a(Context context, boolean z) {
        Logger.m18398d("DyPushConstants", "changeInstallStatus, support: " + z);
        f6885c = z;
        Bundle bundle = new Bundle();
        bundle.putBoolean("install_status", z);
        JCoreHelper.runActionWithService(context, JPushConstants.SDK_TYPE, "install_status", bundle);
    }

    /* renamed from: b */
    public static void m18210b(Context context) {
        try {
            if (C1320a.m18633l(context)) {
                Logger.m18398d("DyPushConstants", "force send rtc in foreground for logined, and sync activity task count if need.");
                C1484b.m17793a().m17777d(context);
            }
        } catch (Throwable th) {
            Logger.m18388w("DyPushConstants", "[forceRtcForLogined] force send rtc error, " + th.getMessage());
        }
    }

    /* renamed from: c */
    public static void m18209c(Context context) {
        if (JPushConstants.SDK_VERSION_CODE >= 369) {
            C1427c.m18073a();
            try {
                ActivityLifeCallBack.syncActivityTaskCount();
            } catch (Throwable unused) {
                Logger.m18388w("DyPushConstants", "no syncActivityTaskCount method in ActivityLifeCallBack, sdk_code: " + JPushConstants.SDK_VERSION_CODE);
            }
        } else {
            C1405a.m18218b();
        }
    }

    /* renamed from: d */
    public static void m18208d(Context context) {
        Logger.m18398d("DyPushConstants", "saveInAppState...");
        Bundle bundle = new Bundle();
        bundle.putString("type", "config_state");
        JCoreHelper.runActionWithService(context, JPushConstants.SDK_TYPE, "save_config", bundle);
    }

    /* renamed from: e */
    private static void m18207e(Context context) {
        String str;
        String str2;
        if (JPushConstants.SDK_VERSION_CODE >= 369) {
            Logger.m18398d("DyPushConstants", "JPush local version: " + JPushConstants.SDK_VERSION_CODE + ", large than: 369 min in app version, need not register another lifecycle");
            return;
        }
        Logger.m18398d("DyPushConstants", "initPageLifecycle init, local jpush version: " + JPushConstants.SDK_VERSION_CODE);
        if (!f6886d) {
            try {
                f6886d = true;
                if (Build.VERSION.SDK_INT >= 14 && (context instanceof Application)) {
                    String d = C1320a.m18647d(context);
                    String packageName = context.getPackageName();
                    if (d == null || packageName == null || !context.getPackageName().equals(d)) {
                        str = "DyPushConstants";
                        str2 = "need not initPageLifecycle in other process :" + d;
                    } else {
                        ((Application) context).registerActivityLifecycleCallbacks(new C1405a());
                        str = "DyPushConstants";
                        str2 = "initPageLifecycle in main process,packageName:" + packageName + ",currentProcessName:" + d;
                    }
                    Logger.m18398d(str, str2);
                }
            } catch (Throwable th) {
                Logger.m18387ww("DyPushConstants", "registerActivityLifecycleCallbacks failed:" + th.getMessage());
            }
        }
    }
}
