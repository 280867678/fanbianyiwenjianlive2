package com.seven.movie.im.mvp.presenter;

import android.os.Bundle;
import android.os.Handler;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.game.listener.ImMessageListener;
import com.seven.movie.commonservice.im.bean.ChatInfo;
import com.seven.movie.commonservice.im.service.SocketService;
import com.seven.movie.im.app.service.IMChatService;
import com.seven.movie.im.app.service.IMModelLfServiceImpl;
import com.seven.movie.im.app.service.IMModelServiceImpl;
import com.seven.movie.im.mvp.contract.ChatListContract$Model;
import com.seven.movie.im.mvp.contract.ChatListContract$View;
import com.seven.movie.im.mvp.model.ChatMsgHelper;
import com.seven.movie.im.mvp.model.db.ChatDB;
import com.seven.movie.im.mvp.model.db.ChatListDB;
import com.seven.movie.im.mvp.model.db.mrg.ChatListMgr;
import com.seven.movie.im.mvp.model.db.mrg.ChatMgr;
import com.seven.movie.im.mvp.model.db.service.IMService;
import com.seven.movie.im.mvp.ui.adapter.ChatUserAdapter;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001:\u0001[B\u0017\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ \u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010=0\u00042\u000e\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0014J\b\u0010?\u001a\u00020@H\u0002J$\u0010A\u001a\u00020@2\u000e\u0010B\u001a\n\u0012\u0004\u0012\u00020C\u0018\u00010\u00042\f\u0010D\u001a\b\u0012\u0004\u0012\u0002050\u0004J\"\u0010E\u001a\u00020@2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020C0\u00042\f\u0010D\u001a\b\u0012\u0004\u0012\u0002050\u0004J\u000e\u0010F\u001a\b\u0012\u0002\b\u0003\u0018\u00010GH\u0014J\u000e\u0010H\u001a\u00020@2\u0006\u0010I\u001a\u00020\u0010J\u0012\u0010J\u001a\u00020@2\b\u0010K\u001a\u0004\u0018\u00010LH\u0016J\b\u0010M\u001a\u00020@H\u0002J\b\u0010N\u001a\u00020@H\u0002J\b\u0010O\u001a\u00020\u0010H\u0002J\b\u0010P\u001a\u00020@H\u0016J\b\u0010Q\u001a\u00020\u0010H\u0014J\b\u0010R\u001a\u00020@H\u0016J\b\u0010S\u001a\u00020@H\u0016J\u0012\u0010T\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010UH\u0014J\b\u0010V\u001a\u00020@H\u0002J\u0018\u0010W\u001a\u00020@2\u0006\u0010X\u001a\u0002052\u0006\u0010I\u001a\u00020\u0010H\u0002J\u0006\u0010Y\u001a\u00020@J\b\u0010Z\u001a\u00020@H\u0002R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u000e\u0010\"\u001a\u00020#X\u000e¢\u0006\u0002\n\u0000R\u0016\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010%X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010(\u001a\u00020)8FX\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b*\u0010+R\u001a\u0010.\u001a\u00020/X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u00104\u001a\u000205X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0012\u0010:\u001a\u00060;R\u00020\u0000X\u000e¢\u0006\u0002\n\u0000¨\u0006\\"}, d2 = {"Lcom/seven/movie/im/mvp/presenter/ChatListPresenterNew;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/im/mvp/contract/ChatListContract$Model;", "Lcom/seven/movie/im/mvp/contract/ChatListContract$View;", "", "Lcom/seven/movie/commonservice/im/bean/ChatInfo;", "model", "rootView", "(Lcom/seven/movie/im/mvp/contract/ChatListContract$Model;Lcom/seven/movie/im/mvp/contract/ChatListContract$View;)V", "imMessageListener", "Lcom/seven/movie/commonservice/game/listener/ImMessageListener;", "getImMessageListener", "()Lcom/seven/movie/commonservice/game/listener/ImMessageListener;", "setImMessageListener", "(Lcom/seven/movie/commonservice/game/listener/ImMessageListener;)V", "isCurrentActivity", "", "()Z", "setCurrentActivity", "(Z)V", "isLf", "setLf", "mChatListMgr", "Lcom/seven/movie/im/mvp/model/db/mrg/ChatListMgr;", "getMChatListMgr", "()Lcom/seven/movie/im/mvp/model/db/mrg/ChatListMgr;", "setMChatListMgr", "(Lcom/seven/movie/im/mvp/model/db/mrg/ChatListMgr;)V", "mChatMgr", "Lcom/seven/movie/im/mvp/model/db/mrg/ChatMgr;", "getMChatMgr", "()Lcom/seven/movie/im/mvp/model/db/mrg/ChatMgr;", "setMChatMgr", "(Lcom/seven/movie/im/mvp/model/db/mrg/ChatMgr;)V", "mChatMsgHelper", "Lcom/seven/movie/im/mvp/model/ChatMsgHelper;", "mHEditHelper", "Lcom/seven/movie/common/helper/HEditHelper;", "mIMModelServiceImpl", "Lcom/seven/movie/im/app/service/IMChatService;", "socketService", "Lcom/seven/movie/commonservice/im/service/SocketService;", "getSocketService", "()Lcom/seven/movie/commonservice/im/service/SocketService;", "socketService$delegate", "Lkotlin/Lazy;", "watchMsgHandler", "Landroid/os/Handler;", "getWatchMsgHandler", "()Landroid/os/Handler;", "setWatchMsgHandler", "(Landroid/os/Handler;)V", "watchMsgTimeout", "", "getWatchMsgTimeout", "()I", "setWatchMsgTimeout", "(I)V", "watchNewChatRunnable", "Lcom/seven/movie/im/mvp/presenter/ChatListPresenterNew$WatchNewChatRunnable;", "convertPageData", "", "l", "cycleNewChat", "", "deleteChat", "chatIds", "", "otherIds", "deleteChatSession", "exePageRequest", "Lio/reactivex/Observable;", "fetchNewChat", "isNeedCycle", "init", "dataBundle", "Landroid/os/Bundle;", "initEditHelper", "initMessageListener", "isSocketLogin", "loadFirstData", "loadPageBefore", "onDestroy", "onRefresh", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "receiveNewInfo", "refreshChatList", "newChatTime", "refreshMsgCount", "stopRefreshNewChat", "WatchNewChatRunnable", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ChatListPresenterNew extends HLWBasePagePresenter<ChatListContract$Model, ChatListContract$View, List<ChatInfo>> {
    @Nullable
    private ImMessageListener imMessageListener;
    private boolean isCurrentActivity;
    private boolean isLf;
    @Nullable
    private ChatListMgr mChatListMgr;
    @Nullable
    private ChatMgr mChatMgr;
    private ChatMsgHelper mChatMsgHelper = new ChatMsgHelper();
    private HEditHelper<ChatInfo> mHEditHelper;
    private IMChatService mIMModelServiceImpl;
    @NotNull
    private final Lazy socketService$delegate = LazyKt.lazy(ChatListPresenterNew$socketService$2.INSTANCE);
    @NotNull
    private Handler watchMsgHandler = new Handler();
    private int watchMsgTimeout = 60000;
    private ChatListPresenterNew$WatchNewChatRunnable watchNewChatRunnable = new ChatListPresenterNew$WatchNewChatRunnable(this);

    @Nullable
    protected Observable<?> exePageRequest() {
        return null;
    }

    @NotNull
    public final SocketService getSocketService() {
        return (SocketService) this.socketService$delegate.getValue();
    }

    public ChatListPresenterNew(@Nullable ChatListContract$Model chatListContract$Model, @NotNull ChatListContract$View chatListContract$View) {
        Intrinsics.checkNotNullParameter(chatListContract$View, "rootView");
        super(chatListContract$Model, chatListContract$View);
    }

    public final int getWatchMsgTimeout() {
        return this.watchMsgTimeout;
    }

    public final void setWatchMsgTimeout(int i) {
        this.watchMsgTimeout = i;
    }

    @NotNull
    public final Handler getWatchMsgHandler() {
        return this.watchMsgHandler;
    }

    public final void setWatchMsgHandler(@NotNull Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "<set-?>");
        this.watchMsgHandler = handler;
    }

    @Nullable
    public final ImMessageListener getImMessageListener() {
        return this.imMessageListener;
    }

    public final void setImMessageListener(@Nullable ImMessageListener imMessageListener) {
        this.imMessageListener = imMessageListener;
    }

    public final boolean isLf() {
        return this.isLf;
    }

    public final void setLf(boolean z) {
        this.isLf = z;
    }

    public final boolean isCurrentActivity() {
        return this.isCurrentActivity;
    }

    public final void setCurrentActivity(boolean z) {
        this.isCurrentActivity = z;
    }

    @Nullable
    public final ChatListMgr getMChatListMgr() {
        return this.mChatListMgr;
    }

    public final void setMChatListMgr(@Nullable ChatListMgr chatListMgr) {
        this.mChatListMgr = chatListMgr;
    }

    @Nullable
    public final ChatMgr getMChatMgr() {
        return this.mChatMgr;
    }

    public final void setMChatMgr(@Nullable ChatMgr chatMgr) {
        this.mChatMgr = chatMgr;
    }

    public void init(@Nullable Bundle bundle) {
        this.isLf = bundle != null ? bundle.getBoolean(ApiConstant.IS_LOUFENG) : false;
        if (this.isLf) {
            this.mChatListMgr = new ChatListMgr(2);
            this.mIMModelServiceImpl = new IMModelLfServiceImpl();
        } else {
            this.mChatListMgr = new ChatListMgr(1);
            this.mIMModelServiceImpl = new IMModelServiceImpl();
        }
        ChatListMgr chatListMgr = this.mChatListMgr;
        if (chatListMgr != null) {
            chatListMgr.initChatList();
        }
        super.init(bundle);
        this.mPageEngine.newBuilder().setPageSize(20).setDefaultPage(1).builder();
        initMessageListener();
        bundle = getSocketService();
        ImMessageListener imMessageListener = this.imMessageListener;
        Intrinsics.checkNotNull(imMessageListener);
        bundle.addListener(imMessageListener);
    }

    @Nullable
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        return new ChatUserAdapter(this.isLf);
    }

    protected boolean loadPageBefore() {
        initEditHelper();
        return false;
    }

    public void loadFirstData() {
        this.requestDataType = 1;
        ((ChatListContract$View) this.mRootView).showLoadingView();
        ChatListMgr chatListMgr = this.mChatListMgr;
        if (chatListMgr != null) {
            chatListMgr.loadChatList2(new ChatListPresenterNew$loadFirstData$1(this));
        }
    }

    public void onRefresh() {
        this.requestDataType = 2;
        fetchNewChat(false);
    }

    @NotNull
    protected List<Object> convertPageData(@Nullable List<ChatInfo> list) {
        HEditHelper hEditHelper;
        int i = this.requestDataType;
        if (i != 1) {
            if (i != 2) {
                hEditHelper = this.mHEditHelper;
                Intrinsics.checkNotNull(hEditHelper);
                list = hEditHelper.addConvertData(list);
                Intrinsics.checkNotNullExpressionValue(list, "mHEditHelper!!.addConvertData(l)");
                return CollectionsKt.toMutableList(list);
            }
        }
        hEditHelper = this.mHEditHelper;
        Intrinsics.checkNotNull(hEditHelper);
        list = hEditHelper.convertData(list);
        Intrinsics.checkNotNullExpressionValue(list, "mHEditHelper!!.convertData(l)");
        return CollectionsKt.toMutableList(list);
    }

    private final void receiveNewInfo() {
        ChatListMgr chatListMgr = this.mChatListMgr;
        if (chatListMgr != null) {
            chatListMgr.loadNewChatList(new ChatListPresenterNew$receiveNewInfo$1(this));
        }
    }

    private final void stopRefreshNewChat() {
        this.watchMsgHandler.removeCallbacks(this.watchNewChatRunnable);
    }

    public final void fetchNewChat(boolean z) {
        IMChatService iMChatService = this.mIMModelServiceImpl;
        if (iMChatService != null) {
            ObservableTransformer composeNoLoading = composeNoLoading();
            Intrinsics.checkNotNullExpressionValue(composeNoLoading, "composeNoLoading()");
            iMChatService.getUserLastMsgTime(composeNoLoading, new ChatListPresenterNew$fetchNewChat$1(this, z));
        }
    }

    private final void refreshChatList(int i, boolean z) {
        BaseQuickAdapter baseQuickAdapter = this.mAdapter;
        Object data = baseQuickAdapter != null ? baseQuickAdapter.getData() : null;
        if (data != null) {
            i = this.mChatMsgHelper.compareMsgInfoTime(i, TypeIntrinsics.asMutableList(data));
            HEditHelper hEditHelper = this.mHEditHelper;
            if (hEditHelper != null && hEditHelper.isEdit() && z) {
                cycleNewChat();
                return;
            }
            if (i != 0) {
                receiveNewInfo();
            } else {
                this.mStatusViewUse.showNoNextPage(6);
            }
            if (z) {
                cycleNewChat();
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableList<com.seven.movie.common.mvp.model.entity.HEditBean<com.seven.movie.commonservice.im.bean.ChatInfo>>");
    }

    public final void refreshMsgCount() {
        int readMsgCount = IMService.INSTANCE.readMsgCount();
        if (readMsgCount > 0) {
            BaseQuickAdapter baseQuickAdapter = this.mAdapter;
            Object data = baseQuickAdapter != null ? baseQuickAdapter.getData() : null;
            if (data != null) {
                List<HEditBean> asMutableList = TypeIntrinsics.asMutableList(data);
                int readMsgMapKey = IMService.INSTANCE.readMsgMapKey();
                Object obj = null;
                for (HEditBean data2 : asMutableList) {
                    ChatInfo chatInfo = (ChatInfo) data2.getData();
                    if (chatInfo.getOtherUid() == readMsgMapKey) {
                        int noReadCount = chatInfo.getNoReadCount() - readMsgCount;
                        if (noReadCount >= 0) {
                            chatInfo.setNoReadCount(noReadCount);
                        }
                        obj = 1;
                        ChatListMgr chatListMgr = this.mChatListMgr;
                        if (chatListMgr != null) {
                            ChatListDB mChatListDB = chatListMgr.getMChatListDB();
                            if (mChatListDB != null) {
                                mChatListDB.addOrUpdateChatList(chatInfo);
                            }
                        }
                        if (obj != null) {
                            this.mAdapter.notifyDataSetChanged();
                            IMService.INSTANCE.cleanReadMsgMap();
                            return;
                        }
                        return;
                    }
                }
                if (obj != null) {
                    this.mAdapter.notifyDataSetChanged();
                    IMService.INSTANCE.cleanReadMsgMap();
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableList<com.seven.movie.common.mvp.model.entity.HEditBean<com.seven.movie.commonservice.im.bean.ChatInfo>>");
        }
    }

    private final void cycleNewChat() {
        this.watchMsgHandler.postDelayed(this.watchNewChatRunnable, (long) this.watchMsgTimeout);
    }

    private final void initEditHelper() {
        this.mHEditHelper = new HEditHelper();
        ChatListContract$View chatListContract$View = (ChatListContract$View) this.mRootView;
        HEditHelper hEditHelper = this.mHEditHelper;
        Intrinsics.checkNotNull(hEditHelper);
        chatListContract$View.setEditOperation(hEditHelper);
        HEditHelper hEditHelper2 = this.mHEditHelper;
        if (hEditHelper2 != null) {
            hEditHelper2.setEditListener(new ChatListPresenterNew$initEditHelper$1(this));
        }
        hEditHelper2 = this.mHEditHelper;
        if (hEditHelper2 != null) {
            hEditHelper2.setOnItemClick(new ChatListPresenterNew$initEditHelper$2(this));
        }
        BaseQuickAdapter baseQuickAdapter = this.mAdapter;
        if (baseQuickAdapter != null) {
            ChatUserAdapter chatUserAdapter = (ChatUserAdapter) baseQuickAdapter;
            hEditHelper = this.mHEditHelper;
            Intrinsics.checkNotNull(hEditHelper);
            chatUserAdapter.sethEditHelper(hEditHelper);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.im.mvp.ui.adapter.ChatUserAdapter");
    }

    public final void deleteChatSession(@NotNull List<String> list, @NotNull List<Integer> list2) {
        Intrinsics.checkNotNullParameter(list, "chatIds");
        Intrinsics.checkNotNullParameter(list2, "otherIds");
        ((ChatListContract$View) this.mRootView).showLoadingView();
        IMChatService iMChatService = this.mIMModelServiceImpl;
        if (iMChatService != null) {
            iMChatService.removeChat(list, new ChatListPresenterNew$deleteChatSession$1(this, list, list2));
        }
    }

    private final void initMessageListener() {
        this.imMessageListener = new ChatListPresenterNew$initMessageListener$1(this);
    }

    private final boolean isSocketLogin() {
        return getSocketService().isSocketLogin();
    }

    public void onDestroy() {
        stopRefreshNewChat();
        super.onDestroy();
        if (this.imMessageListener != null) {
            SocketService socketService = getSocketService();
            ImMessageListener imMessageListener = this.imMessageListener;
            Intrinsics.checkNotNull(imMessageListener);
            socketService.removeListener(imMessageListener);
        }
    }

    public final void deleteChat(@Nullable List<String> list, @NotNull List<Integer> list2) {
        ChatMgr chatMgr;
        Intrinsics.checkNotNullParameter(list2, "otherIds");
        if (this.isLf) {
            chatMgr = new ChatMgr(2);
        } else {
            chatMgr = new ChatMgr(1);
        }
        this.mChatMgr = chatMgr;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ChatDB chatDb;
                ChatMgr chatMgr2 = this.mChatMgr;
                if (chatMgr2 != null) {
                    chatDb = chatMgr2.getChatDb();
                    if (chatDb != null) {
                        chatDb.initChat(((Number) list2.get(i)).intValue());
                    }
                }
                chatMgr2 = this.mChatMgr;
                if (chatMgr2 != null) {
                    chatDb = chatMgr2.getChatDb();
                    if (chatDb != null) {
                        chatDb.deleteChat((String) list.get(i));
                    }
                }
            }
        }
    }
}
