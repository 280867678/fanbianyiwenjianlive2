package com.blankj.utilcode.util;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AppOpsManager;
import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.content.FileProvider;
import android.util.Log;
import com.alipay.sdk.util.C2794j;
import com.blankj.utilcode.util.C3642au;
import com.blankj.utilcode.util.Utils;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.umeng.commonsdk.proguard.C16075n;
import com.umeng.socialize.net.dplus.C16398a;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.blankj.utilcode.util.c */
/* loaded from: classes2.dex */
public final class C3669c {

    /* renamed from: a */
    private static final char[] f11018a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    private C3669c() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static void m58780a(@AbstractC0208af Object obj, @AbstractC0208af Utils.AbstractC3604d dVar) {
        if (obj == null) {
            throw new NullPointerException("Argument 'obj' of type Object (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (dVar != null) {
            Utils.m59785b().m59770a(obj, dVar);
        } else {
            throw new NullPointerException("Argument 'listener' of type Utils.OnAppStatusChangedListener (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m58781a(@AbstractC0208af Object obj) {
        if (obj != null) {
            Utils.m59785b().m59771a(obj);
            return;
        }
        throw new NullPointerException("Argument 'obj' of type Object (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m58779a(String str) {
        m58783a(m58727v(str));
    }

    /* renamed from: a */
    public static void m58783a(File file) {
        if (m58766c(file)) {
            Utils.m59791a().startActivity(m58782a(file, true));
        }
    }

    /* renamed from: a */
    public static void m58785a(Activity activity, String str, int i) {
        m58786a(activity, m58727v(str), i);
    }

    /* renamed from: a */
    public static void m58786a(Activity activity, File file, int i) {
        if (m58766c(file)) {
            activity.startActivityForResult(m58763d(file), i);
        }
    }

    /* renamed from: b */
    public static void m58770b(String str) {
        if (!m58726w(str)) {
            Utils.m59791a().startActivity(m58777a(str, true));
        }
    }

    /* renamed from: b */
    public static void m58772b(Activity activity, String str, int i) {
        if (!m58726w(str)) {
            activity.startActivityForResult(m58725x(str), i);
        }
    }

    /* renamed from: c */
    public static boolean m58765c(@AbstractC0208af String str) {
        if (str != null) {
            try {
                return Utils.m59791a().getPackageManager().getApplicationInfo(str, 0) != null;
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
                return false;
            }
        } else {
            throw new NullPointerException("Argument 'pkgName' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static boolean m58787a() {
        C3642au.C3644a a = C3642au.m59031a("echo root", true);
        if (a.f10965a == 0) {
            return true;
        }
        if (a.f10967c == null) {
            return false;
        }
        Log.d("AppUtils", "isAppRoot() called" + a.f10967c);
        return false;
    }

    /* renamed from: b */
    public static boolean m58773b() {
        return m58762d(Utils.m59791a().getPackageName());
    }

    /* renamed from: d */
    public static boolean m58762d(String str) {
        if (m58726w(str)) {
            return false;
        }
        try {
            ApplicationInfo applicationInfo = Utils.m59791a().getPackageManager().getApplicationInfo(str, 0);
            if (applicationInfo != null) {
                return (applicationInfo.flags & 2) != 0;
            }
            return false;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: c */
    public static boolean m58768c() {
        return m58760e(Utils.m59791a().getPackageName());
    }

    /* renamed from: e */
    public static boolean m58760e(String str) {
        if (m58726w(str)) {
            return false;
        }
        try {
            ApplicationInfo applicationInfo = Utils.m59791a().getPackageManager().getApplicationInfo(str, 0);
            if (applicationInfo != null) {
                if ((applicationInfo.flags & 1) != 0) {
                    return true;
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: d */
    public static boolean m58764d() {
        return Utils.m59782e();
    }

    /* renamed from: f */
    public static boolean m58758f(@AbstractC0208af String str) {
        if (str != null) {
            return !m58726w(str) && str.equals(m58729u());
        }
        throw new NullPointerException("Argument 'packageName' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: g */
    public static boolean m58756g(@AbstractC0208af String str) {
        if (str != null) {
            try {
                ApplicationInfo applicationInfo = Utils.m59791a().getPackageManager().getApplicationInfo(str, 0);
                if (applicationInfo == null) {
                    return false;
                }
                int i = applicationInfo.uid;
                ActivityManager activityManager = (ActivityManager) Utils.m59791a().getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
                if (activityManager != null) {
                    List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(Integer.MAX_VALUE);
                    if (runningTasks != null && runningTasks.size() > 0) {
                        for (ActivityManager.RunningTaskInfo runningTaskInfo : runningTasks) {
                            if (str.equals(runningTaskInfo.baseActivity.getPackageName())) {
                                return true;
                            }
                        }
                    }
                    List<ActivityManager.RunningServiceInfo> runningServices = activityManager.getRunningServices(Integer.MAX_VALUE);
                    if (runningServices != null && runningServices.size() > 0) {
                        for (ActivityManager.RunningServiceInfo runningServiceInfo : runningServices) {
                            if (i == runningServiceInfo.uid) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
                return false;
            }
        } else {
            throw new NullPointerException("Argument 'pkgName' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: h */
    public static void m58754h(String str) {
        if (!m58726w(str)) {
            Utils.m59791a().startActivity(m58769b(str, true));
        }
    }

    /* renamed from: c */
    public static void m58767c(Activity activity, String str, int i) {
        if (!m58726w(str)) {
            activity.startActivityForResult(m58724y(str), i);
        }
    }

    /* renamed from: e */
    public static void m58761e() {
        m58776a(false);
    }

    /* renamed from: a */
    public static void m58776a(boolean z) {
        Intent launchIntentForPackage = Utils.m59791a().getPackageManager().getLaunchIntentForPackage(Utils.m59791a().getPackageName());
        if (launchIntentForPackage != null) {
            launchIntentForPackage.addFlags(335577088);
            Utils.m59791a().startActivity(launchIntentForPackage);
            if (z) {
                Process.killProcess(Process.myPid());
                System.exit(0);
            }
        }
    }

    /* renamed from: f */
    public static void m58759f() {
        m58752i(Utils.m59791a().getPackageName());
    }

    /* renamed from: i */
    public static void m58752i(String str) {
        if (!m58726w(str)) {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + str));
            Utils.m59791a().startActivity(intent.addFlags(C16398a.f51297ad));
        }
    }

    /* renamed from: g */
    public static void m58757g() {
        LinkedList<Activity> c = Utils.m59784c();
        for (int size = c.size() - 1; size >= 0; size--) {
            c.get(size).finish();
        }
        System.exit(0);
    }

    /* renamed from: h */
    public static Drawable m58755h() {
        return m58750j(Utils.m59791a().getPackageName());
    }

    /* renamed from: j */
    public static Drawable m58750j(String str) {
        if (m58726w(str)) {
            return null;
        }
        try {
            PackageManager packageManager = Utils.m59791a().getPackageManager();
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
            if (packageInfo == null) {
                return null;
            }
            return packageInfo.applicationInfo.loadIcon(packageManager);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: i */
    public static String m58753i() {
        return Utils.m59791a().getPackageName();
    }

    /* renamed from: j */
    public static String m58751j() {
        return m58748k(Utils.m59791a().getPackageName());
    }

    /* renamed from: k */
    public static String m58748k(String str) {
        if (m58726w(str)) {
            return "";
        }
        try {
            PackageManager packageManager = Utils.m59791a().getPackageManager();
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
            if (packageInfo == null) {
                return null;
            }
            return packageInfo.applicationInfo.loadLabel(packageManager).toString();
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: k */
    public static String m58749k() {
        return m58746l(Utils.m59791a().getPackageName());
    }

    /* renamed from: l */
    public static String m58746l(String str) {
        if (m58726w(str)) {
            return "";
        }
        try {
            PackageInfo packageInfo = Utils.m59791a().getPackageManager().getPackageInfo(str, 0);
            if (packageInfo == null) {
                return null;
            }
            return packageInfo.applicationInfo.sourceDir;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: l */
    public static String m58747l() {
        return m58744m(Utils.m59791a().getPackageName());
    }

    /* renamed from: m */
    public static String m58744m(String str) {
        if (m58726w(str)) {
            return "";
        }
        try {
            PackageInfo packageInfo = Utils.m59791a().getPackageManager().getPackageInfo(str, 0);
            if (packageInfo == null) {
                return null;
            }
            return packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: m */
    public static int m58745m() {
        return m58742n(Utils.m59791a().getPackageName());
    }

    /* renamed from: n */
    public static int m58742n(String str) {
        if (m58726w(str)) {
            return -1;
        }
        try {
            PackageInfo packageInfo = Utils.m59791a().getPackageManager().getPackageInfo(str, 0);
            if (packageInfo == null) {
                return -1;
            }
            return packageInfo.versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return -1;
        }
    }

    /* renamed from: n */
    public static Signature[] m58743n() {
        return m58740o(Utils.m59791a().getPackageName());
    }

    /* renamed from: o */
    public static Signature[] m58740o(String str) {
        if (m58726w(str)) {
            return null;
        }
        try {
            PackageInfo packageInfo = Utils.m59791a().getPackageManager().getPackageInfo(str, 64);
            if (packageInfo == null) {
                return null;
            }
            return packageInfo.signatures;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: o */
    public static String m58741o() {
        return m58738p(Utils.m59791a().getPackageName());
    }

    /* renamed from: p */
    public static String m58738p(String str) {
        return m58778a(str, "SHA1");
    }

    /* renamed from: p */
    public static String m58739p() {
        return m58736q(Utils.m59791a().getPackageName());
    }

    /* renamed from: q */
    public static String m58736q(String str) {
        return m58778a(str, "SHA256");
    }

    /* renamed from: q */
    public static String m58737q() {
        return m58734r(Utils.m59791a().getPackageName());
    }

    /* renamed from: r */
    public static String m58734r(String str) {
        return m58778a(str, "MD5");
    }

    /* renamed from: r */
    public static int m58735r() {
        return m58732s(Utils.m59791a().getPackageName());
    }

    /* renamed from: s */
    public static int m58732s(String str) {
        try {
            ApplicationInfo applicationInfo = Utils.m59791a().getPackageManager().getApplicationInfo(str, 0);
            if (applicationInfo != null) {
                return applicationInfo.uid;
            }
            return -1;
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    /* renamed from: a */
    private static String m58778a(String str, String str2) {
        Signature[] o;
        return (!m58726w(str) && (o = m58740o(str)) != null && o.length > 0) ? m58775a(m58774a(o[0].toByteArray(), str2)).replaceAll("(?<=[0-9A-F]{2})[0-9A-F]{2}", ":$0") : "";
    }

    /* renamed from: s */
    public static C3670a m58733s() {
        return m58730t(Utils.m59791a().getPackageName());
    }

    /* renamed from: t */
    public static C3670a m58730t(String str) {
        try {
            PackageManager packageManager = Utils.m59791a().getPackageManager();
            if (packageManager == null) {
                return null;
            }
            return m58784a(packageManager, packageManager.getPackageInfo(str, 0));
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: t */
    public static List<C3670a> m58731t() {
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = Utils.m59791a().getPackageManager();
        if (packageManager == null) {
            return arrayList;
        }
        for (PackageInfo packageInfo : packageManager.getInstalledPackages(0)) {
            C3670a a = m58784a(packageManager, packageInfo);
            if (a != null) {
                arrayList.add(a);
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public static C3670a m58771b(File file) {
        if (file == null || !file.isFile() || !file.exists()) {
            return null;
        }
        return m58728u(file.getAbsolutePath());
    }

    /* renamed from: u */
    public static C3670a m58728u(String str) {
        PackageManager packageManager;
        PackageInfo packageArchiveInfo;
        if (m58726w(str) || (packageManager = Utils.m59791a().getPackageManager()) == null || (packageArchiveInfo = packageManager.getPackageArchiveInfo(str, 0)) == null) {
            return null;
        }
        ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
        applicationInfo.sourceDir = str;
        applicationInfo.publicSourceDir = str;
        return m58784a(packageManager, packageArchiveInfo);
    }

    /* renamed from: a */
    private static C3670a m58784a(PackageManager packageManager, PackageInfo packageInfo) {
        if (packageInfo == null) {
            return null;
        }
        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        return new C3670a(packageInfo.packageName, applicationInfo.loadLabel(packageManager).toString(), applicationInfo.loadIcon(packageManager), applicationInfo.sourceDir, packageInfo.versionName, packageInfo.versionCode, (applicationInfo.flags & 1) != 0);
    }

    /* renamed from: com.blankj.utilcode.util.c$a */
    /* loaded from: classes2.dex */
    public static class C3670a {

        /* renamed from: a */
        private String f11019a;

        /* renamed from: b */
        private String f11020b;

        /* renamed from: c */
        private Drawable f11021c;

        /* renamed from: d */
        private String f11022d;

        /* renamed from: e */
        private String f11023e;

        /* renamed from: f */
        private int f11024f;

        /* renamed from: g */
        private boolean f11025g;

        /* renamed from: a */
        public Drawable m58723a() {
            return this.f11021c;
        }

        /* renamed from: a */
        public void m58721a(Drawable drawable) {
            this.f11021c = drawable;
        }

        /* renamed from: b */
        public boolean m58718b() {
            return this.f11025g;
        }

        /* renamed from: a */
        public void m58719a(boolean z) {
            this.f11025g = z;
        }

        /* renamed from: c */
        public String m58716c() {
            return this.f11019a;
        }

        /* renamed from: a */
        public void m58720a(String str) {
            this.f11019a = str;
        }

        /* renamed from: d */
        public String m58714d() {
            return this.f11020b;
        }

        /* renamed from: b */
        public void m58717b(String str) {
            this.f11020b = str;
        }

        /* renamed from: e */
        public String m58712e() {
            return this.f11022d;
        }

        /* renamed from: c */
        public void m58715c(String str) {
            this.f11022d = str;
        }

        /* renamed from: f */
        public int m58711f() {
            return this.f11024f;
        }

        /* renamed from: a */
        public void m58722a(int i) {
            this.f11024f = i;
        }

        /* renamed from: g */
        public String m58710g() {
            return this.f11023e;
        }

        /* renamed from: d */
        public void m58713d(String str) {
            this.f11023e = str;
        }

        public C3670a(String str, String str2, Drawable drawable, String str3, String str4, int i, boolean z) {
            m58717b(str2);
            m58721a(drawable);
            m58720a(str);
            m58715c(str3);
            m58713d(str4);
            m58722a(i);
            m58719a(z);
        }

        public String toString() {
            return "{\n  pkg name: " + m58716c() + "\n  app icon: " + m58723a() + "\n  app name: " + m58714d() + "\n  app path: " + m58712e() + "\n  app v name: " + m58710g() + "\n  app v code: " + m58711f() + "\n  is system: " + m58718b() + C2794j.f5766d;
        }
    }

    /* renamed from: c */
    private static boolean m58766c(File file) {
        return file != null && file.exists();
    }

    /* renamed from: v */
    private static File m58727v(String str) {
        if (m58726w(str)) {
            return null;
        }
        return new File(str);
    }

    /* renamed from: w */
    private static boolean m58726w(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private static byte[] m58774a(byte[] bArr, String str) {
        if (bArr != null && bArr.length > 0) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(str);
                messageDigest.update(bArr);
                return messageDigest.digest();
            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: a */
    private static String m58775a(byte[] bArr) {
        int length;
        if (bArr == null || (length = bArr.length) <= 0) {
            return "";
        }
        char[] cArr = new char[length << 1];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i + 1;
            char[] cArr2 = f11018a;
            cArr[i] = cArr2[(bArr[i2] >> 4) & 15];
            i = i3 + 1;
            cArr[i3] = cArr2[bArr[i2] & C16075n.f50006m];
        }
        return new String(cArr);
    }

    /* renamed from: d */
    private static Intent m58763d(File file) {
        return m58782a(file, false);
    }

    /* renamed from: a */
    private static Intent m58782a(File file, boolean z) {
        Uri uri;
        Intent intent = new Intent("android.intent.action.VIEW");
        if (Build.VERSION.SDK_INT < 24) {
            uri = Uri.fromFile(file);
        } else {
            uri = FileProvider.getUriForFile(Utils.m59791a(), Utils.m59791a().getPackageName() + ".utilcode.provider", file);
            intent.setFlags(1);
        }
        Utils.m59791a().grantUriPermission(Utils.m59791a().getPackageName(), uri, 1);
        intent.setDataAndType(uri, "application/vnd.android.package-archive");
        return z ? intent.addFlags(C16398a.f51297ad) : intent;
    }

    /* renamed from: x */
    private static Intent m58725x(String str) {
        return m58777a(str, false);
    }

    /* renamed from: a */
    private static Intent m58777a(String str, boolean z) {
        Intent intent = new Intent("android.intent.action.DELETE");
        intent.setData(Uri.parse("package:" + str));
        return z ? intent.addFlags(C16398a.f51297ad) : intent;
    }

    /* renamed from: y */
    private static Intent m58724y(String str) {
        return m58769b(str, false);
    }

    /* renamed from: b */
    private static Intent m58769b(String str, boolean z) {
        Intent launchIntentForPackage = Utils.m59791a().getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return null;
        }
        return z ? launchIntentForPackage.addFlags(C16398a.f51297ad) : launchIntentForPackage;
    }

    /* renamed from: u */
    private static String m58729u() {
        List<UsageStats> list;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) Utils.m59791a().getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningAppProcesses();
        if (runningAppProcesses != null && runningAppProcesses.size() > 0) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.importance == 100) {
                    return runningAppProcessInfo.processName;
                }
            }
        }
        if (Build.VERSION.SDK_INT > 21) {
            PackageManager packageManager = Utils.m59791a().getPackageManager();
            Intent intent = new Intent("android.settings.USAGE_ACCESS_SETTINGS");
            List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
            Log.i("ProcessUtils", queryIntentActivities.toString());
            if (queryIntentActivities.size() <= 0) {
                Log.i("ProcessUtils", "getForegroundProcessName: noun of access to usage information.");
                return "";
            }
            try {
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(Utils.m59791a().getPackageName(), 0);
                AppOpsManager appOpsManager = (AppOpsManager) Utils.m59791a().getSystemService("appops");
                if (appOpsManager.checkOpNoThrow("android:get_usage_stats", applicationInfo.uid, applicationInfo.packageName) != 0) {
                    intent.addFlags(C16398a.f51297ad);
                    Utils.m59791a().startActivity(intent);
                }
                if (appOpsManager.checkOpNoThrow("android:get_usage_stats", applicationInfo.uid, applicationInfo.packageName) != 0) {
                    Log.i("ProcessUtils", "getForegroundProcessName: refuse to device usage stats.");
                    return "";
                }
                UsageStatsManager usageStatsManager = (UsageStatsManager) Utils.m59791a().getSystemService("usagestats");
                if (usageStatsManager != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    list = usageStatsManager.queryUsageStats(4, currentTimeMillis - 604800000, currentTimeMillis);
                } else {
                    list = null;
                }
                if (list != null && !list.isEmpty()) {
                    UsageStats usageStats = null;
                    for (UsageStats usageStats2 : list) {
                        if (usageStats == null || usageStats2.getLastTimeUsed() > usageStats.getLastTimeUsed()) {
                            usageStats = usageStats2;
                        }
                    }
                    if (usageStats == null) {
                        return null;
                    }
                    return usageStats.getPackageName();
                }
                return null;
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
            }
        }
        return "";
    }
}
