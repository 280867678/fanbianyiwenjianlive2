package com.seven.movie.common.utils;

import android.os.Build;

/* loaded from: classes10.dex */
public class SpecBrandUtils {
    public static boolean notFullForPlayer() {
        return true;
    }

    public static boolean isSpecialBrand() {
        String str = Build.MANUFACTURER;
        return ((str.hashCode() == -1443430368 && str.equals("smartisan")) ? (char) 0 : (char) 65535) == 0;
    }
}
