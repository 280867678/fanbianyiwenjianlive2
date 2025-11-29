package com.seven.movie.pay.mvp.presenter;

import android.content.Context;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.pay.bean.rep.PaymentResultp;
import com.seven.movie.pay.mvp.contract.VipPayContract.View;

class VipPayPresenter$11 extends ResultHandleSubscriber<PaymentResultp> {
    final /* synthetic */ VipPayPresenter this$0;

    VipPayPresenter$11(VipPayPresenter vipPayPresenter, Context context) {
        this.this$0 = vipPayPresenter;
        super(context);
    }

    public void onSuccessHandler(PaymentResultp paymentResultp) throws Exception {
        if (paymentResultp == null) {
            return;
        }
        if (paymentResultp.isSuc() || paymentResultp.isFail()) {
            if (VipPayPresenter.access$5900(this.this$0) != null) {
                VipPayPresenter.access$5900(this.this$0).cancelTime();
            }
            if (paymentResultp.isSuc() != null) {
                if (this.this$0.isLive() != null) {
                    VipPayPresenter.access$6000(this.this$0).updateLiveBalance();
                }
                ((View) VipPayPresenter.access$6100(this.this$0)).paySuccess();
                return;
            }
            ((View) VipPayPresenter.access$6200(this.this$0)).payFailure();
        }
    }
}
