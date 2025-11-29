package com.seven.movie.p084im.mvp.model.p086db.mrg;

import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.p071im.bean.ChatInfo;
import com.seven.movie.p084im.app.service.IMChatService;
import com.seven.movie.p084im.app.service.IMModelLfServiceImpl;
import com.seven.movie.p084im.app.service.IMModelServiceImpl;
import com.seven.movie.p084im.mvp.model.p086db.ChatListDB;
import com.slzhibo.library.utils.LogConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 #2\u00020\u0001:\u0001#B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0012J\u001c\u0010\u0014\u001a\u00020\u00122\u0014\u0010\u0015\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u0016J4\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0014\u0010\u0015\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u0016H\u0002J\u001c\u0010\u001c\u001a\u00020\u00122\u0014\u0010\u0015\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u0016J4\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u00032\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0014\u0010\u0015\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u0016H\u0002J4\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00180\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0012\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\"0\u0017R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006$"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/db/mrg/ChatListMgr;", "", LogConstants.CHAT_TYPE, "", "(I)V", "mChatListDB", "Lcom/seven/movie/im/mvp/model/db/ChatListDB;", "getMChatListDB", "()Lcom/seven/movie/im/mvp/model/db/ChatListDB;", "setMChatListDB", "(Lcom/seven/movie/im/mvp/model/db/ChatListDB;)V", "mIMModelServiceImpl", "Lcom/seven/movie/im/app/service/IMChatService;", "getMIMModelServiceImpl", "()Lcom/seven/movie/im/app/service/IMChatService;", "setMIMModelServiceImpl", "(Lcom/seven/movie/im/app/service/IMChatService;)V", "clear", "", "initChatList", "loadChatList2", "callback", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "", "Lcom/seven/movie/commonservice/im/bean/ChatInfo;", "id", "", "chatInfoList", "loadNewChatList", "pageIndex", "modifyChatList", "", "newChatInfoList", "editChatInfoList", "Lcom/seven/movie/common/mvp/model/entity/HEditBean;", "Companion", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.model.db.mrg.ChatListMgr */
/* loaded from: classes13.dex */
public final class ChatListMgr {
    public static final Companion Companion = new Companion(null);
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

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/db/mrg/ChatListMgr$Companion;", "", "()V", "IM_CHAT_LIST_KEY", "", "IM_CHAT_LIST_KEY_INDEX", "LF_IM_CHAT_LIST_KEY", "LF_IM_CHAT_LIST_KEY_INDEX", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.im.mvp.model.db.mrg.ChatListMgr$Companion */
    /* loaded from: classes13.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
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
        ArrayList arrayList = new ArrayList();
        if (this.mChatListDB.hasLocalData()) {
            arrayList.addAll(this.mChatListDB.queryChatListAll());
            if (netModelCallback != null) {
                netModelCallback.onSuccess(arrayList);
                return;
            }
            return;
        }
        loadChatList2("", arrayList, netModelCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadChatList2(String str, final List<ChatInfo> list, final NetModelCallback<List<ChatInfo>> netModelCallback) {
        this.mIMModelServiceImpl.chatListById(str, new NetModelCallback<List<ChatInfo>>() { // from class: com.seven.movie.im.mvp.model.db.mrg.ChatListMgr$loadChatList2$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str2, String str3) {
                NetModelCallback.CC.$default$onFail(this, str2, str3);
            }

            public void onSuccess(@Nullable List<ChatInfo> list2) {
                String id;
                int i = 0;
                String str2 = "";
                if (!(list2 == null || list2.isEmpty())) {
                    ChatInfo chatInfo = (ChatInfo) CollectionsKt.lastOrNull((List<? extends Object>) list2);
                    if (!(chatInfo == null || (id = chatInfo.getId()) == null)) {
                        str2 = id;
                    }
                    list.addAll(list2);
                    ChatListMgr.this.getMChatListDB().addChatList(list2);
                }
                if (list2 != null) {
                    i = list2.size();
                }
                if (i >= 50) {
                    ChatListMgr.this.loadChatList2(str2, list, netModelCallback);
                    return;
                }
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(list);
                }
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str2) {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str2);
                }
            }
        });
    }

    public final void loadNewChatList(@Nullable NetModelCallback<List<ChatInfo>> netModelCallback) {
        loadNewChatList(1, new ArrayList(), netModelCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadNewChatList(final int i, final List<ChatInfo> list, final NetModelCallback<List<ChatInfo>> netModelCallback) {
        this.mIMModelServiceImpl.chatListByNoPoll(i, new NetModelCallback<List<ChatInfo>>() { // from class: com.seven.movie.im.mvp.model.db.mrg.ChatListMgr$loadNewChatList$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@Nullable List<ChatInfo> list2) {
                int i2 = 0;
                if (!(list2 == null || list2.isEmpty())) {
                    list.addAll(list2);
                }
                if (list2 != null) {
                    i2 = list2.size();
                }
                if (i2 >= 20) {
                    ChatListMgr.this.loadNewChatList(i + 1, list, netModelCallback);
                    return;
                }
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(list);
                }
                ChatListMgr.this.getMChatListDB().addOrUpdateChatList(list);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @NotNull
    public final Map<Integer, ChatInfo> modifyChatList(@NotNull List<ChatInfo> newChatInfoList, @NotNull List<HEditBean<ChatInfo>> editChatInfoList) {
        Intrinsics.checkNotNullParameter(newChatInfoList, "newChatInfoList");
        Intrinsics.checkNotNullParameter(editChatInfoList, "editChatInfoList");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (editChatInfoList.isEmpty() || newChatInfoList.isEmpty()) {
            return linkedHashMap;
        }
        int i = -100;
        for (ChatInfo chatInfo : newChatInfoList) {
            Iterator<T> it2 = editChatInfoList.iterator();
            boolean z = true;
            int i2 = 0;
            while (it2.hasNext()) {
                if (Intrinsics.areEqual(chatInfo.getChatId(), ((ChatInfo) ((HEditBean) it2.next()).getData()).getChatId())) {
                    linkedHashMap.put(Integer.valueOf(i2), chatInfo);
                    z = false;
                }
                i2++;
            }
            if (z) {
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
