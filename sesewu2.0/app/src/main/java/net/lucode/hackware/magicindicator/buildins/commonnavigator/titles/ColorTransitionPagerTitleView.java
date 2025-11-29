package net.lucode.hackware.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import tencent.p176et.C1795b;

/* loaded from: classes.dex */
public class ColorTransitionPagerTitleView extends SimplePagerTitleView {
    public ColorTransitionPagerTitleView(Context context) {
        super(context);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, tencent.p239gt.IPagerTitleView
    /* renamed from: a */
    public void mo8389a(int i, int i2) {
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, tencent.p239gt.IPagerTitleView
    /* renamed from: b */
    public void mo8388b(int i, int i2, float f, boolean z) {
        setTextColor(C1795b.m8854d(f, this.f5098b, this.f5097a));
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, tencent.p239gt.IPagerTitleView
    /* renamed from: c */
    public void mo8387c(int i, int i2) {
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, tencent.p239gt.IPagerTitleView
    /* renamed from: d */
    public void mo8386d(int i, int i2, float f, boolean z) {
        setTextColor(C1795b.m8854d(f, this.f5097a, this.f5098b));
    }
}
