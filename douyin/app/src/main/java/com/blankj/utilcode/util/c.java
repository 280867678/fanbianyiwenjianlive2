package com.blankj.utilcode.util;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.blankj.utilcode.util.g1;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* compiled from: AppUtils.java */
/* loaded from: classes.dex */
public final class c {

    /* compiled from: AppUtils.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private String f3543a;

        /* renamed from: b  reason: collision with root package name */
        private String f3544b;

        /* renamed from: c  reason: collision with root package name */
        private Drawable f3545c;

        /* renamed from: d  reason: collision with root package name */
        private String f3546d;
        private String e;
        private int f;
        private boolean g;

        public a(String str, String str2, Drawable drawable, String str3, String str4, int i, boolean z) {
            a(str2);
            a(drawable);
            b(str);
            c(str3);
            d(str4);
            a(i);
            a(z);
        }

        public Drawable a() {
            return this.f3545c;
        }

        public void b(String str) {
            this.f3543a = str;
        }

        public String c() {
            return this.f3543a;
        }

        public String d() {
            return this.f3546d;
        }

        public int e() {
            return this.f;
        }

        public String f() {
            return this.e;
        }

        public boolean g() {
            return this.g;
        }

        @NonNull
        public String toString() {
            String str = "{\n    pkg name: " + c() + "\n    app icon: " + a() + "\n    app name: " + b() + "\n    app path: " + d() + "\n    app v name: " + f() + "\n    app v code: " + e() + "\n    is system: " + g() + "\n}";
            if (str != null) {
                return str;
            }
            throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.AppUtils.AppInfo.toString() marked by @androidx.annotation.NonNull");
        }

        public void a(Drawable drawable) {
            this.f3545c = drawable;
        }

        public String b() {
            return this.f3544b;
        }

        public void c(String str) {
            this.f3546d = str;
        }

        public void d(String str) {
            this.e = str;
        }

        public void a(boolean z) {
            this.g = z;
        }

        public void a(String str) {
            this.f3544b = str;
        }

