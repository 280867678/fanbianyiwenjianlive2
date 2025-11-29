package com.seven.movie.pay.mvp.presenter;

import android.content.Context;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.pay.bean.rep.PayResultp;
import com.seven.movie.pay.mvp.contract.SelectPayContract.View;

class SelectPayPresenter$2 extends ResultHandleSubscriber<PayResultp> {
    final /* synthetic */ SelectPayPresenter this$0;
    final /* synthetic */ int val$type;

    SelectPayPresenter$2(SelectPayPresenter selectPayPresenter, Context context, int i) {
        this.this$0 = selectPayPresenter;
        this.val$type = i;
        super(context);
    }

    public void onSuccessHandler(PayResultp payResultp) throws Exception {
        SelectPayPresenter.access$402(this.this$0, payResultp);
        if (this.val$type == 4) {
            ((View) SelectPayPresenter.access$600(this.this$0)).balancePay(SelectPayPresenter.access$500(this.this$0));
        } else if (payResultp != null) {
            if (SelectPayPresenter.access$500(this.this$0) != null) {
                payResultp.setPrice(SelectPayPresenter.access$500(this.this$0).getBuyPrice());
            }
            payResultp.setType(this.val$type);
            payResultp.setPayType(SelectPayPresenter.CHARGE_LIVE);
            ((View) SelectPayPresenter.access$700(this.this$0)).otherPay(payResultp);
        }
    }
}
