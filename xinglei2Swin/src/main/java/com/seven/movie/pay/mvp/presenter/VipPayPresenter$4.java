package com.seven.movie.pay.mvp.presenter;

import android.content.Context;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.pay.mvp.contract.VipPayContract.View;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigResponse;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigResponse.AmountListBean;
import java.util.ArrayList;

class VipPayPresenter$4 extends ResultHandleSubscriber<LiveConfigResponse> {
    final /* synthetic */ VipPayPresenter this$0;

    VipPayPresenter$4(VipPayPresenter vipPayPresenter, Context context) {
        this.this$0 = vipPayPresenter;
        super(context);
    }

    public void onSuccessHandler(LiveConfigResponse liveConfigResponse) throws Exception {
        if (liveConfigResponse == null || liveConfigResponse.getAmountList() == null || liveConfigResponse.getAmountList().size() <= 0) {
            ((View) VipPayPresenter.access$3100(this.this$0)).setLiveList(new ArrayList());
            ((View) VipPayPresenter.access$3200(this.this$0)).setDefualtPrice(0, 0, false, true);
            ((View) VipPayPresenter.access$3300(this.this$0)).setPayMentData(new ArrayList());
            this.this$0.getPaymentTypes(0);
        } else {
            liveConfigResponse = VipPayPresenter.access$100(this.this$0).getHandleLiveConfigInfo(liveConfigResponse);
            AmountListBean amountListBean = (AmountListBean) liveConfigResponse.getAmountList().get(0);
            ((View) VipPayPresenter.access$2800(this.this$0)).setDefualtId(amountListBean.getId(), 0);
            this.this$0.getPaymentTypes(amountListBean.getRealAmount());
            ((View) VipPayPresenter.access$2900(this.this$0)).setLiveList(liveConfigResponse.getAmountList());
            ((View) VipPayPresenter.access$3000(this.this$0)).setDefualtPrice(amountListBean.getRealAmount(), amountListBean.getGiveAwayQuantity(), amountListBean.isHasFirstPay(), amountListBean.isMoney());
        }
        View view = (View) VipPayPresenter.access$3400(this.this$0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(liveConfigResponse.getDepositBalance());
        stringBuilder.append("");
        view.setMoney(stringBuilder.toString());
    }

    public void onErrorHandlerCode(String str) {
        super.onErrorHandlerCode(str);
        ((View) VipPayPresenter.access$3500(this.this$0)).setLiveList(new ArrayList());
        ((View) VipPayPresenter.access$3600(this.this$0)).setDefualtPrice(0, 0, false, true);
        ((View) VipPayPresenter.access$3700(this.this$0)).setPayMentData(new ArrayList());
        this.this$0.getPaymentTypes(0);
    }
}
