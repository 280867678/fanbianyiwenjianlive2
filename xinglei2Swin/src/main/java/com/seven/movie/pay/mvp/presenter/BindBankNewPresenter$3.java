package com.seven.movie.pay.mvp.presenter;

import android.content.Context;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.pay.mvp.contract.BindBankNewContract.View;

class BindBankNewPresenter$3 extends ResultHandleSubscriber {
    final /* synthetic */ BindBankNewPresenter this$0;

    BindBankNewPresenter$3(BindBankNewPresenter bindBankNewPresenter, Context context) {
        this.this$0 = bindBankNewPresenter;
        super(context);
    }

    public void onSuccessHandler(Object obj) throws Exception {
        ((View) BindBankNewPresenter.access$600(this.this$0)).bindSuccess();
    }
}
