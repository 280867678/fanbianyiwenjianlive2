package com.seven.movie.actress.mvp.presenter;

import com.seven.movie.actress.mvp.contract.ActressCollectContract$View;
import com.seven.movie.common.helper.HEditHelper$IOnItemClick;

class ActressCollectPresenter$3 implements HEditHelper$IOnItemClick {
    final /* synthetic */ ActressCollectPresenter this$0;

    ActressCollectPresenter$3(ActressCollectPresenter actressCollectPresenter) {
        this.this$0 = actressCollectPresenter;
    }

    public void onItemClick() {
        ((ActressCollectContract$View) ActressCollectPresenter.access$700(this.this$0)).showItemSelectState();
    }
}
