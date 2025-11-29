package com.blankj.utilcode.util;

import android.content.pm.PackageManager;
import android.support.annotation.NonNull;

public final class AppUtils {
    public static boolean isAppInstalled(@NonNull String str) {
        if (str != null) {
            try {
                if (Utils.getApp().getPackageManager().getApplicationInfo(str, 0) != null) {
                    return true;
                }
                return false;
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
                return false;
            }
        } else {
            throw new NullPointerException("Argument 'pkgName' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }
}
