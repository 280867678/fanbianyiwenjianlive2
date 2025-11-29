package com.seven.movie.im.mvp.model.db.mrg;

import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.im.bean.ChatInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"com/seven/movie/im/mvp/model/db/mrg/ChatListMgr$loadChatList2$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "", "Lcom/seven/movie/commonservice/im/bean/ChatInfo;", "onFail", "", "code", "", "onSuccess", "data", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ChatListMgr$loadChatList2$1 implements NetModelCallback<List<ChatInfo>> {
    final /* synthetic */ NetModelCallback $callback;
    final /* synthetic */ List $chatInfoList;
    final /* synthetic */ ChatListMgr this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    ChatListMgr$loadChatList2$1(ChatListMgr chatListMgr, List list, NetModelCallback netModelCallback) {
        this.this$0 = chatListMgr;
        this.$chatInfoList = list;
        this.$callback = netModelCallback;
    }

    public void onSuccess(@Nullable List<ChatInfo> list) {
        Object obj;
        String str;
        ChatInfo chatInfo;
        String id;
        int i = 0;
        if (list != null) {
            if (!list.isEmpty()) {
                obj = null;
                str = "";
                if (obj == null) {
                    chatInfo = (ChatInfo) CollectionsKt.lastOrNull(list);
                    if (chatInfo != null) {
                        id = chatInfo.getId();
                        if (id != null) {
                            str = id;
                        }
                    }
                    this.$chatInfoList.addAll(list);
                    this.this$0.getMChatListDB().addChatList(list);
                }
                if (list != null) {
                    i = list.size();
                }
                if (i < 50) {
                    ChatListMgr.access$loadChatList2(this.this$0, str, this.$chatInfoList, this.$callback);
                }
                list = this.$callback;
                if (list != null) {
                    list.onSuccess(this.$chatInfoList);
                    return;
                }
                return;
            }
        }
        obj = 1;
        str = "";
        if (obj == null) {
            chatInfo = (ChatInfo) CollectionsKt.lastOrNull(list);
            if (chatInfo != null) {
                id = chatInfo.getId();
                if (id != null) {
                    str = id;
                }
            }
            this.$chatInfoList.addAll(list);
            this.this$0.getMChatListDB().addChatList(list);
        }
        if (list != null) {
            i = list.size();
        }
        if (i < 50) {
            list = this.$callback;
            if (list != null) {
                list.onSuccess(this.$chatInfoList);
                return;
            }
            return;
        }
        ChatListMgr.access$loadChatList2(this.this$0, str, this.$chatInfoList, this.$callback);
    }

    public void onFail(@Nullable String str) {
        NetModelCallback netModelCallback = this.$callback;
        if (netModelCallback != null) {
            netModelCallback.onFail(str);
        }
    }
}
