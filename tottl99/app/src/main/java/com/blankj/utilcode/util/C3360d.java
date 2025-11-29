package com.blankj.utilcode.util;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import java.util.Objects;

/* renamed from: com.blankj.utilcode.util.d */
/* loaded from: classes.dex */
public final class C3360d {
    /* renamed from: a */
    public static int m15428a() {
        return m15429b(C3347a0.m15347a().getPackageName());
    }

    /* renamed from: b */
    public static int m15429b(String str) {
        if (C3358c0.m15389A(str)) {
            return -1;
        }
        try {
            PackageInfo packageInfo = C3347a0.m15347a().getPackageManager().getPackageInfo(str, 0);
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
    public static String m15430c() {
        String m15431d = m15431d(C3347a0.m15347a().getPackageName());
        Objects.requireNonNull(m15431d, "Detected an attempt to return null from a method com.blankj.utilcode.util.AppUtils.getAppVersionName() marked by @androidx.annotation.NonNull");
        return m15431d;
    }

    /* renamed from: d */
    public static String m15431d(String str) {
        if (C3358c0.m15389A(str)) {
            return "";
        }
        try {
            PackageInfo packageInfo = C3347a0.m15347a().getPackageManager().getPackageInfo(str, 0);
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
