package com.seven.movie.pay.mvp.presenter;

import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.user.bean.PaymentTypep;
import com.seven.movie.pay.mvp.contract.SelectPayContract.View;

class SelectPayPresenter$1 implements NetModelCallback<PaymentTypep> {
    final /* synthetic */ SelectPayPresenter this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    SelectPayPresenter$1(SelectPayPresenter selectPayPresenter) {
        this.this$0 = selectPayPresenter;
    }

    public void onSuccess(PaymentTypep paymentTypep) {
        if (paymentTypep == null || paymentTypep.getPayTypes() == null || paymentTypep.getPayTypes().size() <= 0) {
            ((View) SelectPayPresenter.access$200(this.this$0)).showNewEmptyView();
            return;
        }
        ((View) SelectPayPresenter.access$000(this.this$0)).setData(paymentTypep.getPayTypes());
        ((View) SelectPayPresenter.access$100(this.this$0)).showData();
    }

    public void onFail(String str) {
        ((View) SelectPayPresenter.access$300(this.this$0)).showNewErrorView();
    }
}
