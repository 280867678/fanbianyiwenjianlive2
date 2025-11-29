package com.slzhibo.library.ui.view.custom;

import android.view.View;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.ui.view.widget.bgabanner.BGABanner;
import com.slzhibo.library.ui.view.widget.bgabanner.BGABanner.Delegate;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$LiveAdBannerView$6F313ZVDFDc9mWtf6QPtYLP5k5s implements Delegate {
    private final /* synthetic */ LiveAdBannerView f$0;

    public /* synthetic */ -$$Lambda$LiveAdBannerView$6F313ZVDFDc9mWtf6QPtYLP5k5s(LiveAdBannerView liveAdBannerView) {
        this.f$0 = liveAdBannerView;
    }

    public final void onBannerItemClick(BGABanner bGABanner, View view, Object obj, int i) {
        this.f$0.lambda$initAdBannerImages$4$LiveAdBannerView(bGABanner, view, (BannerEntity) obj, i);
    }
}
