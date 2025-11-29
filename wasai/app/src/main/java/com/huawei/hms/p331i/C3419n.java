package com.huawei.hms.p331i;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Process;
import android.text.TextUtils;
import com.huawei.hms.common.p315b.AGCUtils;
import com.huawei.hms.p312b.SystemUtils;
import com.huawei.hms.support.p344d.HMSLog;
import com.p416ut.device.AidConstants;
import com.tencent.bugly.BuglyStrategy;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: Util.java */
/* renamed from: com.huawei.hms.i.n */
/* loaded from: classes.dex */
public class C3419n {

    /* renamed from: a */
    private static boolean f16042a = false;

    /* renamed from: b */
    private static boolean f16043b = false;

    /* renamed from: c */
    private static final Object f16044c = new Object();

    /* renamed from: a */
    public static boolean m8228a() {
        return SystemUtils.m9285a();
    }

    /* renamed from: a */
    public static String m8225a(Context context) {
        return AGCUtils.m9179a(context);
    }

    /* renamed from: b */
    public static int m8219b(Context context) {
        Object obj;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            HMSLog.m7975d("Util", "In getHmsVersion, Failed to get 'PackageManager' instance.");
            return 0;
        }
        try {
            ApplicationInfo applicationInfo = packageManager.getPackageInfo(context.getPackageName(), 128).applicationInfo;
            if (!(applicationInfo == null || applicationInfo.metaData == null || (obj = applicationInfo.metaData.get("com.huawei.hms.version")) == null)) {
                String valueOf = String.valueOf(obj);
                if (!TextUtils.isEmpty(valueOf)) {
                    return m8218b(valueOf);
                }
            }
            HMSLog.m7977b("Util", "In getHmsVersion, Failed to read meta data for the HMS VERSION.");
            return 0;
        } catch (PackageManager.NameNotFoundException unused) {
            HMSLog.m7975d("Util", "In getHmsVersion, Failed to read meta data for the HMS VERSION.");
            return 0;
        }
    }

    /* renamed from: a */
    private static boolean m8221a(String str) {
        return Pattern.compile("(^([0-9]{1,2}\\.){2}[0-9]{1,2}$)|(^([0-9]{1,2}\\.){3}[0-9]{1,3}$)").matcher(str).find();
    }

    /* renamed from: b */
    private static int m8218b(String str) {
        if (!m8221a(str)) {
            return 0;
        }
        String[] split = str.split("\\.");
        if (split.length < 3) {
            return 0;
        }
        int parseInt = (Integer.parseInt(split[0]) * 10000000) + (Integer.parseInt(split[1]) * BuglyStrategy.C3872a.MAX_USERDATA_VALUE_LENGTH) + (Integer.parseInt(split[2]) * AidConstants.EVENT_REQUEST_STARTED);
        return split.length == 4 ? parseInt + Integer.parseInt(split[3]) : parseInt;
    }

    /* renamed from: c */
    public static String m8217c(Context context) {
        return AGCUtils.m9177b(context);
    }

    /* renamed from: a */
    public static String m8222a(Context context, String str) {
        if (context == null) {
            HMSLog.m7975d("Util", "In getAppName, context is null.");
            return "";
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            HMSLog.m7975d("Util", "In getAppName, Failed to get 'PackageManager' instance.");
            return "";
        }
        try {
            if (TextUtils.isEmpty(str)) {
                str = context.getPackageName();
            }
            CharSequence applicationLabel = packageManager.getApplicationLabel(packageManager.getApplicationInfo(str, 0));
            return applicationLabel == null ? "" : applicationLabel.toString();
        } catch (PackageManager.NameNotFoundException | Resources.NotFoundException unused) {
            HMSLog.m7975d("Util", "In getAppName, Failed to get app name.");
            return "";
        }
    }

    /* renamed from: a */
    public static void m8223a(Context context, ServiceConnection serviceConnection) {
        try {
            HMSLog.m7977b("Util", "Trying to unbind service from " + serviceConnection);
            context.unbindService(serviceConnection);
        } catch (Exception e) {
            HMSLog.m7975d("Util", "On unBindServiceException:" + e.getMessage());
        }
    }

    /* renamed from: a */
    public static Activity m8227a(Activity activity, Activity activity2) {
        if (activity != null && !activity.isFinishing()) {
            return activity;
        }
        if (activity2 == null || activity2.isFinishing()) {
            return null;
        }
        return activity2;
    }

    /* renamed from: b */
    public static boolean m8220b() {
        return SystemUtils.m9280c();
    }

    /* renamed from: d */
    public static boolean m8216d(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        if (context == null) {
            return true;
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
        if (activityManager == null || keyguardManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            return true;
        }
        String a = m8224a(context, Process.myPid());
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (TextUtils.equals(runningAppProcessInfo.processName, a)) {
                HMSLog.m7977b("Util", "appProcess.importance is " + runningAppProcessInfo.importance);
                boolean z = runningAppProcessInfo.importance == 100;
                boolean inKeyguardRestrictedInputMode = keyguardManager.inKeyguardRestrictedInputMode();
                HMSLog.m7977b("Util", "isForground is " + z + "***  isLockedState is " + inKeyguardRestrictedInputMode);
                return !z || inKeyguardRestrictedInputMode;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static String m8224a(Context context, int i) {
        return UIUtil.m8229a(context, i);
    }

    /* renamed from: a */
    public static Activity m8226a(Activity activity, Context context) {
        return UIUtil.m8231a(activity, context);
    }

    /* renamed from: e */
    public static boolean m8215e(Context context) {
        Object obj;
        synchronized (f16044c) {
            if (!f16042a) {
                boolean z = false;
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    HMSLog.m7975d("Util", "In isAvailableLibExist, Failed to get 'PackageManager' instance.");
                    try {
                        Class.forName("com.huawei.hms.a.a");
                        z = true;
                    } catch (ClassNotFoundException unused) {
                        HMSLog.m7975d("Util", "In isAvailableLibExist, Failed to find class AvailableAdapter.");
                    }
                    f16043b = z;
                    f16042a = true;
                } else {
                    try {
                        ApplicationInfo applicationInfo = packageManager.getPackageInfo(context.getPackageName(), 128).applicationInfo;
                        if (!(applicationInfo == null || applicationInfo.metaData == null || (obj = applicationInfo.metaData.get("availableLoaded")) == null || !String.valueOf(obj).equalsIgnoreCase("yes"))) {
                            HMSLog.m7977b("Util", "available exist: true");
                            z = true;
                        }
                        HMSLog.m7975d("Util", "In isAvailableLibExist, Failed to read meta data for the availableLoaded.");
                    } catch (PackageManager.NameNotFoundException unused2) {
                        HMSLog.m7975d("Util", "In isAvailableLibExist, Failed to read meta data for the availableLoaded.");
                    }
                    f16043b = z;
                    f16042a = true;
                }
            }
        }
        HMSLog.m7977b("Util", "available exist: " + f16043b);
        return f16043b;
    }
}
