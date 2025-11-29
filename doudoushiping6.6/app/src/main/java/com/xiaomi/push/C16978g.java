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
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferService;
import com.google.android.exoplayer2.extractor.p200d.C6115a;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.xiaomi.push.g */
/* loaded from: classes3.dex */
public class C16978g {

    /* renamed from: com.xiaomi.push.g$a */
    /* loaded from: classes3.dex */
    public enum EnumC16979a {
        UNKNOWN(0),
        ALLOWED(1),
        NOT_ALLOWED(2);
        

        /* renamed from: a */
        private final int f53455a;

        EnumC16979a(int i) {
            this.f53455a = i;
        }

        /* renamed from: a */
        public int m20444a() {
            return this.f53455a;
        }
    }

    /* renamed from: a */
    private static EnumC16979a m20457a(Context context, ApplicationInfo applicationInfo) {
        int i = Build.VERSION.SDK_INT;
        if (applicationInfo == null || i < 24) {
            return EnumC16979a.UNKNOWN;
        }
        Boolean bool = null;
        try {
            if (applicationInfo.packageName.equals(context.getPackageName())) {
                bool = Boolean.valueOf(((NotificationManager) context.getSystemService(TransferService.f7606c)).areNotificationsEnabled());
            } else {
                Object a = i >= 29 ? C16793an.m21382a(context.getSystemService(TransferService.f7606c), "getService", new Object[0]) : context.getSystemService("security");
                if (a != null) {
                    bool = (Boolean) C16793an.m21375b(a, "areNotificationsEnabledForPackage", applicationInfo.packageName, Integer.valueOf(applicationInfo.uid));
                }
            }
            if (bool != null) {
                return bool.booleanValue() ? EnumC16979a.ALLOWED : EnumC16979a.NOT_ALLOWED;
            }
        } catch (Exception e) {
            AbstractC16662c.m22023a("are notifications enabled error " + e);
        }
        return EnumC16979a.UNKNOWN;
    }

    @TargetApi(19)
    /* renamed from: a */
    public static EnumC16979a m20455a(Context context, String str, boolean z) {
        ApplicationInfo applicationInfo;
        EnumC16979a a;
        if (context == null || TextUtils.isEmpty(str) || Build.VERSION.SDK_INT < 19) {
            return EnumC16979a.UNKNOWN;
        }
        try {
            applicationInfo = str.equals(context.getPackageName()) ? context.getApplicationInfo() : context.getPackageManager().getApplicationInfo(str, 0);
            a = m20457a(context, applicationInfo);
        } catch (Throwable th) {
            AbstractC16662c.m22023a("get app op error " + th);
        }
        if (a != EnumC16979a.UNKNOWN) {
            return a;
        }
        Integer num = (Integer) C16793an.m21387a((Class<? extends Object>) AppOpsManager.class, "OP_POST_NOTIFICATION");
        if (num == null) {
            return EnumC16979a.UNKNOWN;
        }
        Integer num2 = (Integer) C16793an.m21382a((Object) ((AppOpsManager) context.getSystemService("appops")), "checkOpNoThrow", num, Integer.valueOf(applicationInfo.uid), str);
        int i = (Integer) C16793an.m21387a((Class<? extends Object>) AppOpsManager.class, "MODE_ALLOWED");
        int i2 = (Integer) C16793an.m21387a((Class<? extends Object>) AppOpsManager.class, "MODE_IGNORED");
        AbstractC16662c.m22018b(String.format("get app mode %s|%s|%s", num2, i, i2));
        if (i == null) {
            i = 0;
        }
        if (i2 == null) {
            i2 = 1;
        }
        if (num2 != null) {
            return z ? !num2.equals(i2) ? EnumC16979a.ALLOWED : EnumC16979a.NOT_ALLOWED : num2.equals(i) ? EnumC16979a.ALLOWED : EnumC16979a.NOT_ALLOWED;
        }
        return EnumC16979a.UNKNOWN;
    }

    /* renamed from: a */
    public static String m20459a(Context context) {
        return m20458a(context, Process.myPid());
    }

    /* renamed from: a */
    public static String m20458a(Context context, int i) {
        List<ActivityManager.RunningAppProcessInfo> list;
        if (context == null) {
            return null;
        }
        try {
            list = ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningAppProcesses();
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
    public static String m20456a(Context context, String str) {
        PackageInfo packageInfo;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 16384);
        } catch (Exception e) {
            AbstractC16662c.m22020a(e);
            packageInfo = null;
        }
        return packageInfo != null ? packageInfo.versionName : "1.0";
    }

    /* renamed from: b */
    public static int m20453b(Context context, String str) {
        PackageInfo packageInfo;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 16384);
        } catch (Exception e) {
            AbstractC16662c.m22020a(e);
            packageInfo = null;
        }
        if (packageInfo != null) {
            return packageInfo.versionCode;
        }
        return 0;
    }

    /* renamed from: b */
    public static String m20454b(Context context) {
        String str;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningAppProcesses();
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
                        sb.append(str.hashCode() % C6115a.f18327b);
                    }
                }
            }
        }
        return sb.toString();
    }

    /* renamed from: c */
    public static boolean m20452c(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningAppProcesses();
        if (runningAppProcesses != null && runningAppProcesses.size() >= 1) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == Process.myPid() && runningAppProcessInfo.processName.equals(context.getPackageName())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m20451c(Context context, String str) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningAppProcesses();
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

    /* renamed from: d */
    public static boolean m20450d(Context context, String str) {
        PackageInfo packageInfo;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo = null;
        }
        return packageInfo != null;
    }

    /* renamed from: e */
    public static boolean m20449e(Context context, String str) {
        return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
    }

    /* renamed from: f */
    public static String m20448f(Context context, String str) {
        ApplicationInfo applicationInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
            return (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null) ? str : packageManager.getApplicationLabel(applicationInfo).toString();
        } catch (PackageManager.NameNotFoundException e) {
            AbstractC16662c.m22020a(e);
            return str;
        }
    }

    /* renamed from: g */
    public static int m20447g(Context context, String str) {
        ApplicationInfo i = m20445i(context, str);
        if (i == null) {
            return 0;
        }
        int i2 = i.icon;
        return (i2 != 0 || Build.VERSION.SDK_INT < 9) ? i2 : i.logo;
    }

    /* renamed from: h */
    public static Drawable m20446h(Context context, String str) {
        ApplicationInfo i = m20445i(context, str);
        Drawable drawable = null;
        if (i != null) {
            try {
                drawable = i.loadIcon(context.getPackageManager());
                if (drawable == null && Build.VERSION.SDK_INT >= 9) {
                    drawable = i.loadLogo(context.getPackageManager());
                }
            } catch (Exception e) {
                AbstractC16662c.m22023a("get app icon drawable failed, " + e);
            }
        }
        return drawable != null ? drawable : new ColorDrawable(0);
    }

    /* renamed from: i */
    private static ApplicationInfo m20445i(Context context, String str) {
        if (str.equals(context.getPackageName())) {
            return context.getApplicationInfo();
        }
        try {
            return context.getPackageManager().getApplicationInfo(str, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            AbstractC16662c.m22023a("not found app info " + str);
            return null;
        }
    }
}
