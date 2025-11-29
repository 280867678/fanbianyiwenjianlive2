package com.seven.movie.pay.mvp.presenter;

import android.content.Context;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.pay.bean.rep.CaseInp;
import com.seven.movie.pay.mvp.contract.BindBankNewContract.View;

class BindBankNewPresenter$4 extends ResultHandleSubscriber<CaseInp> {
    final /* synthetic */ BindBankNewPresenter this$0;

    BindBankNewPresenter$4(BindBankNewPresenter bindBankNewPresenter, Context context) {
        this.this$0 = bindBankNewPresenter;
        super(context);
    }

    public void onSuccessHandler(CaseInp caseInp) throws Exception {
        ((View) BindBankNewPresenter.access$700(this.this$0)).setCaseInSuccess();
    }

    public void onSuccessMsg(String str) {
        this.this$0.showSuccessDialog();
    }
}
