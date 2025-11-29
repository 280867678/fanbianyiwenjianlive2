package com.tencent.beacon.a.c;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Process;
import android.support.v7.widget.ActivityChooserModel;
import android.text.TextUtils;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.tencent.beacon.a.e.c;
import java.util.Date;
import java.util.List;

/* compiled from: AppInfo.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static String f5929a = null;

    /* renamed from: b  reason: collision with root package name */
    public static Boolean f5930b = null;

    /* renamed from: c  reason: collision with root package name */
    public static String f5931c = null;

    /* renamed from: d  reason: collision with root package name */
    public static int f5932d = 0;

    /* renamed from: e  reason: collision with root package name */
    public static String f5933e = "";

    /* renamed from: f  reason: collision with root package name */
    public static boolean f5934f = false;

    /* renamed from: g  reason: collision with root package name */
    public static boolean f5935g = false;

    /* renamed from: h  reason: collision with root package name */
    public static String f5936h = "";

    /* compiled from: AppInfo.java */
    /* loaded from: classes2.dex */
    public static class a implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ com.tencent.beacon.a.d.a f5937b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ String f5938c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ long f5939d;

        public a(com.tencent.beacon.a.d.a aVar, String str, long j) {
            this.f5937b = aVar;
            this.f5938c = str;
            this.f5939d = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f5937b.edit().putLong(this.f5938c, this.f5939d);
        }
    }

    public static String a() {
        if (f5929a == null) {
            f5929a = e();
        }
        return f5929a;
    }

    public static String b() {
        Context c2 = c.d().c();
        if (c2 == null) {
            return null;
        }
        String packageName = c2.getPackageName();
        return TextUtils.isEmpty(packageName) ? "" : packageName;
    }

    public static String c(Context context) {
        return com.tencent.beacon.a.e.a.a();
    }

    public static boolean d(Context context) {
        return a(context, context.getPackageName());
    }

    public static synchronized String e() {
        synchronized (b.class) {
            String b2 = b();
            if (TextUtils.isEmpty(b2)) {
                return null;
            }
            try {
                PackageInfo packageInfo = c.d().c().getPackageManager().getPackageInfo(b2, 0);
                String str = packageInfo.versionName;
                int i2 = packageInfo.versionCode;
                if (str != null && str.trim().length() > 0) {
                    String replace = str.trim().replace('\n', ' ').replace('\r', ' ').replace("|", "%7C");
                    int i3 = 0;
                    for (char c2 : replace.toCharArray()) {
                        if (c2 == '.') {
                            i3++;
                        }
                    }
                    if (i3 < 3) {
                        c.a("[appInfo] add versionCode: %s", Integer.valueOf(i2));
                        StringBuilder sb = new StringBuilder();
                        sb.append(replace);
                        sb.append(InstructionFileId.DOT);
                        sb.append(i2);
                        replace = sb.toString();
                    }
                    c.a("[appInfo] final Version: %s", replace);
                    return replace;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("");
                sb2.append(i2);
                return sb2.toString();
            } catch (Exception e2) {
                c.a(e2);
                c.b(e2.toString(), new Object[0]);
                return "";
            }
        }
    }

    public static boolean f(Context context) {
        if (context == null) {
            return true;
        }
        String c2 = c(context);
        return TextUtils.isEmpty(c2) || c2.equals(context.getPackageName());
    }

    public static boolean g() {
        return f5935g;
    }

    public static void h() {
        try {
            com.tencent.beacon.a.d.a a2 = com.tencent.beacon.a.d.a.a();
            String string = a2.getString("APPVER_DENGTA", "");
            String a3 = a();
            if (TextUtils.isEmpty(string) || !a3.equals(string)) {
                f5935g = true;
                a2.edit().putString("APPVER_DENGTA", a3);
            } else {
                f5935g = false;
            }
        } catch (Exception e2) {
            c.b("[core] app version check fail!", new Object[0]);
            c.a(e2);
        }
    }

    public static String c() {
        return f5936h;
    }

    public static String d() {
        if (!"".equals(f5933e)) {
            return f5933e;
        }
        if (f5932d == 0) {
            f5932d = Process.myPid();
        }
        f5933e += f5932d + "_";
        f5933e += new Date().getTime();
        return f5933e;
    }

    public static void f() {
        h();
    }

    public static boolean a(Context context, String str) {
        if (!(context == null || str == null || str.trim().length() <= 0)) {
            if (!com.tencent.beacon.c.b.a().h()) {
                c.a("[DeviceInfo] current collect Process Info be refused! isCollect Process Info: %s", false);
                return true;
            }
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService(ActivityChooserModel.ATTRIBUTE_ACTIVITY)).getRunningAppProcesses();
            if (runningAppProcesses == null || runningAppProcesses.size() == 0) {
                c.e("[appInfo] no running proc", new Object[0]);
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

    public static int b(Context context) {
        if (f5932d == 0) {
            f5932d = Process.myPid();
        }
        if (!com.tencent.beacon.c.b.a().h()) {
            c.a("[DeviceInfo] current collect Process Info be refused! isCollect Process Info: %s", false);
            return -2;
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService(ActivityChooserModel.ATTRIBUTE_ACTIVITY);
        if (!(activityManager == null || activityManager.getRunningAppProcesses() == null)) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                if (runningAppProcessInfo.pid == f5932d) {
                    return runningAppProcessInfo.importance;
                }
            }
        }
        return 0;
    }

    public static boolean b(Context context, String str) {
        String[] strArr;
        if (context == null || str == null) {
            c.b("[appInfo] context or permission is null.", new Object[0]);
            return false;
        }
        boolean z = context.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
        if (!z) {
            try {
                if (Build.VERSION.SDK_INT < 23 && (strArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions) != null) {
                    int length = strArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        } else if (str.equals(strArr[i2])) {
                            z = true;
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
                c.a("[appInfo] end", new Object[0]);
            } catch (Throwable th) {
                try {
                    c.a(th);
                    c.a("[appInfo] end", new Object[0]);
                } catch (Throwable th2) {
                    c.a("[appInfo] end", new Object[0]);
                    throw th2;
                }
            }
        }
        return z;
    }

    public static synchronized String a(Context context) {
        String str;
        synchronized (b.class) {
            if (TextUtils.isEmpty(f5931c)) {
                String str2 = "on_app_first_install_time_" + c(context);
                com.tencent.beacon.a.d.a a2 = com.tencent.beacon.a.d.a.a();
                long j = a2.getLong(str2, 0L);
                if (j == 0) {
                    j = new Date().getTime();
                    com.tencent.beacon.a.b.a.a().a(new a(a2, str2, j));
                }
                f5931c = String.valueOf(j);
                c.a("[appInfo] process: %s, getAppFirstInstallTime: %s", str2, f5931c);
            }
            c.a("[appInfo] getAppFirstInstallTime: %s", f5931c);
            str = f5931c;
        }
        return str;
    }

    public static synchronized boolean e(Context context) {
        boolean booleanValue;
        synchronized (b.class) {
            if (f5930b == null) {
                f5930b = Boolean.valueOf(b(context, "android.permission.READ_PHONE_STATE"));
            }
            c.a("[appInfo] Read phone state permission: " + f5930b, new Object[0]);
            booleanValue = f5930b.booleanValue();
        }
        return booleanValue;
    }

    public static void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                if (Long.parseLong(str) > 10000) {
                    f5936h = str;
                }
            } catch (Exception unused) {
                c.e("[appInfo] set qq is not available !", new Object[0]);
            }
        } else {
            c.e("[appInfo] set qq is null !", new Object[0]);
        }
    }
}
