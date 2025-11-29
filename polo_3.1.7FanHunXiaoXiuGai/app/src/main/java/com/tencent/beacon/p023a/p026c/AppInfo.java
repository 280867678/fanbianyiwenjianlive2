package com.tencent.beacon.p023a.p026c;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Process;
import android.support.p004v7.widget.ActivityChooserModel;
import android.text.TextUtils;
import com.amazonaws.services.p010s3.model.InstructionFileId;
import com.tencent.beacon.p023a.p025b.AbsAsyncTask;
import com.tencent.beacon.p023a.p027d.BeaconProperties;
import com.tencent.beacon.p023a.p028e.CloseUnitTestUtils;
import com.tencent.beacon.p023a.p028e.ELog;
import com.tencent.beacon.p034c.DefaultStrategy;
import java.util.Date;
import java.util.List;

/* renamed from: com.tencent.beacon.a.c.b */
/* loaded from: classes2.dex */
public class AppInfo {

    /* renamed from: a */
    public static String f9830a = null;

    /* renamed from: b */
    public static Boolean f9831b = null;

    /* renamed from: c */
    public static String f9832c = null;

    /* renamed from: d */
    public static int f9833d = 0;

    /* renamed from: e */
    public static String f9834e = "";

    /* renamed from: f */
    public static boolean f9835f = false;

    /* renamed from: g */
    public static boolean f9836g = false;

    /* renamed from: h */
    public static String f9837h = "";

    /* compiled from: AppInfo.java */
    /* renamed from: com.tencent.beacon.a.c.b$a */
    /* loaded from: classes2.dex */
    public static class RunnableC3268a implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ BeaconProperties f9838b;

        /* renamed from: c */
        public final /* synthetic */ String f9839c;

        /* renamed from: d */
        public final /* synthetic */ long f9840d;

