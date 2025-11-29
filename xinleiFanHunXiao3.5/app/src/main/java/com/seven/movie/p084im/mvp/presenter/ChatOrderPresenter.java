package com.seven.movie.p084im.mvp.presenter;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonres.utils.data.UploadFeedBackInfoUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.p069ad.service.PlayerBizService;
import com.seven.movie.commonservice.p071im.service.ImageSelectCallBack;
import com.seven.movie.commonservice.p071im.service.WorkCodeInfoCallBack;
import com.seven.movie.commonservice.user.bean.UploadTokenFeedBackResponse;
import com.seven.movie.p084im.C4615R;
import com.seven.movie.p084im.app.service.IUploadManager;
import com.seven.movie.p084im.mvp.contract.ChatContract;
import com.seven.movie.p084im.mvp.contract.ChatOrderContract;
import com.seven.movie.p084im.mvp.model.entity.rep.EnterChatOrder;
import com.seven.movie.p084im.mvp.model.entity.rep.IMOrderInfo;
import com.seven.movie.p084im.mvp.model.entity.rep.MsgOrderInfo;
import com.seven.movie.p084im.mvp.model.entity.req.MsgInfo;
import com.seven.movie.p084im.mvp.model.p086db.listener.IChatOrderMsgListener;
import com.seven.movie.p084im.mvp.model.p086db.mrg.ChatOrderMgr;
import com.seven.movie.p084im.mvp.p087ui.adapter.ChatAdapter;
import com.seven.movie.p084im.mvp.p087ui.view.WorkOrderHeadView;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;
import timber.log.Timber;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 ]2\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00012\u00020\u0006:\u0001]B\u0017\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\b\u00104\u001a\u000205H\u0002J\u001e\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\u00107\u001a\n\u0012\u0004\u0012\u000208\u0018\u00010\u0004H\u0002J \u00109\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0014J\u001a\u0010;\u001a\u0002052\u0006\u0010<\u001a\u00020\u000b2\b\u0010=\u001a\u0004\u0018\u00010>H\u0016J\u000e\u0010?\u001a\b\u0012\u0002\b\u0003\u0018\u00010@H\u0014J\b\u0010A\u001a\u000205H\u0016J\u000e\u0010B\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u000bJ\b\u0010C\u001a\u000205H\u0016J\b\u0010D\u001a\u000205H\u0002J\u0012\u0010E\u001a\u0002052\b\u0010F\u001a\u0004\u0018\u00010GH\u0014J\u0010\u0010H\u001a\u0002052\u0006\u0010I\u001a\u00020\u000bH\u0016J \u0010J\u001a\u0002052\u0006\u0010<\u001a\u00020\u000b2\u000e\u0010K\u001a\n\u0012\u0004\u0012\u000208\u0018\u00010\u0004H\u0016J \u0010L\u001a\u0002052\u0006\u0010<\u001a\u00020\u000b2\u000e\u0010K\u001a\n\u0012\u0004\u0012\u000208\u0018\u00010\u0004H\u0016J\b\u0010M\u001a\u000205H\u0016J\u0012\u0010N\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010OH\u0014J\u0010\u0010P\u001a\u0002052\u0006\u0010Q\u001a\u00020\u000bH\u0016J\u0018\u0010P\u001a\u0002052\u000e\u0010Q\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004H\u0016J \u0010R\u001a\u0002052\u0006\u0010S\u001a\u00020/2\u0006\u0010T\u001a\u00020\u000b2\b\b\u0002\u0010U\u001a\u00020/J\u001a\u0010V\u001a\u0002052\u0006\u0010<\u001a\u00020\u000b2\b\u0010W\u001a\u0004\u0018\u000108H\u0016J\u0006\u0010X\u001a\u000205J\u0012\u0010Y\u001a\u0002052\b\u0010=\u001a\u0004\u0018\u00010>H\u0002J\u0006\u0010Z\u001a\u000205J\u0010\u0010[\u001a\u0002052\u0006\u0010\\\u001a\u00020\u0015H\u0007R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001b\u0010 \u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\"\u0010#R\u001b\u0010&\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b(\u0010)R\u001a\u0010+\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\r\"\u0004\b-\u0010\u000fR\u001a\u0010.\u001a\u00020/X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u0006^"}, m104d2 = {"Lcom/seven/movie/im/mvp/presenter/ChatOrderPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/im/mvp/contract/ChatContract$Model;", "Lcom/seven/movie/im/mvp/contract/ChatOrderContract$View;", "", "Lcom/seven/movie/im/mvp/model/entity/req/MsgInfo;", "Lcom/seven/movie/im/mvp/model/db/listener/IChatOrderMsgListener;", "model", "rootView", "(Lcom/seven/movie/im/mvp/contract/ChatContract$Model;Lcom/seven/movie/im/mvp/contract/ChatOrderContract$View;)V", "clickResetPosition", "", "getClickResetPosition", "()I", "setClickResetPosition", "(I)V", "iUploadManager", "Lcom/seven/movie/im/app/service/IUploadManager;", "getIUploadManager", "()Lcom/seven/movie/im/app/service/IUploadManager;", "isBlackout", "", "()Ljava/lang/Boolean;", "setBlackout", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "mChatOrderMgr", "Lcom/seven/movie/im/mvp/model/db/mrg/ChatOrderMgr;", "getMChatOrderMgr", "()Lcom/seven/movie/im/mvp/model/db/mrg/ChatOrderMgr;", "setMChatOrderMgr", "(Lcom/seven/movie/im/mvp/model/db/mrg/ChatOrderMgr;)V", "mPlayerBizService", "Lcom/seven/movie/commonservice/ad/service/PlayerBizService;", "getMPlayerBizService", "()Lcom/seven/movie/commonservice/ad/service/PlayerBizService;", "mPlayerBizService$delegate", "Lkotlin/Lazy;", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getMPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mPopupWindowService$delegate", "sendMsgPosition", "getSendMsgPosition", "setSendMsgPosition", "workCode", "", "getWorkCode", "()Ljava/lang/String;", "setWorkCode", "(Ljava/lang/String;)V", "addItemClickListener", "", "convertMsgInfo", "msgOrderInfoList", "Lcom/seven/movie/im/mvp/model/entity/rep/MsgOrderInfo;", "convertPageData", "l", "enterChat", "requestStatus", "enterChatOrder", "Lcom/seven/movie/im/mvp/model/entity/rep/EnterChatOrder;", "exePageRequest", "Lio/reactivex/Observable;", "finishOrderChat", "getItemPosition", "init", "initListener", "initParameter", "dataBundle", "Landroid/content/Intent;", "loadData", "requestDataType", "newMsgChat", "msgInfos", "oldMsgChat", "onDestroy", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "removeMsgChat", "msgId", "replyMsg", "msg", "contentType", "vodThumbnailImgPath", "sendMsgChat", "msgInfo", "sendPicOrVideo", "setHeaderView", "uploadLogInfo", "workOrderClose", "close", "Companion", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.presenter.ChatOrderPresenter */
/* loaded from: classes.dex */
public final class ChatOrderPresenter extends HLWBasePagePresenter<ChatContract.Model, ChatOrderContract.View, List<MsgInfo>> implements IChatOrderMsgListener {
    public static final Companion Companion = new Companion(null);
    private int clickResetPosition;
    @NotNull
    private final IUploadManager iUploadManager;
    @Nullable
    private Boolean isBlackout;
    private final Lazy mPlayerBizService$delegate;
    private final Lazy mPopupWindowService$delegate;
    private int sendMsgPosition;
    @NotNull
    private String workCode = "";
    @NotNull
    private ChatOrderMgr mChatOrderMgr = new ChatOrderMgr();

    public final PlayerBizService getMPlayerBizService() {
        return (PlayerBizService) this.mPlayerBizService$delegate.getValue();
    }

    public final PopupWindowService getMPopupWindowService() {
        return (PopupWindowService) this.mPopupWindowService$delegate.getValue();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @Nullable
    protected Observable<?> exePageRequest() {
        return null;
    }

    public static final /* synthetic */ ChatOrderContract.View access$getMRootView$p(ChatOrderPresenter chatOrderPresenter) {
        return (ChatOrderContract.View) chatOrderPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatOrderPresenter(@Nullable ChatContract.Model model, @NotNull ChatOrderContract.View rootView) {
        super(model, rootView);
        Lazy lazy;
        Lazy lazy2;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        lazy = LazyKt__LazyJVMKt.lazy(ChatOrderPresenter$mPopupWindowService$2.INSTANCE);
        this.mPopupWindowService$delegate = lazy;
        lazy2 = LazyKt__LazyJVMKt.lazy(ChatOrderPresenter$mPlayerBizService$2.INSTANCE);
        this.mPlayerBizService$delegate = lazy2;
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        Activity hActivity = ((ChatOrderContract.View) mRootView).getHActivity();
        Intrinsics.checkNotNullExpressionValue(hActivity, "mRootView.hActivity");
        this.iUploadManager = new IUploadManager(hActivity);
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

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m104d2 = {"Lcom/seven/movie/im/mvp/presenter/ChatOrderPresenter$Companion;", "", "()V", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.im.mvp.presenter.ChatOrderPresenter$Companion */
    /* loaded from: classes13.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter
    public void initParameter(@Nullable Intent intent) {
        String str;
        super.initParameter(intent);
        EventBus.getDefault().post(true, EventBusHub.REFRESH_FEEDBACK_ORDER);
        this.mPageEngine.newBuilder().setPageSize(20).setDefaultPage(1).builder();
        if (intent == null || (str = intent.getStringExtra(RouterHub.ChatComponent.ARGS_ORDER_CHAT_SESSION_WORK_CODE)) == null) {
            str = "";
        }
        this.workCode = str;
        Timber.Tree tag = Timber.tag("IMOrder");
        tag.mo18i("enter workCode: " + this.workCode, new Object[0]);
        initListener();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter, com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init() {
        super.init();
        addItemClickListener();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @Nullable
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        return new ChatAdapter();
    }

    private final void addItemClickListener() {
        this.mAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.seven.movie.im.mvp.presenter.ChatOrderPresenter$addItemClickListener$1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter<Object, BaseViewHolder> adapter, View view, int i) {
                PlayerBizService mPlayerBizService;
                int collectionSizeOrDefault;
                PopupWindowService mPopupWindowService;
                PlayerBizService mPlayerBizService2;
                int collectionSizeOrDefault2;
                PopupWindowService mPopupWindowService2;
                Intrinsics.checkNotNullExpressionValue(view, "view");
                int id = view.getId();
                if (id == C4615R.C4620id.iv_chat_me_msg_status) {
                    Intrinsics.checkNotNullExpressionValue(adapter, "adapter");
                    Object obj = adapter.getData().get(i);
                    if (obj != null) {
                        MsgInfo msgInfo = (MsgInfo) obj;
                        if (msgInfo.getMsgSendStatus() == 3) {
                            ChatOrderPresenter.this.setClickResetPosition(i);
                            ChatOrderPresenter.this.getMChatOrderMgr().sendMsg(msgInfo.toMsgOrderInfo(ChatOrderPresenter.this.getWorkCode()));
                            return;
                        }
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.im.mvp.model.entity.req.MsgInfo");
                }
                int i2 = 0;
                if (id == C4615R.C4620id.rciv_chat_me_img) {
                    Intrinsics.checkNotNullExpressionValue(adapter, "adapter");
                    List<Object> data = adapter.getData();
                    if (data != null) {
                        List asMutableList = TypeIntrinsics.asMutableList(data);
                        ArrayList<MsgInfo> arrayList = new ArrayList();
                        for (Object obj2 : asMutableList) {
                            if (((MsgInfo) obj2).getType() == 1) {
                                arrayList.add(obj2);
                            }
                        }
                        collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
                        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault2);
                        for (MsgInfo msgInfo2 : arrayList) {
                            String imgPath = msgInfo2.getImgPath();
                            if (imgPath == null) {
                                imgPath = "";
                            }
                            arrayList2.add(imgPath);
                        }
                        ArrayList arrayList3 = new ArrayList();
                        int size = asMutableList.size();
                        for (int i3 = 0; i3 < size; i3++) {
                            if (((MsgInfo) asMutableList.get(i3)).getType() == 1) {
                                arrayList3.add(Integer.valueOf(i3));
                            }
                        }
                        Object obj3 = adapter.getData().get(i);
                        if (obj3 != null) {
                            String imgPath2 = ((MsgInfo) obj3).getImgPath();
                            int i4 = 0;
                            for (Object obj4 : arrayList2) {
                                i4++;
                                if (i4 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                if (Intrinsics.areEqual((String) obj4, imgPath2)) {
                                    i2 = i4;
                                }
                            }
                            View findViewById = view.findViewById(C4615R.C4620id.rciv_chat_me_img);
                            Intrinsics.checkNotNullExpressionValue(findViewById, "view.findViewById(R.id.rciv_chat_me_img)");
                            final ImageView imageView = (ImageView) findViewById;
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(arrayList2.get(i2));
                            mPopupWindowService2 = ChatOrderPresenter.this.getMPopupWindowService();
                            ChatOrderContract.View mRootView = ChatOrderPresenter.access$getMRootView$p(ChatOrderPresenter.this);
                            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
                            mPopupWindowService2.largeImageViewerPopupView(mRootView.getHActivity(), imageView, i2, arrayList4, false, new ImageSelectCallBack() { // from class: com.seven.movie.im.mvp.presenter.ChatOrderPresenter$addItemClickListener$1.2
                                @Override // com.seven.movie.commonservice.p071im.service.ImageSelectCallBack
                                @NotNull
                                public ImageView getCurrentImageView(int i5) {
                                    return imageView;
                                }
                            });
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.im.mvp.model.entity.req.MsgInfo");
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableList<com.seven.movie.im.mvp.model.entity.req.MsgInfo>");
                }
                int i5 = C4615R.C4620id.rciv_chat_me_video;
                if (id == i5) {
                    View findViewById2 = view.findViewById(i5);
                    Intrinsics.checkNotNullExpressionValue(findViewById2, "view.findViewById(R.id.rciv_chat_me_video)");
                    ImageView imageView2 = (ImageView) findViewById2;
                    Intrinsics.checkNotNullExpressionValue(adapter, "adapter");
                    Object obj5 = adapter.getData().get(i);
                    if (obj5 != null) {
                        mPlayerBizService2 = ChatOrderPresenter.this.getMPlayerBizService();
                        String vodPath = ((MsgInfo) obj5).getVodPath();
                        if (vodPath == null) {
                            vodPath = "";
                        }
                        mPlayerBizService2.showPlayerViewer(vodPath, imageView2);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.im.mvp.model.entity.req.MsgInfo");
                } else if (id == C4615R.C4620id.rciv_chat_from_img) {
                    Intrinsics.checkNotNullExpressionValue(adapter, "adapter");
                    List<Object> data2 = adapter.getData();
                    if (data2 != null) {
                        List asMutableList2 = TypeIntrinsics.asMutableList(data2);
                        ArrayList<MsgInfo> arrayList5 = new ArrayList();
                        for (Object obj6 : asMutableList2) {
                            if (((MsgInfo) obj6).getType() == 1) {
                                arrayList5.add(obj6);
                            }
                        }
                        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList5, 10);
                        ArrayList arrayList6 = new ArrayList(collectionSizeOrDefault);
                        for (MsgInfo msgInfo3 : arrayList5) {
                            String imgPath3 = msgInfo3.getImgPath();
                            if (imgPath3 == null) {
                                imgPath3 = "";
                            }
                            arrayList6.add(imgPath3);
                        }
                        ArrayList arrayList7 = new ArrayList();
                        int size2 = asMutableList2.size();
                        for (int i6 = 0; i6 < size2; i6++) {
                            if (((MsgInfo) asMutableList2.get(i6)).getType() == 1) {
                                arrayList7.add(Integer.valueOf(i6));
                            }
                        }
                        Object obj7 = adapter.getData().get(i);
                        if (obj7 != null) {
                            String imgPath4 = ((MsgInfo) obj7).getImgPath();
                            int i7 = 0;
                            for (Object obj8 : arrayList6) {
                                i7++;
                                if (i7 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                if (Intrinsics.areEqual((String) obj8, imgPath4)) {
                                    i2 = i7;
                                }
                            }
                            View findViewById3 = view.findViewById(C4615R.C4620id.rciv_chat_from_img);
                            Intrinsics.checkNotNullExpressionValue(findViewById3, "view.findViewById(R.id.rciv_chat_from_img)");
                            final ImageView imageView3 = (ImageView) findViewById3;
                            ArrayList arrayList8 = new ArrayList();
                            arrayList8.add(arrayList6.get(i2));
                            mPopupWindowService = ChatOrderPresenter.this.getMPopupWindowService();
                            ChatOrderContract.View mRootView2 = ChatOrderPresenter.access$getMRootView$p(ChatOrderPresenter.this);
                            Intrinsics.checkNotNullExpressionValue(mRootView2, "mRootView");
                            mPopupWindowService.largeImageViewerPopupView(mRootView2.getHActivity(), imageView3, i2, arrayList8, false, new ImageSelectCallBack() { // from class: com.seven.movie.im.mvp.presenter.ChatOrderPresenter$addItemClickListener$1.4
                                @Override // com.seven.movie.commonservice.p071im.service.ImageSelectCallBack
                                @NotNull
                                public ImageView getCurrentImageView(int i8) {
                                    return imageView3;
                                }
                            });
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.im.mvp.model.entity.req.MsgInfo");
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableList<com.seven.movie.im.mvp.model.entity.req.MsgInfo>");
                } else {
                    int i8 = C4615R.C4620id.rciv_chat_from_video;
                    if (id == i8) {
                        View findViewById4 = view.findViewById(i8);
                        Intrinsics.checkNotNullExpressionValue(findViewById4, "view.findViewById(R.id.rciv_chat_from_video)");
                        ImageView imageView4 = (ImageView) findViewById4;
                        Intrinsics.checkNotNullExpressionValue(adapter, "adapter");
                        Object obj9 = adapter.getData().get(i);
                        if (obj9 != null) {
                            mPlayerBizService = ChatOrderPresenter.this.getMPlayerBizService();
                            String vodPath2 = ((MsgInfo) obj9).getVodPath();
                            if (vodPath2 == null) {
                                vodPath2 = "";
                            }
                            mPlayerBizService.showPlayerViewer(vodPath2, imageView4);
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.im.mvp.model.entity.req.MsgInfo");
                    }
                }
            }
        });
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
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

    public final void replyMsg(@NotNull String msg, int i, @NotNull String vodThumbnailImgPath) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(vodThumbnailImgPath, "vodThumbnailImgPath");
        MsgOrderInfo msgOrderInfo = new MsgOrderInfo(null, null, false, 0, 0L, 0, null, 0, null, 0, 0, null, null, 8191, null);
        msgOrderInfo.setMe(true);
        msgOrderInfo.setType(i);
        msgOrderInfo.setMsgSendStatus(0);
        msgOrderInfo.setSendTime(System.currentTimeMillis());
        msgOrderInfo.setWorkCode(this.workCode);
        if (i == 0) {
            msgOrderInfo.setContent(msg);
        } else if (i == 1) {
            msgOrderInfo.setImgPath(msg);
        } else if (i == 2) {
            msgOrderInfo.setVodPath(msg);
            msgOrderInfo.setImgPath(vodThumbnailImgPath);
        } else if (i != 3) {
            msgOrderInfo.setContent(msg);
        } else {
            msgOrderInfo.setContent(msg);
        }
        this.mChatOrderMgr.sendMsg(msgOrderInfo);
    }

    @Override // com.seven.movie.p084im.mvp.model.p086db.listener.IChatOrderMsgListener
    public void enterChat(int i, @Nullable EnterChatOrder enterChatOrder) {
        IMOrderInfo orderVo;
        IMOrderInfo orderVo2;
        if (i == 1) {
            ChatOrderContract.View view = (ChatOrderContract.View) this.mRootView;
            if (view != null) {
                view.showLoadingView();
            }
        } else if (i == 2) {
            ChatOrderContract.View view2 = (ChatOrderContract.View) this.mRootView;
            if (view2 != null) {
                view2.showErrorView();
            }
        } else if (i == 3) {
            setHeaderView(enterChatOrder);
            if (!(enterChatOrder == null || (orderVo2 = enterChatOrder.getOrderVo()) == null)) {
                ((ChatOrderContract.View) this.mRootView).showOrderInfo(orderVo2);
            }
            List<MsgOrderInfo> lastMsgList = enterChatOrder != null ? enterChatOrder.getLastMsgList() : null;
            List<MsgInfo> convertMsgInfo = convertMsgInfo(lastMsgList);
            if (!(enterChatOrder == null || (orderVo = enterChatOrder.getOrderVo()) == null)) {
                if (orderVo.getWorkStatus() == 4) {
                    convertMsgInfo.add(new MsgInfo(null, null, null, null, 0, 0, 0, 0L, 0, 0, null, 0, 0, 0, 0, false, 65535, null).addFinishMsg());
                    ((ChatOrderContract.View) this.mRootView).showFinishOrderView();
                }
                if (orderVo.isExpiredOrder()) {
                    for (MsgInfo msgInfo : convertMsgInfo) {
                        msgInfo.setExpiredMsg(true);
                    }
                }
            }
            handlerResponse(this.requestDataType, convertMsgInfo);
            ChatOrderContract.View view3 = (ChatOrderContract.View) this.mRootView;
            if (view3 != null) {
                view3.hiddenLoading();
            }
            BasePageReq basePageReq = this.mPageEngine.getmPage();
            Intrinsics.checkNotNullExpressionValue(basePageReq, "mPageEngine.getmPage()");
            basePageReq.setPageSize(30);
            this.mStatusViewUse.showNoNextPage(6);
            if (!(lastMsgList == null || lastMsgList.isEmpty())) {
                BaseQuickAdapter mAdapter = this.mAdapter;
                Intrinsics.checkNotNullExpressionValue(mAdapter, "mAdapter");
                ((ChatOrderContract.View) this.mRootView).showMsgListPosition(getItemPosition(mAdapter.getData().size() - 1));
            }
        }
    }

    private final void setHeaderView(final EnterChatOrder enterChatOrder) {
        if (enterChatOrder != null) {
            V mRootView = this.mRootView;
            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
            Activity hActivity = ((ChatOrderContract.View) mRootView).getHActivity();
            Intrinsics.checkNotNullExpressionValue(hActivity, "mRootView.hActivity");
            WorkOrderHeadView workOrderHeadView = new WorkOrderHeadView(hActivity, null, 2, null);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            V mRootView2 = this.mRootView;
            Intrinsics.checkNotNullExpressionValue(mRootView2, "mRootView");
            int dpToPixel = (int) DeviceUtils.dpToPixel(((ChatOrderContract.View) mRootView2).getHActivity(), 12.0f);
            V mRootView3 = this.mRootView;
            Intrinsics.checkNotNullExpressionValue(mRootView3, "mRootView");
            layoutParams.setMargins(dpToPixel, dpToPixel, dpToPixel, (int) DeviceUtils.dpToPixel(((ChatOrderContract.View) mRootView3).getHActivity(), 16.0f));
            workOrderHeadView.setLayoutParams(layoutParams);
            workOrderHeadView.setData(enterChatOrder.getOrderVo());
            this.mAdapter.addHeaderView(workOrderHeadView);
            workOrderHeadView.setVideoOnClickListener(new HOnClickListener() { // from class: com.seven.movie.im.mvp.presenter.ChatOrderPresenter$setHeaderView$$inlined$let$lambda$1
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(@Nullable View view) {
                    PlayerBizService mPlayerBizService;
                    String str;
                    mPlayerBizService = this.getMPlayerBizService();
                    IMOrderInfo orderVo = EnterChatOrder.this.getOrderVo();
                    if (orderVo == null || (str = orderVo.getVodPath()) == null) {
                        str = "";
                    }
                    if (view != null) {
                        mPlayerBizService.showPlayerViewer(str, (ImageView) view);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type android.widget.ImageView");
                }
            });
        }
    }

    @Override // com.seven.movie.p084im.mvp.model.p086db.listener.IChatOrderMsgListener
    public void oldMsgChat(int i, @Nullable List<MsgOrderInfo> list) {
        if (i != 1) {
            if (i == 2) {
                this.mStatusViewUse.showNoNextPage(6);
            } else if (i == 3) {
                this.mStatusViewUse.showNoNextPage(6);
            } else if (i == 4) {
                this.mStatusViewUse.showNoNextPage(6);
            }
        }
        if (!(list == null || list.isEmpty())) {
            if (list != null && list.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(list, new Comparator<T>() { // from class: com.seven.movie.im.mvp.presenter.ChatOrderPresenter$oldMsgChat$$inlined$sortBy$1
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        int compareValues;
                        MsgOrderInfo msgOrderInfo = (MsgOrderInfo) t;
                        Integer num = null;
                        Integer valueOf = msgOrderInfo != null ? Integer.valueOf(msgOrderInfo.getMsgId()) : null;
                        MsgOrderInfo msgOrderInfo2 = (MsgOrderInfo) t2;
                        if (msgOrderInfo2 != null) {
                            num = Integer.valueOf(msgOrderInfo2.getMsgId());
                        }
                        compareValues = ComparisonsKt__ComparisonsKt.compareValues(valueOf, num);
                        return compareValues;
                    }
                });
            }
            addAdapterData(0, convertMsgInfo(list));
        }
    }

    @Override // com.seven.movie.p084im.mvp.model.p086db.listener.IChatOrderMsgListener
    public void newMsgChat(int i, @Nullable List<MsgOrderInfo> list) {
        if (!(i == 1 || i == 2 || i != 3)) {
            if (!(list == null || list.isEmpty())) {
                addAdapterData(convertMsgInfo(list));
                BaseQuickAdapter mAdapter = this.mAdapter;
                Intrinsics.checkNotNullExpressionValue(mAdapter, "mAdapter");
                ((ChatOrderContract.View) this.mRootView).showMsgListPosition(getItemPosition(mAdapter.getData().size() - 1));
                ((ChatOrderContract.View) this.mRootView).hiddenLoading();
            }
        }
    }

    @Override // com.seven.movie.p084im.mvp.model.p086db.listener.IChatOrderMsgListener
    public void sendMsgChat(final int i, @Nullable final MsgOrderInfo msgOrderInfo) {
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        ((ChatOrderContract.View) mRootView).getHActivity().runOnUiThread(new Runnable() { // from class: com.seven.movie.im.mvp.presenter.ChatOrderPresenter$sendMsgChat$1
            /* JADX WARN: Code restructure failed: missing block: B:68:0x015f, code lost:
                r1 = ((com.seven.movie.common.base.HLWBasePagePresenter) r7.this$0).mAdapter;
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                int i2;
                BaseQuickAdapter baseQuickAdapter;
                BaseQuickAdapter mAdapter;
                MsgOrderInfo msgOrderInfo2;
                BaseQuickAdapter baseQuickAdapter2;
                BaseQuickAdapter baseQuickAdapter3;
                BaseQuickAdapter baseQuickAdapter4;
                List data;
                BaseQuickAdapter baseQuickAdapter5;
                BaseQuickAdapter baseQuickAdapter6;
                BaseQuickAdapter baseQuickAdapter7;
                List data2;
                List data3;
                MsgOrderInfo msgOrderInfo3 = msgOrderInfo;
                Integer num = null;
                r3 = null;
                Object obj = null;
                r3 = null;
                Object obj2 = null;
                if (msgOrderInfo3 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("?type=");
                    UploadTokenFeedBackResponse uploadConfig = UploadFeedBackInfoUtils.INSTANCE.getUploadConfig();
                    sb.append(uploadConfig != null ? Integer.valueOf(uploadConfig.getLocationType()) : null);
                    String sb2 = sb.toString();
                    MsgOrderInfo msgOrderInfo4 = msgOrderInfo;
                    int intValue = (msgOrderInfo4 != null ? Integer.valueOf(msgOrderInfo4.getType()) : null).intValue();
                    if (intValue == 1) {
                        msgOrderInfo3.setImgPath(msgOrderInfo3.getImgPath() + sb2);
                    } else if (intValue == 2) {
                        msgOrderInfo3.setImgPath(msgOrderInfo3.getImgPath() + sb2);
                        msgOrderInfo3.setVodPath(msgOrderInfo3.getVodPath() + "/index.m3u8" + sb2);
                    }
                }
                int i3 = i;
                if (i3 == 1) {
                    MsgOrderInfo msgOrderInfo5 = msgOrderInfo;
                    if (msgOrderInfo5 != null) {
                        num = Integer.valueOf(msgOrderInfo5.getMsgSendStatus());
                    }
                    MsgOrderInfo msgOrderInfo6 = msgOrderInfo;
                    if (msgOrderInfo6 != null) {
                        msgOrderInfo6.setMsgSendStatus(1);
                    }
                    if (!((num != null && num.intValue() == 3) || (msgOrderInfo2 = msgOrderInfo) == null || baseQuickAdapter2 == null)) {
                        baseQuickAdapter2.addData((BaseQuickAdapter) msgOrderInfo2.toMsgInfo());
                    }
                    ChatOrderPresenter chatOrderPresenter = ChatOrderPresenter.this;
                    if (num != null && num.intValue() == 3) {
                        i2 = ChatOrderPresenter.this.getClickResetPosition();
                    } else {
                        mAdapter = ((HLWBasePagePresenter) ChatOrderPresenter.this).mAdapter;
                        Intrinsics.checkNotNullExpressionValue(mAdapter, "mAdapter");
                        i2 = mAdapter.getData().size() - 1;
                    }
                    chatOrderPresenter.setSendMsgPosition(i2);
                    ChatOrderContract.View access$getMRootView$p = ChatOrderPresenter.access$getMRootView$p(ChatOrderPresenter.this);
                    ChatOrderPresenter chatOrderPresenter2 = ChatOrderPresenter.this;
                    access$getMRootView$p.showMsgListPosition(chatOrderPresenter2.getItemPosition(chatOrderPresenter2.getSendMsgPosition()));
                    baseQuickAdapter = ((HLWBasePagePresenter) ChatOrderPresenter.this).mAdapter;
                    if (baseQuickAdapter != null) {
                        ChatOrderPresenter chatOrderPresenter3 = ChatOrderPresenter.this;
                        baseQuickAdapter.notifyItemChanged(chatOrderPresenter3.getItemPosition(chatOrderPresenter3.getSendMsgPosition()));
                    }
                } else if (i3 == 2) {
                    baseQuickAdapter3 = ((HLWBasePagePresenter) ChatOrderPresenter.this).mAdapter;
                    if (!(baseQuickAdapter3 == null || (data = baseQuickAdapter3.getData()) == null)) {
                        obj2 = data.get(ChatOrderPresenter.this.getSendMsgPosition());
                    }
                    if (obj2 != null) {
                        ((MsgInfo) obj2).setMsgSendStatus(3);
                        baseQuickAdapter4 = ((HLWBasePagePresenter) ChatOrderPresenter.this).mAdapter;
                        if (baseQuickAdapter4 != null) {
                            ChatOrderPresenter chatOrderPresenter4 = ChatOrderPresenter.this;
                            baseQuickAdapter4.notifyItemChanged(chatOrderPresenter4.getItemPosition(chatOrderPresenter4.getSendMsgPosition()));
                            return;
                        }
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.im.mvp.model.entity.req.MsgInfo");
                } else if (i3 == 3) {
                    baseQuickAdapter5 = ((HLWBasePagePresenter) ChatOrderPresenter.this).mAdapter;
                    Object obj3 = (baseQuickAdapter5 == null || (data3 = baseQuickAdapter5.getData()) == null) ? null : data3.get(ChatOrderPresenter.this.getSendMsgPosition());
                    if (obj3 != null) {
                        MsgInfo msgInfo = (MsgInfo) obj3;
                        MsgOrderInfo msgOrderInfo7 = msgOrderInfo;
                        msgInfo.setMsgId(msgOrderInfo7 != null ? msgOrderInfo7.getMsgId() : 0);
                        baseQuickAdapter6 = ((HLWBasePagePresenter) ChatOrderPresenter.this).mAdapter;
                        if (!(baseQuickAdapter6 == null || (data2 = baseQuickAdapter6.getData()) == null)) {
                            obj = data2.get(ChatOrderPresenter.this.getSendMsgPosition());
                        }
                        if (obj != null) {
                            ((MsgInfo) obj).setMsgSendStatus(2);
                            baseQuickAdapter7 = ((HLWBasePagePresenter) ChatOrderPresenter.this).mAdapter;
                            if (baseQuickAdapter7 != null) {
                                ChatOrderPresenter chatOrderPresenter5 = ChatOrderPresenter.this;
                                baseQuickAdapter7.notifyItemChanged(chatOrderPresenter5.getItemPosition(chatOrderPresenter5.getSendMsgPosition()));
                                return;
                            }
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.im.mvp.model.entity.req.MsgInfo");
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.im.mvp.model.entity.req.MsgInfo");
                }
            }
        });
    }

    public final int getItemPosition(int i) {
        BaseQuickAdapter mAdapter = this.mAdapter;
        Intrinsics.checkNotNullExpressionValue(mAdapter, "mAdapter");
        return i + mAdapter.getHeaderLayoutCount();
    }

    @Override // com.seven.movie.p084im.mvp.model.p086db.listener.IChatOrderMsgListener
    public void removeMsgChat(int i) {
        BaseQuickAdapter mAdapter = this.mAdapter;
        Intrinsics.checkNotNullExpressionValue(mAdapter, "mAdapter");
        int size = mAdapter.getData().size();
        for (int i2 = 0; i2 < size; i2++) {
            BaseQuickAdapter mAdapter2 = this.mAdapter;
            Intrinsics.checkNotNullExpressionValue(mAdapter2, "mAdapter");
            Object obj = mAdapter2.getData().get(i2);
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.im.mvp.model.entity.req.MsgInfo");
            } else if (i == ((MsgInfo) obj).getMsgId()) {
                BaseQuickAdapter baseQuickAdapter = this.mAdapter;
                if (baseQuickAdapter != null) {
                    baseQuickAdapter.remove(i2);
                    return;
                }
                return;
            }
        }
    }

    @Override // com.seven.movie.p084im.mvp.model.p086db.listener.IChatOrderMsgListener
    public void finishOrderChat() {
        this.mAdapter.addData((BaseQuickAdapter) new MsgInfo(null, null, null, null, 0, 0, 0, 0L, 0, 0, null, 0, 0, 0, 0, false, 65535, null).addFinishMsg());
        ((ChatOrderContract.View) this.mRootView).showFinishOrderView();
    }

    public final void sendPicOrVideo() {
        this.iUploadManager.addImageOrVideo();
    }

    public final void uploadLogInfo() {
        this.iUploadManager.uploadLog(this.workCode);
    }

    private final void initListener() {
        this.iUploadManager.setListener(new WorkCodeInfoCallBack() { // from class: com.seven.movie.im.mvp.presenter.ChatOrderPresenter$initListener$1
            @Override // com.seven.movie.commonservice.p071im.service.WorkCodeInfoCallBack
            public void getImgInfo(@Nullable String str) {
                ChatOrderPresenter chatOrderPresenter = ChatOrderPresenter.this;
                if (str == null) {
                    str = "";
                }
                ChatOrderPresenter.replyMsg$default(chatOrderPresenter, str, 1, null, 4, null);
            }

            @Override // com.seven.movie.commonservice.p071im.service.WorkCodeInfoCallBack
            public void getVideoInfo(@Nullable String str, @Nullable String str2) {
                ChatOrderPresenter chatOrderPresenter = ChatOrderPresenter.this;
                if (str == null) {
                    str = "";
                }
                if (str2 == null) {
                    str2 = "";
                }
                chatOrderPresenter.replyMsg(str, 2, str2);
            }

            @Override // com.seven.movie.commonservice.p071im.service.WorkCodeInfoCallBack
            public void getUploadLogName(@Nullable String str) {
                ChatOrderPresenter chatOrderPresenter = ChatOrderPresenter.this;
                ChatOrderPresenter.replyMsg$default(chatOrderPresenter, "我已经上传日志:" + str, 0, null, 4, null);
            }
        });
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void onDestroy() {
        super.onDestroy();
        this.mChatOrderMgr.clear();
    }

    @Subscriber(tag = EventBusHub.WORK_ORDER_CLOSE)
    public final void workOrderClose(boolean z) {
        finishOrderChat();
    }

    @Nullable
    public List<MsgInfo> convertPageData(@Nullable List<MsgInfo> list) {
        if (list != null && list.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(list, new Comparator<T>() { // from class: com.seven.movie.im.mvp.presenter.ChatOrderPresenter$convertPageData$$inlined$sortBy$1
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int compareValues;
                    MsgInfo msgInfo = (MsgInfo) t;
                    Integer num = null;
                    Integer valueOf = msgInfo != null ? Integer.valueOf(msgInfo.getMsgId()) : null;
                    MsgInfo msgInfo2 = (MsgInfo) t2;
                    if (msgInfo2 != null) {
                        num = Integer.valueOf(msgInfo2.getMsgId());
                    }
                    compareValues = ComparisonsKt__ComparisonsKt.compareValues(valueOf, num);
                    return compareValues;
                }
            });
        }
        return list;
    }

    @Override // com.seven.movie.p084im.mvp.model.p086db.listener.IChatOrderMsgListener
    public void removeMsgChat(@Nullable List<Integer> list) {
        if (list != null) {
            for (Number number : list) {
                removeMsgChat(number.intValue());
            }
        }
    }
}
