package com.seven.movie.user.mvp.presenter;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commondata.redpoint.BadgeManager;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.utils.Singleton;
import com.seven.movie.user.mvp.contract.MessageNewContract;
import com.seven.movie.user.mvp.p113ui.activity.MessageNewActivity;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@ActivityScope
/* loaded from: classes.dex */
public class MessageNewPresenter extends HLWBasePresenter<MessageNewContract.Model, MessageNewContract.View> {
    @Inject
    public MessageNewPresenter(MessageNewContract.Model model, MessageNewContract.View view) {
        super(model, view);
    }

    public static void startActivity(Context context) {
        context.startActivity(new Intent(context, MessageNewActivity.class));
    }

    public static void startActivity(Context context, Bundle bundle) {
        Intent intent = new Intent(context, MessageNewActivity.class);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    public void updateRightTitle(int i) {
        if (i == 2) {
            ((MessageNewContract.View) this.mRootView).updateRightTitle("我要反馈");
        } else {
            ((MessageNewContract.View) this.mRootView).updateRightTitle("");
        }
    }

    public void initFragmentRequst(int i) {
        if (i == 1) {
            ((MessageNewContract.View) this.mRootView).systemMessageRequest();
        } else if (i == 2) {
            ((MessageNewContract.View) this.mRootView).feedBackRequest();
        }
    }

    @Subscriber(tag = EventBusHub.RED.MESSAGE)
    public void clearRedPoint(boolean z) {
        boolean z2 = true;
        ((MessageNewContract.View) this.mRootView).showSystemMessagePoint(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(4).getCount() > 0);
        ((MessageNewContract.View) this.mRootView).showFeedBackMessagePoint(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(5).getCount() > 0);
        MessageNewContract.View view = (MessageNewContract.View) this.mRootView;
        if (((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(6).getCount() <= 0) {
            z2 = false;
        }
        view.showUserMessagePoint(z2);
    }
}
