package com.slzhibo.library.p115ui.view.widget.matisse.internal.utils;

import android.content.Context;

/* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.utils.UIUtils */
/* loaded from: classes11.dex */
public class UIUtils {
    public static int spanCount(Context context, int i) {
        int round = Math.round(context.getResources().getDisplayMetrics().widthPixels / i);
        if (round == 0) {
            return 1;
        }
        return round;
    }
}
