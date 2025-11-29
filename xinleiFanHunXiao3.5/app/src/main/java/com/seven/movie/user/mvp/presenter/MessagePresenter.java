package com.seven.movie.user.mvp.presenter;

import android.content.Intent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commondata.redpoint.BadgeManager;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Singleton;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.user.mvp.contract.MessageContract;
import java.util.Map;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@ActivityScope
/* loaded from: classes.dex */
public class MessagePresenter extends HLWBasePresenter<MessageContract.Model, MessageContract.View> {
    UserModelService mUserModelService = (UserModelService) ARouterUtils.convertServiceForUri(RouterHub.USER_MODEL_SERVICE);

    @Inject
    public MessagePresenter(MessageContract.Model model, MessageContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
        queryUserMessageHome();
    }

    public void queryUserMessageHome() {
        this.mUserModelService.queryUserMessageHome(composeHasLoading(this.mRootView), new NetModelCallback<Map<String, Integer>>() { // from class: com.seven.movie.user.mvp.presenter.MessagePresenter.1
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

            public void onSuccess(Map<String, Integer> map) {
            }
        });
    }

    @Subscriber(tag = EventBusHub.RED.MESSAGE)
    public void refreshRed(boolean z) {
        int count = ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(4).getCount();
        int count2 = ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(402).getCount();
        int count3 = ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(401).getCount();
        int count4 = ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(403).getCount();
        int count5 = ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(6).getCount();
        int count6 = ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(404).getCount();
        int count7 = ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(405).getCount();
        boolean z2 = true;
        ((MessageContract.View) this.mRootView).showSysRedPoint(count > 0);
        ((MessageContract.View) this.mRootView).showLikeRedPoint(count2 > 0);
        ((MessageContract.View) this.mRootView).showFansRedPoint(count3 > 0);
        ((MessageContract.View) this.mRootView).showCommentRedPoint(count4);
        ((MessageContract.View) this.mRootView).showUserReaPoint(count5 > 0);
        ((MessageContract.View) this.mRootView).showRewardRedPoint(count6 > 0);
        MessageContract.View view = (MessageContract.View) this.mRootView;
        if (count7 <= 0) {
            z2 = false;
        }
        view.showAmoiveRedPoint(z2);
    }
}
