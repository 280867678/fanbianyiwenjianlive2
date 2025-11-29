package com.seven.movie.pay.mvp.presenter;

import android.content.Context;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.pay.mvp.contract.VipPayContract.View;
import com.seven.movie.pay.mvp.model.entity.rep.ExChangeInfop;
import com.seven.movie.pay.mvp.model.entity.rep.ExchangeCodep;
import java.util.ArrayList;

class VipPayPresenter$1 extends ResultHandleSubscriber<ExChangeInfop> {
    final /* synthetic */ VipPayPresenter this$0;

    VipPayPresenter$1(VipPayPresenter vipPayPresenter, Context context) {
        this.this$0 = vipPayPresenter;
        super(context);
    }

    public void onSuccessHandler(ExChangeInfop exChangeInfop) throws Exception {
        ((View) VipPayPresenter.access$000(this.this$0)).hiddenLoading();
        if (exChangeInfop == null || exChangeInfop.getAgentGoodsDTOList() == null || exChangeInfop.getAgentGoodsDTOList().size() <= 0) {
            ((View) VipPayPresenter.access$500(this.this$0)).setGoodsList(new ArrayList());
            ((View) VipPayPresenter.access$600(this.this$0)).setDefualtPrice(0, 0, false, false);
            ((View) VipPayPresenter.access$700(this.this$0)).setPayMentData(new ArrayList());
            this.this$0.getPaymentTypes(0);
            return;
        }
        exChangeInfop = VipPayPresenter.access$100(this.this$0).getHandleExchangeInfo(exChangeInfop);
        ExchangeCodep exchangeCodep = (ExchangeCodep) exChangeInfop.getAgentGoodsDTOList().get(0);
        ((View) VipPayPresenter.access$200(this.this$0)).setDefualtId(exchangeCodep.getId(), 0);
        this.this$0.getPaymentTypes(exchangeCodep.getDiscountPrice() * exchangeCodep.getAgentNumber());
        ((View) VipPayPresenter.access$300(this.this$0)).setGoodsList(exChangeInfop.getAgentGoodsDTOList());
        ((View) VipPayPresenter.access$400(this.this$0)).setDefualtPrice(exchangeCodep.getDiscountPrice() * exchangeCodep.getAgentNumber(), exchangeCodep.getGiveAwayQuantity(), exchangeCodep.isHasFirstPay(), exchangeCodep.isMoney());
    }

    public void onErrorHandlerCode(String str) {
        super.onErrorHandlerCode(str);
        ((View) VipPayPresenter.access$800(this.this$0)).setGoodsList(new ArrayList());
        ((View) VipPayPresenter.access$900(this.this$0)).setDefualtPrice(0, 0, false, false);
        ((View) VipPayPresenter.access$1000(this.this$0)).setPayMentData(new ArrayList());
        this.this$0.getPaymentTypes(0);
    }
}
