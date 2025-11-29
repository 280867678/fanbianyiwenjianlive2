package com.aliyun.utils;

import android.content.Context;
import java.net.URLEncoder;

/* loaded from: classes3.dex */
public class AppUtils {
    public static String appName;
    public static boolean appNameDecied;
    public static String packageName;
    public static boolean packageNameDecied;

    public static String getAppName(Context context) {
        if (appNameDecied) {
            return appName;
        }
        if (context == null) {
            return null;
        }
        String encode = URLEncoder.encode(context.getPackageManager().getApplicationLabel(context.getApplicationInfo()).toString());
        appName = encode;
        appNameDecied = true;
        return encode;
    }

    public static String getPackageName(Context context) {
        if (packageNameDecied) {
            return packageName;
        }
        if (context == null) {
            return null;
        }
        String packageName2 = context.getPackageName();
        packageName = packageName2;
        packageNameDecied = true;
        return packageName2;
    }
}
