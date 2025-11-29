package com.seven.movie.p084im.mvp.presenter;

import android.content.Intent;
import android.os.Handler;
import android.util.Log;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.ToastUtils;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.p071im.bean.ChatInfo;
import com.seven.movie.p084im.app.service.IMModelServiceImpl;
import com.seven.movie.p084im.mvp.contract.ChatListContract;
import com.seven.movie.p084im.mvp.model.ChatMsgHelper;
import com.seven.movie.p084im.mvp.model.p086db.service.IMService;
import com.seven.movie.p084im.mvp.p087ui.adapter.ChatUserAdapter;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001:\u00018B\u0017\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ \u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\u00042\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0014J\b\u0010$\u001a\u00020%H\u0002J\u0014\u0010&\u001a\u00020%2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u0004J\u000e\u0010)\u001a\b\u0012\u0002\b\u0003\u0018\u00010*H\u0014J\u0006\u0010+\u001a\u00020%J\u0012\u0010,\u001a\u00020%2\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J\b\u0010/\u001a\u00020%H\u0002J\b\u00100\u001a\u000201H\u0014J\u0012\u00102\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u000103H\u0014J\u000e\u00104\u001a\u00020%2\u0006\u00105\u001a\u00020\u001aJ\u0006\u00106\u001a\u00020%J\u0006\u00107\u001a\u00020%R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0012\u0010\u001f\u001a\u00060 R\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00069"}, m104d2 = {"Lcom/seven/movie/im/mvp/presenter/ChatListPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/im/mvp/contract/ChatListContract$Model;", "Lcom/seven/movie/im/mvp/contract/ChatListContract$View;", "", "Lcom/seven/movie/commonservice/im/bean/ChatInfo;", "model", "rootView", "(Lcom/seven/movie/im/mvp/contract/ChatListContract$Model;Lcom/seven/movie/im/mvp/contract/ChatListContract$View;)V", "mChatMsgHelper", "Lcom/seven/movie/im/mvp/model/ChatMsgHelper;", "mHEditHelper", "Lcom/seven/movie/common/helper/HEditHelper;", "mIMModelServiceImpl", "Lcom/seven/movie/im/app/service/IMModelServiceImpl;", "getMIMModelServiceImpl", "()Lcom/seven/movie/im/app/service/IMModelServiceImpl;", "setMIMModelServiceImpl", "(Lcom/seven/movie/im/app/service/IMModelServiceImpl;)V", "watchMsgHandler", "Landroid/os/Handler;", "getWatchMsgHandler", "()Landroid/os/Handler;", "setWatchMsgHandler", "(Landroid/os/Handler;)V", "watchMsgTimeout", "", "getWatchMsgTimeout", "()I", "setWatchMsgTimeout", "(I)V", "watchNewChatRunnable", "Lcom/seven/movie/im/mvp/presenter/ChatListPresenter$WatchNewChatRunnable;", "convertPageData", "", "l", "cycleNewChat", "", "deleteChatSession", "chatIds", "", "exePageRequest", "Lio/reactivex/Observable;", "fetchNewChat", "init", "dataIntent", "Landroid/content/Intent;", "initEditHelper", "loadPageBefore", "", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "refreshChatList", "newChatTime", "startRefreshNewChat", "stopRefreshNewChat", "WatchNewChatRunnable", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.presenter.ChatListPresenter */
/* loaded from: classes13.dex */
public final class ChatListPresenter extends HLWBasePagePresenter<ChatListContract.Model, ChatListContract.View, List<ChatInfo>> {
    private HEditHelper<ChatInfo> mHEditHelper;
    @NotNull
    private IMModelServiceImpl mIMModelServiceImpl = new IMModelServiceImpl();
    private ChatMsgHelper mChatMsgHelper = new ChatMsgHelper();
    private int watchMsgTimeout = 60000;
    @NotNull
    private Handler watchMsgHandler = new Handler();
    private WatchNewChatRunnable watchNewChatRunnable = new WatchNewChatRunnable();

