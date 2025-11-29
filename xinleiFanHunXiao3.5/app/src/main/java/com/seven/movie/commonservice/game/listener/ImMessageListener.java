package com.seven.movie.commonservice.game.listener;

import com.seven.movie.commonservice.p071im.bean.DeleteMessageInfo;
import com.seven.movie.commonservice.p071im.bean.FeedBackReceiveMessageInfo;
import com.seven.movie.commonservice.p071im.bean.SendMessageInfo;
import com.seven.movie.commonservice.p071im.bean.SocketMessageInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0016\u0010\t\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\nH&J\b\u0010\u000b\u001a\u00020\u0003H&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\rH&J\u0016\u0010\u000f\u001a\u00020\u00032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\nH&¨\u0006\u0011"}, m104d2 = {"Lcom/seven/movie/commonservice/game/listener/ImMessageListener;", "", "feedbackDeleteMessage", "", "deleteMessageInfo", "Lcom/seven/movie/commonservice/im/bean/DeleteMessageInfo;", "feedbackReceiveMessage", "sendMesageInfo", "Lcom/seven/movie/commonservice/im/bean/FeedBackReceiveMessageInfo;", "feedbackSendMessage", "Lcom/seven/movie/commonservice/im/bean/SendMessageInfo;", "loginSuccess", "receiveMessage", "Lcom/seven/movie/commonservice/im/bean/SocketMessageInfo;", "sendMessageError", "sendMessageSuccess", "sendMessageInfo", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public interface ImMessageListener {
    void feedbackDeleteMessage(@NotNull DeleteMessageInfo deleteMessageInfo);

    void feedbackReceiveMessage(@NotNull FeedBackReceiveMessageInfo feedBackReceiveMessageInfo);

    void feedbackSendMessage(@NotNull SendMessageInfo<Object> sendMessageInfo);

    void loginSuccess();

    void receiveMessage(@NotNull SocketMessageInfo socketMessageInfo);

    void sendMessageError(@NotNull SocketMessageInfo socketMessageInfo);

    void sendMessageSuccess(@NotNull SendMessageInfo<Object> sendMessageInfo);
}
