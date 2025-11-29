package com.google.android.material.slider;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.R;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.slider.Slider.TooltipDrawableFactory;
import com.google.android.material.tooltip.TooltipDrawable;

class Slider$1 implements TooltipDrawableFactory {
    final /* synthetic */ Slider this$0;
    final /* synthetic */ AttributeSet val$attrs;
    final /* synthetic */ int val$defStyleAttr;

    Slider$1(Slider slider, AttributeSet attributeSet, int i) {
        this.this$0 = slider;
        this.val$attrs = attributeSet;
        this.val$defStyleAttr = i;
    }

    public TooltipDrawable createTooltipDrawable() {
        TypedArray obtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(this.this$0.getContext(), this.val$attrs, R.styleable.Slider, this.val$defStyleAttr, Slider.access$000(), new int[0]);
        TooltipDrawable access$100 = Slider.access$100(this.this$0.getContext(), obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        return access$100;
    }
}
