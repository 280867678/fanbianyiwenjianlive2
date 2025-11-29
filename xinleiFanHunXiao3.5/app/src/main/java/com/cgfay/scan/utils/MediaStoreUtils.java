package com.cgfay.scan.utils;

import android.content.Context;

/* loaded from: classes7.dex */
public class MediaStoreUtils {
    public static boolean hasCameraFeature(Context context) {
        return context.getApplicationContext().getPackageManager().hasSystemFeature("android.hardware.camera");
    }
}
