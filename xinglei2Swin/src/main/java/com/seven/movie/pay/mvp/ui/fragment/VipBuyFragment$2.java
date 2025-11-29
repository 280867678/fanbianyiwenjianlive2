package com.seven.movie.pay.mvp.ui.fragment;

import com.seven.movie.pay.mvp.presenter.VipBuyPresenter;

class VipBuyFragment$2 implements Runnable {
    final /* synthetic */ VipBuyFragment this$0;

    VipBuyFragment$2(VipBuyFragment vipBuyFragment) {
        this.this$0 = vipBuyFragment;
    }

    public void run() {
        this.this$0.rlBg.setVisibility(0);
        ((VipBuyPresenter) VipBuyFragment.access$000(this.this$0)).init(this.this$0.getArguments());
    }
}
