package com.taobao.sophix.p384e;

import android.app.ActivityManager;
import android.app.Application;
import android.os.Process;
import android.text.TextUtils;

/* renamed from: com.taobao.sophix.e.g */
/* loaded from: classes.dex */
public class C6752g {

    /* renamed from: a */
    private static String f26488a;

    /* renamed from: b */
    private static String f26489b;

    /* renamed from: a */
    public static boolean m4738a(Application application) {
        try {
            if (TextUtils.isEmpty(f26489b)) {
                int myPid = Process.myPid();
                ActivityManager activityManager = (ActivityManager) application.getSystemService("activity");
                if (activityManager != null) {
                    for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                        if (runningAppProcessInfo.pid == myPid) {
                            String str = runningAppProcessInfo.processName;
                            f26489b = str;
                            C6749e.m4749a("ProcessUtils", "process name", str);
                        }
                    }
                }
            }
            if (TextUtils.isEmpty(f26488a)) {
                f26488a = application.getPackageManager().getPackageInfo(application.getBaseContext().getPackageName(), 0).applicationInfo.processName;
            }
        } catch (Throwable unused) {
        }
        return !TextUtils.isEmpty(f26488a) && f26488a.equals(f26489b);
    }
}
