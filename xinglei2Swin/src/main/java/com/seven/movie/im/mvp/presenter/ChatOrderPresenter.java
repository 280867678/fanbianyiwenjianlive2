package com.seven.movie.im.mvp.presenter;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.LinearLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.mvp.IView;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub.ChatComponent;
import com.seven.movie.commonservice.ad.service.PlayerBizService;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.im.app.service.IUploadManager;
import com.seven.movie.im.mvp.contract.ChatContract$Model;
import com.seven.movie.im.mvp.contract.ChatOrderContract$View;
import com.seven.movie.im.mvp.model.db.listener.IChatOrderMsgListener;
import com.seven.movie.im.mvp.model.db.mrg.ChatOrderMgr;
import com.seven.movie.im.mvp.model.entity.rep.EnterChatOrder;
import com.seven.movie.im.mvp.model.entity.rep.IMOrderInfo;
import com.seven.movie.im.mvp.model.entity.rep.MsgOrderInfo;
import com.seven.movie.im.mvp.model.entity.req.MsgInfo;
import com.seven.movie.im.mvp.ui.adapter.ChatAdapter;
import com.seven.movie.im.mvp.ui.view.WorkOrderHeadView;
import io.reactivex.Observable;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;
import timber.log.Timber;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 ]2\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00012\u00020\u0006:\u0001]B\u0017\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\b\u00104\u001a\u000205H\u0002J\u001e\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\u00107\u001a\n\u0012\u0004\u0012\u000208\u0018\u00010\u0004H\u0002J \u00109\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0014J\u001a\u0010;\u001a\u0002052\u0006\u0010<\u001a\u00020\u000b2\b\u0010=\u001a\u0004\u0018\u00010>H\u0016J\u000e\u0010?\u001a\b\u0012\u0002\b\u0003\u0018\u00010@H\u0014J\b\u0010A\u001a\u000205H\u0016J\u000e\u0010B\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u000bJ\b\u0010C\u001a\u000205H\u0016J\b\u0010D\u001a\u000205H\u0002J\u0012\u0010E\u001a\u0002052\b\u0010F\u001a\u0004\u0018\u00010GH\u0014J\u0010\u0010H\u001a\u0002052\u0006\u0010I\u001a\u00020\u000bH\u0016J \u0010J\u001a\u0002052\u0006\u0010<\u001a\u00020\u000b2\u000e\u0010K\u001a\n\u0012\u0004\u0012\u000208\u0018\u00010\u0004H\u0016J \u0010L\u001a\u0002052\u0006\u0010<\u001a\u00020\u000b2\u000e\u0010K\u001a\n\u0012\u0004\u0012\u000208\u0018\u00010\u0004H\u0016J\b\u0010M\u001a\u000205H\u0016J\u0012\u0010N\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010OH\u0014J\u0010\u0010P\u001a\u0002052\u0006\u0010Q\u001a\u00020\u000bH\u0016J\u0018\u0010P\u001a\u0002052\u000e\u0010Q\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004H\u0016J \u0010R\u001a\u0002052\u0006\u0010S\u001a\u00020/2\u0006\u0010T\u001a\u00020\u000b2\b\b\u0002\u0010U\u001a\u00020/J\u001a\u0010V\u001a\u0002052\u0006\u0010<\u001a\u00020\u000b2\b\u0010W\u001a\u0004\u0018\u000108H\u0016J\u0006\u0010X\u001a\u000205J\u0012\u0010Y\u001a\u0002052\b\u0010=\u001a\u0004\u0018\u00010>H\u0002J\u0006\u0010Z\u001a\u000205J\u0010\u0010[\u001a\u0002052\u0006\u0010\\\u001a\u00020\u0015H\u0007R\u001a\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\u00020\u001bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001b\u0010 \u001a\u00020!8BX\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\"\u0010#R\u001b\u0010&\u001a\u00020'8BX\u0002¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b(\u0010)R\u001a\u0010+\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\r\"\u0004\b-\u0010\u000fR\u001a\u0010.\u001a\u00020/X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u0006^"}, d2 = {"Lcom/seven/movie/im/mvp/presenter/ChatOrderPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/im/mvp/contract/ChatContract$Model;", "Lcom/seven/movie/im/mvp/contract/ChatOrderContract$View;", "", "Lcom/seven/movie/im/mvp/model/entity/req/MsgInfo;", "Lcom/seven/movie/im/mvp/model/db/listener/IChatOrderMsgListener;", "model", "rootView", "(Lcom/seven/movie/im/mvp/contract/ChatContract$Model;Lcom/seven/movie/im/mvp/contract/ChatOrderContract$View;)V", "clickResetPosition", "", "getClickResetPosition", "()I", "setClickResetPosition", "(I)V", "iUploadManager", "Lcom/seven/movie/im/app/service/IUploadManager;", "getIUploadManager", "()Lcom/seven/movie/im/app/service/IUploadManager;", "isBlackout", "", "()Ljava/lang/Boolean;", "setBlackout", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "mChatOrderMgr", "Lcom/seven/movie/im/mvp/model/db/mrg/ChatOrderMgr;", "getMChatOrderMgr", "()Lcom/seven/movie/im/mvp/model/db/mrg/ChatOrderMgr;", "setMChatOrderMgr", "(Lcom/seven/movie/im/mvp/model/db/mrg/ChatOrderMgr;)V", "mPlayerBizService", "Lcom/seven/movie/commonservice/ad/service/PlayerBizService;", "getMPlayerBizService", "()Lcom/seven/movie/commonservice/ad/service/PlayerBizService;", "mPlayerBizService$delegate", "Lkotlin/Lazy;", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getMPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mPopupWindowService$delegate", "sendMsgPosition", "getSendMsgPosition", "setSendMsgPosition", "workCode", "", "getWorkCode", "()Ljava/lang/String;", "setWorkCode", "(Ljava/lang/String;)V", "addItemClickListener", "", "convertMsgInfo", "msgOrderInfoList", "Lcom/seven/movie/im/mvp/model/entity/rep/MsgOrderInfo;", "convertPageData", "l", "enterChat", "requestStatus", "enterChatOrder", "Lcom/seven/movie/im/mvp/model/entity/rep/EnterChatOrder;", "exePageRequest", "Lio/reactivex/Observable;", "finishOrderChat", "getItemPosition", "init", "initListener", "initParameter", "dataBundle", "Landroid/content/Intent;", "loadData", "requestDataType", "newMsgChat", "msgInfos", "oldMsgChat", "onDestroy", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "removeMsgChat", "msgId", "replyMsg", "msg", "contentType", "vodThumbnailImgPath", "sendMsgChat", "msgInfo", "sendPicOrVideo", "setHeaderView", "uploadLogInfo", "workOrderClose", "close", "Companion", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ChatOrderPresenter extends HLWBasePagePresenter<ChatContract$Model, ChatOrderContract$View, List<MsgInfo>> implements IChatOrderMsgListener {
    public static final ChatOrderPresenter$Companion Companion = new ChatOrderPresenter$Companion(null);
    private int clickResetPosition;
    @NotNull
    private final IUploadManager iUploadManager;
    @Nullable
    private Boolean isBlackout;
    @NotNull
    private ChatOrderMgr mChatOrderMgr = new ChatOrderMgr();
    private final Lazy mPlayerBizService$delegate = LazyKt.lazy(ChatOrderPresenter$mPlayerBizService$2.INSTANCE);
    private final Lazy mPopupWindowService$delegate = LazyKt.lazy(ChatOrderPresenter$mPopupWindowService$2.INSTANCE);
    private int sendMsgPosition;
    @NotNull
    private String workCode = "";

    private final PlayerBizService getMPlayerBizService() {
        return (PlayerBizService) this.mPlayerBizService$delegate.getValue();
    }

    private final PopupWindowService getMPopupWindowService() {
        return (PopupWindowService) this.mPopupWindowService$delegate.getValue();
    }

    @Nullable
    protected Observable<?> exePageRequest() {
        return null;
    }

    public ChatOrderPresenter(@Nullable ChatContract$Model chatContract$Model, @NotNull ChatOrderContract$View chatOrderContract$View) {
        Intrinsics.checkNotNullParameter(chatOrderContract$View, "rootView");
        super(chatContract$Model, chatOrderContract$View);
        chatOrderContract$View = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(chatOrderContract$View, "mRootView");
        chatOrderContract$View = chatOrderContract$View.getHActivity();
        Intrinsics.checkNotNullExpressionValue(chatOrderContract$View, "mRootView.hActivity");
        this.iUploadManager = new IUploadManager(chatOrderContract$View);
    }

    @NotNull
    public final String getWorkCode() {
        return this.workCode;
    }

    public final void setWorkCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.workCode = str;
    }

    public final int getSendMsgPosition() {
        return this.sendMsgPosition;
    }

    public final void setSendMsgPosition(int i) {
        this.sendMsgPosition = i;
    }

    @Nullable
    public final Boolean isBlackout() {
        return this.isBlackout;
    }

    public final void setBlackout(@Nullable Boolean bool) {
        this.isBlackout = bool;
    }

    public final int getClickResetPosition() {
        return this.clickResetPosition;
    }

    public final void setClickResetPosition(int i) {
        this.clickResetPosition = i;
    }

    @NotNull
    public final ChatOrderMgr getMChatOrderMgr() {
        return this.mChatOrderMgr;
    }

    public final void setMChatOrderMgr(@NotNull ChatOrderMgr chatOrderMgr) {
        Intrinsics.checkNotNullParameter(chatOrderMgr, "<set-?>");
        this.mChatOrderMgr = chatOrderMgr;
    }

    @NotNull
    public final IUploadManager getIUploadManager() {
        return this.iUploadManager;
    }

    protected void initParameter(@Nullable Intent intent) {
        StringBuilder stringBuilder;
        super.initParameter(intent);
        EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.REFRESH_FEEDBACK_ORDER);
        this.mPageEngine.newBuilder().setPageSize(20).setDefaultPage(1).builder();
        if (intent != null) {
            intent = intent.getStringExtra(ChatComponent.ARGS_ORDER_CHAT_SESSION_WORK_CODE);
            if (intent != null) {
                this.workCode = intent;
                intent = Timber.tag("IMOrder");
                stringBuilder = new StringBuilder();
                stringBuilder.append("enter workCode: ");
                stringBuilder.append(this.workCode);
                intent.i(stringBuilder.toString(), new Object[0]);
                initListener();
            }
        }
        intent = "";
        this.workCode = intent;
        intent = Timber.tag("IMOrder");
        stringBuilder = new StringBuilder();
        stringBuilder.append("enter workCode: ");
        stringBuilder.append(this.workCode);
        intent.i(stringBuilder.toString(), new Object[0]);
        initListener();
    }

    public void init() {
        super.init();
        addItemClickListener();
    }

    @Nullable
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        return new ChatAdapter();
    }

    private final void addItemClickListener() {
        this.mAdapter.setOnItemChildClickListener(new ChatOrderPresenter$addItemClickListener$1(this));
    }

    public void loadData(int i) {
        this.requestDataType = i;
        if (i == 1) {
            this.mChatOrderMgr.startChat(this.workCode, this);
        } else if (i == 2) {
            this.mChatOrderMgr.chatOldMsg();
        }
    }

    private final List<MsgInfo> convertMsgInfo(List<MsgOrderInfo> list) {
        return this.mChatOrderMgr.getMChatMsgHelper().orderInfoList2MsgInfoLit(list);
    }

    public static /* synthetic */ void replyMsg$default(ChatOrderPresenter chatOrderPresenter, String str, int i, String str2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = "";
        }
        chatOrderPresenter.replyMsg(str, i, str2);
    }

    public final void replyMsg(@NotNull String str, int i, @NotNull String str2) {
        String str3 = str;
        int i2 = i;
        String str4 = str2;
        Intrinsics.checkNotNullParameter(str3, "msg");
        Intrinsics.checkNotNullParameter(str4, "vodThumbnailImgPath");
        MsgOrderInfo msgOrderInfo = new MsgOrderInfo(null, null, false, 0, 0, 0, null, 0, null, 0, 0, null, null, 8191, null);
        msgOrderInfo.setMe(true);
        msgOrderInfo.setType(i2);
        msgOrderInfo.setMsgSendStatus(0);
        msgOrderInfo.setSendTime(System.currentTimeMillis());
        msgOrderInfo.setWorkCode(this.workCode);
        if (i2 == 0) {
            msgOrderInfo.setContent(str3);
        } else if (i2 == 1) {
            msgOrderInfo.setImgPath(str3);
        } else if (i2 == 2) {
            msgOrderInfo.setVodPath(str3);
            msgOrderInfo.setImgPath(str4);
        } else if (i2 != 3) {
            msgOrderInfo.setContent(str3);
        } else {
            msgOrderInfo.setContent(str3);
        }
        r0.mChatOrderMgr.sendMsg(msgOrderInfo);
    }

    public void enterChat(int i, @Nullable EnterChatOrder enterChatOrder) {
        BasePresenter basePresenter = this;
        int i2 = i;
        EnterChatOrder enterChatOrder2 = enterChatOrder;
        ChatOrderContract$View chatOrderContract$View;
        if (i2 == 1) {
            chatOrderContract$View = (ChatOrderContract$View) basePresenter.mRootView;
            if (chatOrderContract$View != null) {
                chatOrderContract$View.showLoadingView();
            }
        } else if (i2 == 2) {
            chatOrderContract$View = (ChatOrderContract$View) basePresenter.mRootView;
            if (chatOrderContract$View != null) {
                chatOrderContract$View.showErrorView();
            }
        } else if (i2 == 3) {
            Object obj;
            BaseQuickAdapter baseQuickAdapter;
            setHeaderView(enterChatOrder2);
            if (enterChatOrder2 != null) {
                IMOrderInfo orderVo = enterChatOrder.getOrderVo();
                if (orderVo != null) {
                    ((ChatOrderContract$View) basePresenter.mRootView).showOrderInfo(orderVo);
                }
            }
            Collection lastMsgList = enterChatOrder2 != null ? enterChatOrder.getLastMsgList() : null;
            Iterable<MsgInfo> convertMsgInfo = convertMsgInfo(lastMsgList);
            if (enterChatOrder2 != null) {
                IMOrderInfo orderVo2 = enterChatOrder.getOrderVo();
                if (orderVo2 != null) {
                    if (orderVo2.getWorkStatus() == 4) {
                        convertMsgInfo.add(new MsgInfo(null, null, null, null, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, 0, false, 65535, null).addFinishMsg());
                        ((ChatOrderContract$View) basePresenter.mRootView).showFinishOrderView();
                    }
                    if (orderVo2.isExpiredOrder()) {
                        for (MsgInfo expiredMsg : convertMsgInfo) {
                            expiredMsg.setExpiredMsg(true);
                        }
                    }
                }
            }
            handlerResponse(basePresenter.requestDataType, convertMsgInfo);
            ChatOrderContract$View chatOrderContract$View2 = (ChatOrderContract$View) basePresenter.mRootView;
            if (chatOrderContract$View2 != null) {
                chatOrderContract$View2.hiddenLoading();
            }
            BasePageReq basePageReq = basePresenter.mPageEngine.getmPage();
            Intrinsics.checkNotNullExpressionValue(basePageReq, "mPageEngine.getmPage()");
            basePageReq.setPageSize(30);
            basePresenter.mStatusViewUse.showNoNextPage(6);
            if (lastMsgList != null) {
                if (!lastMsgList.isEmpty()) {
                    obj = null;
                    if (obj == null) {
                        chatOrderContract$View = (ChatOrderContract$View) basePresenter.mRootView;
                        baseQuickAdapter = basePresenter.mAdapter;
                        Intrinsics.checkNotNullExpressionValue(baseQuickAdapter, "mAdapter");
                        chatOrderContract$View.showMsgListPosition(getItemPosition(baseQuickAdapter.getData().size() - 1));
                    }
                }
            }
            obj = 1;
            if (obj == null) {
                chatOrderContract$View = (ChatOrderContract$View) basePresenter.mRootView;
                baseQuickAdapter = basePresenter.mAdapter;
                Intrinsics.checkNotNullExpressionValue(baseQuickAdapter, "mAdapter");
                chatOrderContract$View.showMsgListPosition(getItemPosition(baseQuickAdapter.getData().size() - 1));
            }
        }
    }

    private final void setHeaderView(EnterChatOrder enterChatOrder) {
        if (enterChatOrder != null) {
            IView iView = this.mRootView;
            String str = "mRootView";
            Intrinsics.checkNotNullExpressionValue(iView, str);
            Context hActivity = ((ChatOrderContract$View) iView).getHActivity();
            Intrinsics.checkNotNullExpressionValue(hActivity, "mRootView.hActivity");
            View workOrderHeadView = new WorkOrderHeadView(hActivity, null, 2, null);
            LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            IView iView2 = this.mRootView;
            Intrinsics.checkNotNullExpressionValue(iView2, str);
            int dpToPixel = (int) DeviceUtils.dpToPixel(((ChatOrderContract$View) iView2).getHActivity(), 12.0f);
            IView iView3 = this.mRootView;
            Intrinsics.checkNotNullExpressionValue(iView3, str);
            layoutParams.setMargins(dpToPixel, dpToPixel, dpToPixel, (int) DeviceUtils.dpToPixel(((ChatOrderContract$View) iView3).getHActivity(), 16.0f));
            workOrderHeadView.setLayoutParams(layoutParams);
            workOrderHeadView.setData(enterChatOrder.getOrderVo());
            this.mAdapter.addHeaderView(workOrderHeadView);
            workOrderHeadView.setVideoOnClickListener(new ChatOrderPresenter$setHeaderView$$inlined$let$lambda$1(enterChatOrder, this));
        }
    }

    public void oldMsgChat(int i, @Nullable List<MsgOrderInfo> list) {
        Object obj;
        if (i != 1) {
            if (i == 2) {
                this.mStatusViewUse.showNoNextPage(6);
            } else if (i == 3) {
                this.mStatusViewUse.showNoNextPage(6);
            } else if (i == 4) {
                this.mStatusViewUse.showNoNextPage(6);
            }
        }
        if (list != null) {
            if (!list.isEmpty()) {
                obj = null;
                if (obj == null) {
                    if (list != null && list.size() > 1) {
                        CollectionsKt.sortWith(list, new ChatOrderPresenter$oldMsgChat$$inlined$sortBy$1());
                    }
                    addAdapterData(0, convertMsgInfo(list));
                }
            }
        }
        obj = 1;
        if (obj == null) {
            CollectionsKt.sortWith(list, new ChatOrderPresenter$oldMsgChat$$inlined$sortBy$1());
            addAdapterData(0, convertMsgInfo(list));
        }
    }

    public void newMsgChat(int i, @Nullable List<MsgOrderInfo> list) {
        if (i != 1 && i != 2) {
            if (i == 3) {
                ChatOrderContract$View chatOrderContract$View;
                if (list != null) {
                    if (list.isEmpty() == 0) {
                        i = 0;
                        if (i == 0) {
                            addAdapterData(convertMsgInfo(list));
                            chatOrderContract$View = (ChatOrderContract$View) this.mRootView;
                            list = this.mAdapter;
                            Intrinsics.checkNotNullExpressionValue(list, "mAdapter");
                            chatOrderContract$View.showMsgListPosition(getItemPosition(list.getData().size() - 1));
                            ((ChatOrderContract$View) this.mRootView).hiddenLoading();
                        }
                    }
                }
                i = 1;
                if (i == 0) {
                    addAdapterData(convertMsgInfo(list));
                    chatOrderContract$View = (ChatOrderContract$View) this.mRootView;
                    list = this.mAdapter;
                    Intrinsics.checkNotNullExpressionValue(list, "mAdapter");
                    chatOrderContract$View.showMsgListPosition(getItemPosition(list.getData().size() - 1));
                    ((ChatOrderContract$View) this.mRootView).hiddenLoading();
                }
            }
        }
    }

    public void sendMsgChat(int i, @Nullable MsgOrderInfo msgOrderInfo) {
        IView iView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
        ((ChatOrderContract$View) iView).getHActivity().runOnUiThread(new ChatOrderPresenter$sendMsgChat$1(this, msgOrderInfo, i));
    }

    public final int getItemPosition(int i) {
        BaseQuickAdapter baseQuickAdapter = this.mAdapter;
        Intrinsics.checkNotNullExpressionValue(baseQuickAdapter, "mAdapter");
        return i + baseQuickAdapter.getHeaderLayoutCount();
    }

    public void removeMsgChat(int i) {
        BaseQuickAdapter baseQuickAdapter = this.mAdapter;
        String str = "mAdapter";
        Intrinsics.checkNotNullExpressionValue(baseQuickAdapter, str);
        int size = baseQuickAdapter.getData().size();
        int i2 = 0;
        while (i2 < size) {
            BaseQuickAdapter baseQuickAdapter2 = this.mAdapter;
            Intrinsics.checkNotNullExpressionValue(baseQuickAdapter2, str);
            Object obj = baseQuickAdapter2.getData().get(i2);
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.im.mvp.model.entity.req.MsgInfo");
            } else if (i == ((MsgInfo) obj).getMsgId()) {
                i = this.mAdapter;
                if (i != 0) {
                    i.remove(i2);
                }
                return;
            } else {
                i2++;
            }
        }
    }

    public void finishOrderChat() {
        this.mAdapter.addData(new MsgInfo(null, null, null, null, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, 0, false, 65535, null).addFinishMsg());
        ((ChatOrderContract$View) this.mRootView).showFinishOrderView();
    }

    public final void sendPicOrVideo() {
        this.iUploadManager.addImageOrVideo();
    }

    public final void uploadLogInfo() {
        this.iUploadManager.uploadLog(this.workCode);
    }

    private final void initListener() {
        this.iUploadManager.setListener(new ChatOrderPresenter$initListener$1(this));
    }

    public void onDestroy() {
        super.onDestroy();
        this.mChatOrderMgr.clear();
    }

    @Subscriber(tag = "work_order_close")
    public final void workOrderClose(boolean z) {
        finishOrderChat();
    }

    @Nullable
    protected List<MsgInfo> convertPageData(@Nullable List<MsgInfo> list) {
        if (list != null && list.size() > 1) {
            CollectionsKt.sortWith(list, new ChatOrderPresenter$convertPageData$$inlined$sortBy$1());
        }
        return list;
    }

    public void removeMsgChat(@Nullable List<Integer> list) {
        if (list != null) {
            for (Number intValue : list) {
                removeMsgChat(intValue.intValue());
            }
        }
    }
}
