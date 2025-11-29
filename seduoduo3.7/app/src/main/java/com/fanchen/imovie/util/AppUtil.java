package com.fanchen.imovie.util;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Process;
import com.hex.wanshiwu.v2.repository.AppConst;
import com.lody.virtual.client.ipc.ServiceManagerNative;
import java.util.List;

/* loaded from: classes.dex */
public class AppUtil {
    /* renamed from: a */
    public static String m31535a(Context context) {
        String str;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService(ServiceManagerNative.ACTIVITY)).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return null;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == Process.myPid() && (str = runningAppProcessInfo.processName) != null) {
                return str;
            }
        }
        return null;
    }

    /* renamed from: b */
    public static int m31533b(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return 0;
        }
    }

    /* renamed from: c */
    public static String m31532c(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: d */
    public static boolean m31531d(Context context) {
        return context.getPackageName().equals(m31535a(context));
    }

    /* renamed from: a */
    public static String m31534a(String str) {
        return AppConst.f32268b + "/" + str;
    }
}
