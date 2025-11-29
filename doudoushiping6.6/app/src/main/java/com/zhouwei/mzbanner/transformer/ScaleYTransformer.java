package com.zhouwei.mzbanner.transformer;

import android.support.p019v4.view.ViewPager;
import android.view.View;

/* loaded from: classes5.dex */
public class ScaleYTransformer implements ViewPager.PageTransformer {

    /* renamed from: a */
    private static final float f55534a = 0.9f;

    @Override // android.support.p019v4.view.ViewPager.PageTransformer
    public void transformPage(View view, float f) {
        if (f < -1.0f) {
            view.setScaleY(f55534a);
        } else if (f <= 1.0f) {
            view.setScaleY(Math.max((float) f55534a, 1.0f - Math.abs(f)));
        } else {
            view.setScaleY(f55534a);
        }
    }
}
