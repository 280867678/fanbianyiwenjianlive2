package com.slzhibo.library.p018ui.view.widget;

import android.content.Context;
import android.support.p001v4.content.ContextCompat;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.p018ui.view.widget.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;

/* renamed from: com.slzhibo.library.ui.view.widget.DrawableTransitionPagerTitleView */
/* loaded from: classes2.dex */
public class DrawableTransitionPagerTitleView extends SimplePagerTitleView {
    public DrawableTransitionPagerTitleView(Context context) {
        super(context);
    }

    @Override // com.slzhibo.library.p018ui.view.widget.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.AbstractC5911d
    /* renamed from: a */
    public void mo2066a(int i, int i2) {
        super.mo2066a(i, i2);
        setBackground(null);
    }

    @Override // com.slzhibo.library.p018ui.view.widget.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.AbstractC5911d
    /* renamed from: b */
    public void mo2064b(int i, int i2) {
        super.mo2064b(i, i2);
        setBackground(ContextCompat.getDrawable(getContext(), R$drawable.fq_achieve_shape_bg_wear_center_btn));
    }
}
