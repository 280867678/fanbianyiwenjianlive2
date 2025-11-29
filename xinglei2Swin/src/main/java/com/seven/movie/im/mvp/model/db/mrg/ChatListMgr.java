package com.seven.movie.im.mvp.model.db.mrg;

import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.im.bean.ChatInfo;
import com.seven.movie.im.app.service.IMChatService;
import com.seven.movie.im.app.service.IMModelLfServiceImpl;
import com.seven.movie.im.app.service.IMModelServiceImpl;
import com.seven.movie.im.mvp.model.db.ChatListDB;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 #2\u00020\u0001:\u0001#B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0012J\u001c\u0010\u0014\u001a\u00020\u00122\u0014\u0010\u0015\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u0016J4\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0014\u0010\u0015\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u0016H\u0002J\u001c\u0010\u001c\u001a\u00020\u00122\u0014\u0010\u0015\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u0016J4\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u00032\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0014\u0010\u0015\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u0016H\u0002J4\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00180\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0012\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\"0\u0017R\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006$"}, d2 = {"Lcom/seven/movie/im/mvp/model/db/mrg/ChatListMgr;", "", "chatType", "", "(I)V", "mChatListDB", "Lcom/seven/movie/im/mvp/model/db/ChatListDB;", "getMChatListDB", "()Lcom/seven/movie/im/mvp/model/db/ChatListDB;", "setMChatListDB", "(Lcom/seven/movie/im/mvp/model/db/ChatListDB;)V", "mIMModelServiceImpl", "Lcom/seven/movie/im/app/service/IMChatService;", "getMIMModelServiceImpl", "()Lcom/seven/movie/im/app/service/IMChatService;", "setMIMModelServiceImpl", "(Lcom/seven/movie/im/app/service/IMChatService;)V", "clear", "", "initChatList", "loadChatList2", "callback", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "", "Lcom/seven/movie/commonservice/im/bean/ChatInfo;", "id", "", "chatInfoList", "loadNewChatList", "pageIndex", "modifyChatList", "", "newChatInfoList", "editChatInfoList", "Lcom/seven/movie/common/mvp/model/entity/HEditBean;", "Companion", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ChatListMgr {
    public static final Companion Companion = new Companion();
    @NotNull
    public static final String IM_CHAT_LIST_KEY = "iclk_";
    @NotNull
    public static final String IM_CHAT_LIST_KEY_INDEX = "c_k_l_index";
    @NotNull
    public static final String LF_IM_CHAT_LIST_KEY = "lficlk_";
    @NotNull
    public static final String LF_IM_CHAT_LIST_KEY_INDEX = "lfc_k_l_index";
    @NotNull
    private ChatListDB mChatListDB;
    @NotNull
    private IMChatService mIMModelServiceImpl;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/seven/movie/im/mvp/model/db/mrg/ChatListMgr$Companion;", "", "()V", "IM_CHAT_LIST_KEY", "", "IM_CHAT_LIST_KEY_INDEX", "LF_IM_CHAT_LIST_KEY", "LF_IM_CHAT_LIST_KEY_INDEX", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }
    }

    @NotNull
    public final IMChatService getMIMModelServiceImpl() {
        return this.mIMModelServiceImpl;
    }

    public final void setMIMModelServiceImpl(@NotNull IMChatService iMChatService) {
        Intrinsics.checkNotNullParameter(iMChatService, "<set-?>");
        this.mIMModelServiceImpl = iMChatService;
    }

    @NotNull
    public final ChatListDB getMChatListDB() {
        return this.mChatListDB;
    }

    public final void setMChatListDB(@NotNull ChatListDB chatListDB) {
        Intrinsics.checkNotNullParameter(chatListDB, "<set-?>");
        this.mChatListDB = chatListDB;
    }

    public ChatListMgr(int i) {
        if (i != 2) {
            this.mChatListDB = new ChatListDB(IM_CHAT_LIST_KEY_INDEX, IM_CHAT_LIST_KEY);
            this.mIMModelServiceImpl = new IMModelServiceImpl();
            return;
        }
        this.mChatListDB = new ChatListDB(LF_IM_CHAT_LIST_KEY_INDEX, LF_IM_CHAT_LIST_KEY);
        this.mIMModelServiceImpl = new IMModelLfServiceImpl();
    }

    public final void initChatList() {
        this.mChatListDB.initChatList();
    }

    public final void loadChatList2(@Nullable NetModelCallback<List<ChatInfo>> netModelCallback) {
        List arrayList = new ArrayList();
        if (this.mChatListDB.hasLocalData()) {
            arrayList.addAll(this.mChatListDB.queryChatListAll());
            if (netModelCallback != null) {
                netModelCallback.onSuccess(arrayList);
            }
            return;
        }
        loadChatList2("", arrayList, netModelCallback);
    }

    private final void loadChatList2(String str, List<ChatInfo> list, NetModelCallback<List<ChatInfo>> netModelCallback) {
        this.mIMModelServiceImpl.chatListById(str, new ChatListMgr$loadChatList2$1(this, list, netModelCallback));
    }

    public final void loadNewChatList(@Nullable NetModelCallback<List<ChatInfo>> netModelCallback) {
        loadNewChatList(1, new ArrayList(), netModelCallback);
    }

    private final void loadNewChatList(int i, List<ChatInfo> list, NetModelCallback<List<ChatInfo>> netModelCallback) {
        this.mIMModelServiceImpl.chatListByNoPoll(i, new ChatListMgr$loadNewChatList$1(this, list, i, netModelCallback));
    }

    @NotNull
    public final Map<Integer, ChatInfo> modifyChatList(@NotNull List<ChatInfo> list, @NotNull List<HEditBean<ChatInfo>> list2) {
        Intrinsics.checkNotNullParameter(list, "newChatInfoList");
        Intrinsics.checkNotNullParameter(list2, "editChatInfoList");
        Map<Integer, ChatInfo> linkedHashMap = new LinkedHashMap();
        if (list2.isEmpty() || list.isEmpty()) {
            return linkedHashMap;
        }
        int i = -100;
        for (ChatInfo chatInfo : list) {
            Object obj = 1;
            int i2 = 0;
            for (HEditBean data : list2) {
                if (Intrinsics.areEqual(chatInfo.getChatId(), ((ChatInfo) data.getData()).getChatId())) {
                    linkedHashMap.put(Integer.valueOf(i2), chatInfo);
                    obj = null;
                }
                i2++;
            }
            if (obj != null) {
                linkedHashMap.put(Integer.valueOf(i), chatInfo);
                i--;
            }
        }
        return linkedHashMap;
    }

    public final void clear() {
        this.mChatListDB.deleteAllChatList();
    }
}
