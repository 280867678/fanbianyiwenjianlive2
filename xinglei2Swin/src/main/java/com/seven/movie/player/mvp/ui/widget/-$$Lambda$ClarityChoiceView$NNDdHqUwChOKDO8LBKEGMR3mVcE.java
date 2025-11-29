package com.seven.movie.player.mvp.ui.widget;

import com.seven.movie.commonservice.ad.bean.ResourceEntity;
import com.seven.movie.player.mvp.ui.adapter.ResolutionAdapter.ResolutionClickListener;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$ClarityChoiceView$NNDdHqUwChOKDO8LBKEGMR3mVcE implements ResolutionClickListener {
    private final /* synthetic */ ClarityChoiceView f$0;

    public /* synthetic */ -$$Lambda$ClarityChoiceView$NNDdHqUwChOKDO8LBKEGMR3mVcE(ClarityChoiceView clarityChoiceView) {
        this.f$0 = clarityChoiceView;
    }

    public final void onResolutionItemClick(boolean z, int i, ResourceEntity resourceEntity) {
        this.f$0.lambda$initRecyclerView$0$ClarityChoiceView(z, i, resourceEntity);
    }
}
