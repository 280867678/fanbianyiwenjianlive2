package com.seven.movie.pay.mvp.presenter;

import android.content.Context;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.pay.bean.rep.CaseInp;
import com.seven.movie.pay.mvp.contract.BindAlipayNewContract.View;

class BindAlipayNewPresenter$3 extends ResultHandleSubscriber<CaseInp> {
    final /* synthetic */ BindAlipayNewPresenter this$0;

    BindAlipayNewPresenter$3(BindAlipayNewPresenter bindAlipayNewPresenter, Context context) {
        this.this$0 = bindAlipayNewPresenter;
        super(context);
    }

    public void onSuccessHandler(CaseInp caseInp) throws Exception {
        ((View) BindAlipayNewPresenter.access$600(this.this$0)).setCaseInSuccess();
    }

    public void onSuccessMsg(String str) {
        this.this$0.showSuccessDialog();
    }
}