        public void a(int i) {
            this.f = i;
        }
    }

    private c() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static void a(@NonNull g1.d dVar) {
        if (dVar != null) {
            i1.a(dVar);
            return;
        }
        throw new NullPointerException("Argument 'listener' of type Utils.OnAppStatusChangedListener (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static void b(@NonNull g1.d dVar) {
        if (dVar != null) {
            i1.b(dVar);
            return;
        }
        throw new NullPointerException("Argument 'listener' of type Utils.OnAppStatusChangedListener (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static void c(File file) {
        Intent f = i1.f(file);
        if (f != null) {
            g1.a().startActivity(f);
        }
    }

    @Nullable
    public static a d() {
        return d(g1.a().getPackageName());
    }

    @NonNull
    public static String e() {
        String e = e(g1.a().getPackageName());
        if (e != null) {
            return e;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.AppUtils.getAppName() marked by @androidx.annotation.NonNull");
    }

    @NonNull
    public static String f() {
        String packageName = g1.a().getPackageName();
        if (packageName != null) {
            return packageName;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.AppUtils.getAppPackageName() marked by @androidx.annotation.NonNull");
    }

    @NonNull
    public static String g() {
        String f = f(g1.a().getPackageName());
        if (f != null) {
            return f;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.AppUtils.getAppPath() marked by @androidx.annotation.NonNull");
    }

    @Nullable
    public static Signature[] h() {
        return g(g1.a().getPackageName());
    }

    @NonNull
    public static List<String> i(String str) {
        List<String> a2 = a(str, "SHA1");
        if (a2 != null) {
            return a2;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.AppUtils.getAppSignaturesSHA1() marked by @androidx.annotation.NonNull");
    }

    @NonNull
    public static List<String> j() {
        List<String> i = i(g1.a().getPackageName());
        if (i != null) {
            return i;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.AppUtils.getAppSignaturesSHA1() marked by @androidx.annotation.NonNull");
    }

    @NonNull
    public static List<String> k() {
        List<String> j = j(g1.a().getPackageName());
        if (j != null) {
            return j;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.AppUtils.getAppSignaturesSHA256() marked by @androidx.annotation.NonNull");
    }

    public static int l(String str) {
        if (i1.n(str)) {
            return -1;
        }
        try {
            PackageInfo packageInfo = g1.a().getPackageManager().getPackageInfo(str, 0);
            if (packageInfo == null) {
                return -1;
            }
            return packageInfo.versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return -1;
        }
    }

    @NonNull
    public static String m(String str) {
        if (i1.n(str)) {
            return "";
        }
        try {
            PackageInfo packageInfo = g1.a().getPackageManager().getPackageInfo(str, 0);
            String str2 = packageInfo == null ? "" : packageInfo.versionName;
            if (str2 != null) {
                return str2;
            }
            throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.AppUtils.getAppVersionName() marked by @androidx.annotation.NonNull");
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static void n(String str) {
        c(i1.d(str));
    }

    public static boolean o(String str) {
        if (i1.n(str)) {
            return false;
        }
        try {
            return (g1.a().getPackageManager().getApplicationInfo(str, 0).flags & 2) != 0;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean p() {
        return o(g1.a().getPackageName());
    }

    public static boolean q(String str) {
        if (i1.n(str)) {
            return false;
        }
        try {
            return g1.a().getPackageManager().getApplicationInfo(str, 0).enabled;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public static boolean r() {
        return i1.a("echo root", true).f3652a == 0;
    }

    public static boolean s() {
        return s(g1.a().getPackageName());
    }

    public static void t(String str) {
        if (!i1.n(str)) {
            Intent g = i1.g(str);
            if (g == null) {
                Log.e("AppUtils", "Didn't exist launcher activity.");
            } else {
                g1.a().startActivity(g);
            }
        }
    }

    public static void u() {
        a(false);
    }

    public static void v(String str) {
        if (!i1.n(str)) {
            g1.a().startActivity(i1.i(str));
        }
    }

    @Nullable
    public static a d(String str) {
        try {
            PackageManager packageManager = g1.a().getPackageManager();
            if (packageManager == null) {
                return null;
            }
            return a(packageManager, packageManager.getPackageInfo(str, 0));
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    @NonNull
    public static String e(String str) {
        if (i1.n(str)) {
            return "";
        }
        try {
            PackageManager packageManager = g1.a().getPackageManager();
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
            String charSequence = packageInfo == null ? "" : packageInfo.applicationInfo.loadLabel(packageManager).toString();
            if (charSequence != null) {
                return charSequence;
            }
            throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.AppUtils.getAppName() marked by @androidx.annotation.NonNull");
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }

    @NonNull
    public static String f(String str) {
        if (i1.n(str)) {
            return "";
        }
        try {
            PackageInfo packageInfo = g1.a().getPackageManager().getPackageInfo(str, 0);
            String str2 = packageInfo == null ? "" : packageInfo.applicationInfo.sourceDir;
            if (str2 != null) {
                return str2;
            }
            throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.AppUtils.getAppPath() marked by @androidx.annotation.NonNull");
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }

    @Nullable
    public static Signature[] g(String str) {
        if (i1.n(str)) {
            return null;
        }
        try {
            PackageManager packageManager = g1.a().getPackageManager();
            if (Build.VERSION.SDK_INT >= 28) {
                PackageInfo packageInfo = packageManager.getPackageInfo(str, 134217728);
                if (packageInfo == null) {
                    return null;
                }
                SigningInfo signingInfo = packageInfo.signingInfo;
                if (signingInfo.hasMultipleSigners()) {
                    return signingInfo.getApkContentsSigners();
                }
                return signingInfo.getSigningCertificateHistory();
            }
            PackageInfo packageInfo2 = packageManager.getPackageInfo(str, 64);
            if (packageInfo2 == null) {
                return null;
            }
            return packageInfo2.signatures;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    @NonNull
    public static List<String> h(String str) {
        List<String> a2 = a(str, "MD5");
        if (a2 != null) {
            return a2;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.AppUtils.getAppSignaturesMD5() marked by @androidx.annotation.NonNull");
    }

    @NonNull
    public static List<String> i() {
        List<String> h = h(g1.a().getPackageName());
        if (h != null) {
            return h;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.AppUtils.getAppSignaturesMD5() marked by @androidx.annotation.NonNull");
    }

    @NonNull
    public static List<String> j(String str) {
        List<String> a2 = a(str, "SHA256");
        if (a2 != null) {
            return a2;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.AppUtils.getAppSignaturesSHA256() marked by @androidx.annotation.NonNull");
    }

    public static int k(String str) {
        try {
            return g1.a().getPackageManager().getApplicationInfo(str, 0).uid;
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    @NonNull
    public static String n() {
        String m = m(g1.a().getPackageName());
        if (m != null) {
            return m;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.AppUtils.getAppVersionName() marked by @androidx.annotation.NonNull");
    }

    public static boolean p(@NonNull String str) {
        if (str != null) {
            return !i1.n(str) && str.equals(i1.f());
        }
        throw new NullPointerException("Argument 'pkgName' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static boolean s(String str) {
        if (i1.n(str)) {
            return false;
        }
        try {
            return (g1.a().getPackageManager().getApplicationInfo(str, 0).flags & 1) != 0;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static void u(String str) {
        if (!i1.n(str)) {
            Intent b2 = i1.b(str, true);
            if (i1.a(b2)) {
                g1.a().startActivity(b2);
            }
        }
    }

    public static void a(Uri uri) {
        Intent a2 = i1.a(uri);
        if (a2 != null) {
            g1.a().startActivity(a2);
        }
    }

    @Nullable
    public static Drawable b() {
        return b(g1.a().getPackageName());
    }

    public static int c() {
        return c(g1.a().getPackageName());
    }

    public static boolean r(String str) {
        ActivityManager activityManager;
        if (!i1.n(str) && (activityManager = (ActivityManager) g1.a().getSystemService("activity")) != null) {
            List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(Integer.MAX_VALUE);
            if (runningTasks != null && runningTasks.size() > 0) {
                for (ActivityManager.RunningTaskInfo runningTaskInfo : runningTasks) {
                    ComponentName componentName = runningTaskInfo.baseActivity;
                    if (componentName != null && str.equals(componentName.getPackageName())) {
                        return true;
                    }
                }
            }
            List<ActivityManager.RunningServiceInfo> runningServices = activityManager.getRunningServices(Integer.MAX_VALUE);
            if (runningServices != null && runningServices.size() > 0) {
                for (ActivityManager.RunningServiceInfo runningServiceInfo : runningServices) {
                    if (str.equals(runningServiceInfo.service.getPackageName())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Nullable
    public static Drawable b(String str) {
        if (i1.n(str)) {
            return null;
        }
        try {
            PackageManager packageManager = g1.a().getPackageManager();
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

    public static int c(String str) {
        if (i1.n(str)) {
            return 0;
        }
        try {
            PackageInfo packageInfo = g1.a().getPackageManager().getPackageInfo(str, 0);
            if (packageInfo == null) {
                return 0;
            }
            return packageInfo.applicationInfo.icon;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static boolean q() {
        return i1.m();
    }

    public static void a(boolean z) {
        Intent g = i1.g(g1.a().getPackageName());
        if (g == null) {
            Log.e("AppUtils", "Didn't exist launcher activity.");
            return;
        }
        g.addFlags(335577088);
        g1.a().startActivity(g);
        if (z) {
            Process.killProcess(Process.myPid());
            System.exit(0);
        }
    }

    public static void t() {
        u(g1.a().getPackageName());
    }

    public static int l() {
        return k(g1.a().getPackageName());
    }

    public static int m() {
        return l(g1.a().getPackageName());
    }

    @NonNull
    public static List<a> o() {
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = g1.a().getPackageManager();
        if (packageManager == null) {
            return arrayList;
        }
        for (PackageInfo packageInfo : packageManager.getInstalledPackages(0)) {
            a a2 = a(packageManager, packageInfo);
            if (a2 != null) {
                arrayList.add(a2);
            }
        }
        return arrayList;
    }

    @Nullable
    public static Signature[] b(File file) {
        if (file == null) {
            return null;
        }
        PackageManager packageManager = g1.a().getPackageManager();
        if (Build.VERSION.SDK_INT >= 28) {
            PackageInfo packageArchiveInfo = packageManager.getPackageArchiveInfo(file.getAbsolutePath(), 134217728);
            if (packageArchiveInfo == null) {
                return null;
            }
            SigningInfo signingInfo = packageArchiveInfo.signingInfo;
            if (signingInfo.hasMultipleSigners()) {
                return signingInfo.getApkContentsSigners();
            }
            return signingInfo.getSigningCertificateHistory();
        }
        PackageInfo packageArchiveInfo2 = packageManager.getPackageArchiveInfo(file.getAbsolutePath(), 64);
        if (packageArchiveInfo2 == null) {
            return null;
        }
        return packageArchiveInfo2.signatures;
    }

    public static void a(Activity activity, int i) {
        a(activity, i, g1.a().getPackageName());
    }

    public static void a(Activity activity, int i, String str) {
        if (activity != null && !i1.n(str)) {
            Intent b2 = i1.b(str, false);
            if (i1.a(b2)) {
                activity.startActivityForResult(b2, i);
            }
        }
    }

    public static void a() {
        i1.a();
        System.exit(0);
    }

    private static List<String> a(String str, String str2) {
        Signature[] g;
        ArrayList arrayList = new ArrayList();
        if (!i1.n(str) && (g = g(str)) != null && g.length > 0) {
            for (Signature signature : g) {
                arrayList.add(i1.e(i1.a(signature.toByteArray(), str2)).replaceAll("(?<=[0-9A-F]{2})[0-9A-F]{2}", ":$0"));
            }
        }
        return arrayList;
    }

    @Nullable
    public static a a(File file) {
        if (file == null || !file.isFile() || !file.exists()) {
            return null;
        }
        return a(file.getAbsolutePath());
    }

    @Nullable
    public static a a(String str) {
        PackageManager packageManager;
        PackageInfo packageArchiveInfo;
        if (i1.n(str) || (packageManager = g1.a().getPackageManager()) == null || (packageArchiveInfo = packageManager.getPackageArchiveInfo(str, 0)) == null) {
            return null;
        }
        ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
        applicationInfo.sourceDir = str;
        applicationInfo.publicSourceDir = str;
        return a(packageManager, packageArchiveInfo);
    }

    private static a a(PackageManager packageManager, PackageInfo packageInfo) {
        if (packageInfo == null) {
            return null;
        }
        String str = packageInfo.versionName;
        int i = packageInfo.versionCode;
        String str2 = packageInfo.packageName;
        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        if (applicationInfo == null) {
            return new a(str2, "", null, "", str, i, false);
        }
        return new a(str2, applicationInfo.loadLabel(packageManager).toString(), applicationInfo.loadIcon(packageManager), applicationInfo.sourceDir, str, i, (applicationInfo.flags & 1) != 0);
    }
}
