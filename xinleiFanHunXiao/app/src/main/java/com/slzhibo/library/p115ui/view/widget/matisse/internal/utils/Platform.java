package com.slzhibo.library.p115ui.view.widget.matisse.internal.utils;

import android.os.Build;

/* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.utils.Platform */
/* loaded from: classes11.dex */
public class Platform {
    public static boolean hasICS() {
        return Build.VERSION.SDK_INT >= 14;
    }

    public static boolean hasKitKat() {
        return Build.VERSION.SDK_INT >= 19;
    }
}
