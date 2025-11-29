package com.andrognito.patternlockview.utils;

import android.content.Context;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;

/* loaded from: classes7.dex */
public class ResourceUtils {
    private ResourceUtils() {
        throw new AssertionError("You can not instantiate this class. Use its static utility methods instead");
    }

    public static int getColor(@NonNull Context context, @ColorRes int i) {
        return ContextCompat.getColor(context, i);
    }

    public static String getString(@NonNull Context context, @StringRes int i) {
        return context.getString(i);
    }

    public static float getDimensionInPx(@NonNull Context context, @DimenRes int i) {
        return context.getResources().getDimension(i);
    }
}
