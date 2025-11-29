package com.slzhibo.library.ui.view.gift.giftpanel;

import android.view.View;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$GiftPanelControl$IJhtFi6NZxbAl5nsuCmfBYC6-CY implements OnItemClickListener {
    private final /* synthetic */ GiftPanelControl f$0;
    private final /* synthetic */ GiftAdapter f$1;

    public /* synthetic */ -$$Lambda$GiftPanelControl$IJhtFi6NZxbAl5nsuCmfBYC6-CY(GiftPanelControl giftPanelControl, GiftAdapter giftAdapter) {
        this.f$0 = giftPanelControl;
        this.f$1 = giftAdapter;
    }

    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        this.f$0.lambda$viewPagerItem$0$GiftPanelControl(this.f$1, baseQuickAdapter, view, i);
    }
}
