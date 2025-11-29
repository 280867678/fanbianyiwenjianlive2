package com.blankj.utilcode.util;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import java.util.Objects;

/* renamed from: com.blankj.utilcode.util.d */
/* loaded from: classes.dex */
public final class C3378d {
    /* renamed from: a */
    public static int m14396a() {
        return m14395b(C3365a0.m14476a().getPackageName());
    }

    /* renamed from: b */
    public static int m14395b(String str) {
        if (C3376c0.m14435A(str)) {
            return -1;
        }
        try {
            PackageInfo packageInfo = C3365a0.m14476a().getPackageManager().getPackageInfo(str, 0);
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
    public static String m14394c() {
        String m14393d = m14393d(C3365a0.m14476a().getPackageName());
        Objects.requireNonNull(m14393d, "Detected an attempt to return null from a method com.blankj.utilcode.util.AppUtils.getAppVersionName() marked by @androidx.annotation.NonNull");
        return m14393d;
    }

    /* renamed from: d */
    public static String m14393d(String str) {
        if (C3376c0.m14435A(str)) {
            return "";
        }
        try {
            PackageInfo packageInfo = C3365a0.m14476a().getPackageManager().getPackageInfo(str, 0);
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
