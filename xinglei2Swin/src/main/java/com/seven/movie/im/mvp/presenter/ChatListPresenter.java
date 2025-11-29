package com.seven.movie.im.mvp.presenter;

import android.content.Intent;
import android.os.Handler;
import android.util.Log;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.im.bean.ChatInfo;
import com.seven.movie.im.app.service.IMModelServiceImpl;
import com.seven.movie.im.mvp.contract.ChatListContract$Model;
import com.seven.movie.im.mvp.contract.ChatListContract$View;
import com.seven.movie.im.mvp.model.ChatMsgHelper;
import com.seven.movie.im.mvp.model.db.service.IMService;
import com.seven.movie.im.mvp.ui.adapter.ChatUserAdapter;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001:\u00018B\u0017\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ \u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\u00042\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0014J\b\u0010$\u001a\u00020%H\u0002J\u0014\u0010&\u001a\u00020%2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u0004J\u000e\u0010)\u001a\b\u0012\u0002\b\u0003\u0018\u00010*H\u0014J\u0006\u0010+\u001a\u00020%J\u0012\u0010,\u001a\u00020%2\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J\b\u0010/\u001a\u00020%H\u0002J\b\u00100\u001a\u000201H\u0014J\u0012\u00102\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u000103H\u0014J\u000e\u00104\u001a\u00020%2\u0006\u00105\u001a\u00020\u001aJ\u0006\u00106\u001a\u00020%J\u0006\u00107\u001a\u00020%R\u000e\u0010\t\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u001aX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0012\u0010\u001f\u001a\u00060 R\u00020\u0000X\u000e¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/seven/movie/im/mvp/presenter/ChatListPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/im/mvp/contract/ChatListContract$Model;", "Lcom/seven/movie/im/mvp/contract/ChatListContract$View;", "", "Lcom/seven/movie/commonservice/im/bean/ChatInfo;", "model", "rootView", "(Lcom/seven/movie/im/mvp/contract/ChatListContract$Model;Lcom/seven/movie/im/mvp/contract/ChatListContract$View;)V", "mChatMsgHelper", "Lcom/seven/movie/im/mvp/model/ChatMsgHelper;", "mHEditHelper", "Lcom/seven/movie/common/helper/HEditHelper;", "mIMModelServiceImpl", "Lcom/seven/movie/im/app/service/IMModelServiceImpl;", "getMIMModelServiceImpl", "()Lcom/seven/movie/im/app/service/IMModelServiceImpl;", "setMIMModelServiceImpl", "(Lcom/seven/movie/im/app/service/IMModelServiceImpl;)V", "watchMsgHandler", "Landroid/os/Handler;", "getWatchMsgHandler", "()Landroid/os/Handler;", "setWatchMsgHandler", "(Landroid/os/Handler;)V", "watchMsgTimeout", "", "getWatchMsgTimeout", "()I", "setWatchMsgTimeout", "(I)V", "watchNewChatRunnable", "Lcom/seven/movie/im/mvp/presenter/ChatListPresenter$WatchNewChatRunnable;", "convertPageData", "", "l", "cycleNewChat", "", "deleteChatSession", "chatIds", "", "exePageRequest", "Lio/reactivex/Observable;", "fetchNewChat", "init", "dataIntent", "Landroid/content/Intent;", "initEditHelper", "loadPageBefore", "", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "refreshChatList", "newChatTime", "startRefreshNewChat", "stopRefreshNewChat", "WatchNewChatRunnable", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ChatListPresenter extends HLWBasePagePresenter<ChatListContract$Model, ChatListContract$View, List<ChatInfo>> {
    private ChatMsgHelper mChatMsgHelper = new ChatMsgHelper();
    private HEditHelper<ChatInfo> mHEditHelper;
    @NotNull
    private IMModelServiceImpl mIMModelServiceImpl = new IMModelServiceImpl();
    @NotNull
    private Handler watchMsgHandler = new Handler();
    private int watchMsgTimeout = 60000;
    private ChatListPresenter$WatchNewChatRunnable watchNewChatRunnable = new ChatListPresenter$WatchNewChatRunnable(this);

    public ChatListPresenter(@Nullable ChatListContract$Model chatListContract$Model, @NotNull ChatListContract$View chatListContract$View) {
        Intrinsics.checkNotNullParameter(chatListContract$View, "rootView");
        super(chatListContract$Model, chatListContract$View);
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

    public void init(@Nullable Intent intent) {
        super.init(intent);
        this.mPageEngine.newBuilder().setPageSize(20).setDefaultPage(1).builder();
    }

    @Nullable
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        return new ChatUserAdapter();
    }

    protected boolean loadPageBefore() {
        initEditHelper();
        return super.loadPageBefore();
    }

    @Nullable
    protected Observable<?> exePageRequest() {
        IMModelServiceImpl iMModelServiceImpl = this.mIMModelServiceImpl;
        BasePageReq basePageReq = this.mPageEngine.getmPage();
        Intrinsics.checkNotNullExpressionValue(basePageReq, "mPageEngine.getmPage()");
        return iMModelServiceImpl.chatList(basePageReq);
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

    public final void startRefreshNewChat() {
        cycleNewChat();
    }

    public final void stopRefreshNewChat() {
        this.watchMsgHandler.removeCallbacks(this.watchNewChatRunnable);
    }

    public final void fetchNewChat() {
        IMModelServiceImpl iMModelServiceImpl = this.mIMModelServiceImpl;
        ObservableTransformer composeNoLoading = composeNoLoading();
        Intrinsics.checkNotNullExpressionValue(composeNoLoading, "composeNoLoading()");
        iMModelServiceImpl.getUserLastMsgTime(composeNoLoading, new ChatListPresenter$fetchNewChat$1(this));
    }

    public final void refreshChatList(int i) {
        List data;
        ChatMsgHelper chatMsgHelper;
        int readMsgMapKey;
        Object obj;
        int i2;
        ChatInfo chatInfo;
        int noReadCount;
        BaseQuickAdapter baseQuickAdapter = this.mAdapter;
        if (baseQuickAdapter != null) {
            data = baseQuickAdapter.getData();
            if (data != null) {
                chatMsgHelper = this.mChatMsgHelper;
                if (r0 == null) {
                    i = chatMsgHelper.compareMsgInfoTime(i, TypeIntrinsics.asMutableList(r0));
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("hasNewMsg: ");
                    stringBuilder.append(i);
                    Log.i("Chat", stringBuilder.toString());
                    if (i == 0) {
                        loadFirstData();
                    } else {
                        i = IMService.INSTANCE.readMsgCount();
                        if (i > 0) {
                            readMsgMapKey = IMService.INSTANCE.readMsgMapKey();
                            obj = null;
                            i2 = 0;
                            for (HEditBean data2 : r0) {
                                chatInfo = (ChatInfo) data2.getData();
                                if (chatInfo.getOtherUid() != readMsgMapKey) {
                                    noReadCount = chatInfo.getNoReadCount() - i;
                                    if (noReadCount >= 0) {
                                        chatInfo.setNoReadCount(noReadCount);
                                    }
                                    obj = 1;
                                    if (obj != null) {
                                        this.mAdapter.notifyItemChanged(i2);
                                        IMService.INSTANCE.cleanReadMsgMap();
                                    }
                                } else {
                                    i2++;
                                }
                            }
                            if (obj != null) {
                                this.mAdapter.notifyItemChanged(i2);
                                IMService.INSTANCE.cleanReadMsgMap();
                            }
                        }
                    }
                    cycleNewChat();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableList<com.seven.movie.common.mvp.model.entity.HEditBean<com.seven.movie.commonservice.im.bean.ChatInfo>>");
            }
        }
        data = new ArrayList();
        chatMsgHelper = this.mChatMsgHelper;
        if (r0 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableList<com.seven.movie.common.mvp.model.entity.HEditBean<com.seven.movie.commonservice.im.bean.ChatInfo>>");
        }
        i = chatMsgHelper.compareMsgInfoTime(i, TypeIntrinsics.asMutableList(r0));
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("hasNewMsg: ");
        stringBuilder2.append(i);
        Log.i("Chat", stringBuilder2.toString());
        if (i == 0) {
            i = IMService.INSTANCE.readMsgCount();
            if (i > 0) {
                readMsgMapKey = IMService.INSTANCE.readMsgMapKey();
                obj = null;
                i2 = 0;
                while (r0.hasNext()) {
                    chatInfo = (ChatInfo) data2.getData();
                    if (chatInfo.getOtherUid() != readMsgMapKey) {
                        i2++;
                    } else {
                        noReadCount = chatInfo.getNoReadCount() - i;
                        if (noReadCount >= 0) {
                            chatInfo.setNoReadCount(noReadCount);
                        }
                        obj = 1;
                        if (obj != null) {
                            this.mAdapter.notifyItemChanged(i2);
                            IMService.INSTANCE.cleanReadMsgMap();
                        }
                    }
                }
                if (obj != null) {
                    this.mAdapter.notifyItemChanged(i2);
                    IMService.INSTANCE.cleanReadMsgMap();
                }
            }
        } else {
            loadFirstData();
        }
        cycleNewChat();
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
            hEditHelper2.setEditListener(new ChatListPresenter$initEditHelper$1(this));
        }
        hEditHelper2 = this.mHEditHelper;
        if (hEditHelper2 != null) {
            hEditHelper2.setOnItemClick(new ChatListPresenter$initEditHelper$2(this));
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

    public final void deleteChatSession(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "chatIds");
        ((ChatListContract$View) this.mRootView).showLoadingView();
        this.mIMModelServiceImpl.removeChat(list, new ChatListPresenter$deleteChatSession$1(this));
    }
}
