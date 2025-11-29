package p063c.p254o.p255a.p260f;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Process;
import android.text.TextUtils;

/* renamed from: c.o.a.f.a */
/* loaded from: classes.dex */
public class C3196a {
    /* renamed from: a */
    public static int m14848a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.targetSdkVersion;
        } catch (Exception e) {
            C3205h.m14822d("", e, new Object[0]);
            return 0;
        }
    }

    /* renamed from: b */
    private static PackageInfo m14847b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 16384);
        } catch (Exception e) {
            C3205h.m14822d("", e, new Object[0]);
            return null;
        }
    }

    /* renamed from: c */
    public static String m14846c(Context context) {
        PackageInfo m14847b = m14847b(context);
        return m14847b != null ? m14847b.packageName : "";
    }

    /* renamed from: d */
    public static String m14845d(Context context) {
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
    public static boolean m14844e(Context context) {
        String m14845d = m14845d(context);
        String m14846c = m14846c(context);
        return TextUtils.isEmpty(m14845d) || TextUtils.isEmpty(m14846c) || m14845d.equals(m14846c);
    }
}
