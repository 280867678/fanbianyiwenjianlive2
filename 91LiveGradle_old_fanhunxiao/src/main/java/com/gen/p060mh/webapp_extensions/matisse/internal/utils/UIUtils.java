package com.gen.p060mh.webapp_extensions.matisse.internal.utils;

import android.content.Context;

/* renamed from: com.gen.mh.webapp_extensions.matisse.internal.utils.UIUtils */
public class UIUtils {
    public static int spanCount(Context context, int i) {
        int round = Math.round(((float) context.getResources().getDisplayMetrics().widthPixels) / ((float) i));
        if (round == 0) {
            return 1;
        }
        return round;
    }
}
