package com.seven.movie.player.mvp.presenter;

import android.content.Context;
import com.common.use.util.ToastUtils;
import com.seven.movie.common.net.ResultHandleSubscriber;

class HPlayerPresenter$7 extends ResultHandleSubscriber {
    final /* synthetic */ HPlayerPresenter this$0;

    public void onSuccessHandler(Object obj) {
    }

    HPlayerPresenter$7(HPlayerPresenter hPlayerPresenter, Context context) {
        this.this$0 = hPlayerPresenter;
        super(context);
    }

    public void onErrorHandlerMsg(String str) {
        ToastUtils.showShort(str);
    }
}
