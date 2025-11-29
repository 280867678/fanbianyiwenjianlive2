package com.slzhibo.library.ui.view.headview;

import android.view.View;
import android.widget.ImageView;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.ui.view.widget.bgabanner.BGABanner;
import com.slzhibo.library.ui.view.widget.bgabanner.BGABanner.Adapter;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$MLFriendsHeadView$whXLDHuHnHTRXRccqKgrrfoC9N4 implements Adapter {
    private final /* synthetic */ MLFriendsHeadView f$0;

    public /* synthetic */ -$$Lambda$MLFriendsHeadView$whXLDHuHnHTRXRccqKgrrfoC9N4(MLFriendsHeadView mLFriendsHeadView) {
        this.f$0 = mLFriendsHeadView;
    }

    public final void fillBannerItem(BGABanner bGABanner, View view, Object obj, int i) {
        this.f$0.lambda$initBannerData$4$MLFriendsHeadView(bGABanner, (ImageView) view, (BannerEntity) obj, i);
    }
}
