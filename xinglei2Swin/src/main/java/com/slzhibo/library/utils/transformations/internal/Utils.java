package com.slzhibo.library.utils.transformations.internal;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;

public final class Utils {
    private Utils() {
    }

    public static Drawable getMaskDrawable(Context context, int i) {
        if (VERSION.SDK_INT >= 21) {
            context = context.getDrawable(i);
        } else {
            context = context.getResources().getDrawable(i);
        }
        if (context != null) {
            return context;
        }
        throw new IllegalArgumentException("maskId is invalid");
    }
}
