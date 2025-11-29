package com.yalantis1.ucrop1.util;

import android.os.Build.VERSION;

public class SdkUtils {
    public static boolean isQ() {
        return VERSION.SDK_INT >= 29;
    }
}
