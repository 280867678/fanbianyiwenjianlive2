package com.slzhibo.library.ui.view.headview;

import android.view.View;
import android.widget.ImageView;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.ui.view.widget.bgabanner.BGABanner;
import com.slzhibo.library.ui.view.widget.bgabanner.BGABanner.Delegate;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$HomeHotHeadView$0EQNBwxLskHrJfu0IfNOWq_7W00 implements Delegate {
    private final /* synthetic */ HomeHotHeadView f$0;

    public /* synthetic */ -$$Lambda$HomeHotHeadView$0EQNBwxLskHrJfu0IfNOWq_7W00(HomeHotHeadView homeHotHeadView) {
        this.f$0 = homeHotHeadView;
    }

    public final void onBannerItemClick(BGABanner bGABanner, View view, Object obj, int i) {
        this.f$0.lambda$initBannerImages$1$HomeHotHeadView(bGABanner, (ImageView) view, (BannerEntity) obj, i);
    }
}
