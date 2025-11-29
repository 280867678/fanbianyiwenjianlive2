package com.slzhibo.library.p095ui.view.widget;

import android.content.Context;
import android.support.p002v4.content.ContextCompat;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;

/* renamed from: com.slzhibo.library.ui.view.widget.DrawableTransitionPagerTitleView */
public class DrawableTransitionPagerTitleView extends SimplePagerTitleView {
    public DrawableTransitionPagerTitleView(Context context) {
        super(context);
    }

    @Override // com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView, com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView
    public void onSelected(int i, int i2) {
        super.onSelected(i, i2);
        setBackground(ContextCompat.getDrawable(getContext(), R$drawable.fq_achieve_shape_bg_wear_center_btn));
    }

    @Override // com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView, com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView
    public void onDeselected(int i, int i2) {
        super.onDeselected(i, i2);
        setBackground(null);
    }
}
