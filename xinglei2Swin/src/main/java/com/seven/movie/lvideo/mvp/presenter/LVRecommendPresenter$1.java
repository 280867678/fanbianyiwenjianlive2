package com.seven.movie.lvideo.mvp.presenter;

import com.seven.movie.lvideo.mvp.contract.LVRecommendContract$View;

class LVRecommendPresenter$1 implements Runnable {
    final /* synthetic */ LVRecommendPresenter this$0;

    LVRecommendPresenter$1(LVRecommendPresenter lVRecommendPresenter) {
        this.this$0 = lVRecommendPresenter;
    }

    public void run() {
        if (LVRecommendPresenter.access$000(this.this$0) != null) {
            ((LVRecommendContract$View) LVRecommendPresenter.access$100(this.this$0)).showCurrentPosition();
        }
    }
}
