package com.slzhibo.library.p115ui.view.widget.magicindicator.buildins;

import android.content.Context;

/* renamed from: com.slzhibo.library.ui.view.widget.magicindicator.buildins.UIUtil */
/* loaded from: classes11.dex */
public final class UIUtil {
    public static int dip2px(Context context, double d) {
        double d2 = context.getResources().getDisplayMetrics().density;
        Double.isNaN(d2);
        return (int) ((d * d2) + 0.5d);
    }

    public static int getScreenWidth(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }
}
