package com.huawei.hms.p331i;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.huawei.hms.support.p336a.ActivityMgr;
import com.huawei.hms.support.p344d.HMSLog;
import java.util.List;

/* renamed from: com.huawei.hms.i.m */
/* loaded from: classes.dex */
public class UIUtil {
    /* renamed from: a */
    public static boolean m8232a(Activity activity) {
        return (activity.getWindow().getAttributes().flags & 1024) == 1024;
    }

    /* renamed from: a */
    public static Activity m8231a(Activity activity, Context context) {
        if (m8230a(context)) {
            HMSLog.m7977b("UIUtil", "isBackground" + m8230a(context));
            return null;
        } else if (activity != null && !activity.isFinishing()) {
            return activity;
        } else {
            HMSLog.m7977b("UIUtil", "activity is " + activity + "activity isFinishing is " + activity.isFinishing());
            return ActivityMgr.f16224a.m8066a();
        }
    }

    /* renamed from: a */
    public static boolean m8230a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        boolean z;
        if (context == null) {
            return true;
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
        if (activityManager == null || keyguardManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            return true;
        }
        String a = m8229a(context, Process.myPid());
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (TextUtils.equals(runningAppProcessInfo.processName, a)) {
                HMSLog.m7977b("UIUtil", "appProcess.importance is " + runningAppProcessInfo.importance);
                boolean z2 = runningAppProcessInfo.importance == 100;
                if (Build.VERSION.SDK_INT >= 22) {
                    z = keyguardManager.isDeviceLocked();
                } else {
                    z = keyguardManager.inKeyguardRestrictedInputMode();
                }
                HMSLog.m7977b("UIUtil", "isForground is " + z2 + "***  isLockedState is " + z);
                return !z2 || z;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static String m8229a(Context context, int i) {
        ActivityManager activityManager;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        if (context == null || (activityManager = (ActivityManager) context.getSystemService("activity")) == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            return "";
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == i) {
                return runningAppProcessInfo.processName;
            }
        }
        return "";
    }
}
