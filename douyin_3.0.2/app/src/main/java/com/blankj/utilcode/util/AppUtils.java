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
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.content.FileProvider;
import com.alipay.sdk.util.C1493g;
import com.blankj.utilcode.util.ShellUtils;
import com.blankj.utilcode.util.Utils;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.text.Typography;

/* renamed from: com.blankj.utilcode.util.d */
/* loaded from: classes.dex */
public final class AppUtils {

    /* renamed from: a */
    private static final char[] f11082a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    private AppUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static void m26511a(@NonNull Object obj, @NonNull Utils.AbstractC1677c cVar) {
        if (obj == null) {
            throw new NullPointerException("Argument 'obj' of type Object (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (cVar != null) {
            Utils.m27421b().m27412a(obj, cVar);
        } else {
            throw new NullPointerException("Argument 'listener' of type Utils.OnAppStatusChangedListener (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m26512a(@NonNull Object obj) {
        if (obj != null) {
            Utils.m27421b().m27413a(obj);
            return;
        }
        throw new NullPointerException("Argument 'obj' of type Object (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m26510a(String str) {
        m26516a(m26454v(str));
    }

    /* renamed from: a */
    public static void m26516a(File file) {
        if (m26491d(file)) {
            Utils.m27424a().startActivity(m26513a(file, true));
        }
    }

    /* renamed from: a */
    public static void m26518a(Activity activity, String str, int i) {
        m26519a(activity, m26454v(str), i);
    }

    /* renamed from: a */
    public static void m26519a(Activity activity, File file, int i) {
        if (m26491d(file)) {
            activity.startActivityForResult(m26488e(file), i);
        }
    }

    /* renamed from: b */
    public static boolean m26500b(String str) {
        return m26515a(m26454v(str), (String) null);
    }

    /* renamed from: b */
    public static boolean m26501b(File file) {
        return m26515a(file, (String) null);
    }

    /* renamed from: a */
    public static boolean m26509a(String str, String str2) {
        return m26515a(m26454v(str), str2);
    }

    /* renamed from: a */
    public static boolean m26515a(File file, String str) {
        return m26514a(file, str, m26458t());
    }

    /* renamed from: a */
    public static boolean m26514a(File file, String str, boolean z) {
        String str2;
        if (!m26491d(file)) {
            return false;
        }
        String str3 = Typography.quote + file.getAbsolutePath() + Typography.quote;
        StringBuilder sb = new StringBuilder();
        sb.append("LD_LIBRARY_PATH=/vendor/lib*:/system/lib* pm install ");
        if (str == null) {
            str2 = "";
        } else {
            str2 = str + " ";
        }
        sb.append(str2);
        sb.append(str3);
        ShellUtils.C1684a a = ShellUtils.m26803a(sb.toString(), z);
        if (a.f11015b != null && a.f11015b.toLowerCase().contains(FirebaseAnalytics.C4012b.f22892F)) {
            return true;
        }
        Log.e("AppUtils", "installAppSilent successMsg: " + a.f11015b + ", errorMsg: " + a.f11016c);
        return false;
    }

    /* renamed from: c */
    public static void m26494c(String str) {
        if (!m26453w(str)) {
            Utils.m27424a().startActivity(m26498b(str, true));
        }
    }

    /* renamed from: b */
    public static void m26502b(Activity activity, String str, int i) {
        if (!m26453w(str)) {
            activity.startActivityForResult(m26452x(str), i);
        }
    }

    /* renamed from: d */
    public static boolean m26490d(String str) {
        return m26508a(str, false);
    }

    /* renamed from: a */
    public static boolean m26508a(String str, boolean z) {
        return m26507a(str, z, m26458t());
    }

    /* renamed from: a */
    public static boolean m26507a(String str, boolean z, boolean z2) {
        if (m26453w(str)) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("LD_LIBRARY_PATH=/vendor/lib*:/system/lib* pm uninstall ");
        sb.append(z ? "-k " : "");
        sb.append(str);
        ShellUtils.C1684a a = ShellUtils.m26803a(sb.toString(), z2);
        if (a.f11015b != null && a.f11015b.toLowerCase().contains(FirebaseAnalytics.C4012b.f22892F)) {
            return true;
        }
        Log.e("AppUtils", "uninstallAppSilent successMsg: " + a.f11015b + ", errorMsg: " + a.f11016c);
        return false;
    }

    /* renamed from: e */
    public static boolean m26487e(@NonNull String str) {
        if (str != null) {
            try {
                return Utils.m27424a().getPackageManager().getApplicationInfo(str, 0) != null;
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
                return false;
            }
        } else {
            throw new NullPointerException("Argument 'packageName' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static boolean m26520a() {
        ShellUtils.C1684a a = ShellUtils.m26803a("echo root", true);
        if (a.f11014a == 0) {
            return true;
        }
        if (a.f11016c == null) {
            return false;
        }
        Log.d("AppUtils", "isAppRoot() called" + a.f11016c);
        return false;
    }

    /* renamed from: b */
    public static boolean m26503b() {
        return m26485f(Utils.m27424a().getPackageName());
    }

    /* renamed from: f */
    public static boolean m26485f(String str) {
        if (m26453w(str)) {
            return false;
        }
        try {
            ApplicationInfo applicationInfo = Utils.m27424a().getPackageManager().getApplicationInfo(str, 0);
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
    public static boolean m26497c() {
        return m26483g(Utils.m27424a().getPackageName());
    }

    /* renamed from: g */
    public static boolean m26483g(String str) {
        if (m26453w(str)) {
            return false;
        }
        try {
            ApplicationInfo applicationInfo = Utils.m27424a().getPackageManager().getApplicationInfo(str, 0);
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
    public static boolean m26492d() {
        return Utils.m27418e();
    }

    /* renamed from: h */
    public static boolean m26481h(@NonNull String str) {
        if (str != null) {
            return !m26453w(str) && str.equals(m26456u());
        }
        throw new NullPointerException("Argument 'packageName' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: i */
    public static void m26479i(String str) {
        if (!m26453w(str)) {
            Utils.m27424a().startActivity(m26493c(str, true));
        }
    }

    /* renamed from: c */
    public static void m26496c(Activity activity, String str, int i) {
        if (!m26453w(str)) {
            activity.startActivityForResult(m26451y(str), i);
        }
    }

    /* renamed from: e */
    public static void m26489e() {
        m26506a(false);
    }

    /* renamed from: a */
    public static void m26506a(boolean z) {
        Intent launchIntentForPackage = Utils.m27424a().getPackageManager().getLaunchIntentForPackage(Utils.m27424a().getPackageName());
        if (launchIntentForPackage != null) {
            launchIntentForPackage.addFlags(67108864);
            Utils.m27424a().startActivity(launchIntentForPackage);
            if (z) {
                Process.killProcess(Process.myPid());
                System.exit(0);
            }
        }
    }

    /* renamed from: f */
    public static void m26486f() {
        m26477j(Utils.m27424a().getPackageName());
    }

    /* renamed from: j */
    public static void m26477j(String str) {
        if (!m26453w(str)) {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + str));
            Utils.m27424a().startActivity(intent.addFlags(268435456));
        }
    }

    /* renamed from: g */
    public static void m26484g() {
        LinkedList<Activity> c = Utils.m27420c();
        for (int size = c.size() - 1; size >= 0; size--) {
            c.get(size).finish();
        }
        System.exit(0);
    }

    /* renamed from: h */
    public static Drawable m26482h() {
        return m26475k(Utils.m27424a().getPackageName());
    }

    /* renamed from: k */
    public static Drawable m26475k(String str) {
        if (m26453w(str)) {
            return null;
        }
        try {
            PackageManager packageManager = Utils.m27424a().getPackageManager();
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
    public static String m26480i() {
        return Utils.m27424a().getPackageName();
    }

    /* renamed from: j */
    public static String m26478j() {
        return m26473l(Utils.m27424a().getPackageName());
    }

    /* renamed from: l */
    public static String m26473l(String str) {
        if (m26453w(str)) {
            return "";
        }
        try {
            PackageManager packageManager = Utils.m27424a().getPackageManager();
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
    public static String m26476k() {
        return m26471m(Utils.m27424a().getPackageName());
    }

    /* renamed from: m */
    public static String m26471m(String str) {
        if (m26453w(str)) {
            return "";
        }
        try {
            PackageInfo packageInfo = Utils.m27424a().getPackageManager().getPackageInfo(str, 0);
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
    public static String m26474l() {
        return m26469n(Utils.m27424a().getPackageName());
    }

    /* renamed from: n */
    public static String m26469n(String str) {
        if (m26453w(str)) {
            return "";
        }
        try {
            PackageInfo packageInfo = Utils.m27424a().getPackageManager().getPackageInfo(str, 0);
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
    public static int m26472m() {
        return m26467o(Utils.m27424a().getPackageName());
    }

    /* renamed from: o */
    public static int m26467o(String str) {
        if (m26453w(str)) {
            return -1;
        }
        try {
            PackageInfo packageInfo = Utils.m27424a().getPackageManager().getPackageInfo(str, 0);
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
    public static Signature[] m26470n() {
        return m26465p(Utils.m27424a().getPackageName());
    }

    /* renamed from: p */
    public static Signature[] m26465p(String str) {
        if (m26453w(str)) {
            return null;
        }
        try {
            PackageInfo packageInfo = Utils.m27424a().getPackageManager().getPackageInfo(str, 64);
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
    public static String m26468o() {
        return m26463q(Utils.m27424a().getPackageName());
    }

    /* renamed from: q */
    public static String m26463q(String str) {
        return m26499b(str, "SHA1");
    }

    /* renamed from: p */
    public static String m26466p() {
        return m26461r(Utils.m27424a().getPackageName());
    }

    /* renamed from: r */
    public static String m26461r(String str) {
        return m26499b(str, "SHA256");
    }

    /* renamed from: q */
    public static String m26464q() {
        return m26459s(Utils.m27424a().getPackageName());
    }

    /* renamed from: s */
    public static String m26459s(String str) {
        return m26499b(str, "MD5");
    }

    /* renamed from: b */
    private static String m26499b(String str, String str2) {
        Signature[] p;
        return (!m26453w(str) && (p = m26465p(str)) != null && p.length > 0) ? m26505a(m26504a(p[0].toByteArray(), str2)).replaceAll("(?<=[0-9A-F]{2})[0-9A-F]{2}", ":$0") : "";
    }

    /* renamed from: r */
    public static C1710a m26462r() {
        return m26457t(Utils.m27424a().getPackageName());
    }

    /* renamed from: t */
    public static C1710a m26457t(String str) {
        try {
            PackageManager packageManager = Utils.m27424a().getPackageManager();
            return m26517a(packageManager, packageManager.getPackageInfo(str, 0));
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: s */
    public static List<C1710a> m26460s() {
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = Utils.m27424a().getPackageManager();
        for (PackageInfo packageInfo : packageManager.getInstalledPackages(0)) {
            C1710a a = m26517a(packageManager, packageInfo);
            if (a != null) {
                arrayList.add(a);
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public static C1710a m26495c(File file) {
        if (file == null || !file.isFile() || !file.exists()) {
            return null;
        }
        return m26455u(file.getAbsolutePath());
    }

    /* renamed from: u */
    public static C1710a m26455u(String str) {
        if (m26453w(str)) {
            return null;
        }
        PackageManager packageManager = Utils.m27424a().getPackageManager();
        PackageInfo packageArchiveInfo = packageManager.getPackageArchiveInfo(str, 0);
        ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
        applicationInfo.sourceDir = str;
        applicationInfo.publicSourceDir = str;
        return m26517a(packageManager, packageArchiveInfo);
    }

    /* renamed from: a */
    private static C1710a m26517a(PackageManager packageManager, PackageInfo packageInfo) {
        if (packageManager == null || packageInfo == null) {
            return null;
        }
        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        return new C1710a(packageInfo.packageName, applicationInfo.loadLabel(packageManager).toString(), applicationInfo.loadIcon(packageManager), applicationInfo.sourceDir, packageInfo.versionName, packageInfo.versionCode, (applicationInfo.flags & 1) != 0);
    }

    /* compiled from: AppUtils.java */
    /* renamed from: com.blankj.utilcode.util.d$a */
    /* loaded from: classes.dex */
    public static class C1710a {

        /* renamed from: a */
        private String f11083a;

        /* renamed from: b */
        private String f11084b;

        /* renamed from: c */
        private Drawable f11085c;

        /* renamed from: d */
        private String f11086d;

        /* renamed from: e */
        private String f11087e;

        /* renamed from: f */
        private int f11088f;

        /* renamed from: g */
        private boolean f11089g;

        /* renamed from: a */
        public Drawable m26450a() {
            return this.f11085c;
        }

        /* renamed from: a */
        public void m26448a(Drawable drawable) {
            this.f11085c = drawable;
        }

        /* renamed from: b */
        public boolean m26445b() {
            return this.f11089g;
        }

        /* renamed from: a */
        public void m26446a(boolean z) {
            this.f11089g = z;
        }

        /* renamed from: c */
        public String m26443c() {
            return this.f11083a;
        }

        /* renamed from: a */
        public void m26447a(String str) {
            this.f11083a = str;
        }

        /* renamed from: d */
        public String m26441d() {
            return this.f11084b;
        }

        /* renamed from: b */
        public void m26444b(String str) {
            this.f11084b = str;
        }

        /* renamed from: e */
        public String m26439e() {
            return this.f11086d;
        }

        /* renamed from: c */
        public void m26442c(String str) {
            this.f11086d = str;
        }

        /* renamed from: f */
        public int m26438f() {
            return this.f11088f;
        }

        /* renamed from: a */
        public void m26449a(int i) {
            this.f11088f = i;
        }

        /* renamed from: g */
        public String m26437g() {
            return this.f11087e;
        }

        /* renamed from: d */
        public void m26440d(String str) {
            this.f11087e = str;
        }

        public C1710a(String str, String str2, Drawable drawable, String str3, String str4, int i, boolean z) {
            m26444b(str2);
            m26448a(drawable);
            m26447a(str);
            m26442c(str3);
            m26440d(str4);
            m26449a(i);
            m26446a(z);
        }

        public String toString() {
            return "{\n  pkg name: " + m26443c() + "\n  app icon: " + m26450a() + "\n  app name: " + m26441d() + "\n  app path: " + m26439e() + "\n  app v name: " + m26437g() + "\n  app v code: " + m26438f() + "\n  is system: " + m26445b() + C1493g.f10008d;
        }
    }

    /* renamed from: d */
    private static boolean m26491d(File file) {
        return file != null && file.exists();
    }

    /* renamed from: v */
    private static File m26454v(String str) {
        if (m26453w(str)) {
            return null;
        }
        return new File(str);
    }

    /* renamed from: w */
    private static boolean m26453w(String str) {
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

    /* renamed from: t */
    private static boolean m26458t() {
        String[] strArr;
        for (String str : new String[]{"/system/bin/", "/system/xbin/", "/sbin/", "/system/sd/xbin/", "/system/bin/failsafe/", "/data/local/xbin/", "/data/local/bin/", "/data/local/", "/system/sbin/", "/usr/bin/", "/vendor/bin/"}) {
            if (new File(str + "su").exists()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private static byte[] m26504a(byte[] bArr, String str) {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        try {
            MessageDigest instance = MessageDigest.getInstance(str);
            instance.update(bArr);
            return instance.digest();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    private static String m26505a(byte[] bArr) {
        int length;
        if (bArr == null || (length = bArr.length) <= 0) {
            return "";
        }
        char[] cArr = new char[length << 1];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i + 1;
            char[] cArr2 = f11082a;
            cArr[i] = cArr2[(bArr[i2] >> 4) & 15];
            i = i3 + 1;
            cArr[i3] = cArr2[bArr[i2] & 15];
        }
        return new String(cArr);
    }

    /* renamed from: e */
    private static Intent m26488e(File file) {
        return m26513a(file, false);
    }

    /* renamed from: a */
    private static Intent m26513a(File file, boolean z) {
        Uri uri;
        Intent intent = new Intent("android.intent.action.VIEW");
        if (Build.VERSION.SDK_INT < 24) {
            uri = Uri.fromFile(file);
        } else {
            uri = FileProvider.m35956a(Utils.m27424a(), Utils.m27424a().getPackageName() + ".utilcode.provider", file);
            intent.setFlags(1);
        }
        Utils.m27424a().grantUriPermission(Utils.m27424a().getPackageName(), uri, 1);
        intent.setDataAndType(uri, "application/vnd.android.package-archive");
        return z ? intent.addFlags(268435456) : intent;
    }

    /* renamed from: x */
    private static Intent m26452x(String str) {
        return m26498b(str, false);
    }

    /* renamed from: b */
    private static Intent m26498b(String str, boolean z) {
        Intent intent = new Intent("android.intent.action.DELETE");
        intent.setData(Uri.parse("package:" + str));
        return z ? intent.addFlags(268435456) : intent;
    }

    /* renamed from: y */
    private static Intent m26451y(String str) {
        return m26493c(str, false);
    }

    /* renamed from: c */
    private static Intent m26493c(String str, boolean z) {
        Intent launchIntentForPackage = Utils.m27424a().getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return null;
        }
        return z ? launchIntentForPackage.addFlags(268435456) : launchIntentForPackage;
    }

    /* renamed from: u */
    private static String m26456u() {
        List<UsageStats> list;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) Utils.m27424a().getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses != null && runningAppProcesses.size() > 0) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.importance == 100) {
                    return runningAppProcessInfo.processName;
                }
            }
        }
        if (Build.VERSION.SDK_INT <= 21) {
            return "";
        }
        PackageManager packageManager = Utils.m27424a().getPackageManager();
        Intent intent = new Intent("android.settings.USAGE_ACCESS_SETTINGS");
        List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
        Log.i("ProcessUtils", queryIntentActivities.toString());
        if (queryIntentActivities.size() <= 0) {
            Log.i("ProcessUtils", "getForegroundProcessName: noun of access to usage information.");
            return "";
        }
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(Utils.m27424a().getPackageName(), 0);
            AppOpsManager appOpsManager = (AppOpsManager) Utils.m27424a().getSystemService("appops");
            if (appOpsManager.checkOpNoThrow("android:get_usage_stats", applicationInfo.uid, applicationInfo.packageName) != 0) {
                intent.addFlags(268435456);
                Utils.m27424a().startActivity(intent);
            }
            if (appOpsManager.checkOpNoThrow("android:get_usage_stats", applicationInfo.uid, applicationInfo.packageName) != 0) {
                Log.i("ProcessUtils", "getForegroundProcessName: refuse to device usage stats.");
                return "";
            }
            UsageStatsManager usageStatsManager = (UsageStatsManager) Utils.m27424a().getSystemService("usagestats");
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
            return "";
        }
    }
}
