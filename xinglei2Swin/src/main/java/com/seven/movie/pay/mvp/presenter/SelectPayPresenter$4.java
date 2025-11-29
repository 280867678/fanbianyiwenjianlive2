package com.seven.movie.pay.mvp.presenter;

import android.content.Context;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.pay.bean.rep.PaymentResultp;
import com.seven.movie.pay.mvp.contract.SelectPayContract.View;

class SelectPayPresenter$4 extends ResultHandleSubscriber<PaymentResultp> {
    final /* synthetic */ SelectPayPresenter this$0;

    public void onErrorHandlerMsg(String str) {
    }

    SelectPayPresenter$4(SelectPayPresenter selectPayPresenter, Context context) {
        this.this$0 = selectPayPresenter;
        super(context);
    }

    public void onSuccessHandler(PaymentResultp paymentResultp) throws Exception {
        if (paymentResultp == null) {
            return;
        }
        if (paymentResultp.isSuc() || paymentResultp.isFail()) {
            if (SelectPayPresenter.access$1000(this.this$0) != null) {
                SelectPayPresenter.access$1000(this.this$0).cancel();
            }
            if (paymentResultp.isSuc() != null) {
                ((View) SelectPayPresenter.access$1100(this.this$0)).paySuccess();
            } else {
                ((View) SelectPayPresenter.access$1200(this.this$0)).payFailure();
            }
        }
    }

    public void onErrorHandlerCode(String str) {
        super.onErrorHandlerCode(str);
    }
}
