package com.blankj.utilcode.util;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Process;
import android.util.Log;
import androidx.annotation.NonNull;
import com.blankj.utilcode.util.C1973bg;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.blankj.utilcode.util.c */
/* loaded from: classes.dex */
public final class AppUtils {
    private AppUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static void m29812a(@NonNull C1973bg.AbstractC1977d dVar) {
        if (dVar != null) {
            UtilsBridge.m29936a(dVar);
            return;
        }
        throw new NullPointerException("Argument 'listener' of type Utils.OnAppStatusChangedListener (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static void m29806b(@NonNull C1973bg.AbstractC1977d dVar) {
        if (dVar != null) {
            UtilsBridge.m29902b(dVar);
            return;
        }
        throw new NullPointerException("Argument 'listener' of type Utils.OnAppStatusChangedListener (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m29810a(String str) {
        m29811a(UtilsBridge.m29878f(str));
    }

    /* renamed from: a */
    public static void m29811a(File file) {
        Intent h = UtilsBridge.m29871h(file);
        if (h != null) {
            C1973bg.m29992a().startActivity(h);
        }
    }

    /* renamed from: a */
    public static void m29813a(Uri uri) {
        Intent a = UtilsBridge.m29939a(uri);
        if (a != null) {
            C1973bg.m29992a().startActivity(a);
        }
    }

    /* renamed from: b */
    public static void m29804b(String str) {
        if (!UtilsBridge.m29853o(str)) {
            C1973bg.m29992a().startActivity(UtilsBridge.m29863j(str));
        }
    }

    /* renamed from: c */
    public static boolean m29802c(String str) {
        if (UtilsBridge.m29853o(str)) {
            return false;
        }
        try {
            return C1973bg.m29992a().getPackageManager().getApplicationInfo(str, 0).enabled;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m29817a() {
        return UtilsBridge.m29898b("echo root", true).f12700a == 0;
    }

    /* renamed from: b */
    public static boolean m29807b() {
        return m29800d(C1973bg.m29992a().getPackageName());
    }

    /* renamed from: d */
    public static boolean m29800d(String str) {
        ApplicationInfo applicationInfo;
        return (UtilsBridge.m29853o(str) || (applicationInfo = C1973bg.m29992a().getApplicationInfo()) == null || (applicationInfo.flags & 2) == 0) ? false : true;
    }

    /* renamed from: c */
    public static boolean m29803c() {
        return m29798e(C1973bg.m29992a().getPackageName());
    }

    /* renamed from: e */
    public static boolean m29798e(String str) {
        if (UtilsBridge.m29853o(str)) {
            return false;
        }
        try {
            ApplicationInfo applicationInfo = C1973bg.m29992a().getPackageManager().getApplicationInfo(str, 0);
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
    public static boolean m29801d() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ActivityManager activityManager = (ActivityManager) C1973bg.m29992a().getSystemService("activity");
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null || runningAppProcesses.size() == 0) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.importance == 100 && runningAppProcessInfo.processName.equals(C1973bg.m29992a().getPackageName())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public static boolean m29796f(@NonNull String str) {
        if (str != null) {
            return !UtilsBridge.m29853o(str) && str.equals(UtilsBridge.m29851q());
        }
        throw new NullPointerException("Argument 'pkgName' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: g */
    public static boolean m29794g(String str) {
        if (UtilsBridge.m29853o(str)) {
            return false;
        }
        int i = C1973bg.m29992a().getApplicationInfo().uid;
        ActivityManager activityManager = (ActivityManager) C1973bg.m29992a().getSystemService("activity");
        if (activityManager != null) {
            List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(Integer.MAX_VALUE);
            if (runningTasks != null && runningTasks.size() > 0) {
                for (ActivityManager.RunningTaskInfo runningTaskInfo : runningTasks) {
                    if (runningTaskInfo.baseActivity != null && str.equals(runningTaskInfo.baseActivity.getPackageName())) {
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
    }

    /* renamed from: h */
    public static void m29792h(String str) {
        if (!UtilsBridge.m29853o(str)) {
            Intent i = UtilsBridge.m29866i(str);
            if (i == null) {
                Log.e("AppUtils", "Didn't exist launcher activity.");
            } else {
                C1973bg.m29992a().startActivity(i);
            }
        }
    }

    /* renamed from: e */
    public static void m29799e() {
        m29808a(false);
    }

    /* renamed from: a */
    public static void m29808a(boolean z) {
        Intent i = UtilsBridge.m29866i(C1973bg.m29992a().getPackageName());
        if (i == null) {
            Log.e("AppUtils", "Didn't exist launcher activity.");
            return;
        }
        i.addFlags(335577088);
        C1973bg.m29992a().startActivity(i);
        if (z) {
            Process.killProcess(Process.myPid());
            System.exit(0);
        }
    }

    /* renamed from: f */
    public static void m29797f() {
        m29790i(C1973bg.m29992a().getPackageName());
    }

    /* renamed from: i */
    public static void m29790i(String str) {
        if (!UtilsBridge.m29853o(str)) {
            Intent a = UtilsBridge.m29919a(str, true);
            if (UtilsBridge.m29944a(a)) {
                C1973bg.m29992a().startActivity(a);
            }
        }
    }

    /* renamed from: a */
    public static void m29816a(Activity activity, int i) {
        m29815a(activity, i, C1973bg.m29992a().getPackageName());
    }

    /* renamed from: a */
    public static void m29815a(Activity activity, int i, String str) {
        if (activity != null && !UtilsBridge.m29853o(str)) {
            Intent a = UtilsBridge.m29919a(str, false);
            if (UtilsBridge.m29944a(a)) {
                activity.startActivityForResult(a, i);
            }
        }
    }

    /* renamed from: g */
    public static void m29795g() {
        UtilsBridge.m29876g();
        System.exit(0);
    }

    /* renamed from: h */
    public static Drawable m29793h() {
        return m29788j(C1973bg.m29992a().getPackageName());
    }

    /* renamed from: j */
    public static Drawable m29788j(String str) {
        if (UtilsBridge.m29853o(str)) {
            return null;
        }
        try {
            PackageManager packageManager = C1973bg.m29992a().getPackageManager();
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
    public static int m29791i() {
        return m29786k(C1973bg.m29992a().getPackageName());
    }

    /* renamed from: k */
    public static int m29786k(String str) {
        if (UtilsBridge.m29853o(str)) {
            return 0;
        }
        try {
            PackageInfo packageInfo = C1973bg.m29992a().getPackageManager().getPackageInfo(str, 0);
            if (packageInfo == null) {
                return 0;
            }
            return packageInfo.applicationInfo.icon;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return 0;
        }
    }

    /* renamed from: j */
    public static String m29789j() {
        return C1973bg.m29992a().getPackageName();
    }

    /* renamed from: k */
    public static String m29787k() {
        return m29784l(C1973bg.m29992a().getPackageName());
    }

    /* renamed from: l */
    public static String m29784l(String str) {
        if (UtilsBridge.m29853o(str)) {
            return "";
        }
        try {
            PackageManager packageManager = C1973bg.m29992a().getPackageManager();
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

    /* renamed from: l */
    public static String m29785l() {
        return m29782m(C1973bg.m29992a().getPackageName());
    }

    /* renamed from: m */
    public static String m29782m(String str) {
        if (UtilsBridge.m29853o(str)) {
            return "";
        }
        try {
            PackageInfo packageInfo = C1973bg.m29992a().getPackageManager().getPackageInfo(str, 0);
            if (packageInfo == null) {
                return null;
            }
            return packageInfo.applicationInfo.sourceDir;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: m */
    public static String m29783m() {
        return m29780n(C1973bg.m29992a().getPackageName());
    }

    /* renamed from: n */
    public static String m29780n(String str) {
        if (UtilsBridge.m29853o(str)) {
            return "";
        }
        try {
            PackageInfo packageInfo = C1973bg.m29992a().getPackageManager().getPackageInfo(str, 0);
            if (packageInfo == null) {
                return null;
            }
            return packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: n */
    public static int m29781n() {
        return m29778o(C1973bg.m29992a().getPackageName());
    }

    /* renamed from: o */
    public static int m29778o(String str) {
        if (UtilsBridge.m29853o(str)) {
            return -1;
        }
        try {
            PackageInfo packageInfo = C1973bg.m29992a().getPackageManager().getPackageInfo(str, 0);
            if (packageInfo == null) {
                return -1;
            }
            return packageInfo.versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return -1;
        }
    }

    /* renamed from: o */
    public static Signature[] m29779o() {
        return m29776p(C1973bg.m29992a().getPackageName());
    }

    /* renamed from: p */
    public static Signature[] m29776p(String str) {
        if (UtilsBridge.m29853o(str)) {
            return null;
        }
        try {
            PackageInfo packageInfo = C1973bg.m29992a().getPackageManager().getPackageInfo(str, 64);
            if (packageInfo == null) {
                return null;
            }
            return packageInfo.signatures;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: p */
    public static String m29777p() {
        return m29774q(C1973bg.m29992a().getPackageName());
    }

    /* renamed from: q */
    public static String m29774q(String str) {
        return m29809a(str, "SHA1");
    }

    /* renamed from: q */
    public static String m29775q() {
        return m29772r(C1973bg.m29992a().getPackageName());
    }

    /* renamed from: r */
    public static String m29772r(String str) {
        return m29809a(str, "SHA256");
    }

    /* renamed from: r */
    public static String m29773r() {
        return m29770s(C1973bg.m29992a().getPackageName());
    }

    /* renamed from: s */
    public static String m29770s(String str) {
        return m29809a(str, "MD5");
    }

    /* renamed from: s */
    public static int m29771s() {
        return m29768t(C1973bg.m29992a().getPackageName());
    }

    /* renamed from: t */
    public static int m29768t(String str) {
        try {
            return C1973bg.m29992a().getPackageManager().getApplicationInfo(str, 0).uid;
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    /* renamed from: a */
    private static String m29809a(String str, String str2) {
        Signature[] p;
        return (!UtilsBridge.m29853o(str) && (p = m29776p(str)) != null && p.length > 0) ? UtilsBridge.m29915a(UtilsBridge.m29913a(p[0].toByteArray(), str2)).replaceAll("(?<=[0-9A-F]{2})[0-9A-F]{2}", ":$0") : "";
    }

    /* renamed from: t */
    public static C1985a m29769t() {
        return m29766u(C1973bg.m29992a().getPackageName());
    }

    /* renamed from: u */
    public static C1985a m29766u(String str) {
        try {
            PackageManager packageManager = C1973bg.m29992a().getPackageManager();
            if (packageManager == null) {
                return null;
            }
            return m29814a(packageManager, packageManager.getPackageInfo(str, 0));
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: u */
    public static List<C1985a> m29767u() {
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = C1973bg.m29992a().getPackageManager();
        if (packageManager == null) {
            return arrayList;
        }
        for (PackageInfo packageInfo : packageManager.getInstalledPackages(0)) {
            C1985a a = m29814a(packageManager, packageInfo);
            if (a != null) {
                arrayList.add(a);
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public static C1985a m29805b(File file) {
        if (file == null || !file.isFile() || !file.exists()) {
            return null;
        }
        return m29765v(file.getAbsolutePath());
    }

    /* renamed from: v */
    public static C1985a m29765v(String str) {
        PackageManager packageManager;
        PackageInfo packageArchiveInfo;
        if (UtilsBridge.m29853o(str) || (packageManager = C1973bg.m29992a().getPackageManager()) == null || (packageArchiveInfo = packageManager.getPackageArchiveInfo(str, 0)) == null) {
            return null;
        }
        ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
        applicationInfo.sourceDir = str;
        applicationInfo.publicSourceDir = str;
        return m29814a(packageManager, packageArchiveInfo);
    }

    /* renamed from: a */
    private static C1985a m29814a(PackageManager packageManager, PackageInfo packageInfo) {
        if (packageInfo == null) {
            return null;
        }
        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        return new C1985a(packageInfo.packageName, applicationInfo.loadLabel(packageManager).toString(), applicationInfo.loadIcon(packageManager), applicationInfo.sourceDir, packageInfo.versionName, packageInfo.versionCode, (applicationInfo.flags & 1) != 0);
    }

    /* compiled from: AppUtils.java */
    /* renamed from: com.blankj.utilcode.util.c$a */
    /* loaded from: classes.dex */
    public static class C1985a {

        /* renamed from: a */
        private String f12808a;

        /* renamed from: b */
        private String f12809b;

        /* renamed from: c */
        private Drawable f12810c;

        /* renamed from: d */
        private String f12811d;

        /* renamed from: e */
        private String f12812e;

        /* renamed from: f */
        private int f12813f;

        /* renamed from: g */
        private boolean f12814g;

        /* renamed from: a */
        public Drawable m29764a() {
            return this.f12810c;
        }

        /* renamed from: a */
        public void m29762a(Drawable drawable) {
            this.f12810c = drawable;
        }

        /* renamed from: b */
        public boolean m29759b() {
            return this.f12814g;
        }

        /* renamed from: a */
        public void m29760a(boolean z) {
            this.f12814g = z;
        }

        /* renamed from: c */
        public String m29757c() {
            return this.f12808a;
        }

        /* renamed from: a */
        public void m29761a(String str) {
            this.f12808a = str;
        }

        /* renamed from: d */
        public String m29755d() {
            return this.f12809b;
        }

        /* renamed from: b */
        public void m29758b(String str) {
            this.f12809b = str;
        }

        /* renamed from: e */
        public String m29753e() {
            return this.f12811d;
        }

        /* renamed from: c */
        public void m29756c(String str) {
            this.f12811d = str;
        }

        /* renamed from: f */
        public int m29752f() {
            return this.f12813f;
        }

        /* renamed from: a */
        public void m29763a(int i) {
            this.f12813f = i;
        }

        /* renamed from: g */
        public String m29751g() {
            return this.f12812e;
        }

        /* renamed from: d */
        public void m29754d(String str) {
            this.f12812e = str;
        }

        public C1985a(String str, String str2, Drawable drawable, String str3, String str4, int i, boolean z) {
            m29758b(str2);
            m29762a(drawable);
            m29761a(str);
            m29756c(str3);
            m29754d(str4);
            m29763a(i);
            m29760a(z);
        }

        public String toString() {
            return "{\n    pkg name: " + m29757c() + "\n    app icon: " + m29764a() + "\n    app name: " + m29755d() + "\n    app path: " + m29753e() + "\n    app v name: " + m29751g() + "\n    app v code: " + m29752f() + "\n    is system: " + m29759b() + "\n}";
        }
    }
}
