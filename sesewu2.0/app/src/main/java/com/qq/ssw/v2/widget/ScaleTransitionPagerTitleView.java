package com.qq.ssw.v2.widget;

import android.content.Context;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView;
import tencent.p176et.C1795b;

/* renamed from: com.qq.ssw.v2.widget.ScaleTransitionPagerTitleView */
/* loaded from: classes.dex */
public class ScaleTransitionPagerTitleView extends ColorTransitionPagerTitleView {

    /* renamed from: c */
    public float f3134c = 0.75f;

    public ScaleTransitionPagerTitleView(Context context) {
        super(context);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView, net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, tencent.p239gt.IPagerTitleView
    /* renamed from: b */
    public void mo8388b(int i, int i2, float f, boolean z) {
        setTextColor(C1795b.m8854d(f, this.f5098b, this.f5097a));
        float f2 = this.f3134c;
        setScaleX(((1.0f - f2) * f) + f2);
        float f3 = this.f3134c;
        setScaleY(((1.0f - f3) * f) + f3);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView, net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, tencent.p239gt.IPagerTitleView
    /* renamed from: d */
    public void mo8386d(int i, int i2, float f, boolean z) {
        setTextColor(C1795b.m8854d(f, this.f5097a, this.f5098b));
        setScaleX(((this.f3134c - 1.0f) * f) + 1.0f);
        setScaleY(((this.f3134c - 1.0f) * f) + 1.0f);
    }

    public float getMinScale() {
        return this.f3134c;
    }

    public void setMinScale(float f) {
        this.f3134c = f;
    }
}
