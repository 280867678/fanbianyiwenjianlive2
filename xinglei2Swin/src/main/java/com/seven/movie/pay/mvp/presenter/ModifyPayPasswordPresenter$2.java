package com.seven.movie.pay.mvp.presenter;

import android.content.Context;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.pay.mvp.contract.ModifyPayPasswordContract.View;

class ModifyPayPasswordPresenter$2 extends ResultHandleSubscriber {
    final /* synthetic */ ModifyPayPasswordPresenter this$0;

    ModifyPayPasswordPresenter$2(ModifyPayPasswordPresenter modifyPayPasswordPresenter, Context context) {
        this.this$0 = modifyPayPasswordPresenter;
        super(context);
    }

    public void onSuccessHandler(Object obj) throws Exception {
        ((View) ModifyPayPasswordPresenter.access$300(this.this$0)).setSuccess();
    }
}
