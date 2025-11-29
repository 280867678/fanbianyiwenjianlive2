package com.ms.banner.transformer;

import android.view.View;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.ViewPager.PageTransformer;

public class ScaleTransformer implements PageTransformer {
    private static final float SCALE_X = 0.05f;
    private static final float SCALE_Y = 0.8f;
    private ViewPager viewPager;

    public void transformPage(View view, float f) {
        if (this.viewPager == null) {
            this.viewPager = (ViewPager) view.getParent();
        }
        f = (f * (f < 0.0f ? 0.19999999f : -0.19999999f)) + 1.0f;
        float abs = 1.0f - Math.abs((((float) (((view.getLeft() - this.viewPager.getScrollX()) + (view.getMeasuredWidth() / 2)) - (this.viewPager.getMeasuredWidth() / 2))) * SCALE_X) / ((float) this.viewPager.getMeasuredWidth()));
        if (abs > 0.0f) {
            view.setScaleX(abs);
            view.setScaleY(f);
        }
    }
}
