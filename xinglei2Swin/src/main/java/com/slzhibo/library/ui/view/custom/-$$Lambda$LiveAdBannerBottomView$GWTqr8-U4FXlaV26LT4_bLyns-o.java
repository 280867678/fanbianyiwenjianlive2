package com.slzhibo.library.ui.view.custom;

import android.view.View;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.ui.view.widget.bgabanner.BGABanner;
import com.slzhibo.library.ui.view.widget.bgabanner.BGABanner.Adapter;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$LiveAdBannerBottomView$GWTqr8-U4FXlaV26LT4_bLyns-o implements Adapter {
    private final /* synthetic */ LiveAdBannerBottomView f$0;
    private final /* synthetic */ String f$1;
    private final /* synthetic */ String f$2;

    public /* synthetic */ -$$Lambda$LiveAdBannerBottomView$GWTqr8-U4FXlaV26LT4_bLyns-o(LiveAdBannerBottomView liveAdBannerBottomView, String str, String str2) {
        this.f$0 = liveAdBannerBottomView;
        this.f$1 = str;
        this.f$2 = str2;
    }

    public final void fillBannerItem(BGABanner bGABanner, View view, Object obj, int i) {
        this.f$0.lambda$initAdBannerImages$2$LiveAdBannerBottomView(this.f$1, this.f$2, bGABanner, view, (BannerEntity) obj, i);
    }
}
