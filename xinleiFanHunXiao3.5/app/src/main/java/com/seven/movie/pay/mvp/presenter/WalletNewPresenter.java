package com.seven.movie.pay.mvp.presenter;

import android.content.Intent;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.commonservice.wallet.bean.CashConfigp;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import com.seven.movie.pay.mvp.contract.WalletNewContract;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigIncomep;
import javax.inject.Inject;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@ActivityScope
/* loaded from: classes.dex */
public class WalletNewPresenter extends HLWBasePresenter<WalletNewContract.Model, WalletNewContract.View> {
    private CashConfigp mCashConfigp;
    private LiveConfigIncomep mLiveConfigIncomep;
    WalletModelService mWalletModelService;
    private int type;
    private boolean isBankCash = false;
    private boolean isAlipayCash = false;
    private boolean isSTOCash = false;

    public void initConfig(LiveConfigIncomep liveConfigIncomep) {
    }

    @Inject
    public WalletNewPresenter(WalletNewContract.Model model, WalletNewContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
        this.type = intent.getIntExtra(ApiConstant.CASH_TYPE, 1);
        this.mWalletModelService = (WalletModelService) ARouterUtils.convertServiceForUri(RouterHub.AgentComponent.AGRENT_MODEL_SERVICE);
        reflushUserInfoFromKd();
        getBalanceInfo(false);
    }

    public void getBalanceInfo(final boolean z) {
        if (!z) {
            ((WalletNewContract.View) this.mRootView).showLoadingView();
        }
        ((WalletNewContract.Model) this.mModel).getBalanceInfo().compose(compose(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<LiveConfigIncomep>(this.mApplication) { // from class: com.seven.movie.pay.mvp.presenter.WalletNewPresenter.1
            public void onSuccessHandler(LiveConfigIncomep liveConfigIncomep) throws Exception {
                WalletNewPresenter.this.mLiveConfigIncomep = liveConfigIncomep;
                if (z) {
                    ((WalletNewContract.View) ((BasePresenter) WalletNewPresenter.this).mRootView).refreshBalance(MoneyUtils.getRealMoneyCent(liveConfigIncomep.getWithdrawAmount().longValue()));
                    EventBus.getDefault().post(liveConfigIncomep, "balance");
                    EventBus.getDefault().post(liveConfigIncomep.getWithdrawAmount(), EventBusHub.CASH);
                } else {
                    WalletNewPresenter.this.initConfig(liveConfigIncomep);
                    ((WalletNewContract.View) ((BasePresenter) WalletNewPresenter.this).mRootView).setBalance(liveConfigIncomep);
                    ((WalletNewContract.View) ((BasePresenter) WalletNewPresenter.this).mRootView).setBalanceConfig(liveConfigIncomep);
                }
                ((WalletNewContract.View) ((BasePresenter) WalletNewPresenter.this).mRootView).hiddenLoading();
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                ((WalletNewContract.View) ((BasePresenter) WalletNewPresenter.this).mRootView).hiddenLoading();
                ((WalletNewContract.View) ((BasePresenter) WalletNewPresenter.this).mRootView).showErrorView();
            }
        });
    }

    @Subscriber(tag = EventBusHub.MY_BALANCE)
    public void refreshBalanceMoney(boolean z) {
        getBalanceInfo(true);
    }

    public int getShowTypeItem() {
        boolean z;
        LiveConfigIncomep liveConfigIncomep = this.mLiveConfigIncomep;
        if (!(liveConfigIncomep == null || this.mCashConfigp == null)) {
            if (liveConfigIncomep.getBank() != null && this.mLiveConfigIncomep.getBank().isSwitch()) {
                this.isBankCash = true;
            }
            if (this.mLiveConfigIncomep.getAlipay() != null && this.mLiveConfigIncomep.getAlipay().isSwitch()) {
                this.isAlipayCash = true;
            }
            if (this.mCashConfigp.isSwitch()) {
                this.isSTOCash = true;
            }
            int i = this.type;
            if (i == 1) {
                return 0;
            }
            if (i == 2) {
                if ((!this.isBankCash && this.isAlipayCash) || !(z = this.isAlipayCash)) {
                    return 0;
                }
                if (this.isBankCash && z) {
                    return 1;
                }
            }
            if (this.type == 3 && this.isSTOCash && (this.isBankCash || this.isAlipayCash)) {
                if ((!this.isBankCash && this.isAlipayCash && this.isSTOCash) || (this.isBankCash && !this.isAlipayCash && this.isSTOCash)) {
                    return 1;
                }
                if (this.isBankCash && this.isAlipayCash && this.isSTOCash) {
                    return 2;
                }
            }
        }
        return 0;
    }

    public void reflushUserInfoFromKd() {
        this.mWalletModelService.reflushUserInfoFromKd(composeNoLoading(), null);
    }
}
