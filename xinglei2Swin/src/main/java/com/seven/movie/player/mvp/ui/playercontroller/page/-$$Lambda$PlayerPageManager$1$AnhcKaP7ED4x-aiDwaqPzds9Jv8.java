package com.seven.movie.player.mvp.ui.playercontroller.page;

import com.seven.movie.commondata.entity.PagerData;
import com.seven.movie.player.mvp.ui.playercontroller.AnimEndCallBack;
import com.seven.movie.player.mvp.ui.playercontroller.page.PlayerPageManager.AnonymousClass1;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$PlayerPageManager$1$AnhcKaP7ED4x-aiDwaqPzds9Jv8 implements AnimEndCallBack {
    private final /* synthetic */ AnonymousClass1 f$0;
    private final /* synthetic */ PagerData f$1;

    public /* synthetic */ -$$Lambda$PlayerPageManager$1$AnhcKaP7ED4x-aiDwaqPzds9Jv8(AnonymousClass1 anonymousClass1, PagerData pagerData) {
        this.f$0 = anonymousClass1;
        this.f$1 = pagerData;
    }

    public final void onAnimEnd() {
        this.f$0.lambda$run$0$PlayerPageManager$1(this.f$1);
    }
}
