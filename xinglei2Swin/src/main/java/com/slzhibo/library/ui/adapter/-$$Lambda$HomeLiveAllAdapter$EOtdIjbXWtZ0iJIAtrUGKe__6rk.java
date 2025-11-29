package com.slzhibo.library.ui.adapter;

import android.view.View;
import android.widget.ImageView;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.ui.view.widget.bgabanner.BGABanner;
import com.slzhibo.library.ui.view.widget.bgabanner.BGABanner.Delegate;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$HomeLiveAllAdapter$EOtdIjbXWtZ0iJIAtrUGKe__6rk implements Delegate {
    private final /* synthetic */ HomeLiveAllAdapter f$0;

    public /* synthetic */ -$$Lambda$HomeLiveAllAdapter$EOtdIjbXWtZ0iJIAtrUGKe__6rk(HomeLiveAllAdapter homeLiveAllAdapter) {
        this.f$0 = homeLiveAllAdapter;
    }

    public final void onBannerItemClick(BGABanner bGABanner, View view, Object obj, int i) {
        this.f$0.lambda$convert$4$HomeLiveAllAdapter(bGABanner, (ImageView) view, (BannerEntity) obj, i);
    }
}
