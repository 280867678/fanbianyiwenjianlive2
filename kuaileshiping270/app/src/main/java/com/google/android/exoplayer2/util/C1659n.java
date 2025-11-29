package com.google.android.exoplayer2.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* renamed from: com.google.android.exoplayer2.util.n */
/* loaded from: classes3.dex */
public final class C1659n {
    public static final int OooO00o(Context context) {
        C1907tw.OooO0o0(context, "$this$getVersionCode");
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            C1907tw.OooO0Oo(packageInfo, "packageManager.getPackageInfo(this.packageName, 0)");
            return packageInfo.versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static final String OooO0O0(Context context) {
        C1907tw.OooO0o0(context, "$this$getVersionName");
        PackageManager packageManager = context.getPackageManager();
        C1907tw.OooO0Oo(packageManager, "this.packageManager");
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
            C1907tw.OooO0Oo(packageInfo, "packageManager.getPackageInfo(this.packageName, 0)");
            String str = packageInfo.versionName;
            C1907tw.OooO0Oo(str, "packageInfo.versionName");
            return str;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }
}
