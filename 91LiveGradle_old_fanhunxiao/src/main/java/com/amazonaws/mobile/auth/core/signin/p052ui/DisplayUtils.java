package com.amazonaws.mobile.auth.core.signin.p052ui;

import android.content.res.Resources;
import android.util.DisplayMetrics;
import com.tencent.smtt.sdk.TbsListener;

/* renamed from: com.amazonaws.mobile.auth.core.signin.ui.DisplayUtils */
public class DisplayUtils {
    private static int dpMultiplier = (metrics.densityDpi / TbsListener.ErrorCode.STARTDOWNLOAD_1);
    private static final DisplayMetrics metrics = Resources.getSystem().getDisplayMetrics();

    /* renamed from: dp */
    public static int m1586dp(int i) {
        return i * dpMultiplier;
    }
}
