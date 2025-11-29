package com.slzhibo.library.ui.view.widget.matisse.internal.utils;

import android.content.Context;

public class UIUtils {
    public static int spanCount(Context context, int i) {
        context = Math.round(((float) context.getResources().getDisplayMetrics().widthPixels) / ((float) i));
        return context == null ? 1 : context;
    }
}
