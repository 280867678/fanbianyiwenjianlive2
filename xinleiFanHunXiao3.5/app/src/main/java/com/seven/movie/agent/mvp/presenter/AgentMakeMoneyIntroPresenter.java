package com.seven.movie.agent.mvp.presenter;

import android.content.Intent;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.agent.mvp.contract.AgentMakeMoneyIntroContract;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.ProIncomeAddressp;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes9.dex */
public class AgentMakeMoneyIntroPresenter extends HLWBasePresenter<AgentMakeMoneyIntroContract.Model, AgentMakeMoneyIntroContract.View> {
    WalletModelService mWalletModelService = (WalletModelService) ARouterUtils.convertServiceForUri(RouterHub.AgentComponent.AGRENT_MODEL_SERVICE);

    @Inject
    public AgentMakeMoneyIntroPresenter(AgentMakeMoneyIntroContract.Model model, AgentMakeMoneyIntroContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
        getFivePromotionAdConfig();
    }

    public void getFivePromotionAdConfig() {
        this.mWalletModelService.getFivePromotionAdConfig(composeNoLoading(), new NetModelCallback<ProIncomeAddressp>() { // from class: com.seven.movie.agent.mvp.presenter.AgentMakeMoneyIntroPresenter.1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(ProIncomeAddressp proIncomeAddressp) {
                ((AgentMakeMoneyIntroContract.View) ((BasePresenter) AgentMakeMoneyIntroPresenter.this).mRootView).setImageView(proIncomeAddressp.getProIncomeAddress());
            }
        });
    }
}
