package com.slzhibo.library.ui.view.custom;

import com.slzhibo.library.utils.live.SimpleRxObserver;

class AnchorLiveEndView$1 extends SimpleRxObserver<Boolean> {
    final /* synthetic */ AnchorLiveEndView this$0;

    AnchorLiveEndView$1(AnchorLiveEndView anchorLiveEndView) {
        this.this$0 = anchorLiveEndView;
    }

    public void accept(Boolean bool) {
        AnchorLiveEndView.access$000(this.this$0).setEnabled(bool.booleanValue());
    }
}
