package com.fanchen.imovie.util;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;

/* loaded from: classes.dex */
public class StatusBarUtils {
    /* renamed from: a */
    public static int m31509a(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        int dimensionPixelSize = identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0;
        String simpleName = StatusBarUtils.class.getSimpleName();
        Log.d(simpleName, "statusBarHeight--->" + dimensionPixelSize);
        return m31510a() ? dimensionPixelSize * 2 : dimensionPixelSize;
    }

    /* renamed from: a */
    public static boolean m31510a() {
        if (!"4.4.4".equals(Build.VERSION.RELEASE)) {
            return false;
        }
        String str = Build.VERSION.INCREMENTAL;
        String str2 = Build.DISPLAY;
        if (!TextUtils.isEmpty(str)) {
            return str.contains("Flyme_OS_4");
        }
        return str2.contains("Flyme OS 4");
    }
}
