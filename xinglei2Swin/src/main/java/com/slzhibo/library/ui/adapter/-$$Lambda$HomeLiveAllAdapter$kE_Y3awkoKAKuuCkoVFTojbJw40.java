package com.slzhibo.library.ui.adapter;

import android.view.View;
import android.widget.ImageView;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.ui.view.widget.bgabanner.BGABanner;
import com.slzhibo.library.ui.view.widget.bgabanner.BGABanner.Adapter;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$HomeLiveAllAdapter$kE_Y3awkoKAKuuCkoVFTojbJw40 implements Adapter {
    private final /* synthetic */ HomeLiveAllAdapter f$0;

    public /* synthetic */ -$$Lambda$HomeLiveAllAdapter$kE_Y3awkoKAKuuCkoVFTojbJw40(HomeLiveAllAdapter homeLiveAllAdapter) {
        this.f$0 = homeLiveAllAdapter;
    }

    public final void fillBannerItem(BGABanner bGABanner, View view, Object obj, int i) {
        this.f$0.lambda$convert$0$HomeLiveAllAdapter(bGABanner, (ImageView) view, (BannerEntity) obj, i);
    }
}
