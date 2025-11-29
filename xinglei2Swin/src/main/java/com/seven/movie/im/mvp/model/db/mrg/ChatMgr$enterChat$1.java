package com.seven.movie.im.mvp.model.db.mrg;

import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.game.listener.ImMessageListener;
import com.seven.movie.im.mvp.model.db.listener.IChatMsgListener;
import com.seven.movie.im.mvp.model.entity.EnterChatResult;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/seven/movie/im/mvp/model/db/mrg/ChatMgr$enterChat$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "Lcom/seven/movie/im/mvp/model/entity/EnterChatResult;", "onFail", "", "code", "", "onSuccess", "data", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ChatMgr$enterChat$1 implements NetModelCallback<EnterChatResult> {
    final /* synthetic */ ChatMgr this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    ChatMgr$enterChat$1(ChatMgr chatMgr) {
        this.this$0 = chatMgr;
    }

    public void onSuccess(@Nullable EnterChatResult enterChatResult) {
        List fetchMsgList;
        ChatMgr chatMgr;
        IChatMsgListener mIChatMsgListener;
        this.this$0.setNeedWatchMsg(true);
        IChatMsgListener mIChatMsgListener2 = this.this$0.getMIChatMsgListener();
        if (mIChatMsgListener2 != null) {
            mIChatMsgListener2.isBlock(enterChatResult != null ? enterChatResult.getBlock() : false);
        }
        if (enterChatResult != null) {
            fetchMsgList = enterChatResult.fetchMsgList();
            if (fetchMsgList != null) {
                this.this$0.setEnterChatResult(enterChatResult);
                this.this$0.setWatchMsgTimeout((enterChatResult == null ? enterChatResult.getWatchSecond() : 10) * 1000);
                enterChatResult = new ArrayList();
                if (this.this$0.getChatDb().hasLocalData()) {
                    enterChatResult.addAll(this.this$0.getChatDb().queryChatAll());
                }
                enterChatResult.addAll(fetchMsgList);
                this.this$0.getChatDb().addChat(fetchMsgList);
                chatMgr = this.this$0;
                chatMgr.setMaxMsgId(chatMgr.getMChatMsgHelper().getFilterMaxMsgId(enterChatResult));
                chatMgr = this.this$0;
                chatMgr.setMinMsgId(chatMgr.getMChatMsgHelper().getFilterMinMsgId(enterChatResult));
                mIChatMsgListener = this.this$0.getMIChatMsgListener();
                if (mIChatMsgListener != null) {
                    mIChatMsgListener.enterChat(3, enterChatResult);
                }
                this.this$0.statisticalNoReadMsg(fetchMsgList, true);
                if (this.this$0.isSocketLogin() == null) {
                    enterChatResult = this.this$0.getSocketService();
                    ImMessageListener imMessageListener = this.this$0.getImMessageListener();
                    Intrinsics.checkNotNull(imMessageListener);
                    enterChatResult.addListener(imMessageListener);
                }
                this.this$0.startWatchNewMsg(0);
                return;
            }
        }
        fetchMsgList = new ArrayList();
        this.this$0.setEnterChatResult(enterChatResult);
        if (enterChatResult == null) {
        }
        this.this$0.setWatchMsgTimeout((enterChatResult == null ? enterChatResult.getWatchSecond() : 10) * 1000);
        enterChatResult = new ArrayList();
        if (this.this$0.getChatDb().hasLocalData()) {
            enterChatResult.addAll(this.this$0.getChatDb().queryChatAll());
        }
        enterChatResult.addAll(fetchMsgList);
        this.this$0.getChatDb().addChat(fetchMsgList);
        chatMgr = this.this$0;
        chatMgr.setMaxMsgId(chatMgr.getMChatMsgHelper().getFilterMaxMsgId(enterChatResult));
        chatMgr = this.this$0;
        chatMgr.setMinMsgId(chatMgr.getMChatMsgHelper().getFilterMinMsgId(enterChatResult));
        mIChatMsgListener = this.this$0.getMIChatMsgListener();
        if (mIChatMsgListener != null) {
            mIChatMsgListener.enterChat(3, enterChatResult);
        }
        this.this$0.statisticalNoReadMsg(fetchMsgList, true);
        if (this.this$0.isSocketLogin() == null) {
            this.this$0.startWatchNewMsg(0);
            return;
        }
        enterChatResult = this.this$0.getSocketService();
        ImMessageListener imMessageListener2 = this.this$0.getImMessageListener();
        Intrinsics.checkNotNull(imMessageListener2);
        enterChatResult.addListener(imMessageListener2);
    }

    public void onFail(@Nullable String str) {
        str = this.this$0.getMIChatMsgListener();
        if (str != null) {
            str.enterChat(2, null);
        }
    }
}
