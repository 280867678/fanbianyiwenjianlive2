package com.seven.movie.lvideo.mvp.presenter;

import com.seven.movie.lvideo.mvp.contract.LVAttentionContract$View;

class LVAttentionPresenter$1 implements Runnable {
    final /* synthetic */ LVAttentionPresenter this$0;

    LVAttentionPresenter$1(LVAttentionPresenter lVAttentionPresenter) {
        this.this$0 = lVAttentionPresenter;
    }

    public void run() {
        if (LVAttentionPresenter.access$000(this.this$0) != null) {
            ((LVAttentionContract$View) LVAttentionPresenter.access$100(this.this$0)).showCurrentPosition();
        }
    }
}
