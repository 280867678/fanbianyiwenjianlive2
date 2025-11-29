package com.cgfay.scan.utils;

import android.content.Context;

/* loaded from: classes7.dex */
public class SpanCountUtils {
    public static int calculateSpanCount(Context context, int i) {
        int round = Math.round(context.getResources().getDisplayMetrics().widthPixels / i);
        if (round == 0) {
            return 1;
        }
        return round;
    }
}
