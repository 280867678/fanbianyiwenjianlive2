package com.seven.movie.agent.mvp.ui.fragment;

import com.seven.movie.agent.mvp.presenter.UniversalPromotionMainPresenter;

class UniversalPromotionMainFragment$2 implements Runnable {
    final /* synthetic */ UniversalPromotionMainFragment this$0;

    UniversalPromotionMainFragment$2(UniversalPromotionMainFragment universalPromotionMainFragment) {
        this.this$0 = universalPromotionMainFragment;
    }

    public void run() {
        UniversalPromotionMainFragment.access$000(this.this$0).setVisibility(0);
        ((UniversalPromotionMainPresenter) UniversalPromotionMainFragment.access$100(this.this$0)).init(this.this$0.getArguments());
    }
}
