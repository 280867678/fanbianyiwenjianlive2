package com.seven.movie.im.mvp.model.db.mrg;

import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.im.mvp.model.db.listener.IChatMsgListener;
import com.seven.movie.im.mvp.model.entity.EnterChatResult;
import com.seven.movie.im.mvp.model.entity.req.MsgInfo;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"com/seven/movie/im/mvp/model/db/mrg/ChatMgr$chatNewMsg1$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "", "Lcom/seven/movie/im/mvp/model/entity/req/MsgInfo;", "onFail", "", "code", "", "onSuccess", "data", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ChatMgr$chatNewMsg1$1 implements NetModelCallback<List<MsgInfo>> {
    final /* synthetic */ MsgInfo $msgInfo;
    final /* synthetic */ ChatMgr this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    public void onFail(@Nullable String str) {
    }

    ChatMgr$chatNewMsg1$1(ChatMgr chatMgr, MsgInfo msgInfo) {
        this.this$0 = chatMgr;
        this.$msgInfo = msgInfo;
    }

    public void onSuccess(@Nullable List<MsgInfo> list) {
        IChatMsgListener mIChatMsgListener;
        if (list != null) {
            for (MsgInfo msgInfo : list) {
                EnterChatResult enterChatResult = this.this$0.getEnterChatResult();
                msgInfo.setAvatarUrl(enterChatResult != null ? enterChatResult.getAvatarUrl() : null);
            }
        }
        MsgInfo msgInfo2 = this.$msgInfo;
        boolean z = false;
        int msgId = msgInfo2 != null ? msgInfo2.getMsgId() : 0;
        if (msgId != 0) {
            mIChatMsgListener = this.this$0.getMIChatMsgListener();
            if (mIChatMsgListener != null) {
                mIChatMsgListener.removeMsgChat(msgId);
            }
        }
        mIChatMsgListener = this.this$0.getMIChatMsgListener();
        if (mIChatMsgListener != null) {
            mIChatMsgListener.newMsgChat(3, list);
        }
        this.this$0.getChatDb().addChat(list);
        this.this$0.statisticalNoReadMsg(list, false);
        if (list == null || list.isEmpty()) {
            z = true;
        }
        if (!z) {
            ChatMgr chatMgr = this.this$0;
            if (msgId == 0) {
                msgId = chatMgr.getMChatMsgHelper().getFilterMaxMsgId(list);
            }
            chatMgr.setMaxMsgId(msgId);
        }
    }
}
