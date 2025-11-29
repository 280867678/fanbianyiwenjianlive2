package com.seven.movie.lvideo.mvp.presenter;

import com.lxj.xpopup.interfaces.SimpleCallback;

class BaseLVideoPresenter$8 extends SimpleCallback {
    final /* synthetic */ BaseLVideoPresenter this$0;

    BaseLVideoPresenter$8(BaseLVideoPresenter baseLVideoPresenter) {
        this.this$0 = baseLVideoPresenter;
    }

    public void onDismiss() {
        BaseLVideoPresenter baseLVideoPresenter = this.this$0;
        if (baseLVideoPresenter.showCompleteVip) {
            baseLVideoPresenter.showCompleteVip = false;
            baseLVideoPresenter.onCompletion(baseLVideoPresenter.curLVideoPage);
        }
    }
}
