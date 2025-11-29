package com.slzhibo.library.p018ui.view.widget;

import android.content.Context;
import com.slzhibo.library.p018ui.view.widget.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView;

/* renamed from: com.slzhibo.library.ui.view.widget.ScaleTransitionPagerTitleView */
/* loaded from: classes2.dex */
public class ScaleTransitionPagerTitleView extends ColorTransitionPagerTitleView {

    /* renamed from: d */
    public float f8149d = 0.85f;

    public ScaleTransitionPagerTitleView(Context context) {
        super(context);
    }

    @Override // com.slzhibo.library.p018ui.view.widget.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView, com.slzhibo.library.p018ui.view.widget.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.AbstractC5911d
    /* renamed from: a */
    public void mo2065a(int i, int i2, float f, boolean z) {
        super.mo2065a(i, i2, f, z);
        float f2 = this.f8149d;
        setScaleX(f2 + ((1.0f - f2) * f));
        float f3 = this.f8149d;
        setScaleY(f3 + ((1.0f - f3) * f));
    }

    @Override // com.slzhibo.library.p018ui.view.widget.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView, com.slzhibo.library.p018ui.view.widget.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, p067e.p304t.p305a.p316h.p328f.p352k.p392u.p394e.p395c.p396a.AbstractC5911d
    /* renamed from: b */
    public void mo2063b(int i, int i2, float f, boolean z) {
        super.mo2063b(i, i2, f, z);
        setScaleX(((this.f8149d - 1.0f) * f) + 1.0f);
        setScaleY(((this.f8149d - 1.0f) * f) + 1.0f);
    }

    public float getMinScale() {
        return this.f8149d;
    }

    public void setMinScale(float f) {
        this.f8149d = f;
    }
}
