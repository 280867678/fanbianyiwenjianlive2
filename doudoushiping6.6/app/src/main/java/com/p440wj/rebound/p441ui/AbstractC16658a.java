package com.p440wj.rebound.p441ui;

import android.content.res.Resources;
import android.util.TypedValue;
import android.widget.FrameLayout;

/* renamed from: com.wj.rebound.ui.a */
/* loaded from: classes5.dex */
public abstract class AbstractC16658a {
    /* renamed from: a */
    public static int m22038a(float f, Resources resources) {
        return (int) TypedValue.applyDimension(1, f, resources.getDisplayMetrics());
    }

    /* renamed from: a */
    public static FrameLayout.LayoutParams m22037a(int i, int i2) {
        return new FrameLayout.LayoutParams(i, i2);
    }

    /* renamed from: a */
    public static FrameLayout.LayoutParams m22039a() {
        return m22037a(-1, -1);
    }

    /* renamed from: b */
    public static FrameLayout.LayoutParams m22036b() {
        return m22037a(-2, -2);
    }

    /* renamed from: c */
    public static FrameLayout.LayoutParams m22035c() {
        return m22037a(-2, -1);
    }

    /* renamed from: d */
    public static FrameLayout.LayoutParams m22034d() {
        return m22037a(-1, -2);
    }
}
