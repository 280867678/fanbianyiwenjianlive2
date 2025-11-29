package com.seven.movie.pay.mvp.presenter;

import android.content.Context;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.pay.bean.rep.VIPInfop;
import com.seven.movie.commonservice.pay.bean.rep.VIPListInfop;
import com.seven.movie.pay.mvp.contract.VipPayContract.View;
import java.util.ArrayList;

class VipPayPresenter$3 extends ResultHandleSubscriber<VIPListInfop> {
    final /* synthetic */ VipPayPresenter this$0;

    VipPayPresenter$3(VipPayPresenter vipPayPresenter, Context context) {
        this.this$0 = vipPayPresenter;
        super(context);
    }

    public void onSuccessHandler(VIPListInfop vIPListInfop) throws Exception {
        if (vIPListInfop == null || vIPListInfop.getVipDTOList() == null || vIPListInfop.getVipDTOList().size() <= 0) {
            ((View) VipPayPresenter.access$2200(this.this$0)).setVIPList(new ArrayList());
            ((View) VipPayPresenter.access$2300(this.this$0)).setDefualtPrice(0, 0, false, false);
            ((View) VipPayPresenter.access$2400(this.this$0)).setPayMentData(new ArrayList());
            this.this$0.getPaymentTypes(0);
            return;
        }
        VipPayPresenter.access$1702(this.this$0, ((VIPInfop) vIPListInfop.getVipDTOList().get(0)).getVipGiveAwayDays());
        if (this.this$0.vipPayGiveAwayDays(vIPListInfop.getVipDTOList())) {
            ((View) VipPayPresenter.access$1800(this.this$0)).setVipMarquee();
        }
        vIPListInfop = VipPayPresenter.access$100(this.this$0).getHandleVipListInfo(vIPListInfop);
        VIPInfop vIPInfop = (VIPInfop) vIPListInfop.getVipDTOList().get(0);
        ((View) VipPayPresenter.access$1900(this.this$0)).setDefualtId(vIPInfop.getId(), vIPInfop.getLevel());
        this.this$0.getPaymentTypes(vIPInfop.getBuyPrice());
        ((View) VipPayPresenter.access$2000(this.this$0)).setVIPList(vIPListInfop.getVipDTOList());
        ((View) VipPayPresenter.access$2100(this.this$0)).setDefualtPrice(vIPInfop.getBuyPrice(), vIPInfop.getGiveAwayQuantity(), vIPInfop.isHasFirstPay(), vIPInfop.isMoney());
    }

    public void onErrorHandlerCode(String str) {
        super.onErrorHandlerCode(str);
        ((View) VipPayPresenter.access$2500(this.this$0)).setVIPList(new ArrayList());
        ((View) VipPayPresenter.access$2600(this.this$0)).setDefualtPrice(0, 0, false, false);
        ((View) VipPayPresenter.access$2700(this.this$0)).setPayMentData(new ArrayList());
        this.this$0.getPaymentTypes(0);
    }
}
