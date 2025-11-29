package com.seven.movie.pay.mvp.presenter;

import android.content.Intent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.user.service.DedicatedServiceBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.pay.mvp.contract.ChargeRecordContract.Model;
import com.seven.movie.pay.mvp.contract.ChargeRecordContract.View;
import javax.inject.Inject;

@ActivityScope
public class ChargeRecordPresenter extends HLWBasePresenter<Model, View> {
    DedicatedServiceBizService mDedicatedServiceBizService = ((DedicatedServiceBizService) ARouterUtils.convertServiceForUri(RouterHub.USER_SDEDICATED_SERVICE_MODEL_SERVICEIMPL));

    @Inject
    public ChargeRecordPresenter(Model model, View view) {
        super(model, view);
    }

    public void init(Intent intent) {
        super.init(intent);
        intent = intent.getExtras();
        if (intent != null) {
            ((View) this.mRootView).setIndex(intent.getInt(ApiConstant.DATA), intent.getString(ApiConstant.WEB_URL));
            ((View) this.mRootView).setCurrent(intent.getInt("position"));
            return;
        }
        ((View) this.mRootView).setIndex(0, "");
    }

    public void setDedicatedService() {
        this.mDedicatedServiceBizService.openDedicatedService(((View) this.mRootView).getHActivity(), 4);
    }
}
