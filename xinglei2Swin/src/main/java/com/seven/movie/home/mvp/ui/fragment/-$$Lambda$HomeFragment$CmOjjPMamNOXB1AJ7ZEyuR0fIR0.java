package com.seven.movie.home.mvp.ui.fragment;

import com.seven.movie.commonres.widget.marquee.MarqueeItemClick;
import com.seven.movie.commonservice.cache.entity.SessionNotice;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$HomeFragment$CmOjjPMamNOXB1AJ7ZEyuR0fIR0 implements MarqueeItemClick {
    private final /* synthetic */ HomeFragment f$0;

    public /* synthetic */ -$$Lambda$HomeFragment$CmOjjPMamNOXB1AJ7ZEyuR0fIR0(HomeFragment homeFragment) {
        this.f$0 = homeFragment;
    }

    public final void onItemClick(Object obj, int i) {
        this.f$0.lambda$showTopNotice$1$HomeFragment((SessionNotice) obj, i);
    }
}
