package com.seven.movie.user.mvp.presenter;

import android.os.Bundle;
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
import com.seven.movie.user.mvp.contract.UserMessageContract;
import java.util.ArrayList;
import javax.inject.Inject;
import org.simple.eventbus.EventBus;

@ActivityScope
/* loaded from: classes6.dex */
public class UserMessagePresenter extends HLWBasePresenter<UserMessageContract.Model, UserMessageContract.View> {
    private long lastTime = 0;
    UserModelService mUserModelService;

    @Inject
    public UserMessagePresenter(UserMessageContract.Model model, UserMessageContract.View view) {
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
        messageq.setMsgType(3);
        this.mUserModelService.getMessageInfo(composeHasLoading(this.mApplication, this.mRootView, z), new NetModelCallback<Messagep>() { // from class: com.seven.movie.user.mvp.presenter.UserMessagePresenter.1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(Messagep messagep) {
                if (messagep == null || messagep.getUserMessages() == null || messagep.getUserMessages().size() <= 0) {
                    if (UserMessagePresenter.this.lastTime == 0) {
                        ((UserMessageContract.View) ((BasePresenter) UserMessagePresenter.this).mRootView).setData(new ArrayList());
                        SessionManager.getDefault().setUserMessageLastTime(0L);
                    } else {
                        ((UserMessageContract.View) ((BasePresenter) UserMessagePresenter.this).mRootView).setMoreData(new ArrayList());
                    }
                } else if (UserMessagePresenter.this.lastTime == 0) {
                    ((UserMessageContract.View) ((BasePresenter) UserMessagePresenter.this).mRootView).setData(messagep.getUserMessages());
                    SessionManager.getDefault().setUserMessageLastTime(messagep.getUserMessages().get(0).getSendTime());
                } else {
                    ((UserMessageContract.View) ((BasePresenter) UserMessagePresenter.this).mRootView).setMoreData(messagep.getUserMessages());
                }
                UserMessagePresenter.this.lastTime = messagep.getLastTime();
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(6);
                EventBus.getDefault().post(true, EventBusHub.RED.MESSAGE);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                ((UserMessageContract.View) ((BasePresenter) UserMessagePresenter.this).mRootView).showError();
            }
        }, messageq);
    }
}
