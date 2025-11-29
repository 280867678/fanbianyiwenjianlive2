package com.lody.virtual.helper.compat;

import android.os.Build;

/* loaded from: classes2.dex */
public class BuildCompat {
    public static int getPreviewSDKInt() {
        if (Build.VERSION.SDK_INT < 23) {
            return 0;
        }
        try {
            return Build.VERSION.PREVIEW_SDK_INT;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static boolean isOreo() {
        return (Build.VERSION.SDK_INT == 25 && getPreviewSDKInt() > 0) || Build.VERSION.SDK_INT > 25;
    }

    public static boolean isQ() {
        return (Build.VERSION.SDK_INT == 28 && getPreviewSDKInt() > 0) || Build.VERSION.SDK_INT >= 29;
    }
}
