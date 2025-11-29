package com.seven.movie.mvp.presenter;

import com.seven.movie.commondata.redpoint.BadgeManager;
import com.seven.movie.commonsdk.core.EventBusHub.RED;
import com.seven.movie.commonsdk.utils.Singleton;
import com.seven.movie.commonservice.game.listener.ImMessageListener;
import com.seven.movie.commonservice.im.bean.DeleteMessageInfo;
import com.seven.movie.commonservice.im.bean.FeedBackReceiveMessageInfo;
import com.seven.movie.commonservice.im.bean.SendMessageInfo;
import com.seven.movie.commonservice.im.bean.SocketMessageInfo;
import org.jetbrains.annotations.NotNull;
import org.simple.eventbus.EventBus;

class MainPresenter$5 implements ImMessageListener {
    final /* synthetic */ MainPresenter this$0;

    public void feedbackDeleteMessage(@NotNull DeleteMessageInfo deleteMessageInfo) {
    }

    public void feedbackSendMessage(@NotNull SendMessageInfo sendMessageInfo) {
    }

    public void loginSuccess() {
    }

    public void sendMessageError(@NotNull SocketMessageInfo socketMessageInfo) {
    }

    public void sendMessageSuccess(@NotNull SendMessageInfo sendMessageInfo) {
    }

    MainPresenter$5(MainPresenter mainPresenter) {
        this.this$0 = mainPresenter;
    }

    public void feedbackReceiveMessage(@NotNull FeedBackReceiveMessageInfo feedBackReceiveMessageInfo) {
        Class cls = BadgeManager.class;
        int count = ((BadgeManager) Singleton.getSingleton(cls)).countByGroup(8).getCount();
        ((BadgeManager) Singleton.getSingleton(cls)).removeGroup(8);
        ((BadgeManager) Singleton.getSingleton(cls)).addCategoryByCount(8, count + 1);
        EventBus eventBus = EventBus.getDefault();
        Boolean valueOf = Boolean.valueOf(true);
        String str = RED.FEED_BACK;
        eventBus.post(valueOf, str);
        EventBus.getDefault().post(feedBackReceiveMessageInfo.getWorkCode(), str);
    }

    public void receiveMessage(@NotNull SocketMessageInfo socketMessageInfo) {
        socketMessageInfo = BadgeManager.class;
        int count = ((BadgeManager) Singleton.getSingleton(socketMessageInfo)).countByGroup(7).getCount();
        ((BadgeManager) Singleton.getSingleton(socketMessageInfo)).removeGroup(7);
        ((BadgeManager) Singleton.getSingleton(socketMessageInfo)).addCategoryByCount(7, count + 1);
        EventBus.getDefault().post(Boolean.valueOf(true), "chat");
    }
}
