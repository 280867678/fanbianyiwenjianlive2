package com.seven.movie.pay.mvp.presenter;

import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.user.bean.PaymentTypep;
import com.seven.movie.pay.mvp.contract.VipPayContract.View;
import com.seven.movie.pay.mvp.ui.adapter.SelectPayAdapter;

class VipPayPresenter$9 implements NetModelCallback<PaymentTypep> {
    final /* synthetic */ VipPayPresenter this$0;
    final /* synthetic */ int val$id;
    final /* synthetic */ int val$price;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    VipPayPresenter$9(VipPayPresenter vipPayPresenter, int i, int i2) {
        this.this$0 = vipPayPresenter;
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
            this.this$0.setUserInfo(this.val$price, this.val$id);
        } else {
            ((View) VipPayPresenter.access$5600(this.this$0)).showMessage("功能未开启,请稍后尝试");
        }
    }

    public void onFail(String str) {
        ((View) VipPayPresenter.access$5700(this.this$0)).showMessage("功能未开启,请稍后尝试");
    }
}
