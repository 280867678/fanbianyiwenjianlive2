package com.slzhibo.library.ui.fragment;

import androidx.recyclerview.widget.GridLayoutManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.SpanSizeLookup;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$MLHomeNearbyFragment$Zt25h0UK3DTP8e8kbBd8zmjtIYA implements SpanSizeLookup {
    private final /* synthetic */ MLHomeNearbyFragment f$0;
    private final /* synthetic */ boolean f$1;

    public /* synthetic */ -$$Lambda$MLHomeNearbyFragment$Zt25h0UK3DTP8e8kbBd8zmjtIYA(MLHomeNearbyFragment mLHomeNearbyFragment, boolean z) {
        this.f$0 = mLHomeNearbyFragment;
        this.f$1 = z;
    }

    public final int getSpanSize(GridLayoutManager gridLayoutManager, int i) {
        return this.f$0.lambda$onDataListSuccess$5$MLHomeNearbyFragment(this.f$1, gridLayoutManager, i);
    }
}
