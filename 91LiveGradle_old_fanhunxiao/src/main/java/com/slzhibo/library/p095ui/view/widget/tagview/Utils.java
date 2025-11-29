package com.slzhibo.library.p095ui.view.widget.tagview;

import android.content.Context;

/* renamed from: com.slzhibo.library.ui.view.widget.tagview.Utils */
public class Utils {
    public static float dp2px(Context context, float f) {
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public static float sp2px(Context context, float f) {
        return f * context.getResources().getDisplayMetrics().scaledDensity;
    }
}
