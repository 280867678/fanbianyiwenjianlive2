package com.ms.banner.transformer;

import android.view.View;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.ViewPager.PageTransformer;

public class ScaleRightTransformer implements PageTransformer {
    private static final float SCALE_X = 0.08f;
    private ViewPager viewPager;

    public void transformPage(View view, float f) {
        if (this.viewPager == null) {
            this.viewPager = (ViewPager) view.getParent();
        }
        float abs = 1.0f - Math.abs((((float) (((view.getLeft() - this.viewPager.getScrollX()) + (view.getMeasuredWidth() / 2)) - (this.viewPager.getMeasuredWidth() / 2))) * 0.08f) / ((float) this.viewPager.getMeasuredWidth()));
        if (abs > 0.0f) {
            view.setScaleX(abs);
        }
    }
}
