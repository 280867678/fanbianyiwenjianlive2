package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.pay.service.PayModelService;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.AppPromotionConfigp;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import com.seven.movie.user.mvp.contract.TestContract;
import com.seven.movie.user.mvp.p113ui.activity.TestActivity;
import javax.inject.Inject;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

@ActivityScope
/* loaded from: classes6.dex */
public class TestPresenter extends HLWBasePresenter<TestContract.Model, TestContract.View> {
    @Inject
    AppManager mAppManager;
    @Inject
    Application mApplication;
    @Inject
    RxErrorHandler mErrorHandler;
    @Inject
    ImageLoader mImageLoader;
    PayModelService mPayModelService = (PayModelService) ARouterUtils.convertServiceForUri(RouterHub.PayComponent.PAY_MODEL_SERVICE);
    WalletModelService mWalletModelService = (WalletModelService) ARouterUtils.convertServiceForUri(RouterHub.AgentComponent.AGRENT_MODEL_SERVICE);
    UserModelService mUserModelService = (UserModelService) ARouterUtils.convertServiceForUri(RouterHub.USER_MODEL_SERVICE);

    @Inject
    public TestPresenter(TestContract.Model model, TestContract.View view) {
        super(model, view);
    }

    public static void startActivity(Context context) {
        context.startActivity(new Intent(context, TestActivity.class));
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void onDestroy() {
        super.onDestroy();
        this.mErrorHandler = null;
        this.mAppManager = null;
        this.mImageLoader = null;
        this.mApplication = null;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
        initRequest();
    }

    public void initRequest() {
        this.mPayModelService.appAgentIncomeTransferToWallet(composeNoLoading(), new NetModelCallback<String>() { // from class: com.seven.movie.user.mvp.presenter.TestPresenter.1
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

            public void onSuccess(String str) {
            }
        });
        this.mWalletModelService.getAppPromotionConfig(composeNoLoading(), new NetModelCallback<AppPromotionConfigp>() { // from class: com.seven.movie.user.mvp.presenter.TestPresenter.2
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

            public void onSuccess(AppPromotionConfigp appPromotionConfigp) {
            }
        });
        this.mUserModelService.changeAppAgentStatus(composeNoLoading(), new NetModelCallback<String>() { // from class: com.seven.movie.user.mvp.presenter.TestPresenter.3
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

            public void onSuccess(String str) {
            }
        });
    }
}
