package com.seven.movie.pay.mvp.presenter;

import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.user.bean.PaymentTypep;
import com.seven.movie.pay.mvp.contract.VipPayContract.View;

class VipPayPresenter$2 implements NetModelCallback<PaymentTypep> {
    final /* synthetic */ VipPayPresenter this$0;
    final /* synthetic */ int val$price;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    VipPayPresenter$2(VipPayPresenter vipPayPresenter, int i) {
        this.this$0 = vipPayPresenter;
        this.val$price = i;
    }

    public void onSuccess(PaymentTypep paymentTypep) {
        VipPayPresenter vipPayPresenter = this.this$0;
        VipPayPresenter.access$1102(vipPayPresenter, VipPayPresenter.access$100(vipPayPresenter).getPaymentType(paymentTypep));
        if (this.this$0.isWalletPay() != null) {
            paymentTypep = this.this$0;
            paymentTypep.handleWalletGoodsList(VipPayPresenter.access$1200(paymentTypep), VipPayPresenter.access$1100(this.this$0));
            return;
        }
        ((View) VipPayPresenter.access$1300(this.this$0)).setPayMentData(this.this$0.getPayment(this.val$price));
        View view = (View) VipPayPresenter.access$1400(this.this$0);
        vipPayPresenter = this.this$0;
        view.setEnableBtn(vipPayPresenter.isSelectPayment(vipPayPresenter.getPayment(this.val$price)));
    }

    public void onFail(String str) {
        if (this.this$0.isWalletPay() != null) {
            this.this$0.handleWalletGoodsList(null, null);
            return;
        }
        ((View) VipPayPresenter.access$1500(this.this$0)).setPayMentData(this.this$0.getPayment(0));
        View view = (View) VipPayPresenter.access$1600(this.this$0);
        VipPayPresenter vipPayPresenter = this.this$0;
        view.setEnableBtn(vipPayPresenter.isSelectPayment(vipPayPresenter.getPayment(0)));
    }
}
