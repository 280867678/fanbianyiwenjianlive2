package com.slzhibo.library.ui.view.widget;

import android.content.Context;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;

public class DrawableTransitionPagerTitleView extends SimplePagerTitleView {
    public DrawableTransitionPagerTitleView(Context context) {
        super(context);
    }

    public void onSelected(int i, int i2) {
        super.onSelected(i, i2);
        setBackground(ContextCompat.getDrawable(getContext(), R.drawable.fq_achieve_shape_bg_wear_center_btn));
    }

    public void onDeselected(int i, int i2) {
        super.onDeselected(i, i2);
        setBackground(0);
    }
}
