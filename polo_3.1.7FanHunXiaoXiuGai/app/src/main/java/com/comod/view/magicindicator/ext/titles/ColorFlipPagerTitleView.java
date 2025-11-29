package com.comod.view.magicindicator.ext.titles;

import android.content.Context;
import com.comod.view.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;

/* loaded from: classes.dex */
public class ColorFlipPagerTitleView extends SimplePagerTitleView {

    /* renamed from: d */
    public float f1950d = 0.5f;

    public ColorFlipPagerTitleView(Context context) {
        super(context);
    }

    @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerTitleView
    /* renamed from: a */
    public void mo8979a(int i, int i2) {
    }

    @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerTitleView
    /* renamed from: a */
    public void mo8978a(int i, int i2, float f, boolean z) {
        if (f >= this.f1950d) {
            setTextColor(this.f1908b);
        } else {
            setTextColor(this.f1909c);
        }
    }

    @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerTitleView
    /* renamed from: b */
    public void mo8977b(int i, int i2) {
    }

    @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerTitleView
    /* renamed from: b */
    public void mo8976b(int i, int i2, float f, boolean z) {
        if (f >= this.f1950d) {
            setTextColor(this.f1909c);
        } else {
            setTextColor(this.f1908b);
        }
    }

    public float getChangePercent() {
        return this.f1950d;
    }

    public void setChangePercent(float f) {
        this.f1950d = f;
    }
}
