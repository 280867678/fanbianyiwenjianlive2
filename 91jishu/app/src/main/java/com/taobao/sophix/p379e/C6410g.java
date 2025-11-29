package com.taobao.sophix.p379e;

import android.app.ActivityManager;
import android.app.Application;
import android.os.Process;
import android.text.TextUtils;

/* renamed from: com.taobao.sophix.e.g */
/* loaded from: classes.dex */
public class C6410g {

    /* renamed from: a */
    private static String f25730a;

    /* renamed from: b */
    private static String f25731b;

    /* renamed from: a */
    public static boolean m4609a(Application application) {
        try {
            if (TextUtils.isEmpty(f25731b)) {
                int myPid = Process.myPid();
                ActivityManager activityManager = (ActivityManager) application.getSystemService("activity");
                if (activityManager != null) {
                    for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                        if (runningAppProcessInfo.pid == myPid) {
                            String str = runningAppProcessInfo.processName;
                            f25731b = str;
                            C6407e.m4620a("ProcessUtils", "process name", str);
                        }
                    }
                }
            }
            if (TextUtils.isEmpty(f25730a)) {
                f25730a = application.getPackageManager().getPackageInfo(application.getBaseContext().getPackageName(), 0).applicationInfo.processName;
            }
        } catch (Throwable unused) {
        }
        return !TextUtils.isEmpty(f25730a) && f25730a.equals(f25731b);
    }
}
