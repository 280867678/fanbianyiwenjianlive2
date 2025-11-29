package com.seven.movie.live.mvp.presenter;

import android.content.Intent;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.pay.service.PayService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.live.app.service.LiveModelServiceImpl;
import com.seven.movie.live.mvp.contract.ChargePayContract;
import com.seven.movie.live.mvp.model.entity.rep.LiveDepositConfigResponse;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes13.dex */
public class ChargePayPresenter extends HLWBasePresenter<ChargePayContract.Model, ChargePayContract.View> {
    public PayService mPayService = (PayService) ARouterUtils.convertServiceForUri(RouterHub.MODULE_PAY.PAY_SERVICE);
    private LiveModelServiceImpl mLiveModelService = new LiveModelServiceImpl();

    @Inject
    public ChargePayPresenter(ChargePayContract.Model model, ChargePayContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
    }

    public void queryLivePayList() {
        this.mLiveModelService.queryLivePayList(composeHasLoading(this.mRootView), new NetModelCallback<LiveDepositConfigResponse>() { // from class: com.seven.movie.live.mvp.presenter.ChargePayPresenter.1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(LiveDepositConfigResponse liveDepositConfigResponse) {
                ((ChargePayContract.View) ((BasePresenter) ChargePayPresenter.this).mRootView).updateLivePayList(liveDepositConfigResponse);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                ((ChargePayContract.View) ((BasePresenter) ChargePayPresenter.this).mRootView).showErrorView();
                ((ChargePayContract.View) ((BasePresenter) ChargePayPresenter.this).mRootView).updateLivePayList(null);
            }
        });
    }
}
