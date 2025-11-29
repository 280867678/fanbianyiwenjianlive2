package com.tencent.qmsp.sdk.a;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.text.TextUtils;
import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
import com.tencent.qmsp.sdk.f.e;
import e.u.d.a.a.a;
import java.io.File;
import java.security.MessageDigest;

/* loaded from: classes2.dex */
public class c {
    public static int a() {
        Context context;
        Context context2;
        Context context3;
        try {
            context = a.getContext();
            PackageManager packageManager = context.getPackageManager();
            context2 = a.getContext();
            String str = packageManager.getPackageInfo(context2.getPackageName(), 0).packageName;
            context3 = a.getContext();
            ApplicationInfo applicationInfo = context3.getApplicationInfo();
            if (applicationInfo.packageName.equals(str)) {
                return Integer.valueOf((int) new File(applicationInfo.publicSourceDir).length()).intValue();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return 0;
    }

    public static String a(int i2) {
        return String.format("%d.%d.%d", Integer.valueOf(i2 >> 24), Integer.valueOf((16711680 & i2) >> 16), Integer.valueOf((i2 & 65280) >> 8));
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return e.a(MessageDigest.getInstance(LitePalSupport.MD5).digest(str.getBytes()));
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static String b() {
        Context context;
        try {
            context = a.getContext();
            String packageName = context.getPackageName();
            if (!TextUtils.isEmpty(packageName)) {
                return packageName;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String c() {
        Context context;
        PackageInfo packageInfo;
        Context context2;
        context = a.getContext();
        PackageManager packageManager = context.getPackageManager();
        try {
            context2 = a.getContext();
            packageInfo = packageManager.getPackageInfo(context2.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            packageInfo = null;
        }
        return packageInfo.versionName;
    }

    public static String d() {
        return a(512);
    }

    public static String e() {
        Context context;
        PackageInfo packageInfo;
        Context context2;
        context = a.getContext();
        PackageManager packageManager = context.getPackageManager();
        try {
            context2 = a.getContext();
            packageInfo = packageManager.getPackageInfo(context2.getPackageName(), 64);
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            packageInfo = null;
        }
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr.length <= 0) {
            return "";
        }
        try {
            return e.a(MessageDigest.getInstance(LitePalSupport.MD5).digest(signatureArr[0].toByteArray()));
        } catch (Exception e3) {
            e3.printStackTrace();
            return "";
        }
    }

    public static int f() {
        String[] split;
        int parseInt;
        String str;
        try {
            split = c().split("\\.");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (split.length == 2) {
            parseInt = (Integer.parseInt(split[0]) << 16) | 0;
            str = split[1];
        } else {
            if (split.length == 3) {
                parseInt = (Integer.parseInt(split[0]) << 24) | 0 | (Integer.parseInt(split[1]) << 16);
                str = split[2];
            }
            return 0;
        }
        return (Integer.parseInt(str) << 8) | parseInt;
    }

    public static boolean g() {
        String property = System.getProperty("os.arch");
        return property != null && property.contains("64");
    }
}
