package com.taobao.sophix.p380e;

import android.app.ActivityManager;
import android.app.Application;
import android.os.Process;
import android.text.TextUtils;

/* renamed from: com.taobao.sophix.e.g */
/* loaded from: classes.dex */
public class C6383g {

    /* renamed from: a */
    private static String f23573a;

    /* renamed from: b */
    private static String f23574b;

    /* renamed from: a */
    public static boolean m27495a(Application application) {
        try {
            if (TextUtils.isEmpty(f23574b)) {
                int myPid = Process.myPid();
                ActivityManager activityManager = (ActivityManager) application.getSystemService("activity");
                if (activityManager != null) {
                    for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                        if (runningAppProcessInfo.pid == myPid) {
                            String str = runningAppProcessInfo.processName;
                            f23574b = str;
                            C6380e.m27481a("ProcessUtils", "process name", str);
                        }
                    }
                }
            }
            if (TextUtils.isEmpty(f23573a)) {
                f23573a = application.getPackageManager().getPackageInfo(application.getBaseContext().getPackageName(), 0).applicationInfo.processName;
            }
        } catch (Throwable unused) {
        }
        return !TextUtils.isEmpty(f23573a) && f23573a.equals(f23574b);
    }
}
