package com.wj.rebound.ui;

import android.content.res.Resources;
import android.util.TypedValue;
import android.widget.FrameLayout.LayoutParams;

public abstract class Util {
    public static int dpToPx(float f, Resources resources) {
        return (int) TypedValue.applyDimension(1, f, resources.getDisplayMetrics());
    }

    public static LayoutParams createLayoutParams(int i, int i2) {
        return new LayoutParams(i, i2);
    }

    public static LayoutParams createMatchParams() {
        return createLayoutParams(-1, -1);
    }

    public static LayoutParams createWrapParams() {
        return createLayoutParams(-2, -2);
    }

    public static LayoutParams createWrapMatchParams() {
        return createLayoutParams(-2, -1);
    }

    public static LayoutParams createMatchWrapParams() {
        return createLayoutParams(-1, -2);
    }
}
