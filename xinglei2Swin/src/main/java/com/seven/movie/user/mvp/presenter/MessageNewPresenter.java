package com.seven.movie.user.mvp.presenter;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commondata.redpoint.BadgeManager;
import com.seven.movie.commonsdk.utils.Singleton;
import com.seven.movie.user.mvp.contract.MessageNewContract$Model;
import com.seven.movie.user.mvp.contract.MessageNewContract$View;
import com.seven.movie.user.mvp.ui.activity.MessageNewActivity;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@ActivityScope
public class MessageNewPresenter extends HLWBasePresenter<MessageNewContract$Model, MessageNewContract$View> {
    @Inject
    public MessageNewPresenter(MessageNewContract$Model messageNewContract$Model, MessageNewContract$View messageNewContract$View) {
        super(messageNewContract$Model, messageNewContract$View);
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
            ((MessageNewContract$View) this.mRootView).updateRightTitle("我要反馈");
        } else {
            ((MessageNewContract$View) this.mRootView).updateRightTitle("");
        }
    }

    public void initFragmentRequst(int i) {
        if (i == 1) {
            ((MessageNewContract$View) this.mRootView).systemMessageRequest();
        } else if (i == 2) {
            ((MessageNewContract$View) this.mRootView).feedBackRequest();
        }
    }

    @Subscriber(tag = "message")
    public void clearRedPoint(boolean z) {
        z = BadgeManager.class;
        boolean z2 = true;
        ((MessageNewContract$View) this.mRootView).showSystemMessagePoint(((BadgeManager) Singleton.getSingleton(z)).countByGroup(4).getCount() > 0);
        ((MessageNewContract$View) this.mRootView).showFeedBackMessagePoint(((BadgeManager) Singleton.getSingleton(z)).countByGroup(5).getCount() > 0);
        MessageNewContract$View messageNewContract$View = (MessageNewContract$View) this.mRootView;
        if (((BadgeManager) Singleton.getSingleton(z)).countByGroup(6).getCount() > false) {
            z2 = false;
        }
        messageNewContract$View.showUserMessagePoint(z2);
    }
}
