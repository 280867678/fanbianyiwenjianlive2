package com.seven.movie.pay.mvp.presenter;

import android.content.Context;
import android.text.TextUtils;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.pay.bean.rep.WalletPayp;
import com.seven.movie.pay.mvp.contract.VipPayContract.View;
import java.util.ArrayList;

class VipPayPresenter$5 extends ResultHandleSubscriber<WalletPayp> {
    final /* synthetic */ VipPayPresenter this$0;

    VipPayPresenter$5(VipPayPresenter vipPayPresenter, Context context) {
        this.this$0 = vipPayPresenter;
        super(context);
    }

    public void onSuccessHandler(WalletPayp walletPayp) throws Exception {
        if (walletPayp != null) {
            this.this$0.getPaymentTypes(0);
            VipPayPresenter.access$3802(this.this$0, walletPayp.getVipGiveAwayDays());
            if (!TextUtils.isEmpty(VipPayPresenter.access$3800(this.this$0))) {
                ((View) VipPayPresenter.access$3900(this.this$0)).setVipMarquee();
            }
            VipPayPresenter.access$1202(this.this$0, walletPayp);
            return;
        }
        ((View) VipPayPresenter.access$4000(this.this$0)).setWalletPayList(new ArrayList());
        ((View) VipPayPresenter.access$4100(this.this$0)).setDefualtPrice(0, 0, false, false);
        ((View) VipPayPresenter.access$4200(this.this$0)).setPayMentData(new ArrayList());
        this.this$0.getPaymentTypes(0);
    }

    public void onErrorHandlerCode(String str) {
        super.onErrorHandlerCode(str);
        ((View) VipPayPresenter.access$4300(this.this$0)).setWalletPayList(new ArrayList());
        ((View) VipPayPresenter.access$4400(this.this$0)).setDefualtPrice(0, 0, false, false);
        ((View) VipPayPresenter.access$4500(this.this$0)).setPayMentData(new ArrayList());
        this.this$0.getPaymentTypes(0);
    }
}
