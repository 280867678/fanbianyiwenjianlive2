package com.luck.picture.lib.tools;

import android.os.Build;

/* loaded from: classes6.dex */
public class SdkVersionUtils {
    public static boolean checkedAndroid_Q() {
        return Build.VERSION.SDK_INT >= 29;
    }
}
