package com.gen.mh.webapp_extensions.matisse.internal.utils;

import android.os.Build;

/* loaded from: classes2.dex */
public class Platform {
    public static boolean hasICS() {
        return Build.VERSION.SDK_INT >= 14;
    }

    public static boolean hasKitKat() {
        return Build.VERSION.SDK_INT >= 19;
    }
}