    public static final /* synthetic */ ChatListContract.View access$getMRootView$p(ChatListPresenter chatListPresenter) {
        return (ChatListContract.View) chatListPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatListPresenter(@Nullable ChatListContract.Model model, @NotNull ChatListContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @NotNull
    public final IMModelServiceImpl getMIMModelServiceImpl() {
        return this.mIMModelServiceImpl;
    }

    public final void setMIMModelServiceImpl(@NotNull IMModelServiceImpl iMModelServiceImpl) {
        Intrinsics.checkNotNullParameter(iMModelServiceImpl, "<set-?>");
        this.mIMModelServiceImpl = iMModelServiceImpl;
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

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Intent intent) {
        super.init(intent);
        this.mPageEngine.newBuilder().setPageSize(20).setDefaultPage(1).builder();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @Nullable
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        return new ChatUserAdapter();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public boolean loadPageBefore() {
        initEditHelper();
        return super.loadPageBefore();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @Nullable
    protected Observable<?> exePageRequest() {
        IMModelServiceImpl iMModelServiceImpl = this.mIMModelServiceImpl;
        BasePageReq<Object> basePageReq = this.mPageEngine.getmPage();
        Intrinsics.checkNotNullExpressionValue(basePageReq, "mPageEngine.getmPage()");
        return iMModelServiceImpl.chatList(basePageReq);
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

    public final void startRefreshNewChat() {
        cycleNewChat();
    }

    public final void stopRefreshNewChat() {
        this.watchMsgHandler.removeCallbacks(this.watchNewChatRunnable);
    }

    public final void fetchNewChat() {
        IMModelServiceImpl iMModelServiceImpl = this.mIMModelServiceImpl;
        ObservableTransformer<T, T> composeNoLoading = composeNoLoading();
        Intrinsics.checkNotNullExpressionValue(composeNoLoading, "composeNoLoading()");
        iMModelServiceImpl.getUserLastMsgTime(composeNoLoading, new NetModelCallback<Integer>() { // from class: com.seven.movie.im.mvp.presenter.ChatListPresenter$fetchNewChat$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@Nullable Integer num) {
                ChatListPresenter.this.refreshChatList(num != null ? num.intValue() : 0);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                ChatListPresenter.this.refreshChatList(0);
            }
        });
    }

    public final void refreshChatList(int i) {
        List list;
        BaseQuickAdapter baseQuickAdapter = this.mAdapter;
        if (baseQuickAdapter == null || (list = baseQuickAdapter.getData()) == null) {
            list = new ArrayList();
        }
        ChatMsgHelper chatMsgHelper = this.mChatMsgHelper;
        if (list != null) {
            boolean compareMsgInfoTime = chatMsgHelper.compareMsgInfoTime(i, TypeIntrinsics.asMutableList(list));
            Log.i("Chat", "hasNewMsg: " + compareMsgInfoTime);
            if (compareMsgInfoTime) {
                loadFirstData();
            } else {
                int readMsgCount = IMService.INSTANCE.readMsgCount();
                if (readMsgCount > 0) {
                    int readMsgMapKey = IMService.INSTANCE.readMsgMapKey();
                    Iterator it2 = list.iterator();
                    boolean z = false;
                    int i2 = 0;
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
                        } else {
                            i2++;
                        }
                    }
                    if (z) {
                        this.mAdapter.notifyItemChanged(i2);
                        IMService.INSTANCE.cleanReadMsgMap();
                    }
                }
            }
            cycleNewChat();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableList<com.seven.movie.common.mvp.model.entity.HEditBean<com.seven.movie.commonservice.im.bean.ChatInfo>>");
    }

    private final void cycleNewChat() {
        this.watchMsgHandler.postDelayed(this.watchNewChatRunnable, this.watchMsgTimeout);
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m104d2 = {"Lcom/seven/movie/im/mvp/presenter/ChatListPresenter$WatchNewChatRunnable;", "Ljava/lang/Runnable;", "(Lcom/seven/movie/im/mvp/presenter/ChatListPresenter;)V", "run", "", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.im.mvp.presenter.ChatListPresenter$WatchNewChatRunnable */
    /* loaded from: classes13.dex */
    public final class WatchNewChatRunnable implements Runnable {
        public WatchNewChatRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ChatListPresenter.this.fetchNewChat();
        }
    }

    private final void initEditHelper() {
        this.mHEditHelper = new HEditHelper<>();
        HEditHelper<ChatInfo> hEditHelper = this.mHEditHelper;
        Intrinsics.checkNotNull(hEditHelper);
        ((ChatListContract.View) this.mRootView).setEditOperation(hEditHelper);
        HEditHelper<ChatInfo> hEditHelper2 = this.mHEditHelper;
        if (hEditHelper2 != null) {
            hEditHelper2.setEditListener(new HEditHelper.IEditListener() { // from class: com.seven.movie.im.mvp.presenter.ChatListPresenter$initEditHelper$1
                @Override // com.seven.movie.common.helper.HEditHelper.IEditListener
                public void deleteAll(@Nullable List<? extends HEditBean<?>> list) {
                    if (list != null && !list.isEmpty()) {
                        ArrayList arrayList = new ArrayList();
                        int size = list.size();
                        while (true) {
                            size--;
                            if (size >= 0) {
                                Object data = ((HEditBean) list.get(size)).getData();
                                if (data != null) {
                                    arrayList.add(((ChatInfo) data).getChatId());
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.im.bean.ChatInfo");
                                }
                            } else {
                                ChatListPresenter.this.deleteChatSession(arrayList);
                                return;
                            }
                        }
                    }
                }

                @Override // com.seven.movie.common.helper.HEditHelper.IEditListener
                public void refresh() {
                    BaseQuickAdapter baseQuickAdapter;
                    baseQuickAdapter = ((HLWBasePagePresenter) ChatListPresenter.this).mAdapter;
                    baseQuickAdapter.notifyDataSetChanged();
                }
            });
        }
        HEditHelper<ChatInfo> hEditHelper3 = this.mHEditHelper;
        if (hEditHelper3 != null) {
            hEditHelper3.setOnItemClick(new HEditHelper.IOnItemClick() { // from class: com.seven.movie.im.mvp.presenter.ChatListPresenter$initEditHelper$2
                @Override // com.seven.movie.common.helper.HEditHelper.IOnItemClick
                public final void onItemClick() {
                    ChatListPresenter.access$getMRootView$p(ChatListPresenter.this).showSelectView();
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

    public final void deleteChatSession(@NotNull List<String> chatIds) {
        Intrinsics.checkNotNullParameter(chatIds, "chatIds");
        ((ChatListContract.View) this.mRootView).showLoadingView();
        this.mIMModelServiceImpl.removeChat(chatIds, new NetModelCallback<Object>() { // from class: com.seven.movie.im.mvp.presenter.ChatListPresenter$deleteChatSession$1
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
                ToastUtils.showShort("删除成功");
                ChatListPresenter.this.loadFirstData();
                ChatListPresenter.access$getMRootView$p(ChatListPresenter.this).showDeleteSuccess();
                ChatListPresenter.access$getMRootView$p(ChatListPresenter.this).hiddenLoading();
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                ChatListPresenter.access$getMRootView$p(ChatListPresenter.this).hiddenLoading();
            }
        });
    }
}
