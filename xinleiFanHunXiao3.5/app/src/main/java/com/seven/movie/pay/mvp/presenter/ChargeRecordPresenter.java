package com.seven.movie.pay.mvp.presenter;

import android.content.Intent;
import android.os.Bundle;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.user.service.DedicatedServiceBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.pay.mvp.contract.ChargeRecordContract;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes2.dex */
public class ChargeRecordPresenter extends HLWBasePresenter<ChargeRecordContract.Model, ChargeRecordContract.View> {
    DedicatedServiceBizService mDedicatedServiceBizService = (DedicatedServiceBizService) ARouterUtils.convertServiceForUri(RouterHub.USER_SDEDICATED_SERVICE_MODEL_SERVICEIMPL);

    @Inject
    public ChargeRecordPresenter(ChargeRecordContract.Model model, ChargeRecordContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
        Bundle extras = intent.getExtras();
        if (extras != null) {
            ((ChargeRecordContract.View) this.mRootView).setIndex(extras.getInt(ApiConstant.DATA), extras.getString(ApiConstant.WEB_URL));
            ((ChargeRecordContract.View) this.mRootView).setCurrent(extras.getInt("position"));
            return;
        }
        ((ChargeRecordContract.View) this.mRootView).setIndex(0, "");
    }

    public void setDedicatedService() {
        this.mDedicatedServiceBizService.openDedicatedService(((ChargeRecordContract.View) this.mRootView).getHActivity(), 4);
    }
}
