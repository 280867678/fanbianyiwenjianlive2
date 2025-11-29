package com.seven.movie.player.mvp.presenter;

import android.content.Context;
import com.common.use.util.ToastUtils;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.player.mvp.contract.HPlayerContract$View;

class HPlayerPresenter$6 extends ResultHandleSubscriber {
    final /* synthetic */ HPlayerPresenter this$0;

    HPlayerPresenter$6(HPlayerPresenter hPlayerPresenter, Context context) {
        this.this$0 = hPlayerPresenter;
        super(context);
    }

    public void onSuccessHandler(Object obj) {
        ((HPlayerContract$View) HPlayerPresenter.access$1100(this.this$0)).doFeedBackSuccess(obj);
    }

    public void onErrorHandlerMsg(String str) {
        ToastUtils.showShort(str);
    }
}
