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
import com.seven.movie.user.mvp.contract.SystemMessageContract;
import java.util.ArrayList;
import javax.inject.Inject;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;
import org.simple.eventbus.EventBus;

@ActivityScope
/* loaded from: classes6.dex */
public class SystemMessagePresenter extends HLWBasePresenter<SystemMessageContract.Model, SystemMessageContract.View> {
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
    public SystemMessagePresenter(SystemMessageContract.Model model, SystemMessageContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
    }

    public void initService() {
        this.mUserModelService = (UserModelService) ARouterUtils.convertServiceForUri(RouterHub.USER_MODEL_SERVICE);
    }

    public void getMessageInfo(boolean z, boolean z2) {
        Messageq messageq = new Messageq();
        if (z2) {
            this.lastTime = 0L;
        }
        messageq.setFetchTime(this.lastTime);
        messageq.setMsgType(1);
        this.mUserModelService.getMessageInfo(composeHasLoading(this.mApplication, this.mRootView, z), new NetModelCallback<Messagep>() { // from class: com.seven.movie.user.mvp.presenter.SystemMessagePresenter.1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(Messagep messagep) {
                if (messagep == null || messagep.getSYSTEM() == null || messagep.getSYSTEM().size() <= 0) {
                    if (SystemMessagePresenter.this.lastTime == 0) {
                        ((SystemMessageContract.View) ((BasePresenter) SystemMessagePresenter.this).mRootView).setData(new ArrayList());
                        SessionManager.getDefault().setSystemLastTime(0L);
                    } else {
                        ((SystemMessageContract.View) ((BasePresenter) SystemMessagePresenter.this).mRootView).setMoreData(new ArrayList());
                    }
                } else if (SystemMessagePresenter.this.lastTime == 0) {
                    ((SystemMessageContract.View) ((BasePresenter) SystemMessagePresenter.this).mRootView).setData(messagep.getSYSTEM());
                    SessionManager.getDefault().setSystemLastTime(messagep.getSYSTEM().get(0).getSendTime());
                } else {
                    ((SystemMessageContract.View) ((BasePresenter) SystemMessagePresenter.this).mRootView).setMoreData(messagep.getSYSTEM());
                }
                SystemMessagePresenter.this.lastTime = messagep.getLastTime();
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(4);
                EventBus.getDefault().post(true, EventBusHub.RED.MESSAGE);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                ((SystemMessageContract.View) ((BasePresenter) SystemMessagePresenter.this).mRootView).showError();
            }
        }, messageq);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void onDestroy() {
        super.onDestroy();
        this.mErrorHandler = null;
        this.mAppManager = null;
        this.mImageLoader = null;
        this.mApplication = null;
    }
}
