package com.seven.movie.pay.mvp.presenter;

import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.user.bean.PaymentTypep;
import com.seven.movie.pay.mvp.contract.SelectPayContract.View;
import com.seven.movie.pay.mvp.ui.adapter.SelectPayAdapter;

class SelectPayPresenter$6 implements NetModelCallback<PaymentTypep> {
    final /* synthetic */ SelectPayPresenter this$0;
    final /* synthetic */ int val$id;
    final /* synthetic */ int val$price;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    SelectPayPresenter$6(SelectPayPresenter selectPayPresenter, int i, int i2) {
        this.this$0 = selectPayPresenter;
        this.val$price = i;
        this.val$id = i2;
    }

    public void onSuccess(PaymentTypep paymentTypep) {
        if (!(paymentTypep == null || paymentTypep.getPayTypes() == null || paymentTypep.getPayTypes().size() <= 0)) {
            for (String equals : paymentTypep.getPayTypes()) {
                if (SelectPayAdapter.AGENT.equals(equals)) {
                    paymentTypep = true;
                    break;
                }
            }
        }
        paymentTypep = null;
        if (paymentTypep != null) {
            this.this$0.setUserInfo(SessionManager.getDefault().getSessionUser(), this.val$price, this.val$id);
        } else {
            ((View) SelectPayPresenter.access$1500(this.this$0)).showMessage("功能未开启,请稍后尝试");
        }
    }

    public void onFail(String str) {
        ((View) SelectPayPresenter.access$1600(this.this$0)).showMessage("功能未开启,请稍后尝试");
    }
}
