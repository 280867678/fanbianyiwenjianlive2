package com.seven.movie.pay.mvp.presenter;

import android.content.Context;
import android.text.TextUtils;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.pay.bean.rep.BindBankAlipayInfop;
import com.seven.movie.pay.mvp.contract.BindAlipayNewContract.View;

class BindAlipayNewPresenter$1 extends ResultHandleSubscriber<BindBankAlipayInfop> {
    final /* synthetic */ BindAlipayNewPresenter this$0;

    BindAlipayNewPresenter$1(BindAlipayNewPresenter bindAlipayNewPresenter, Context context) {
        this.this$0 = bindAlipayNewPresenter;
        super(context);
    }

    public void onSuccessHandler(BindBankAlipayInfop bindBankAlipayInfop) throws Exception {
        if (bindBankAlipayInfop == null) {
            return;
        }
        if (TextUtils.isEmpty(bindBankAlipayInfop.getAlipayAccount())) {
            ((View) BindAlipayNewPresenter.access$300(this.this$0)).showUnBindBank();
            return;
        }
        ((View) BindAlipayNewPresenter.access$000(this.this$0)).showBindAlipay(bindBankAlipayInfop);
        ((View) BindAlipayNewPresenter.access$200(this.this$0)).setBindInfo(BindAlipayNewPresenter.access$100(this.this$0));
    }

    public void onErrorHandlerCode(String str) {
        super.onErrorHandlerCode(str);
        ((View) BindAlipayNewPresenter.access$400(this.this$0)).showErrorView();
    }
}
