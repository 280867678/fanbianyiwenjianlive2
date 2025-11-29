package com.slzhibo.library.ui.view.gift.giftpanel;

import android.view.View;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$BackpackPanelControl$vq9ULIWnwUMswu4o3a-7NmznIow implements OnItemClickListener {
    private final /* synthetic */ BackpackPanelControl f$0;
    private final /* synthetic */ BackpackAdapter f$1;

    public /* synthetic */ -$$Lambda$BackpackPanelControl$vq9ULIWnwUMswu4o3a-7NmznIow(BackpackPanelControl backpackPanelControl, BackpackAdapter backpackAdapter) {
        this.f$0 = backpackPanelControl;
        this.f$1 = backpackAdapter;
    }

    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        this.f$0.lambda$viewPagerItem$0$BackpackPanelControl(this.f$1, baseQuickAdapter, view, i);
    }
}
