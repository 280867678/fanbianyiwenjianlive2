package com.kwad.sdk.utils;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.downloadnew.core.TTDownloadField;
import java.util.List;

/* loaded from: classes6.dex */
public final class ak {

    /* renamed from: a  reason: collision with root package name */
    private static String f3709a = "";

    /* renamed from: b  reason: collision with root package name */
    private static volatile Boolean f3710b;

    private static String a() {
        return Build.VERSION.SDK_INT >= 28 ? Application.getProcessName() : "";
    }

    public static String a(Context context) {
        if (!TextUtils.isEmpty(f3709a)) {
            return f3709a;
        }
        String a2 = a();
        f3709a = a2;
        if (!TextUtils.isEmpty(a2)) {
            return f3709a;
        }
        String b2 = b();
        f3709a = b2;
        if (!TextUtils.isEmpty(b2)) {
            return f3709a;
        }
        String c = c(context);
        f3709a = c;
        return c;
    }

    private static String b() {
        try {
            Object a2 = q.a(Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()), "currentProcessName", new Object[0]);
            return a2 instanceof String ? (String) a2 : "";
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    public static boolean b(Context context) {
        if (f3710b == null) {
            String a2 = a(context);
            f3710b = Boolean.valueOf(!TextUtils.isEmpty(a2) && a2.equals(context.getPackageName()));
        }
        return f3710b.booleanValue();
    }

    private static String c(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        if (context == null) {
            return "";
        }
        int myPid = Process.myPid();
        ActivityManager activityManager = (ActivityManager) context.getSystemService(TTDownloadField.TT_ACTIVITY);
        if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == myPid) {
                    return runningAppProcessInfo.processName;
                }
            }
        }
        return "";
    }
}
