package com.alibaba.android.arouter.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;

public class PackageUtils {
    private static int NEW_VERSION_CODE;
    private static String NEW_VERSION_NAME;

    public static boolean isNewVersion(Context context) {
        PackageInfo packageInfo = getPackageInfo(context);
        if (packageInfo != null) {
            String str = packageInfo.versionName;
            int i = packageInfo.versionCode;
            context = context.getSharedPreferences(Consts.AROUTER_SP_CACHE_KEY, 0);
            if (str.equals(context.getString(Consts.LAST_VERSION_NAME, null))) {
                if (i == context.getInt(Consts.LAST_VERSION_CODE, -1)) {
                    return false;
                }
            }
            NEW_VERSION_NAME = str;
            NEW_VERSION_CODE = i;
        }
        return true;
    }

    public static void updateVersion(Context context) {
        if (!TextUtils.isEmpty(NEW_VERSION_NAME) && NEW_VERSION_CODE != 0) {
            context.getSharedPreferences(Consts.AROUTER_SP_CACHE_KEY, 0).edit().putString(Consts.LAST_VERSION_NAME, NEW_VERSION_NAME).putInt(Consts.LAST_VERSION_CODE, NEW_VERSION_CODE).apply();
        }
    }

    private static android.content.pm.PackageInfo getPackageInfo(android.content.Context r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r2.getPackageManager();	 Catch:{ Exception -> 0x000f }
        r2 = r2.getPackageName();	 Catch:{ Exception -> 0x000f }
        r1 = 16384; // 0x4000 float:2.2959E-41 double:8.0948E-320;	 Catch:{ Exception -> 0x000f }
        r2 = r0.getPackageInfo(r2, r1);	 Catch:{ Exception -> 0x000f }
        goto L_0x0019;
    L_0x000f:
        r2 = com.alibaba.android.arouter.launcher.ARouter.logger;
        r0 = "ARouter::";
        r1 = "Get package info error.";
        r2.error(r0, r1);
        r2 = 0;
    L_0x0019:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.android.arouter.utils.PackageUtils.getPackageInfo(android.content.Context):android.content.pm.PackageInfo");
    }
}
