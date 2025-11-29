package com.slzhibo.library.p095ui.view.widget.matisse.internal.utils;

import android.os.Build;

/* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.utils.Platform */
public class Platform {
    public static boolean hasICS() {
        return Build.VERSION.SDK_INT >= 14;
    }

    public static boolean hasKitKat() {
        return Build.VERSION.SDK_INT >= 19;
    }
}
