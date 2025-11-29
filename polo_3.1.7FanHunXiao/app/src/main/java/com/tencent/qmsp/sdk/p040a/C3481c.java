package com.tencent.qmsp.sdk.p040a;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.text.TextUtils;
import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
import com.tencent.qmsp.sdk.p045f.C3567e;
import java.io.File;
import java.security.MessageDigest;
import p067e.p452u.p467d.p468a.p469a.AbstractC6080a;

/* renamed from: com.tencent.qmsp.sdk.a.c */
/* loaded from: classes2.dex */
public class C3481c {
    /* renamed from: a */
    public static int m12389a() {
        Context context;
        Context context2;
        Context context3;
        try {
            context = AbstractC6080a.getContext();
            PackageManager packageManager = context.getPackageManager();
            context2 = AbstractC6080a.getContext();
            String str = packageManager.getPackageInfo(context2.getPackageName(), 0).packageName;
            context3 = AbstractC6080a.getContext();
            ApplicationInfo applicationInfo = context3.getApplicationInfo();
            if (applicationInfo.packageName.equals(str)) {
                return Integer.valueOf((int) new File(applicationInfo.publicSourceDir).length()).intValue();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    /* renamed from: a */
    public static String m12388a(int i) {
        return String.format("%d.%d.%d", Integer.valueOf(i >> 24), Integer.valueOf((16711680 & i) >> 16), Integer.valueOf((i & 65280) >> 8));
    }

    /* renamed from: a */
    public static String m12387a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return C3567e.m12126a(MessageDigest.getInstance(LitePalSupport.MD5).digest(str.getBytes()));
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: b */
    public static String m12386b() {
        Context context;
        try {
            context = AbstractC6080a.getContext();
            String packageName = context.getPackageName();
            if (!TextUtils.isEmpty(packageName)) {
                return packageName;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static String m12385c() {
        Context context;
        PackageInfo packageInfo;
        Context context2;
        context = AbstractC6080a.getContext();
        PackageManager packageManager = context.getPackageManager();
        try {
            context2 = AbstractC6080a.getContext();
            packageInfo = packageManager.getPackageInfo(context2.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            packageInfo = null;
        }
        return packageInfo.versionName;
    }

    /* renamed from: d */
    public static String m12384d() {
        return m12388a(512);
    }

    /* renamed from: e */
    public static String m12383e() {
        Context context;
        PackageInfo packageInfo;
        Context context2;
        context = AbstractC6080a.getContext();
        PackageManager packageManager = context.getPackageManager();
        try {
            context2 = AbstractC6080a.getContext();
            packageInfo = packageManager.getPackageInfo(context2.getPackageName(), 64);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            packageInfo = null;
        }
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr.length <= 0) {
            return "";
        }
        try {
            return C3567e.m12126a(MessageDigest.getInstance(LitePalSupport.MD5).digest(signatureArr[0].toByteArray()));
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    /* renamed from: f */
    public static int m12382f() {
        String[] split;
        int parseInt;
        String str;
        try {
            split = m12385c().split("\\.");
        } catch (Exception e) {
            e.printStackTrace();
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

    /* renamed from: g */
    public static boolean m12381g() {
        String property = System.getProperty("os.arch");
        return property != null && property.contains("64");
    }
}
