package com.slzhibo.library.ui.view.custom;

import android.view.View;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.ui.view.widget.bgabanner.BGABanner;
import com.slzhibo.library.ui.view.widget.bgabanner.BGABanner.Delegate;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$LiveAdBannerBottomView$it64DhXhgnycPP1JIFZErXdEnyc implements Delegate {
    private final /* synthetic */ LiveAdBannerBottomView f$0;

    public /* synthetic */ -$$Lambda$LiveAdBannerBottomView$it64DhXhgnycPP1JIFZErXdEnyc(LiveAdBannerBottomView liveAdBannerBottomView) {
        this.f$0 = liveAdBannerBottomView;
    }

    public final void onBannerItemClick(BGABanner bGABanner, View view, Object obj, int i) {
        this.f$0.lambda$initAdBannerImages$3$LiveAdBannerBottomView(bGABanner, view, (BannerEntity) obj, i);
    }
}
