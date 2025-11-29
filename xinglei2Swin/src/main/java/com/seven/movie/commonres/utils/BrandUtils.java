package com.seven.movie.commonres.utils;

import android.os.Build;

public class BrandUtils {
    public static String getBrand() {
        return Build.BRAND;
    }

    public static boolean isSmartisan() {
        return getBrand().toLowerCase().equals("smartisan");
    }
}
