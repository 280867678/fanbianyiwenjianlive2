package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import android.os.Bundle;
import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.user.bean.Messageq;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.user.mvp.contract.FeedBackContract$Model;
import com.seven.movie.user.mvp.contract.FeedBackContract$View;
import javax.inject.Inject;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;
import org.simple.eventbus.Subscriber;

@ActivityScope
public class FeedBackPresenter extends HLWBasePresenter<FeedBackContract$Model, FeedBackContract$View> {
    private long lastTime = null;
    @Inject
    AppManager mAppManager;
    @Inject
    Application mApplication;
    @Inject
    RxErrorHandler mErrorHandler;
    @Inject
    ImageLoader mImageLoader;
    UserModelService mUserModelService;

    @Inject
    public FeedBackPresenter(FeedBackContract$Model feedBackContract$Model, FeedBackContract$View feedBackContract$View) {
        super(feedBackContract$Model, feedBackContract$View);
    }

    public void init(Bundle bundle) {
        super.init(bundle);
    }

    public void initService() {
        this.mUserModelService = (UserModelService) ARouterUtils.convertServiceForUri(RouterHub.USER_MODEL_SERVICE);
    }

    public void onDestroy() {
        super.onDestroy();
        this.mErrorHandler = null;
        this.mAppManager = null;
        this.mImageLoader = null;
        this.mApplication = null;
    }

    public void getMessageInfo(boolean z, boolean z2) {
        Messageq messageq = new Messageq();
        if (z2) {
            this.lastTime = 0;
        }
        messageq.setFetchTime(this.lastTime);
        messageq.setMsgType(true);
        this.mUserModelService.getMessageInfo(composeHasLoading(this.mApplication, this.mRootView, z), new FeedBackPresenter$1(this), messageq);
    }

    @Subscriber(tag = "refresh_feedback")
    public void refreshInfo(boolean z) {
        ((FeedBackContract$View) this.mRootView).refreshData();
    }
}
