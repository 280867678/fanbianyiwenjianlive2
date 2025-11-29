package com.slzhibo.library.ui.view.widget;

import android.content.Context;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView;

public class ScaleTransitionPagerTitleView extends ColorTransitionPagerTitleView {
    private float mMinScale = 0.85f;

    public ScaleTransitionPagerTitleView(Context context) {
        super(context);
    }

    public void onEnter(int i, int i2, float f, boolean z) {
        super.onEnter(i, i2, f, z);
        i = this.mMinScale;
        setScaleX(i + ((true - i) * f));
        i = this.mMinScale;
        setScaleY(i + ((1065353216 - i) * f));
    }

    public void onLeave(int i, int i2, float f, boolean z) {
        super.onLeave(i, i2, f, z);
        setScaleX(((this.mMinScale - 1065353216) * f) + 1065353216);
        setScaleY(((this.mMinScale - 1065353216) * f) + 1065353216);
    }

    public float getMinScale() {
        return this.mMinScale;
    }

    public void setMinScale(float f) {
        this.mMinScale = f;
    }
}
