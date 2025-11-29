package com.seven.movie.live.mvp.presenter;

import android.content.Intent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.RouterHub.MODULE_PAY;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.pay.service.PayService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.live.app.service.LiveModelServiceImpl;
import com.seven.movie.live.mvp.contract.ChargePayContract.Model;
import com.seven.movie.live.mvp.contract.ChargePayContract.View;
import com.seven.movie.live.mvp.model.entity.rep.LiveDepositConfigResponse;
import javax.inject.Inject;

@ActivityScope
public class ChargePayPresenter extends HLWBasePresenter<Model, View> {
    private LiveModelServiceImpl mLiveModelService = new LiveModelServiceImpl();
    public PayService mPayService = ((PayService) ARouterUtils.convertServiceForUri(MODULE_PAY.PAY_SERVICE));

    @Inject
    public ChargePayPresenter(Model model, View view) {
        super(model, view);
    }

    public void init(Intent intent) {
        super.init(intent);
    }

    public void queryLivePayList() {
        this.mLiveModelService.queryLivePayList(composeHasLoading(this.mRootView), new NetModelCallback<LiveDepositConfigResponse>() {
            public /* synthetic */ void onError(Throwable th) {
                -CC.$default$onError(this, th);
            }

            public void onSuccess(LiveDepositConfigResponse liveDepositConfigResponse) {
                ((View) ChargePayPresenter.this.mRootView).updateLivePayList(liveDepositConfigResponse);
            }

            public void onFail(String str) {
                ((View) ChargePayPresenter.this.mRootView).showErrorView();
                ((View) ChargePayPresenter.this.mRootView).updateLivePayList(null);
            }
        });
    }
}
