package com.seven.movie.home.mvp.ui.fragment;

import android.view.View;
import com.seven.movie.commonres.widget.marquee.MarqueeProvider;
import com.seven.movie.commonres.widget.marquee.MarqueeProvider.-CC;
import com.seven.movie.commonservice.cache.entity.SessionNotice;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$HomeFragment$ri4x_ozkGCe0p8r8fFAzn4KzNts implements MarqueeProvider {
    private final /* synthetic */ HomeFragment f$0;

    public /* synthetic */ -$$Lambda$HomeFragment$ri4x_ozkGCe0p8r8fFAzn4KzNts(HomeFragment homeFragment) {
        this.f$0 = homeFragment;
    }

    public /* synthetic */ View providerItemView() {
        return -CC.$default$providerItemView(this);
    }

    public final void setUpItem(Object obj, View view, int i) {
        this.f$0.lambda$showTopNotice$0$HomeFragment((SessionNotice) obj, view, i);
    }
}
