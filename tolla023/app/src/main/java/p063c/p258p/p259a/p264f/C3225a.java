package p063c.p258p.p259a.p264f;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Process;
import android.text.TextUtils;

/* renamed from: c.p.a.f.a */
/* loaded from: classes.dex */
public class C3225a {
    /* renamed from: a */
    public static int m15835a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.targetSdkVersion;
        } catch (Exception e) {
            C3234h.m15809d("", e, new Object[0]);
            return 0;
        }
    }

    /* renamed from: b */
    private static PackageInfo m15834b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 16384);
        } catch (Exception e) {
            C3234h.m15809d("", e, new Object[0]);
            return null;
        }
    }

    /* renamed from: c */
    public static String m15833c(Context context) {
        PackageInfo m15834b = m15834b(context);
        return m15834b != null ? m15834b.packageName : "";
    }

    /* renamed from: d */
    public static String m15832d(Context context) {
        try {
            int myPid = Process.myPid();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
                if (runningAppProcessInfo.pid == myPid) {
                    return runningAppProcessInfo.processName;
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* renamed from: e */
    public static boolean m15831e(Context context) {
        String m15832d = m15832d(context);
        String m15833c = m15833c(context);
        return TextUtils.isEmpty(m15832d) || TextUtils.isEmpty(m15833c) || m15832d.equals(m15833c);
    }
}