        public RunnableC3268a(BeaconProperties aVar, String str, long j) {
            this.f9838b = aVar;
            this.f9839c = str;
            this.f9840d = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f9838b.edit().putLong(this.f9839c, this.f9840d);
        }
    }

    /* renamed from: a */
    public static String m13033a() {
        if (f9830a == null) {
            f9830a = m13022e();
        }
        return f9830a;
    }

    /* renamed from: b */
    public static String m13029b() {
        Context c = BeaconInfo.m13006d().m13008c();
        if (c == null) {
            return null;
        }
        String packageName = c.getPackageName();
        return TextUtils.isEmpty(packageName) ? "" : packageName;
    }

    /* renamed from: c */
    public static String m13025c(Context context) {
        return CloseUnitTestUtils.m12936a();
    }

    /* renamed from: d */
    public static boolean m13023d(Context context) {
        return m13031a(context, context.getPackageName());
    }

    /* renamed from: e */
    public static synchronized String m13022e() {
        synchronized (AppInfo.class) {
            String b = m13029b();
            if (TextUtils.isEmpty(b)) {
                return null;
            }
            try {
                PackageInfo packageInfo = BeaconInfo.m13006d().m13008c().getPackageManager().getPackageInfo(b, 0);
                String str = packageInfo.versionName;
                int i = packageInfo.versionCode;
                if (str != null && str.trim().length() > 0) {
                    String replace = str.trim().replace('\n', ' ').replace('\r', ' ').replace("|", "%7C");
                    int i2 = 0;
                    for (char c : replace.toCharArray()) {
                        if (c == '.') {
                            i2++;
                        }
                    }
                    if (i2 < 3) {
                        ELog.m12909a("[appInfo] add versionCode: %s", Integer.valueOf(i));
                        StringBuilder sb = new StringBuilder();
                        sb.append(replace);
                        sb.append(InstructionFileId.DOT);
                        sb.append(i);
                        replace = sb.toString();
                    }
                    ELog.m12909a("[appInfo] final Version: %s", replace);
                    return replace;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("");
                sb2.append(i);
                return sb2.toString();
            } catch (Exception e) {
                ELog.m12908a(e);
                ELog.m12904b(e.toString(), new Object[0]);
                return "";
            }
        }
    }

    /* renamed from: f */
    public static boolean m13019f(Context context) {
        if (context == null) {
            return true;
        }
        String c = m13025c(context);
        return TextUtils.isEmpty(c) || c.equals(context.getPackageName());
    }

    /* renamed from: g */
    public static boolean m13018g() {
        return f9836g;
    }

    /* renamed from: h */
    public static void m13017h() {
        try {
            BeaconProperties a = BeaconProperties.m12967a();
            String string = a.getString("APPVER_DENGTA", "");
            String a2 = m13033a();
            if (TextUtils.isEmpty(string) || !a2.equals(string)) {
                f9836g = true;
                a.edit().putString("APPVER_DENGTA", a2);
            } else {
                f9836g = false;
            }
        } catch (Exception e) {
            ELog.m12904b("[core] app version check fail!", new Object[0]);
            ELog.m12908a(e);
        }
    }

    /* renamed from: c */
    public static String m13026c() {
        return f9837h;
    }

    /* renamed from: d */
    public static String m13024d() {
        if (!"".equals(f9834e)) {
            return f9834e;
        }
        if (f9833d == 0) {
            f9833d = Process.myPid();
        }
        f9834e += f9833d + "_";
        f9834e += new Date().getTime();
        return f9834e;
    }

    /* renamed from: f */
    public static void m13020f() {
        m13017h();
    }

    /* renamed from: a */
    public static boolean m13031a(Context context, String str) {
        if (!(context == null || str == null || str.trim().length() <= 0)) {
            if (!DefaultStrategy.m12744a().m12731h()) {
                ELog.m12909a("[DeviceInfo] current collect Process Info be refused! isCollect Process Info: %s", false);
                return true;
            }
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService(ActivityChooserModel.ATTRIBUTE_ACTIVITY)).getRunningAppProcesses();
            if (runningAppProcesses == null || runningAppProcesses.size() == 0) {
                ELog.m12897e("[appInfo] no running proc", new Object[0]);
            } else {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (runningAppProcessInfo.importance == 100) {
                        for (String str2 : runningAppProcessInfo.pkgList) {
                            if (str.equals(str2)) {
                                return true;
                            }
                        }
                        continue;
                    }
                }
                return false;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static int m13028b(Context context) {
        if (f9833d == 0) {
            f9833d = Process.myPid();
        }
        if (!DefaultStrategy.m12744a().m12731h()) {
            ELog.m12909a("[DeviceInfo] current collect Process Info be refused! isCollect Process Info: %s", false);
            return -2;
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService(ActivityChooserModel.ATTRIBUTE_ACTIVITY);
        if (!(activityManager == null || activityManager.getRunningAppProcesses() == null)) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                if (runningAppProcessInfo.pid == f9833d) {
                    return runningAppProcessInfo.importance;
                }
            }
        }
        return 0;
    }

    /* renamed from: b */
    public static boolean m13027b(Context context, String str) {
        String[] strArr;
        if (context == null || str == null) {
            ELog.m12904b("[appInfo] context or permission is null.", new Object[0]);
            return false;
        }
        boolean z = context.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
        if (!z) {
            try {
                if (Build.VERSION.SDK_INT < 23 && (strArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions) != null) {
                    int length = strArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        } else if (str.equals(strArr[i])) {
                            z = true;
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                ELog.m12909a("[appInfo] end", new Object[0]);
            } catch (Throwable th) {
                try {
                    ELog.m12908a(th);
                    ELog.m12909a("[appInfo] end", new Object[0]);
                } catch (Throwable th2) {
                    ELog.m12909a("[appInfo] end", new Object[0]);
                    throw th2;
                }
            }
        }
        return z;
    }

    /* renamed from: a */
    public static synchronized String m13032a(Context context) {
        String str;
        synchronized (AppInfo.class) {
            if (TextUtils.isEmpty(f9832c)) {
                String str2 = "on_app_first_install_time_" + m13025c(context);
                BeaconProperties a = BeaconProperties.m12967a();
                long j = a.getLong(str2, 0L);
                if (j == 0) {
                    j = new Date().getTime();
                    AbsAsyncTask.m13063a().mo13048a(new RunnableC3268a(a, str2, j));
                }
                f9832c = String.valueOf(j);
                ELog.m12909a("[appInfo] process: %s, getAppFirstInstallTime: %s", str2, f9832c);
            }
            ELog.m12909a("[appInfo] getAppFirstInstallTime: %s", f9832c);
            str = f9832c;
        }
        return str;
    }

    /* renamed from: e */
    public static synchronized boolean m13021e(Context context) {
        boolean booleanValue;
        synchronized (AppInfo.class) {
            if (f9831b == null) {
                f9831b = Boolean.valueOf(m13027b(context, "android.permission.READ_PHONE_STATE"));
            }
            ELog.m12909a("[appInfo] Read phone state permission: " + f9831b, new Object[0]);
            booleanValue = f9831b.booleanValue();
        }
        return booleanValue;
    }

    /* renamed from: a */
    public static void m13030a(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                if (Long.parseLong(str) > 10000) {
                    f9837h = str;
                }
            } catch (Exception unused) {
                ELog.m12897e("[appInfo] set qq is not available !", new Object[0]);
            }
        } else {
            ELog.m12897e("[appInfo] set qq is null !", new Object[0]);
        }
    }
}
