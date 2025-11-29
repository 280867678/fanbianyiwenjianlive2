package com.blankj.utilcode.util;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import java.util.Objects;

/* renamed from: com.blankj.utilcode.util.d */
/* loaded from: classes.dex */
public final class C3451d {
    /* renamed from: a */
    public static int m15305a() {
        return m15304b(C3438a0.m15386a().getPackageName());
    }

    /* renamed from: b */
    public static int m15304b(String str) {
        if (C3449c0.m15344B(str)) {
            return -1;
        }
        try {
            PackageInfo packageInfo = C3438a0.m15386a().getPackageManager().getPackageInfo(str, 0);
            if (packageInfo != null) {
                return packageInfo.versionCode;
            }
            return -1;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return -1;
        }
    }

    /* renamed from: c */
    public static String m15303c() {
        String m15302d = m15302d(C3438a0.m15386a().getPackageName());
        Objects.requireNonNull(m15302d, "Detected an attempt to return null from a method com.blankj.utilcode.util.AppUtils.getAppVersionName() marked by @androidx.annotation.NonNull");
        return m15302d;
    }

    /* renamed from: d */
    public static String m15302d(String str) {
        if (C3449c0.m15344B(str)) {
            return "";
        }
        try {
            PackageInfo packageInfo = C3438a0.m15386a().getPackageManager().getPackageInfo(str, 0);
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
}
