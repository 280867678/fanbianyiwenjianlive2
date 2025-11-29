package com.seven.movie.im.mvp.presenter;

import com.seven.movie.commonservice.game.listener.ImMessageListener;
import com.seven.movie.commonservice.im.bean.DeleteMessageInfo;
import com.seven.movie.commonservice.im.bean.FeedBackReceiveMessageInfo;
import com.seven.movie.commonservice.im.bean.SendMessageInfo;
import com.seven.movie.commonservice.im.bean.SocketMessageInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import timber.log.Timber;
import timber.log.Timber.Tree;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0016\u0010\t\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\b\u0010\f\u001a\u00020\u0003H\u0016J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u000eH\u0016J\u0016\u0010\u0010\u001a\u00020\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¨\u0006\u0012"}, d2 = {"com/seven/movie/im/mvp/presenter/ChatListPresenterNew$initMessageListener$1", "Lcom/seven/movie/commonservice/game/listener/ImMessageListener;", "feedbackDeleteMessage", "", "deleteMessageInfo", "Lcom/seven/movie/commonservice/im/bean/DeleteMessageInfo;", "feedbackReceiveMessage", "sendMesageInfo", "Lcom/seven/movie/commonservice/im/bean/FeedBackReceiveMessageInfo;", "feedbackSendMessage", "Lcom/seven/movie/commonservice/im/bean/SendMessageInfo;", "", "loginSuccess", "receiveMessage", "Lcom/seven/movie/commonservice/im/bean/SocketMessageInfo;", "sendMessageError", "sendMessageSuccess", "sendMessageInfo", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ChatListPresenterNew$initMessageListener$1 implements ImMessageListener {
    final /* synthetic */ ChatListPresenterNew this$0;

    public void feedbackDeleteMessage(@NotNull DeleteMessageInfo deleteMessageInfo) {
        Intrinsics.checkNotNullParameter(deleteMessageInfo, "deleteMessageInfo");
    }

    public void feedbackReceiveMessage(@NotNull FeedBackReceiveMessageInfo feedBackReceiveMessageInfo) {
        Intrinsics.checkNotNullParameter(feedBackReceiveMessageInfo, "sendMesageInfo");
    }

    public void feedbackSendMessage(@NotNull SendMessageInfo<Object> sendMessageInfo) {
        Intrinsics.checkNotNullParameter(sendMessageInfo, "sendMesageInfo");
    }

    ChatListPresenterNew$initMessageListener$1(ChatListPresenterNew chatListPresenterNew) {
        this.this$0 = chatListPresenterNew;
    }

    public void sendMessageSuccess(@NotNull SendMessageInfo<Object> sendMessageInfo) {
        Intrinsics.checkNotNullParameter(sendMessageInfo, "sendMessageInfo");
        if (this.this$0.isCurrentActivity()) {
            Tree tag = Timber.tag("kkk");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("ChatListPresenterNew sendMessageSuccess = ");
            stringBuilder.append(sendMessageInfo.toString());
            tag.e(stringBuilder.toString(), new Object[0]);
            this.this$0.refreshMsgCount();
            this.this$0.fetchNewChat(false);
        }
    }

    public void sendMessageError(@NotNull SocketMessageInfo socketMessageInfo) {
        Intrinsics.checkNotNullParameter(socketMessageInfo, "sendMesageInfo");
        Tree tag = Timber.tag("kkk");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ChatListPresenterNew sendMessageError = ");
        stringBuilder.append(socketMessageInfo.toString());
        tag.e(stringBuilder.toString(), new Object[0]);
    }

    public void receiveMessage(@NotNull SocketMessageInfo socketMessageInfo) {
        Intrinsics.checkNotNullParameter(socketMessageInfo, "sendMesageInfo");
        if (this.this$0.isCurrentActivity()) {
            Tree tag = Timber.tag("kkk");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("ChatListPresenterNew receiveMessage = ");
            stringBuilder.append(socketMessageInfo.toString());
            tag.e(stringBuilder.toString(), new Object[0]);
            this.this$0.refreshMsgCount();
            this.this$0.fetchNewChat(false);
        }
    }

    public void loginSuccess() {
        this.this$0.refreshMsgCount();
        this.this$0.fetchNewChat(false);
    }
}
