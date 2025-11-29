package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import android.os.Bundle;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commondata.redpoint.BadgeManager;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Singleton;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.user.bean.Messagep;
import com.seven.movie.commonservice.user.bean.Messageq;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.user.mvp.contract.FeedBackContract;
import java.util.ArrayList;
import javax.inject.Inject;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@ActivityScope
/* loaded from: classes.dex */
public class FeedBackPresenter extends HLWBasePresenter<FeedBackContract.Model, FeedBackContract.View> {
    private long lastTime = 0;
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
    public FeedBackPresenter(FeedBackContract.Model model, FeedBackContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
    }

    public void initService() {
        this.mUserModelService = (UserModelService) ARouterUtils.convertServiceForUri(RouterHub.USER_MODEL_SERVICE);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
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
            this.lastTime = 0L;
        }
        messageq.setFetchTime(this.lastTime);
        messageq.setMsgType(2);
        this.mUserModelService.getMessageInfo(composeHasLoading(this.mApplication, this.mRootView, z), new NetModelCallback<Messagep>() { // from class: com.seven.movie.user.mvp.presenter.FeedBackPresenter.1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(Messagep messagep) {
                if (messagep == null || messagep.getFEEDBACK() == null || messagep.getFEEDBACK().size() <= 0) {
                    if (FeedBackPresenter.this.lastTime == 0) {
                        SessionManager.getDefault().setFeedBackLastTime(0L);
                        ((FeedBackContract.View) ((BasePresenter) FeedBackPresenter.this).mRootView).setData(new ArrayList());
                    } else {
                        ((FeedBackContract.View) ((BasePresenter) FeedBackPresenter.this).mRootView).setMoreData(new ArrayList());
                    }
                } else if (FeedBackPresenter.this.lastTime == 0) {
                    SessionManager.getDefault().setFeedBackLastTime(messagep.getFEEDBACK().get(0).getSendTime());
                    ((FeedBackContract.View) ((BasePresenter) FeedBackPresenter.this).mRootView).setData(messagep.getFEEDBACK());
                } else {
                    ((FeedBackContract.View) ((BasePresenter) FeedBackPresenter.this).mRootView).setMoreData(messagep.getFEEDBACK());
                }
                FeedBackPresenter.this.lastTime = messagep.getLastTime();
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(5);
                EventBus.getDefault().post(true, EventBusHub.RED.MESSAGE);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                ((FeedBackContract.View) ((BasePresenter) FeedBackPresenter.this).mRootView).showError();
            }
        }, messageq);
    }

    @Subscriber(tag = EventBusHub.REFRESH_FEEDBACK)
    public void refreshInfo(boolean z) {
        ((FeedBackContract.View) this.mRootView).refreshData();
    }
}
