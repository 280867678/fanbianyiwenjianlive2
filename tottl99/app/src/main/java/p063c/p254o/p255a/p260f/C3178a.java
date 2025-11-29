package p063c.p254o.p255a.p260f;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Process;
import android.text.TextUtils;

/* renamed from: c.o.a.f.a */
/* loaded from: classes.dex */
public class C3178a {
    /* renamed from: a */
    public static int m14932a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.targetSdkVersion;
        } catch (Exception e) {
            C3187h.m14958d("", e, new Object[0]);
            return 0;
        }
    }

    /* renamed from: b */
    private static PackageInfo m14933b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 16384);
        } catch (Exception e) {
            C3187h.m14958d("", e, new Object[0]);
            return null;
        }
    }

    /* renamed from: c */
    public static String m14934c(Context context) {
        PackageInfo m14933b = m14933b(context);
        return m14933b != null ? m14933b.packageName : "";
    }

    /* renamed from: d */
    public static String m14935d(Context context) {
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
    public static boolean m14936e(Context context) {
        String m14935d = m14935d(context);
        String m14934c = m14934c(context);
        return TextUtils.isEmpty(m14935d) || TextUtils.isEmpty(m14934c) || m14935d.equals(m14934c);
    }
}
