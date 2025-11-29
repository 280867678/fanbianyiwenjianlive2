package com.seven.movie.pay.mvp.presenter;

import android.content.Context;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.pay.mvp.contract.BindAlipayNewContract.View;

class BindAlipayNewPresenter$2 extends ResultHandleSubscriber {
    final /* synthetic */ BindAlipayNewPresenter this$0;

    BindAlipayNewPresenter$2(BindAlipayNewPresenter bindAlipayNewPresenter, Context context) {
        this.this$0 = bindAlipayNewPresenter;
        super(context);
    }

    public void onSuccessHandler(Object obj) throws Exception {
        ((View) BindAlipayNewPresenter.access$500(this.this$0)).bindSuccess();
    }
}
