package com.xiaomi.push;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.app.AppOpsManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.tencent.bugly.BuglyStrategy;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.xiaomi.push.g */
/* loaded from: classes2.dex */
public class C6501g {

    /* renamed from: com.xiaomi.push.g$a */
    /* loaded from: classes2.dex */
    public enum EnumC6502a {
        UNKNOWN(0),
        ALLOWED(1),
        NOT_ALLOWED(2);
        

        /* renamed from: a */
        private final int f24685a;

        EnumC6502a(int i) {
            this.f24685a = i;
        }

        /* renamed from: a */
        public int m1797a() {
            return this.f24685a;
        }
    }

    /* renamed from: a */
    public static int m1808a(Context context, String str) {
        PackageInfo packageInfo;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 16384);
        } catch (Exception e) {
            AbstractC6188c.m3170a(e);
            packageInfo = null;
        }
        if (packageInfo != null) {
            return packageInfo.versionCode;
        }
        return 0;
    }

    /* renamed from: a */
    private static ApplicationInfo m1807a(Context context, String str) {
        if (str.equals(context.getPackageName())) {
            return context.getApplicationInfo();
        }
        try {
            return context.getPackageManager().getApplicationInfo(str, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            AbstractC6188c.m3173a("not found app info " + str);
            return null;
        }
    }

    /* renamed from: a */
    public static Drawable m1806a(Context context, String str) {
        ApplicationInfo a = m1807a(context, str);
        Drawable drawable = null;
        if (a != null) {
            try {
                drawable = a.loadIcon(context.getPackageManager());
                if (drawable == null && Build.VERSION.SDK_INT >= 9) {
                    drawable = a.loadLogo(context.getPackageManager());
                }
            } catch (Exception e) {
                AbstractC6188c.m3173a("get app icon drawable failed, " + e);
            }
        }
        return drawable != null ? drawable : new ColorDrawable(0);
    }

    /* renamed from: a */
    private static EnumC6502a m1809a(Context context, ApplicationInfo applicationInfo) {
        int i = Build.VERSION.SDK_INT;
        if (applicationInfo == null || i < 24) {
            return EnumC6502a.UNKNOWN;
        }
        Boolean bool = null;
        try {
            if (applicationInfo.packageName.equals(context.getPackageName())) {
                bool = Boolean.valueOf(((NotificationManager) context.getSystemService("notification")).areNotificationsEnabled());
            } else {
                Object a = i >= 29 ? C6340bh.m2549a(context.getSystemService("notification"), "getService", new Object[0]) : context.getSystemService("security");
                if (a != null) {
                    bool = (Boolean) C6340bh.m2541b(a, "areNotificationsEnabledForPackage", applicationInfo.packageName, Integer.valueOf(applicationInfo.uid));
                }
            }
            if (bool != null) {
                return bool.booleanValue() ? EnumC6502a.ALLOWED : EnumC6502a.NOT_ALLOWED;
            }
        } catch (Exception e) {
            AbstractC6188c.m3173a("are notifications enabled error " + e);
        }
        return EnumC6502a.UNKNOWN;
    }

    @TargetApi(19)
    /* renamed from: a */
    public static EnumC6502a m1803a(Context context, String str, boolean z) {
        ApplicationInfo applicationInfo;
        EnumC6502a a;
        if (context == null || TextUtils.isEmpty(str) || Build.VERSION.SDK_INT < 19) {
            return EnumC6502a.UNKNOWN;
        }
        try {
            applicationInfo = str.equals(context.getPackageName()) ? context.getApplicationInfo() : context.getPackageManager().getApplicationInfo(str, 0);
            a = m1809a(context, applicationInfo);
        } catch (Throwable th) {
            AbstractC6188c.m3173a("get app op error " + th);
        }
        if (a != EnumC6502a.UNKNOWN) {
            return a;
        }
        Integer num = (Integer) C6340bh.m2554a((Class<? extends Object>) AppOpsManager.class, "OP_POST_NOTIFICATION");
        if (num == null) {
            return EnumC6502a.UNKNOWN;
        }
        Integer num2 = (Integer) C6340bh.m2549a((Object) ((AppOpsManager) context.getSystemService("appops")), "checkOpNoThrow", num, Integer.valueOf(applicationInfo.uid), str);
        int i = (Integer) C6340bh.m2554a((Class<? extends Object>) AppOpsManager.class, "MODE_ALLOWED");
        int i2 = (Integer) C6340bh.m2554a((Class<? extends Object>) AppOpsManager.class, "MODE_IGNORED");
        AbstractC6188c.m3168b(String.format("get app mode %s|%s|%s", num2, i, i2));
        if (i == null) {
            i = 0;
        }
        if (i2 == null) {
            i2 = 1;
        }
        if (num2 != null) {
            return z ? !num2.equals(i2) ? EnumC6502a.ALLOWED : EnumC6502a.NOT_ALLOWED : num2.equals(i) ? EnumC6502a.ALLOWED : EnumC6502a.NOT_ALLOWED;
        }
        return EnumC6502a.UNKNOWN;
    }

    /* renamed from: a */
    public static String m1812a(Context context) {
        return m1810a(context, Process.myPid());
    }

    /* renamed from: a */
    public static String m1810a(Context context, int i) {
        List<ActivityManager.RunningAppProcessInfo> list;
        if (context == null) {
            return null;
        }
        try {
            list = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        } catch (Exception unused) {
            list = null;
        }
        if (list == null) {
            return null;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : list) {
            if (runningAppProcessInfo.pid == i) {
                return runningAppProcessInfo.processName;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static String m1805a(Context context, String str) {
        PackageInfo packageInfo;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 16384);
        } catch (Exception e) {
            AbstractC6188c.m3170a(e);
            packageInfo = null;
        }
        return packageInfo != null ? packageInfo.versionName : "1.0";
    }

    /* renamed from: a */
    public static boolean m1811a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses != null && runningAppProcesses.size() >= 1) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == Process.myPid() && runningAppProcessInfo.processName.equals(context.getPackageName())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m1804a(Context context, String str) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (Arrays.asList(runningAppProcessInfo.pkgList).contains(str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static int m1801b(Context context, String str) {
        ApplicationInfo a = m1807a(context, str);
        if (a == null) {
            return 0;
        }
        int i = a.icon;
        return (i != 0 || Build.VERSION.SDK_INT < 9) ? i : a.logo;
    }

    /* renamed from: b */
    public static String m1802b(Context context) {
        String str;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        if (runningAppProcesses != null && runningAppProcesses.size() > 0) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                String[] strArr = runningAppProcessInfo.pkgList;
                for (int i = 0; strArr != null && i < strArr.length; i++) {
                    if (!arrayList.contains(strArr[i])) {
                        arrayList.add(strArr[i]);
                        if (arrayList.size() == 1) {
                            str = (String) arrayList.get(0);
                        } else {
                            sb.append("#");
                            str = strArr[i];
                        }
                        sb.append(str.hashCode() % BuglyStrategy.C3872a.MAX_USERDATA_VALUE_LENGTH);
                    }
                }
            }
        }
        return sb.toString();
    }

    /* renamed from: b */
    public static String m1800b(Context context, String str) {
        ApplicationInfo applicationInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
            return (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null) ? str : packageManager.getApplicationLabel(applicationInfo).toString();
        } catch (PackageManager.NameNotFoundException e) {
            AbstractC6188c.m3170a(e);
            return str;
        }
    }

    /* renamed from: b */
    public static boolean m1799b(Context context, String str) {
        PackageInfo packageInfo;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo = null;
        }
        return packageInfo != null;
    }

    /* renamed from: c */
    public static boolean m1798c(Context context, String str) {
        return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
    }
}
