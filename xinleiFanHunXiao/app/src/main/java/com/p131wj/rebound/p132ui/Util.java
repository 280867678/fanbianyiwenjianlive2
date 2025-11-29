package com.p131wj.rebound.p132ui;

import android.content.res.Resources;
import android.util.TypedValue;
import android.widget.FrameLayout;

/* renamed from: com.wj.rebound.ui.Util */
/* loaded from: classes13.dex */
public abstract class Util {
    public static int dpToPx(float f, Resources resources) {
        return (int) TypedValue.applyDimension(1, f, resources.getDisplayMetrics());
    }

    public static FrameLayout.LayoutParams createLayoutParams(int i, int i2) {
        return new FrameLayout.LayoutParams(i, i2);
    }

    public static FrameLayout.LayoutParams createMatchParams() {
        return createLayoutParams(-1, -1);
    }

    public static FrameLayout.LayoutParams createWrapParams() {
        return createLayoutParams(-2, -2);
    }

    public static FrameLayout.LayoutParams createWrapMatchParams() {
        return createLayoutParams(-2, -1);
    }

    public static FrameLayout.LayoutParams createMatchWrapParams() {
        return createLayoutParams(-1, -2);
    }
}
