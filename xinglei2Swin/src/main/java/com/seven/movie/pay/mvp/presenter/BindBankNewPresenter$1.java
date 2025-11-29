package com.seven.movie.pay.mvp.presenter;

import android.content.Context;
import android.text.TextUtils;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.pay.bean.rep.BindBankAlipayInfop;
import com.seven.movie.pay.mvp.contract.BindBankNewContract.View;

class BindBankNewPresenter$1 extends ResultHandleSubscriber<BindBankAlipayInfop> {
    final /* synthetic */ BindBankNewPresenter this$0;

    BindBankNewPresenter$1(BindBankNewPresenter bindBankNewPresenter, Context context) {
        this.this$0 = bindBankNewPresenter;
        super(context);
    }

    public void onSuccessHandler(BindBankAlipayInfop bindBankAlipayInfop) throws Exception {
        if (bindBankAlipayInfop == null) {
            return;
        }
        if (TextUtils.isEmpty(bindBankAlipayInfop.getBankAccount())) {
            ((View) BindBankNewPresenter.access$300(this.this$0)).showUnBindBank();
            return;
        }
        ((View) BindBankNewPresenter.access$000(this.this$0)).showBindBank(bindBankAlipayInfop);
        ((View) BindBankNewPresenter.access$200(this.this$0)).setBindInfo(BindBankNewPresenter.access$100(this.this$0));
    }

    public void onErrorHandlerCode(String str) {
        super.onErrorHandlerCode(str);
        ((View) BindBankNewPresenter.access$400(this.this$0)).showErrorView();
    }
}
