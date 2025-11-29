package com.amazonaws.mobile.auth.core.signin.ui;

import android.content.res.Resources;
import android.util.DisplayMetrics;
import com.tencent.smtt.sdk.TbsListener;

/* loaded from: classes2.dex */
public class DisplayUtils {
    private static final DisplayMetrics metrics = Resources.getSystem().getDisplayMetrics();
    private static int dpMultiplier = metrics.densityDpi / TbsListener.ErrorCode.STARTDOWNLOAD_1;

    public static int dp(int i) {
        return i * dpMultiplier;
    }
}
