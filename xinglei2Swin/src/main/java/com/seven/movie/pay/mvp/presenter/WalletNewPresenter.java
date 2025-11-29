package com.seven.movie.pay.mvp.presenter;

import android.content.Intent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.RouterHub.AgentComponent;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.CashConfigp;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import com.seven.movie.pay.mvp.contract.WalletNewContract.Model;
import com.seven.movie.pay.mvp.contract.WalletNewContract.View;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigIncomep;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@ActivityScope
public class WalletNewPresenter extends HLWBasePresenter<Model, View> {
    private boolean isAlipayCash = false;
    private boolean isBankCash = false;
    private boolean isSTOCash = false;
    private CashConfigp mCashConfigp;
    private LiveConfigIncomep mLiveConfigIncomep;
    WalletModelService mWalletModelService;
    private int type;

    public void initConfig(LiveConfigIncomep liveConfigIncomep) {
    }

    @Inject
    public WalletNewPresenter(Model model, View view) {
        super(model, view);
    }

    public void init(Intent intent) {
        super.init(intent);
        this.type = intent.getIntExtra(ApiConstant.CASH_TYPE, 1);
        this.mWalletModelService = (WalletModelService) ARouterUtils.convertServiceForUri(AgentComponent.AGRENT_MODEL_SERVICE);
        reflushUserInfoFromKd();
        getBalanceInfo(null);
    }

    public void getBalanceInfo(boolean z) {
        if (!z) {
            ((View) this.mRootView).showLoadingView();
        }
        ((Model) this.mModel).getBalanceInfo().compose(compose(this.mApplication, this.mRootView)).subscribe(new WalletNewPresenter$1(this, this.mApplication, z));
    }

    @Subscriber(tag = "my_balance")
    public void refreshBalanceMoney(boolean z) {
        getBalanceInfo(true);
    }

    public int getShowTypeItem() {
        LiveConfigIncomep liveConfigIncomep = this.mLiveConfigIncomep;
        if (liveConfigIncomep != null) {
            if (this.mCashConfigp != null) {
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
                    if (this.isBankCash || !this.isAlipayCash) {
                        boolean z = this.isAlipayCash;
                        if (z) {
                            if (this.isBankCash && z) {
                                return 1;
                            }
                        }
                    }
                    return 0;
                }
                if (this.type == 3 && this.isSTOCash) {
                    if (this.isBankCash || this.isAlipayCash) {
                        if ((!this.isBankCash && this.isAlipayCash && this.isSTOCash) || (this.isBankCash && !this.isAlipayCash && this.isSTOCash)) {
                            return 1;
                        }
                        if (this.isBankCash && this.isAlipayCash && this.isSTOCash) {
                            return 2;
                        }
                        return 0;
                    }
                }
            }
        }
        return 0;
    }

    public void reflushUserInfoFromKd() {
        this.mWalletModelService.reflushUserInfoFromKd(composeNoLoading(), null);
    }
}
