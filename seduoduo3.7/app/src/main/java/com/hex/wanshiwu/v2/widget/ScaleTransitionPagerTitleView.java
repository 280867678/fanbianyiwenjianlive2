package com.hex.wanshiwu.v2.widget;

import android.content.Context;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView;

/* renamed from: com.hex.wanshiwu.v2.widget.ScaleTransitionPagerTitleView */
/* loaded from: classes2.dex */
public class ScaleTransitionPagerTitleView extends ColorTransitionPagerTitleView {

    /* renamed from: c */
    public float f32343c = 0.75f;

    public ScaleTransitionPagerTitleView(Context context) {
        super(context);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView, net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerTitleView
    /* renamed from: a */
    public void mo3442a(int i, int i2, float f, boolean z) {
        super.mo3442a(i, i2, f, z);
        float f2 = this.f32343c;
        setScaleX(f2 + ((1.0f - f2) * f));
        float f3 = this.f32343c;
        setScaleY(f3 + ((1.0f - f3) * f));
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView, net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerTitleView
    /* renamed from: b */
    public void mo3440b(int i, int i2, float f, boolean z) {
        super.mo3440b(i, i2, f, z);
        setScaleX(((this.f32343c - 1.0f) * f) + 1.0f);
        setScaleY(((this.f32343c - 1.0f) * f) + 1.0f);
    }

    public float getMinScale() {
        return this.f32343c;
    }

    public void setMinScale(float f) {
        this.f32343c = f;
    }
}
