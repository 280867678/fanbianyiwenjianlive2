package com.seven.movie.player.mvp.ui.playercontroller.page;

import com.seven.movie.commondata.entity.PagerData;
import com.seven.movie.player.mvp.ui.playercontroller.AnimEndCallBack;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$PlayerPageManager$x5zLqbjR1izoUUvUzvPe7_FlDco implements AnimEndCallBack {
    private final /* synthetic */ PlayerPageManager f$0;
    private final /* synthetic */ PagerData f$1;

    public /* synthetic */ -$$Lambda$PlayerPageManager$x5zLqbjR1izoUUvUzvPe7_FlDco(PlayerPageManager playerPageManager, PagerData pagerData) {
        this.f$0 = playerPageManager;
        this.f$1 = pagerData;
    }

    public final void onAnimEnd() {
        this.f$0.lambda$showAsActivity$2$PlayerPageManager(this.f$1);
    }
}
