package com.slzhibo.library.p115ui.view.widget;

import android.content.Context;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.p115ui.view.widget.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;

/* renamed from: com.slzhibo.library.ui.view.widget.DrawableTransitionPagerTitleView */
/* loaded from: classes6.dex */
public class DrawableTransitionPagerTitleView extends SimplePagerTitleView {
    public DrawableTransitionPagerTitleView(Context context) {
        super(context);
    }

    @Override // com.slzhibo.library.p115ui.view.widget.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, com.slzhibo.library.p115ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView
    public void onSelected(int i, int i2) {
        super.onSelected(i, i2);
        setBackground(ContextCompat.getDrawable(getContext(), C6134R.C6138drawable.fq_achieve_shape_bg_wear_center_btn));
    }

    @Override // com.slzhibo.library.p115ui.view.widget.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, com.slzhibo.library.p115ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView
    public void onDeselected(int i, int i2) {
        super.onDeselected(i, i2);
        setBackground(null);
    }
}
