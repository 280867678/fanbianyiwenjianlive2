package com.slzhibo.library.ui.view.headview;

import android.view.View;
import android.widget.ImageView;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.ui.view.widget.bgabanner.BGABanner;
import com.slzhibo.library.ui.view.widget.bgabanner.BGABanner.Delegate;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$MLFriendsHeadView$DgOzMSfppwPrgJqfkrnWse4pLXU implements Delegate {
    private final /* synthetic */ MLFriendsHeadView f$0;

    public /* synthetic */ -$$Lambda$MLFriendsHeadView$DgOzMSfppwPrgJqfkrnWse4pLXU(MLFriendsHeadView mLFriendsHeadView) {
        this.f$0 = mLFriendsHeadView;
    }

    public final void onBannerItemClick(BGABanner bGABanner, View view, Object obj, int i) {
        this.f$0.lambda$initBannerData$5$MLFriendsHeadView(bGABanner, (ImageView) view, (BannerEntity) obj, i);
    }
}
