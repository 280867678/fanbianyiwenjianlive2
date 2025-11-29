package com.seven.movie.user.mvp.presenter;

import android.content.Intent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commondata.redpoint.BadgeManager;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Singleton;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.user.mvp.contract.MessageContract$Model;
import com.seven.movie.user.mvp.contract.MessageContract$View;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@ActivityScope
public class MessagePresenter extends HLWBasePresenter<MessageContract$Model, MessageContract$View> {
    UserModelService mUserModelService = ((UserModelService) ARouterUtils.convertServiceForUri(RouterHub.USER_MODEL_SERVICE));

    @Inject
    public MessagePresenter(MessageContract$Model messageContract$Model, MessageContract$View messageContract$View) {
        super(messageContract$Model, messageContract$View);
    }

    public void init(Intent intent) {
        super.init(intent);
        queryUserMessageHome();
    }

    public void queryUserMessageHome() {
        this.mUserModelService.queryUserMessageHome(composeHasLoading(this.mRootView), new MessagePresenter$1(this));
    }

    @Subscriber(tag = "message")
    public void refreshRed(boolean z) {
        z = BadgeManager.class;
        int count = ((BadgeManager) Singleton.getSingleton(z)).countByGroup(4).getCount();
        int count2 = ((BadgeManager) Singleton.getSingleton(z)).countByGroup(402).getCount();
        int count3 = ((BadgeManager) Singleton.getSingleton(z)).countByGroup(401).getCount();
        int count4 = ((BadgeManager) Singleton.getSingleton(z)).countByGroup(403).getCount();
        int count5 = ((BadgeManager) Singleton.getSingleton(z)).countByGroup(6).getCount();
        int count6 = ((BadgeManager) Singleton.getSingleton(z)).countByGroup(404).getCount();
        z = ((BadgeManager) Singleton.getSingleton(z)).countByGroup(405).getCount();
        boolean z2 = true;
        ((MessageContract$View) this.mRootView).showSysRedPoint(count > 0);
        ((MessageContract$View) this.mRootView).showLikeRedPoint(count2 > 0);
        ((MessageContract$View) this.mRootView).showFansRedPoint(count3 > 0);
        ((MessageContract$View) this.mRootView).showCommentRedPoint(count4);
        ((MessageContract$View) this.mRootView).showUserReaPoint(count5 > 0);
        ((MessageContract$View) this.mRootView).showRewardRedPoint(count6 > 0);
        MessageContract$View messageContract$View = (MessageContract$View) this.mRootView;
        if (z > false) {
            z2 = false;
        }
        messageContract$View.showAmoiveRedPoint(z2);
    }
}
