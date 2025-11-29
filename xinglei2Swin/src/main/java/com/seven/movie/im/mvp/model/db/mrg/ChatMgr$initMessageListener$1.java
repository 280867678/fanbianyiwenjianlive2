package com.seven.movie.im.mvp.model.db.mrg;

import com.seven.movie.commonservice.game.listener.ImMessageListener;
import com.seven.movie.commonservice.im.bean.ChatInfo;
import com.seven.movie.commonservice.im.bean.DeleteMessageInfo;
import com.seven.movie.commonservice.im.bean.FeedBackReceiveMessageInfo;
import com.seven.movie.commonservice.im.bean.SendMessageInfo;
import com.seven.movie.commonservice.im.bean.SocketMessageInfo;
import com.seven.movie.im.mvp.model.ChatMsgHelper;
import com.seven.movie.im.mvp.model.db.listener.IChatMsgListener;
import com.seven.movie.im.mvp.model.entity.EnterChatResult;
import com.seven.movie.im.mvp.model.entity.req.MsgInfo;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0016\u0010\t\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\b\u0010\f\u001a\u00020\u0003H\u0016J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u000eH\u0016J\u0016\u0010\u0010\u001a\u00020\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¨\u0006\u0012"}, d2 = {"com/seven/movie/im/mvp/model/db/mrg/ChatMgr$initMessageListener$1", "Lcom/seven/movie/commonservice/game/listener/ImMessageListener;", "feedbackDeleteMessage", "", "deleteMessageInfo", "Lcom/seven/movie/commonservice/im/bean/DeleteMessageInfo;", "feedbackReceiveMessage", "sendMesageInfo", "Lcom/seven/movie/commonservice/im/bean/FeedBackReceiveMessageInfo;", "feedbackSendMessage", "Lcom/seven/movie/commonservice/im/bean/SendMessageInfo;", "", "loginSuccess", "receiveMessage", "Lcom/seven/movie/commonservice/im/bean/SocketMessageInfo;", "sendMessageError", "sendMessageSuccess", "sendMessageInfo", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ChatMgr$initMessageListener$1 implements ImMessageListener {
    final /* synthetic */ ChatMgr this$0;

    public void feedbackDeleteMessage(@NotNull DeleteMessageInfo deleteMessageInfo) {
        Intrinsics.checkNotNullParameter(deleteMessageInfo, "deleteMessageInfo");
    }

    public void feedbackReceiveMessage(@NotNull FeedBackReceiveMessageInfo feedBackReceiveMessageInfo) {
        Intrinsics.checkNotNullParameter(feedBackReceiveMessageInfo, "sendMesageInfo");
    }

    public void feedbackSendMessage(@NotNull SendMessageInfo<Object> sendMessageInfo) {
        Intrinsics.checkNotNullParameter(sendMessageInfo, "sendMesageInfo");
    }

    public void loginSuccess() {
    }

    ChatMgr$initMessageListener$1(ChatMgr chatMgr) {
        this.this$0 = chatMgr;
    }

    public void sendMessageSuccess(@NotNull SendMessageInfo<Object> sendMessageInfo) {
        Intrinsics.checkNotNullParameter(sendMessageInfo, "sendMessageInfo");
        MsgInfo msgInfo = this.this$0.getMsgInfo(sendMessageInfo.getSeq());
        if (msgInfo != null) {
            msgInfo.setMsgId(sendMessageInfo.getMsgId());
        }
        this.this$0.sendMsgSuccessData(msgInfo);
    }

    public void sendMessageError(@NotNull SocketMessageInfo socketMessageInfo) {
        Intrinsics.checkNotNullParameter(socketMessageInfo, "sendMesageInfo");
        socketMessageInfo = this.this$0.getMsgInfo((int) socketMessageInfo.getMsgId());
        IChatMsgListener mIChatMsgListener = this.this$0.getMIChatMsgListener();
        if (mIChatMsgListener != null) {
            mIChatMsgListener.sendMsgChat(2, socketMessageInfo);
        }
    }

    public void receiveMessage(@NotNull SocketMessageInfo socketMessageInfo) {
        ChatMgr$initMessageListener$1 chatMgr$initMessageListener$1 = this;
        Intrinsics.checkNotNullParameter(socketMessageInfo, "sendMesageInfo");
        MsgInfo msgInfo = new MsgInfo(null, null, null, null, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, 0, false, 65535, null);
        msgInfo.setToUid((int) socketMessageInfo.getToUid());
        String chatId = socketMessageInfo.getChatId();
        String str = "";
        if (chatId == null) {
            chatId = str;
        }
        msgInfo.setChatId(chatId);
        msgInfo.setFromUid((int) socketMessageInfo.getFromUid());
        msgInfo.setMsgId((int) socketMessageInfo.getMsgId());
        chatId = socketMessageInfo.getContent();
        if (chatId == null) {
            chatId = str;
        }
        msgInfo.setContent(chatId);
        msgInfo.setSendTime(socketMessageInfo.getSendTime());
        msgInfo.setReadFlag(0);
        msgInfo.setVodPath(socketMessageInfo.getVodPath());
        msgInfo.setImgPath(socketMessageInfo.getImgPath());
        msgInfo.setType(socketMessageInfo.getType());
        EnterChatResult enterChatResult = chatMgr$initMessageListener$1.this$0.getEnterChatResult();
        msgInfo.setAvatarUrl(enterChatResult != null ? enterChatResult.getAvatarUrl() : null);
        ChatMsgHelper mChatMsgHelper = chatMgr$initMessageListener$1.this$0.getMChatMsgHelper();
        ChatInfo mChatInfo = chatMgr$initMessageListener$1.this$0.getMChatInfo();
        if (mChatMsgHelper.filterChatId(mChatInfo != null ? mChatInfo.getOtherUid() : 0, msgInfo)) {
            Object arrayList = new ArrayList();
            arrayList.add(msgInfo);
            int filterMaxMsgId = chatMgr$initMessageListener$1.this$0.getMChatMsgHelper().getFilterMaxMsgId(arrayList);
            ChatMgr chatMgr;
            if (chatMgr$initMessageListener$1.this$0.getMaxMsgId() + 1 != filterMaxMsgId) {
                chatMgr = chatMgr$initMessageListener$1.this$0;
                MsgInfo msgInfo2 = r2;
                MsgInfo msgInfo3 = new MsgInfo(null, null, null, null, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, 0, false, 65535, null);
                chatMgr.chatNewMsg1(msgInfo2);
                return;
            }
            chatMgr$initMessageListener$1.this$0.setMaxMsgId(filterMaxMsgId);
            IChatMsgListener mIChatMsgListener = chatMgr$initMessageListener$1.this$0.getMIChatMsgListener();
            if (mIChatMsgListener != null) {
                mIChatMsgListener.newMsgChat(3, arrayList);
            }
            chatMgr$initMessageListener$1.this$0.getChatDb().addChat(arrayList);
            chatMgr$initMessageListener$1.this$0.statisticalNoReadMsg(arrayList, false);
            if (!arrayList.isEmpty()) {
                chatMgr = chatMgr$initMessageListener$1.this$0;
                chatMgr.setMaxMsgId(chatMgr.getMChatMsgHelper().getFilterMaxMsgId(arrayList));
            }
        }
    }
}
