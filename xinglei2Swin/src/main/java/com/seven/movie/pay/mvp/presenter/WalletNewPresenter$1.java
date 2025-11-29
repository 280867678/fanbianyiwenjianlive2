package com.seven.movie.pay.mvp.presenter;

import android.content.Context;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.pay.mvp.contract.WalletNewContract.View;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigIncomep;
import org.simple.eventbus.EventBus;

class WalletNewPresenter$1 extends ResultHandleSubscriber<LiveConfigIncomep> {
    final /* synthetic */ WalletNewPresenter this$0;
    final /* synthetic */ boolean val$isRefresh;

    WalletNewPresenter$1(WalletNewPresenter walletNewPresenter, Context context, boolean z) {
        this.this$0 = walletNewPresenter;
        this.val$isRefresh = z;
        super(context);
    }

    public void onSuccessHandler(LiveConfigIncomep liveConfigIncomep) throws Exception {
        WalletNewPresenter.access$002(this.this$0, liveConfigIncomep);
        if (this.val$isRefresh) {
            ((View) WalletNewPresenter.access$100(this.this$0)).refreshBalance(MoneyUtils.getRealMoneyCent(liveConfigIncomep.getWithdrawAmount().longValue()));
            EventBus.getDefault().post(liveConfigIncomep, "balance");
            EventBus.getDefault().post(liveConfigIncomep.getWithdrawAmount(), EventBusHub.CASH);
        } else {
            this.this$0.initConfig(liveConfigIncomep);
            ((View) WalletNewPresenter.access$200(this.this$0)).setBalance(liveConfigIncomep);
            ((View) WalletNewPresenter.access$300(this.this$0)).setBalanceConfig(liveConfigIncomep);
        }
        ((View) WalletNewPresenter.access$400(this.this$0)).hiddenLoading();
    }

    public void onErrorHandlerCode(String str) {
        super.onErrorHandlerCode(str);
        ((View) WalletNewPresenter.access$500(this.this$0)).hiddenLoading();
        ((View) WalletNewPresenter.access$600(this.this$0)).showErrorView();
    }
}
