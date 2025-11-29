package com.p051ms.banner.transformer;

import android.view.View;
import androidx.viewpager.widget.ViewPager;

/* renamed from: com.ms.banner.transformer.ScaleRightTransformer */
/* loaded from: classes8.dex */
public class ScaleRightTransformer implements ViewPager.PageTransformer {
    private static final float SCALE_X = 0.08f;
    private ViewPager viewPager;

    @Override // androidx.viewpager.widget.ViewPager.PageTransformer
    public void transformPage(View view, float f) {
        if (this.viewPager == null) {
            this.viewPager = (ViewPager) view.getParent();
        }
        float abs = 1.0f - Math.abs(((((view.getLeft() - this.viewPager.getScrollX()) + (view.getMeasuredWidth() / 2)) - (this.viewPager.getMeasuredWidth() / 2)) * 0.08f) / this.viewPager.getMeasuredWidth());
        if (abs > 0.0f) {
            view.setScaleX(abs);
        }
    }
}
