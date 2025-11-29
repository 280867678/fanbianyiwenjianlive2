package com.scwang.smartrefresh.layout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup.MarginLayoutParams;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;

public class SmartRefreshLayout$LayoutParams extends MarginLayoutParams {
    public int backgroundColor = 0;
    public SpinnerStyle spinnerStyle = 0;

    public SmartRefreshLayout$LayoutParams(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context = context.obtainStyledAttributes(attributeSet, R.styleable.SmartRefreshLayout_Layout);
        this.backgroundColor = context.getColor(R.styleable.SmartRefreshLayout_Layout_layout_srlBackgroundColor, this.backgroundColor);
        if (context.hasValue(R.styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle) != null) {
            this.spinnerStyle = SpinnerStyle.values()[context.getInt(R.styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle, SpinnerStyle.Translate.ordinal())];
        }
        context.recycle();
    }

    public SmartRefreshLayout$LayoutParams(int i, int i2) {
        super(i, i2);
    }
}
