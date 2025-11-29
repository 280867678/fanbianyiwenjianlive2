package com.seven.movie.commonres.utils;

import android.os.Build;

/* loaded from: classes10.dex */
public class BrandUtils {
    public static String getBrand() {
        return Build.BRAND;
    }

    public static boolean isSmartisan() {
        return getBrand().toLowerCase().equals("smartisan");
    }
}
