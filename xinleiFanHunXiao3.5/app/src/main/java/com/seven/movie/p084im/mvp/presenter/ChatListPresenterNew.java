package com.seven.movie.p084im.mvp.presenter;

import android.os.Bundle;
import android.os.Handler;
import com.alipay.sdk.widget.C1065j;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.ArrayUtils;
import com.common.use.util.ToastUtils;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.base.StatusViewUse;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.game.listener.ImMessageListener;
import com.seven.movie.commonservice.p071im.bean.ChatInfo;
import com.seven.movie.commonservice.p071im.bean.DeleteMessageInfo;
import com.seven.movie.commonservice.p071im.bean.FeedBackReceiveMessageInfo;
import com.seven.movie.commonservice.p071im.bean.SendMessageInfo;
import com.seven.movie.commonservice.p071im.bean.SocketMessageInfo;
import com.seven.movie.commonservice.p071im.service.SocketService;
import com.seven.movie.p084im.app.service.IMChatService;
import com.seven.movie.p084im.app.service.IMModelLfServiceImpl;
import com.seven.movie.p084im.app.service.IMModelServiceImpl;
import com.seven.movie.p084im.mvp.contract.ChatListContract;
import com.seven.movie.p084im.mvp.model.ChatMsgHelper;
import com.seven.movie.p084im.mvp.model.p086db.ChatDB;
import com.seven.movie.p084im.mvp.model.p086db.ChatListDB;
import com.seven.movie.p084im.mvp.model.p086db.mrg.ChatListMgr;
import com.seven.movie.p084im.mvp.model.p086db.mrg.ChatMgr;
import com.seven.movie.p084im.mvp.model.p086db.service.IMService;
import com.seven.movie.p084im.mvp.p087ui.adapter.ChatUserAdapter;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;
import timber.log.Timber;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001:\u0001[B\u0017\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ \u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010=0\u00042\u000e\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0014J\b\u0010?\u001a\u00020@H\u0002J$\u0010A\u001a\u00020@2\u000e\u0010B\u001a\n\u0012\u0004\u0012\u00020C\u0018\u00010\u00042\f\u0010D\u001a\b\u0012\u0004\u0012\u0002050\u0004J\"\u0010E\u001a\u00020@2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020C0\u00042\f\u0010D\u001a\b\u0012\u0004\u0012\u0002050\u0004J\u000e\u0010F\u001a\b\u0012\u0002\b\u0003\u0018\u00010GH\u0014J\u000e\u0010H\u001a\u00020@2\u0006\u0010I\u001a\u00020\u0010J\u0012\u0010J\u001a\u00020@2\b\u0010K\u001a\u0004\u0018\u00010LH\u0016J\b\u0010M\u001a\u00020@H\u0002J\b\u0010N\u001a\u00020@H\u0002J\b\u0010O\u001a\u00020\u0010H\u0002J\b\u0010P\u001a\u00020@H\u0016J\b\u0010Q\u001a\u00020\u0010H\u0014J\b\u0010R\u001a\u00020@H\u0016J\b\u0010S\u001a\u00020@H\u0016J\u0012\u0010T\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010UH\u0014J\b\u0010V\u001a\u00020@H\u0002J\u0018\u0010W\u001a\u00020@2\u0006\u0010X\u001a\u0002052\u0006\u0010I\u001a\u00020\u0010H\u0002J\u0006\u0010Y\u001a\u00020@J\b\u0010Z\u001a\u00020@H\u0002R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010(\u001a\u00020)8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b*\u0010+R\u001a\u0010.\u001a\u00020/X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u00104\u001a\u000205X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0012\u0010:\u001a\u00060;R\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\\"}, m104d2 = {"Lcom/seven/movie/im/mvp/presenter/ChatListPresenterNew;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/im/mvp/contract/ChatListContract$Model;", "Lcom/seven/movie/im/mvp/contract/ChatListContract$View;", "", "Lcom/seven/movie/commonservice/im/bean/ChatInfo;", "model", "rootView", "(Lcom/seven/movie/im/mvp/contract/ChatListContract$Model;Lcom/seven/movie/im/mvp/contract/ChatListContract$View;)V", "imMessageListener", "Lcom/seven/movie/commonservice/game/listener/ImMessageListener;", "getImMessageListener", "()Lcom/seven/movie/commonservice/game/listener/ImMessageListener;", "setImMessageListener", "(Lcom/seven/movie/commonservice/game/listener/ImMessageListener;)V", "isCurrentActivity", "", "()Z", "setCurrentActivity", "(Z)V", "isLf", "setLf", "mChatListMgr", "Lcom/seven/movie/im/mvp/model/db/mrg/ChatListMgr;", "getMChatListMgr", "()Lcom/seven/movie/im/mvp/model/db/mrg/ChatListMgr;", "setMChatListMgr", "(Lcom/seven/movie/im/mvp/model/db/mrg/ChatListMgr;)V", "mChatMgr", "Lcom/seven/movie/im/mvp/model/db/mrg/ChatMgr;", "getMChatMgr", "()Lcom/seven/movie/im/mvp/model/db/mrg/ChatMgr;", "setMChatMgr", "(Lcom/seven/movie/im/mvp/model/db/mrg/ChatMgr;)V", "mChatMsgHelper", "Lcom/seven/movie/im/mvp/model/ChatMsgHelper;", "mHEditHelper", "Lcom/seven/movie/common/helper/HEditHelper;", "mIMModelServiceImpl", "Lcom/seven/movie/im/app/service/IMChatService;", "socketService", "Lcom/seven/movie/commonservice/im/service/SocketService;", "getSocketService", "()Lcom/seven/movie/commonservice/im/service/SocketService;", "socketService$delegate", "Lkotlin/Lazy;", "watchMsgHandler", "Landroid/os/Handler;", "getWatchMsgHandler", "()Landroid/os/Handler;", "setWatchMsgHandler", "(Landroid/os/Handler;)V", "watchMsgTimeout", "", "getWatchMsgTimeout", "()I", "setWatchMsgTimeout", "(I)V", "watchNewChatRunnable", "Lcom/seven/movie/im/mvp/presenter/ChatListPresenterNew$WatchNewChatRunnable;", "convertPageData", "", "l", "cycleNewChat", "", "deleteChat", "chatIds", "", "otherIds", "deleteChatSession", "exePageRequest", "Lio/reactivex/Observable;", "fetchNewChat", "isNeedCycle", "init", "dataBundle", "Landroid/os/Bundle;", "initEditHelper", "initMessageListener", "isSocketLogin", "loadFirstData", "loadPageBefore", "onDestroy", C1065j.f696e, "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "receiveNewInfo", "refreshChatList", "newChatTime", "refreshMsgCount", "stopRefreshNewChat", "WatchNewChatRunnable", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.presenter.ChatListPresenterNew */
/* loaded from: classes13.dex */
public final class ChatListPresenterNew extends HLWBasePagePresenter<ChatListContract.Model, ChatListContract.View, List<ChatInfo>> {
    @Nullable
    private ImMessageListener imMessageListener;
    private boolean isCurrentActivity;
    private boolean isLf;
    @Nullable
    private ChatListMgr mChatListMgr;
    @Nullable
    private ChatMgr mChatMgr;
    private HEditHelper<ChatInfo> mHEditHelper;
    private IMChatService mIMModelServiceImpl;
    @NotNull
    private final Lazy socketService$delegate;
    private ChatMsgHelper mChatMsgHelper = new ChatMsgHelper();
    private int watchMsgTimeout = 60000;
    @NotNull
    private Handler watchMsgHandler = new Handler();
    private WatchNewChatRunnable watchNewChatRunnable = new WatchNewChatRunnable();

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @Nullable
    protected Observable<?> exePageRequest() {
        return null;
    }

    @NotNull
    public final SocketService getSocketService() {
        return (SocketService) this.socketService$delegate.getValue();
    }

    public static final /* synthetic */ ChatListContract.View access$getMRootView$p(ChatListPresenterNew chatListPresenterNew) {
        return (ChatListContract.View) chatListPresenterNew.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatListPresenterNew(@Nullable ChatListContract.Model model, @NotNull ChatListContract.View rootView) {
        super(model, rootView);
        Lazy lazy;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        lazy = LazyKt__LazyJVMKt.lazy(ChatListPresenterNew$socketService$2.INSTANCE);
        this.socketService$delegate = lazy;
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

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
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
        SocketService socketService = getSocketService();
        ImMessageListener imMessageListener = this.imMessageListener;
        Intrinsics.checkNotNull(imMessageListener);
        socketService.addListener(imMessageListener);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @Nullable
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        return new ChatUserAdapter(this.isLf);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public boolean loadPageBefore() {
        initEditHelper();
        return false;
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter, com.seven.movie.common.mvp.IPagePresenter
    public void loadFirstData() {
        this.requestDataType = 1;
        ((ChatListContract.View) this.mRootView).showLoadingView();
        ChatListMgr chatListMgr = this.mChatListMgr;
        if (chatListMgr != null) {
            chatListMgr.loadChatList2(new NetModelCallback<List<ChatInfo>>() { // from class: com.seven.movie.im.mvp.presenter.ChatListPresenterNew$loadFirstData$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                    ChatListPresenterNew.access$getMRootView$p(ChatListPresenterNew.this).showErrorView();
                }

                public void onSuccess(@Nullable List<ChatInfo> list) {
                    int i;
                    StatusViewUse statusViewUse;
                    boolean isSocketLogin;
                    if (list != null && list.size() > 1) {
                        CollectionsKt__MutableCollectionsJVMKt.sortWith(list, new Comparator<T>() { // from class: com.seven.movie.im.mvp.presenter.ChatListPresenterNew$loadFirstData$1$onSuccess$$inlined$sortByDescending$1
                            @Override // java.util.Comparator
                            public final int compare(T t, T t2) {
                                int compareValues;
                                compareValues = ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((ChatInfo) t2).getLastMsgTime()), Long.valueOf(((ChatInfo) t).getLastMsgTime()));
                                return compareValues;
                            }
                        });
                    }
                    ChatListPresenterNew chatListPresenterNew = ChatListPresenterNew.this;
                    i = ((HLWBasePagePresenter) chatListPresenterNew).requestDataType;
                    chatListPresenterNew.handlerResponse(i, list);
                    statusViewUse = ((HLWBasePagePresenter) ChatListPresenterNew.this).mStatusViewUse;
                    statusViewUse.showNoNextPage(6);
                    ChatListPresenterNew chatListPresenterNew2 = ChatListPresenterNew.this;
                    isSocketLogin = chatListPresenterNew2.isSocketLogin();
                    chatListPresenterNew2.fetchNewChat(true ^ isSocketLogin);
                }
            });
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter, com.seven.movie.common.mvp.IPagePresenter
    public void onRefresh() {
        this.requestDataType = 2;
        fetchNewChat(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    public List<Object> convertPageData(@Nullable List<ChatInfo> list) {
        List<Object> mutableList;
        List<Object> mutableList2;
        int i = this.requestDataType;
        if (i == 1 || i == 2) {
            HEditHelper<ChatInfo> hEditHelper = this.mHEditHelper;
            Intrinsics.checkNotNull(hEditHelper);
            List<HEditBean<ChatInfo>> convertData = hEditHelper.convertData(list);
            Intrinsics.checkNotNullExpressionValue(convertData, "mHEditHelper!!.convertData(l)");
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) convertData);
            return mutableList;
        }
        HEditHelper<ChatInfo> hEditHelper2 = this.mHEditHelper;
        Intrinsics.checkNotNull(hEditHelper2);
        List<HEditBean<ChatInfo>> addConvertData = hEditHelper2.addConvertData(list);
        Intrinsics.checkNotNullExpressionValue(addConvertData, "mHEditHelper!!.addConvertData(l)");
        mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) addConvertData);
        return mutableList2;
    }

    private final void receiveNewInfo() {
        ChatListMgr chatListMgr = this.mChatListMgr;
        if (chatListMgr != null) {
            chatListMgr.loadNewChatList(new NetModelCallback<List<ChatInfo>>() { // from class: com.seven.movie.im.mvp.presenter.ChatListPresenterNew$receiveNewInfo$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                    StatusViewUse statusViewUse;
                    statusViewUse = ((HLWBasePagePresenter) ChatListPresenterNew.this).mStatusViewUse;
                    statusViewUse.showNoNextPage(6);
                }

                /* JADX WARN: Code restructure failed: missing block: B:20:0x006c, code lost:
                    r1 = kotlin.collections.MapsKt___MapsKt.toList(r9);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:22:0x0072, code lost:
                    r1 = kotlin.collections.CollectionsKt___CollectionsKt.sortedWith(r1, new com.seven.movie.p084im.mvp.presenter.C4644x5e5d72e8<>());
                 */
                /* JADX WARN: Code restructure failed: missing block: B:24:0x007d, code lost:
                    r1 = kotlin.collections.MapsKt__MapsKt.toMap(r1);
                 */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void onSuccess(@Nullable List<ChatInfo> list) {
                    StatusViewUse statusViewUse;
                    int i;
                    BaseQuickAdapter mAdapter;
                    Map<Integer, ChatInfo> map;
                    Map map2;
                    StatusViewUse statusViewUse2;
                    BaseQuickAdapter baseQuickAdapter;
                    BaseQuickAdapter baseQuickAdapter2;
                    HEditHelper hEditHelper;
                    BaseQuickAdapter baseQuickAdapter3;
                    BaseQuickAdapter baseQuickAdapter4;
                    HEditHelper hEditHelper2;
                    HEditHelper hEditHelper3;
                    List data;
                    List list2;
                    List sortedWith;
                    StatusViewUse statusViewUse3;
                    if (list != null && list.size() > 1) {
                        CollectionsKt__MutableCollectionsJVMKt.sortWith(list, new Comparator<T>() { // from class: com.seven.movie.im.mvp.presenter.ChatListPresenterNew$receiveNewInfo$1$onSuccess$$inlined$sortByDescending$1
                            @Override // java.util.Comparator
                            public final int compare(T t, T t2) {
                                int compareValues;
                                ChatInfo chatInfo = (ChatInfo) t2;
                                Long l = null;
                                Long valueOf = chatInfo != null ? Long.valueOf(chatInfo.getLastMsgTime()) : null;
                                ChatInfo chatInfo2 = (ChatInfo) t;
                                if (chatInfo2 != null) {
                                    l = Long.valueOf(chatInfo2.getLastMsgTime());
                                }
                                compareValues = ComparisonsKt__ComparisonsKt.compareValues(valueOf, l);
                                return compareValues;
                            }
                        });
                    }
                    statusViewUse = ((HLWBasePagePresenter) ChatListPresenterNew.this).mStatusViewUse;
                    i = ((HLWBasePagePresenter) ChatListPresenterNew.this).requestDataType;
                    statusViewUse.showHasNextPage(i);
                    mAdapter = ((HLWBasePagePresenter) ChatListPresenterNew.this).mAdapter;
                    Intrinsics.checkNotNullExpressionValue(mAdapter, "mAdapter");
                    List data2 = mAdapter.getData();
                    if (data2 != null) {
                        List asMutableList = TypeIntrinsics.asMutableList(data2);
                        if (ArrayUtils.isEmpty(asMutableList)) {
                            ChatListPresenterNew.this.handlerResponse(2, list);
                            statusViewUse3 = ((HLWBasePagePresenter) ChatListPresenterNew.this).mStatusViewUse;
                            statusViewUse3.showNoNextPage(6);
                            return;
                        }
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(asMutableList);
                        ChatListMgr mChatListMgr = ChatListPresenterNew.this.getMChatListMgr();
                        if (mChatListMgr != null) {
                            if (list == null) {
                                list = new ArrayList<>();
                            }
                            map = mChatListMgr.modifyChatList(list, arrayList);
                        } else {
                            map = null;
                        }
                        if (map == null || list2 == null || sortedWith == null || map2 == null) {
                            map2 = new LinkedHashMap();
                        }
                        for (Map.Entry entry : map2.entrySet()) {
                            int intValue = ((Number) entry.getKey()).intValue();
                            ChatInfo chatInfo = (ChatInfo) entry.getValue();
                            if (intValue >= 0) {
                                HEditBean hEditBean = new HEditBean();
                                hEditBean.setSelect(false);
                                hEditBean.setData(chatInfo);
                                baseQuickAdapter3 = ((HLWBasePagePresenter) ChatListPresenterNew.this).mAdapter;
                                if (!(baseQuickAdapter3 == null || (data = baseQuickAdapter3.getData()) == null)) {
                                    data.remove(intValue);
                                }
                                baseQuickAdapter4 = ((HLWBasePagePresenter) ChatListPresenterNew.this).mAdapter;
                                baseQuickAdapter4.addData(0, (int) hEditBean);
                                hEditHelper2 = ChatListPresenterNew.this.mHEditHelper;
                                if (hEditHelper2 != null) {
                                    hEditHelper2.removeEditData(intValue);
                                }
                                hEditHelper3 = ChatListPresenterNew.this.mHEditHelper;
                                if (hEditHelper3 != null) {
                                    hEditHelper3.addEditDataHead(hEditBean);
                                }
                            }
                        }
                        for (Map.Entry entry2 : map2.entrySet()) {
                            int intValue2 = ((Number) entry2.getKey()).intValue();
                            ChatInfo chatInfo2 = (ChatInfo) entry2.getValue();
                            if (intValue2 < 0) {
                                HEditBean hEditBean2 = new HEditBean();
                                hEditBean2.setSelect(false);
                                hEditBean2.setData(chatInfo2);
                                baseQuickAdapter2 = ((HLWBasePagePresenter) ChatListPresenterNew.this).mAdapter;
                                baseQuickAdapter2.addData(0, (int) hEditBean2);
                                hEditHelper = ChatListPresenterNew.this.mHEditHelper;
                                if (hEditHelper != null) {
                                    hEditHelper.addEditDataHead(hEditBean2);
                                }
                            }
                        }
                        if (map != null && (!map.isEmpty())) {
                            baseQuickAdapter = ((HLWBasePagePresenter) ChatListPresenterNew.this).mAdapter;
                            baseQuickAdapter.notifyDataSetChanged();
                        }
                        statusViewUse2 = ((HLWBasePagePresenter) ChatListPresenterNew.this).mStatusViewUse;
                        statusViewUse2.showNoNextPage(6);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableList<com.seven.movie.common.mvp.model.entity.HEditBean<com.seven.movie.commonservice.im.bean.ChatInfo>>");
                }
            });
        }
    }

    private final void stopRefreshNewChat() {
        this.watchMsgHandler.removeCallbacks(this.watchNewChatRunnable);
    }

    public final void fetchNewChat(final boolean z) {
        IMChatService iMChatService = this.mIMModelServiceImpl;
        if (iMChatService != null) {
            ObservableTransformer<T, T> composeNoLoading = composeNoLoading();
            Intrinsics.checkNotNullExpressionValue(composeNoLoading, "composeNoLoading()");
            iMChatService.getUserLastMsgTime(composeNoLoading, new NetModelCallback<Integer>() { // from class: com.seven.movie.im.mvp.presenter.ChatListPresenterNew$fetchNewChat$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(@Nullable Integer num) {
                    ChatListPresenterNew.this.refreshChatList(num != null ? num.intValue() : 0, z);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                    StatusViewUse statusViewUse;
                    ChatListPresenterNew.this.refreshChatList(0, z);
                    statusViewUse = ((HLWBasePagePresenter) ChatListPresenterNew.this).mStatusViewUse;
                    statusViewUse.showNoNextPage(6);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshChatList(int i, boolean z) {
        BaseQuickAdapter baseQuickAdapter = this.mAdapter;
        List data = baseQuickAdapter != null ? baseQuickAdapter.getData() : null;
        if (data != null) {
            boolean compareMsgInfoTime = this.mChatMsgHelper.compareMsgInfoTime(i, TypeIntrinsics.asMutableList(data));
            HEditHelper<ChatInfo> hEditHelper = this.mHEditHelper;
            if (hEditHelper == null || !hEditHelper.isEdit() || !z) {
                if (compareMsgInfoTime) {
                    receiveNewInfo();
                } else {
                    this.mStatusViewUse.showNoNextPage(6);
                }
                if (z) {
                    cycleNewChat();
                    return;
                }
                return;
            }
            cycleNewChat();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableList<com.seven.movie.common.mvp.model.entity.HEditBean<com.seven.movie.commonservice.im.bean.ChatInfo>>");
    }

    public final void refreshMsgCount() {
        ChatListDB mChatListDB;
        int readMsgCount = IMService.INSTANCE.readMsgCount();
        if (readMsgCount > 0) {
            BaseQuickAdapter baseQuickAdapter = this.mAdapter;
            List data = baseQuickAdapter != null ? baseQuickAdapter.getData() : null;
            if (data != null) {
                List asMutableList = TypeIntrinsics.asMutableList(data);
                int readMsgMapKey = IMService.INSTANCE.readMsgMapKey();
                boolean z = false;
                Iterator it2 = asMutableList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    ChatInfo chatInfo = (ChatInfo) ((HEditBean) it2.next()).getData();
                    if (chatInfo.getOtherUid() == readMsgMapKey) {
                        int noReadCount = chatInfo.getNoReadCount() - readMsgCount;
                        if (noReadCount >= 0) {
                            chatInfo.setNoReadCount(noReadCount);
                        }
                        z = true;
                        ChatListMgr chatListMgr = this.mChatListMgr;
                        if (chatListMgr != null && (mChatListDB = chatListMgr.getMChatListDB()) != null) {
                            mChatListDB.addOrUpdateChatList(chatInfo);
                        }
                    }
                }
                if (z) {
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
        this.watchMsgHandler.postDelayed(this.watchNewChatRunnable, this.watchMsgTimeout);
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m104d2 = {"Lcom/seven/movie/im/mvp/presenter/ChatListPresenterNew$WatchNewChatRunnable;", "Ljava/lang/Runnable;", "(Lcom/seven/movie/im/mvp/presenter/ChatListPresenterNew;)V", "run", "", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.im.mvp.presenter.ChatListPresenterNew$WatchNewChatRunnable */
    /* loaded from: classes13.dex */
    public final class WatchNewChatRunnable implements Runnable {
        public WatchNewChatRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ChatListPresenterNew.this.fetchNewChat(true);
        }
    }

    private final void initEditHelper() {
        this.mHEditHelper = new HEditHelper<>();
        HEditHelper<ChatInfo> hEditHelper = this.mHEditHelper;
        Intrinsics.checkNotNull(hEditHelper);
        ((ChatListContract.View) this.mRootView).setEditOperation(hEditHelper);
        HEditHelper<ChatInfo> hEditHelper2 = this.mHEditHelper;
        if (hEditHelper2 != null) {
            hEditHelper2.setEditListener(new HEditHelper.IEditListener() { // from class: com.seven.movie.im.mvp.presenter.ChatListPresenterNew$initEditHelper$1
                @Override // com.seven.movie.common.helper.HEditHelper.IEditListener
                public void deleteAll(@Nullable List<? extends HEditBean<?>> list) {
                    if (list != null && !list.isEmpty()) {
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        int size = list.size();
                        while (true) {
                            size--;
                            if (size >= 0) {
                                Object data = ((HEditBean) list.get(size)).getData();
                                if (data != null) {
                                    ChatInfo chatInfo = (ChatInfo) data;
                                    Integer num = null;
                                    arrayList.add(chatInfo != null ? chatInfo.getChatId() : null);
                                    if (chatInfo != null) {
                                        num = Integer.valueOf(chatInfo.getOtherUid());
                                    }
                                    arrayList2.add(num);
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.im.bean.ChatInfo");
                                }
                            } else {
                                ChatListPresenterNew.this.deleteChatSession(arrayList, arrayList2);
                                return;
                            }
                        }
                    }
                }

                @Override // com.seven.movie.common.helper.HEditHelper.IEditListener
                public void refresh() {
                    BaseQuickAdapter baseQuickAdapter;
                    baseQuickAdapter = ((HLWBasePagePresenter) ChatListPresenterNew.this).mAdapter;
                    baseQuickAdapter.notifyDataSetChanged();
                }
            });
        }
        HEditHelper<ChatInfo> hEditHelper3 = this.mHEditHelper;
        if (hEditHelper3 != null) {
            hEditHelper3.setOnItemClick(new HEditHelper.IOnItemClick() { // from class: com.seven.movie.im.mvp.presenter.ChatListPresenterNew$initEditHelper$2
                @Override // com.seven.movie.common.helper.HEditHelper.IOnItemClick
                public final void onItemClick() {
                    ChatListPresenterNew.access$getMRootView$p(ChatListPresenterNew.this).showSelectView();
                }
            });
        }
        BaseQuickAdapter baseQuickAdapter = this.mAdapter;
        if (baseQuickAdapter != null) {
            HEditHelper<ChatInfo> hEditHelper4 = this.mHEditHelper;
            Intrinsics.checkNotNull(hEditHelper4);
            ((ChatUserAdapter) baseQuickAdapter).sethEditHelper(hEditHelper4);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.im.mvp.ui.adapter.ChatUserAdapter");
    }

    public final void deleteChatSession(@NotNull final List<String> chatIds, @NotNull final List<Integer> otherIds) {
        Intrinsics.checkNotNullParameter(chatIds, "chatIds");
        Intrinsics.checkNotNullParameter(otherIds, "otherIds");
        ((ChatListContract.View) this.mRootView).showLoadingView();
        IMChatService iMChatService = this.mIMModelServiceImpl;
        if (iMChatService != null) {
            iMChatService.removeChat(chatIds, new NetModelCallback<Object>() { // from class: com.seven.movie.im.mvp.presenter.ChatListPresenterNew$deleteChatSession$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onSuccess(@Nullable Object obj) {
                    BaseQuickAdapter baseQuickAdapter;
                    BaseQuickAdapter baseQuickAdapter2;
                    BaseQuickAdapter baseQuickAdapter3;
                    List data;
                    ChatListDB mChatListDB;
                    BaseQuickAdapter baseQuickAdapter4;
                    ToastUtils.showShort("删除成功");
                    ArrayList<HEditBean> arrayList = new ArrayList();
                    baseQuickAdapter = ((HLWBasePagePresenter) ChatListPresenterNew.this).mAdapter;
                    Integer num = null;
                    List data2 = baseQuickAdapter != null ? baseQuickAdapter.getData() : null;
                    if (data2 != null) {
                        arrayList.addAll(TypeIntrinsics.asMutableList(data2));
                        ArrayList<Number> arrayList2 = new ArrayList();
                        int i = 0;
                        for (HEditBean hEditBean : arrayList) {
                            if (chatIds.contains((hEditBean != null ? (ChatInfo) hEditBean.getData() : null).getChatId())) {
                                arrayList2.add(Integer.valueOf(i));
                            }
                            i++;
                        }
                        if (arrayList2.size() > 1) {
                            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList2, new Comparator<T>() { // from class: com.seven.movie.im.mvp.presenter.ChatListPresenterNew$deleteChatSession$1$onSuccess$$inlined$sortByDescending$1
                                @Override // java.util.Comparator
                                public final int compare(T t, T t2) {
                                    int compareValues;
                                    compareValues = ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((Number) t2).intValue()), Integer.valueOf(((Number) t).intValue()));
                                    return compareValues;
                                }
                            });
                        }
                        for (Number number : arrayList2) {
                            int intValue = number.intValue();
                            baseQuickAdapter4 = ((HLWBasePagePresenter) ChatListPresenterNew.this).mAdapter;
                            if (baseQuickAdapter4 != null) {
                                baseQuickAdapter4.remove(intValue);
                            }
                        }
                        ChatListMgr mChatListMgr = ChatListPresenterNew.this.getMChatListMgr();
                        if (!(mChatListMgr == null || (mChatListDB = mChatListMgr.getMChatListDB()) == null)) {
                            mChatListDB.deleteChatListByChatId(chatIds);
                        }
                        ChatListPresenterNew.this.deleteChat(chatIds, otherIds);
                        baseQuickAdapter2 = ((HLWBasePagePresenter) ChatListPresenterNew.this).mAdapter;
                        if (baseQuickAdapter2 != null) {
                            baseQuickAdapter2.notifyDataSetChanged();
                        }
                        ChatListPresenterNew.access$getMRootView$p(ChatListPresenterNew.this).showDeleteSuccess();
                        ChatListPresenterNew.access$getMRootView$p(ChatListPresenterNew.this).hiddenLoading();
                        EventBus.getDefault().post(Integer.valueOf(ChatListPresenterNew.this.isLf() ? 1 : 0), EventBusHub.TITLE_EDIT_CHANGE);
                        baseQuickAdapter3 = ((HLWBasePagePresenter) ChatListPresenterNew.this).mAdapter;
                        if (!(baseQuickAdapter3 == null || (data = baseQuickAdapter3.getData()) == null)) {
                            num = Integer.valueOf(data.size());
                        }
                        if (num != null && num.intValue() == 0) {
                            ChatListPresenterNew.access$getMRootView$p(ChatListPresenterNew.this).showEmptyView();
                            return;
                        }
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableList<com.seven.movie.common.mvp.model.entity.HEditBean<com.seven.movie.commonservice.im.bean.ChatInfo>>");
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                    ChatListPresenterNew.access$getMRootView$p(ChatListPresenterNew.this).hiddenLoading();
                }
            });
        }
    }

    private final void initMessageListener() {
        this.imMessageListener = new ImMessageListener() { // from class: com.seven.movie.im.mvp.presenter.ChatListPresenterNew$initMessageListener$1
            @Override // com.seven.movie.commonservice.game.listener.ImMessageListener
            public void feedbackDeleteMessage(@NotNull DeleteMessageInfo deleteMessageInfo) {
                Intrinsics.checkNotNullParameter(deleteMessageInfo, "deleteMessageInfo");
            }

            @Override // com.seven.movie.commonservice.game.listener.ImMessageListener
            public void feedbackReceiveMessage(@NotNull FeedBackReceiveMessageInfo sendMesageInfo) {
                Intrinsics.checkNotNullParameter(sendMesageInfo, "sendMesageInfo");
            }

            @Override // com.seven.movie.commonservice.game.listener.ImMessageListener
            public void feedbackSendMessage(@NotNull SendMessageInfo<Object> sendMesageInfo) {
                Intrinsics.checkNotNullParameter(sendMesageInfo, "sendMesageInfo");
            }

            @Override // com.seven.movie.commonservice.game.listener.ImMessageListener
            public void sendMessageSuccess(@NotNull SendMessageInfo<Object> sendMessageInfo) {
                Intrinsics.checkNotNullParameter(sendMessageInfo, "sendMessageInfo");
                if (ChatListPresenterNew.this.isCurrentActivity()) {
                    Timber.Tree tag = Timber.tag("kkk");
                    tag.mo21e("ChatListPresenterNew sendMessageSuccess = " + sendMessageInfo.toString(), new Object[0]);
                    ChatListPresenterNew.this.refreshMsgCount();
                    ChatListPresenterNew.this.fetchNewChat(false);
                }
            }

            @Override // com.seven.movie.commonservice.game.listener.ImMessageListener
            public void sendMessageError(@NotNull SocketMessageInfo sendMesageInfo) {
                Intrinsics.checkNotNullParameter(sendMesageInfo, "sendMesageInfo");
                Timber.Tree tag = Timber.tag("kkk");
                tag.mo21e("ChatListPresenterNew sendMessageError = " + sendMesageInfo.toString(), new Object[0]);
            }

            @Override // com.seven.movie.commonservice.game.listener.ImMessageListener
            public void receiveMessage(@NotNull SocketMessageInfo sendMesageInfo) {
                Intrinsics.checkNotNullParameter(sendMesageInfo, "sendMesageInfo");
                if (ChatListPresenterNew.this.isCurrentActivity()) {
                    Timber.Tree tag = Timber.tag("kkk");
                    tag.mo21e("ChatListPresenterNew receiveMessage = " + sendMesageInfo.toString(), new Object[0]);
                    ChatListPresenterNew.this.refreshMsgCount();
                    ChatListPresenterNew.this.fetchNewChat(false);
                }
            }

            @Override // com.seven.movie.commonservice.game.listener.ImMessageListener
            public void loginSuccess() {
                ChatListPresenterNew.this.refreshMsgCount();
                ChatListPresenterNew.this.fetchNewChat(false);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isSocketLogin() {
        return getSocketService().isSocketLogin();
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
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

    public final void deleteChat(@Nullable List<String> list, @NotNull List<Integer> otherIds) {
        ChatMgr chatMgr;
        ChatDB chatDb;
        ChatDB chatDb2;
        Intrinsics.checkNotNullParameter(otherIds, "otherIds");
        if (this.isLf) {
            chatMgr = new ChatMgr(2);
        } else {
            chatMgr = new ChatMgr(1);
        }
        this.mChatMgr = chatMgr;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ChatMgr chatMgr2 = this.mChatMgr;
                if (!(chatMgr2 == null || (chatDb2 = chatMgr2.getChatDb()) == null)) {
                    chatDb2.initChat(otherIds.get(i).intValue());
                }
                ChatMgr chatMgr3 = this.mChatMgr;
                if (!(chatMgr3 == null || (chatDb = chatMgr3.getChatDb()) == null)) {
                    chatDb.deleteChat(list.get(i));
                }
            }
        }
    }
}
