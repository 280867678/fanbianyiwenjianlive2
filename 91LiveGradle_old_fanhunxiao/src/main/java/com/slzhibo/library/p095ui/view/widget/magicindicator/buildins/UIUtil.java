package com.slzhibo.library.p095ui.view.widget.magicindicator.buildins;

import android.content.Context;

/* renamed from: com.slzhibo.library.ui.view.widget.magicindicator.buildins.UIUtil */
public final class UIUtil {
    public static int dip2px(Context context, double d) {
        return (int) ((d * ((double) context.getResources().getDisplayMetrics().density)) + 0.5d);
    }
}
