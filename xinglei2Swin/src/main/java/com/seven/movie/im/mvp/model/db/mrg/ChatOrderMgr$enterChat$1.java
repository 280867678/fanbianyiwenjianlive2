package com.seven.movie.im.mvp.model.db.mrg;

import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.game.listener.ImMessageListener;
import com.seven.movie.im.mvp.model.db.listener.IChatOrderMsgListener;
import com.seven.movie.im.mvp.model.entity.rep.EnterChatOrder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/seven/movie/im/mvp/model/db/mrg/ChatOrderMgr$enterChat$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "Lcom/seven/movie/im/mvp/model/entity/rep/EnterChatOrder;", "onFail", "", "code", "", "onSuccess", "data", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ChatOrderMgr$enterChat$1 implements NetModelCallback<EnterChatOrder> {
    final /* synthetic */ ChatOrderMgr this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    ChatOrderMgr$enterChat$1(ChatOrderMgr chatOrderMgr) {
        this.this$0 = chatOrderMgr;
    }

    public void onSuccess(@Nullable EnterChatOrder enterChatOrder) {
        Collection lastMsgList;
        List arrayList;
        ChatOrderMgr chatOrderMgr;
        IChatOrderMsgListener mIChatMsgListener;
        boolean z = true;
        this.this$0.setNeedWatchMsg(true);
        if (enterChatOrder != null) {
            lastMsgList = enterChatOrder.getLastMsgList();
            if (lastMsgList != null) {
                this.this$0.setEnterChatResult(enterChatOrder);
                this.this$0.setWatchMsgTimeout(10000);
                arrayList = new ArrayList();
                arrayList.addAll(lastMsgList);
                chatOrderMgr = this.this$0;
                chatOrderMgr.setMaxMsgId(chatOrderMgr.getMChatMsgHelper().getFilterMaxMsgId(arrayList));
                chatOrderMgr = this.this$0;
                chatOrderMgr.setMinMsgId(chatOrderMgr.getMChatMsgHelper().getFilterMinMsgId(arrayList));
                this.this$0.setHasOldMsg(arrayList.size() < 1);
                chatOrderMgr = this.this$0;
                if (arrayList.size() == 0) {
                    z = false;
                }
                chatOrderMgr.setChatHasNewMsg(z);
                mIChatMsgListener = this.this$0.getMIChatMsgListener();
                if (mIChatMsgListener != null) {
                    mIChatMsgListener.enterChat(3, enterChatOrder);
                }
                if (enterChatOrder != null) {
                    enterChatOrder = enterChatOrder.getWorkCode();
                    if (enterChatOrder != null) {
                        this.this$0.statisticalNoReadMsg(enterChatOrder);
                    }
                }
                if (this.this$0.isSocketLogin() == null) {
                    enterChatOrder = this.this$0.getSocketService();
                    ImMessageListener imMessageListener = this.this$0.getImMessageListener();
                    Intrinsics.checkNotNull(imMessageListener);
                    enterChatOrder.addListener(imMessageListener);
                }
                this.this$0.startWatchNewMsg(0);
                return;
            }
        }
        lastMsgList = new ArrayList();
        this.this$0.setEnterChatResult(enterChatOrder);
        this.this$0.setWatchMsgTimeout(10000);
        arrayList = new ArrayList();
        arrayList.addAll(lastMsgList);
        chatOrderMgr = this.this$0;
        chatOrderMgr.setMaxMsgId(chatOrderMgr.getMChatMsgHelper().getFilterMaxMsgId(arrayList));
        chatOrderMgr = this.this$0;
        chatOrderMgr.setMinMsgId(chatOrderMgr.getMChatMsgHelper().getFilterMinMsgId(arrayList));
        if (arrayList.size() < 1) {
        }
        this.this$0.setHasOldMsg(arrayList.size() < 1);
        chatOrderMgr = this.this$0;
        if (arrayList.size() == 0) {
            z = false;
        }
        chatOrderMgr.setChatHasNewMsg(z);
        mIChatMsgListener = this.this$0.getMIChatMsgListener();
        if (mIChatMsgListener != null) {
            mIChatMsgListener.enterChat(3, enterChatOrder);
        }
        if (enterChatOrder != null) {
            enterChatOrder = enterChatOrder.getWorkCode();
            if (enterChatOrder != null) {
                this.this$0.statisticalNoReadMsg(enterChatOrder);
            }
        }
        if (this.this$0.isSocketLogin() == null) {
            this.this$0.startWatchNewMsg(0);
            return;
        }
        enterChatOrder = this.this$0.getSocketService();
        ImMessageListener imMessageListener2 = this.this$0.getImMessageListener();
        Intrinsics.checkNotNull(imMessageListener2);
        enterChatOrder.addListener(imMessageListener2);
    }

    public void onFail(@Nullable String str) {
        str = this.this$0.getMIChatMsgListener();
        if (str != null) {
            str.enterChat(2, null);
        }
    }
}
