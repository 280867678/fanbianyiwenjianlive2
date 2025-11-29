package com.seven.movie.im.mvp.model.db.mrg;

import com.seven.movie.commonservice.game.listener.ImMessageListener;
import com.seven.movie.commonservice.im.bean.DeleteMessageInfo;
import com.seven.movie.commonservice.im.bean.FeedBackReceiveMessageInfo;
import com.seven.movie.commonservice.im.bean.SendMessageInfo;
import com.seven.movie.commonservice.im.bean.SocketMessageInfo;
import com.seven.movie.im.mvp.model.db.listener.IChatOrderMsgListener;
import com.seven.movie.im.mvp.model.entity.rep.MsgOrderInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0016\u0010\t\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0016\u0010\u0012\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016¨\u0006\u0013"}, d2 = {"com/seven/movie/im/mvp/model/db/mrg/ChatOrderMgr$initMessageListener$1", "Lcom/seven/movie/commonservice/game/listener/ImMessageListener;", "feedbackDeleteMessage", "", "deleteMessageInfo", "Lcom/seven/movie/commonservice/im/bean/DeleteMessageInfo;", "feedbackReceiveMessage", "feedBackReceiveMessageInfo", "Lcom/seven/movie/commonservice/im/bean/FeedBackReceiveMessageInfo;", "feedbackSendMessage", "sendMessageInfo", "Lcom/seven/movie/commonservice/im/bean/SendMessageInfo;", "", "loginSuccess", "receiveMessage", "sendMesageInfo", "Lcom/seven/movie/commonservice/im/bean/SocketMessageInfo;", "sendMessageError", "sendMessageSuccess", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ChatOrderMgr$initMessageListener$1 implements ImMessageListener {
    final /* synthetic */ ChatOrderMgr this$0;

    public void loginSuccess() {
    }

    public void receiveMessage(@NotNull SocketMessageInfo socketMessageInfo) {
        Intrinsics.checkNotNullParameter(socketMessageInfo, "sendMesageInfo");
    }

    public void sendMessageSuccess(@NotNull SendMessageInfo<Object> sendMessageInfo) {
        Intrinsics.checkNotNullParameter(sendMessageInfo, "sendMessageInfo");
    }

    ChatOrderMgr$initMessageListener$1(ChatOrderMgr chatOrderMgr) {
        this.this$0 = chatOrderMgr;
    }

    public void sendMessageError(@NotNull SocketMessageInfo socketMessageInfo) {
        Intrinsics.checkNotNullParameter(socketMessageInfo, "sendMesageInfo");
        socketMessageInfo = this.this$0.getMsgInfo((int) socketMessageInfo.getMsgId());
        IChatOrderMsgListener mIChatMsgListener = this.this$0.getMIChatMsgListener();
        if (mIChatMsgListener != null) {
            mIChatMsgListener.sendMsgChat(2, socketMessageInfo);
        }
    }

    public void feedbackReceiveMessage(@NotNull FeedBackReceiveMessageInfo feedBackReceiveMessageInfo) {
        ChatOrderMgr$initMessageListener$1 chatOrderMgr$initMessageListener$1 = this;
        Intrinsics.checkNotNullParameter(feedBackReceiveMessageInfo, "feedBackReceiveMessageInfo");
        MsgOrderInfo msgOrderInfo = new MsgOrderInfo(null, null, false, 0, 0, 0, null, 0, null, 0, 0, null, null, 8191, null);
        String content = feedBackReceiveMessageInfo.getContent();
        String str = "";
        if (content == null) {
            content = str;
        }
        msgOrderInfo.setContent(content);
        content = feedBackReceiveMessageInfo.getVodPath();
        if (content == null) {
            content = str;
        }
        msgOrderInfo.setVodPath(content);
        if (feedBackReceiveMessageInfo.getType() == 2) {
            content = feedBackReceiveMessageInfo.getImgPath();
            if (content == null) {
                content = str;
            }
            msgOrderInfo.setCoverPath(content);
        } else if (feedBackReceiveMessageInfo.getType() == 1) {
            content = feedBackReceiveMessageInfo.getImgPath();
            if (content == null) {
                content = str;
            }
            msgOrderInfo.setImgPath(content);
        }
        msgOrderInfo.setType(feedBackReceiveMessageInfo.getType());
        msgOrderInfo.setMsgId((int) feedBackReceiveMessageInfo.getMsgId());
        msgOrderInfo.setMe(feedBackReceiveMessageInfo.isMe());
        msgOrderInfo.setSendTime(feedBackReceiveMessageInfo.getSendTime());
        String workCode = feedBackReceiveMessageInfo.getWorkCode();
        if (workCode == null) {
            workCode = str;
        }
        msgOrderInfo.setWorkCode(workCode);
        List arrayList = new ArrayList();
        arrayList.add(msgOrderInfo);
        int filterMaxMsgId = chatOrderMgr$initMessageListener$1.this$0.getMChatMsgHelper().getFilterMaxMsgId(arrayList);
        if (chatOrderMgr$initMessageListener$1.this$0.getMaxMsgId() + 1 != filterMaxMsgId) {
            ChatOrderMgr chatOrderMgr = chatOrderMgr$initMessageListener$1.this$0;
            MsgOrderInfo msgOrderInfo2 = r2;
            MsgOrderInfo msgOrderInfo3 = new MsgOrderInfo(null, null, false, 0, 0, 0, null, 0, null, 0, 0, null, null, 8191, null);
            chatOrderMgr.chatNewMsg1(msgOrderInfo2);
            return;
        }
        chatOrderMgr$initMessageListener$1.this$0.setMaxMsgId(filterMaxMsgId);
        IChatOrderMsgListener mIChatMsgListener = chatOrderMgr$initMessageListener$1.this$0.getMIChatMsgListener();
        if (mIChatMsgListener != null) {
            mIChatMsgListener.newMsgChat(3, arrayList);
        }
        chatOrderMgr$initMessageListener$1.this$0.statisticalNoReadMsg(msgOrderInfo.getWorkCode());
        if (!arrayList.isEmpty()) {
            chatOrderMgr = chatOrderMgr$initMessageListener$1.this$0;
            chatOrderMgr.setMaxMsgId(chatOrderMgr.getMChatMsgHelper().getFilterMaxMsgId(arrayList));
        }
        if (chatOrderMgr$initMessageListener$1.this$0.getChatHasNewMsg()) {
            chatOrderMgr = chatOrderMgr$initMessageListener$1.this$0;
            chatOrderMgr.setMinMsgId(chatOrderMgr.getMChatMsgHelper().getFilterMinMsgId(arrayList));
            chatOrderMgr$initMessageListener$1.this$0.setChatHasNewMsg(false);
        }
    }

    public void feedbackSendMessage(@NotNull SendMessageInfo<Object> sendMessageInfo) {
        Intrinsics.checkNotNullParameter(sendMessageInfo, "sendMessageInfo");
        MsgOrderInfo msgInfo = this.this$0.getMsgInfo(sendMessageInfo.getSeq());
        if (msgInfo != null) {
            msgInfo.setMsgId(sendMessageInfo.getMsgId());
        }
        this.this$0.sendMsgSuccessData(msgInfo);
    }

    public void feedbackDeleteMessage(@NotNull DeleteMessageInfo deleteMessageInfo) {
        Intrinsics.checkNotNullParameter(deleteMessageInfo, "deleteMessageInfo");
        if (Intrinsics.areEqual(this.this$0.getWorkCode(), deleteMessageInfo.getWorkCode())) {
            IChatOrderMsgListener mIChatMsgListener = this.this$0.getMIChatMsgListener();
            if (mIChatMsgListener != null) {
                mIChatMsgListener.removeMsgChat(deleteMessageInfo.getMsgIdList());
            }
        }
    }
}
