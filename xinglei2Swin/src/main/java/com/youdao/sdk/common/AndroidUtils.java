package com.youdao.sdk.common;

import android.content.Context;
import android.net.ConnectivityManager;

public class AndroidUtils {
    public static boolean isNetworkConnected(Context context) {
        context = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return (context == null || context.isConnected() == null) ? null : true;
    }

    public static boolean isWifiAccess(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        Context context2 = -1;
        if (context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == null) {
            context = connectivityManager.getActiveNetworkInfo();
            if (context != null) {
                context2 = context.getType();
            }
        }
        return 1 == context2 ? true : null;
    }

    public static boolean checkNetwork(Context context) {
        return (context == null || isNetworkConnected(context) != null) ? true : null;
    }

    public static boolean isPermissionGranted(android.content.Context r5, java.lang.String r6) {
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
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = android.os.Build.VERSION.SDK_INT;
        r1 = 23;
        r2 = 1;
        if (r0 < r1) goto L_0x002b;
    L_0x0007:
        r0 = 0;
        r3 = r5.getPackageManager();	 Catch:{ Exception -> 0x0019 }
        r4 = r5.getPackageName();	 Catch:{ Exception -> 0x0019 }
        r3 = r3.getPackageInfo(r4, r0);	 Catch:{ Exception -> 0x0019 }
        r3 = r3.applicationInfo;	 Catch:{ Exception -> 0x0019 }
        r3 = r3.targetSdkVersion;	 Catch:{ Exception -> 0x0019 }
        goto L_0x001a;
    L_0x0019:
        r3 = 0;
    L_0x001a:
        if (r3 < r1) goto L_0x0025;
    L_0x001c:
        r5 = r5.checkSelfPermission(r6);
        if (r5 != 0) goto L_0x0023;
    L_0x0022:
        goto L_0x002b;
    L_0x0023:
        r2 = 0;
        goto L_0x002b;
    L_0x0025:
        r5 = androidx.core.content.PermissionChecker.checkSelfPermission(r5, r6);
        if (r5 != 0) goto L_0x0023;
    L_0x002b:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.youdao.sdk.common.AndroidUtils.isPermissionGranted(android.content.Context, java.lang.String):boolean");
    }
}
