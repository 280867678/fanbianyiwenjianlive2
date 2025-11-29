package com.seven.movie.im.mvp.presenter;

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonservice.ad.service.PlayerBizService;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.im.bean.ChatInfo;
import com.seven.movie.commonservice.im.service.ImageSelectCallBack;
import com.seven.movie.im.R;
import com.seven.movie.im.app.service.IMChatService;
import com.seven.movie.im.app.service.IUploadManager;
import com.seven.movie.im.mvp.contract.ChatContract;
import com.seven.movie.im.mvp.model.db.listener.IChatMsgListener;
import com.seven.movie.im.mvp.model.db.mrg.ChatMgr;
import com.seven.movie.im.mvp.model.db.service.IMService;
import com.seven.movie.im.mvp.model.entity.EnterChatResult;
import com.seven.movie.im.mvp.model.entity.req.MsgInfo;
import com.seven.movie.im.mvp.ui.adapter.ChatAdapter;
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
import org.bouncycastle.cms.CMSAttributeTableGenerator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 d2\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00012\u00020\u0006:\u0001dB\u0017\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\b\u0010C\u001a\u00020DH\u0002J\u000e\u0010E\u001a\u00020D2\u0006\u0010E\u001a\u00020$J \u0010F\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010G\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0014J \u0010H\u001a\u00020D2\u0006\u0010I\u001a\u00020\u00142\u000e\u0010J\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0016J\u000e\u0010K\u001a\b\u0012\u0002\b\u0003\u0018\u00010LH\u0014J\u0006\u0010M\u001a\u00020$J\b\u0010N\u001a\u00020DH\u0016J\u0012\u0010O\u001a\u00020D2\b\u0010P\u001a\u0004\u0018\u00010QH\u0014J\u0010\u0010R\u001a\u00020D2\u0006\u0010S\u001a\u00020$H\u0016J\u0010\u0010T\u001a\u00020D2\u0006\u0010U\u001a\u00020\u0014H\u0016J \u0010V\u001a\u00020D2\u0006\u0010I\u001a\u00020\u00142\u000e\u0010J\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0016J \u0010W\u001a\u00020D2\u0006\u0010I\u001a\u00020\u00142\u000e\u0010J\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0016J\b\u0010X\u001a\u00020DH\u0016J\u0012\u0010Y\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010ZH\u0014J\u0010\u0010[\u001a\u00020D2\u0006\u0010\\\u001a\u00020\u0014H\u0016J \u0010]\u001a\u00020D2\u0006\u0010^\u001a\u00020\u000b2\u0006\u0010_\u001a\u00020\u00142\b\b\u0002\u0010`\u001a\u00020\u000bJ\u001a\u0010a\u001a\u00020D2\u0006\u0010I\u001a\u00020\u00142\b\u0010b\u001a\u0004\u0018\u00010\u0005H\u0016J\u0006\u0010c\u001a\u00020DR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\u001a\u0010\u001c\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u000fR\u0011\u0010\u001f\u001a\u00020 ¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u001e\u0010#\u001a\u0004\u0018\u00010$X\u0086\u000e¢\u0006\u0010\n\u0002\u0010(\u001a\u0004\b#\u0010%\"\u0004\b&\u0010'R\u001a\u0010)\u001a\u00020$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u0010-\u001a\u0004\u0018\u00010.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u0010\u00103\u001a\u0004\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u00105\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b7\u00108R\u001b\u0010;\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010:\u001a\u0004\b=\u0010>R\u001a\u0010@\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0016\"\u0004\bB\u0010\u0018¨\u0006e"}, d2 = {"Lcom/seven/movie/im/mvp/presenter/ChatPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/im/mvp/contract/ChatContract$Model;", "Lcom/seven/movie/im/mvp/contract/ChatContract$View;", "", "Lcom/seven/movie/im/mvp/model/entity/req/MsgInfo;", "Lcom/seven/movie/im/mvp/model/db/listener/IChatMsgListener;", "model", "rootView", "(Lcom/seven/movie/im/mvp/contract/ChatContract$Model;Lcom/seven/movie/im/mvp/contract/ChatContract$View;)V", "chatId", "", "getChatId", "()Ljava/lang/String;", "setChatId", "(Ljava/lang/String;)V", "chatToNickname", "getChatToNickname", "setChatToNickname", "chatUid", "", "getChatUid", "()I", "setChatUid", "(I)V", "clickResetPosition", "getClickResetPosition", "setClickResetPosition", "fromAvatar", "getFromAvatar", "setFromAvatar", "iUploadManager", "Lcom/seven/movie/im/app/service/IUploadManager;", "getIUploadManager", "()Lcom/seven/movie/im/app/service/IUploadManager;", "isBlackout", "", "()Ljava/lang/Boolean;", "setBlackout", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "isLf", "()Z", "setLf", "(Z)V", "mChatMgr", "Lcom/seven/movie/im/mvp/model/db/mrg/ChatMgr;", "getMChatMgr", "()Lcom/seven/movie/im/mvp/model/db/mrg/ChatMgr;", "setMChatMgr", "(Lcom/seven/movie/im/mvp/model/db/mrg/ChatMgr;)V", "mIMModelServiceImpl", "Lcom/seven/movie/im/app/service/IMChatService;", "mPlayerBizService", "Lcom/seven/movie/commonservice/ad/service/PlayerBizService;", "getMPlayerBizService", "()Lcom/seven/movie/commonservice/ad/service/PlayerBizService;", "mPlayerBizService$delegate", "Lkotlin/Lazy;", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getMPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mPopupWindowService$delegate", "sendMsgPosition", "getSendMsgPosition", "setSendMsgPosition", "addItemClickListener", "", "blackout", "convertPageData", "l", "enterChat", "requestStatus", "msgInfos", "exePageRequest", "Lio/reactivex/Observable;", "getBlackout", "init", "initParameter", "dataBundle", "Landroid/content/Intent;", "isBlock", "block", "loadData", "requestDataType", "newMsgChat", "oldMsgChat", "onDestroy", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "removeMsgChat", "msgId", "replyMsg", "msg", CMSAttributeTableGenerator.CONTENT_TYPE, "vodThumbnailImgPath", "sendMsgChat", "msgInfo", "sendPicOrVideo", "Companion", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes13.dex */
public final class ChatPresenter extends HLWBasePagePresenter<ChatContract.Model, ChatContract.View, List<MsgInfo>> implements IChatMsgListener {
    @NotNull
    public static final String ARGS_CHAT_TO_NICKNAME = "args_chat_to_nickname";
    public static final Companion Companion = new Companion(null);
    private int chatUid;
    private int clickResetPosition;
    @NotNull
    private final IUploadManager iUploadManager;
    @Nullable
    private Boolean isBlackout;
    private boolean isLf;
    @Nullable
    private ChatMgr mChatMgr;
    private IMChatService mIMModelServiceImpl;
    private final Lazy mPlayerBizService$delegate;
    private final Lazy mPopupWindowService$delegate;
    private int sendMsgPosition;
    @NotNull
    private String chatId = "";
    @NotNull
    private String chatToNickname = "";
    @NotNull
    private String fromAvatar = "";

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

    public static final /* synthetic */ ChatContract.View access$getMRootView$p(ChatPresenter chatPresenter) {
        return (ChatContract.View) chatPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatPresenter(@Nullable ChatContract.Model model, @NotNull ChatContract.View rootView) {
        super(model, rootView);
        Lazy lazy;
        Lazy lazy2;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        Activity hActivity = ((ChatContract.View) mRootView).getHActivity();
        Intrinsics.checkNotNullExpressionValue(hActivity, "mRootView.hActivity");
        this.iUploadManager = new IUploadManager(hActivity);
        lazy = LazyKt__LazyJVMKt.lazy(ChatPresenter$mPopupWindowService$2.INSTANCE);
        this.mPopupWindowService$delegate = lazy;
        lazy2 = LazyKt__LazyJVMKt.lazy(ChatPresenter$mPlayerBizService$2.INSTANCE);
        this.mPlayerBizService$delegate = lazy2;
    }

    @NotNull
    public final String getChatId() {
        return this.chatId;
    }

    public final void setChatId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.chatId = str;
    }

    public final int getChatUid() {
        return this.chatUid;
    }

    public final void setChatUid(int i) {
        this.chatUid = i;
    }

    @NotNull
    public final String getChatToNickname() {
        return this.chatToNickname;
    }

    public final void setChatToNickname(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.chatToNickname = str;
    }

    @NotNull
    public final String getFromAvatar() {
        return this.fromAvatar;
    }

    public final void setFromAvatar(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fromAvatar = str;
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
    public final IUploadManager getIUploadManager() {
        return this.iUploadManager;
    }

    public final boolean isLf() {
        return this.isLf;
    }

    public final void setLf(boolean z) {
        this.isLf = z;
    }

    @Nullable
    public final ChatMgr getMChatMgr() {
        return this.mChatMgr;
    }

    public final void setMChatMgr(@Nullable ChatMgr chatMgr) {
        this.mChatMgr = chatMgr;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/seven/movie/im/mvp/presenter/ChatPresenter$Companion;", "", "()V", "ARGS_CHAT_TO_NICKNAME", "", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes12.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
        if (r4 != false) goto L_0x004b;
     */
    @Override // com.seven.movie.common.base.HLWBasePresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initParameter(@org.jetbrains.annotations.Nullable android.content.Intent r4) {
        /*
            r3 = this;
            super.initParameter(r4)
            r0 = 0
            if (r4 == 0) goto L_0x000d
            java.lang.String r1 = "is_loufeng"
            boolean r1 = r4.getBooleanExtra(r1, r0)
            goto L_0x000e
        L_0x000d:
            r1 = 0
        L_0x000e:
            r3.isLf = r1
            com.seven.movie.common.page.PageEngine r1 = r3.mPageEngine
            com.seven.movie.common.page.PageEngine$Builder r1 = r1.newBuilder()
            r2 = 20
            com.seven.movie.common.page.PageEngine$Builder r1 = r1.setPageSize(r2)
            r2 = 1
            com.seven.movie.common.page.PageEngine$Builder r1 = r1.setDefaultPage(r2)
            r1.builder()
            if (r4 == 0) goto L_0x002d
            java.lang.String r1 = "args_chat_session_from_uid"
            int r1 = r4.getIntExtra(r1, r0)
            goto L_0x002e
        L_0x002d:
            r1 = 0
        L_0x002e:
            r3.chatUid = r1
            if (r4 == 0) goto L_0x003b
            java.lang.String r1 = "args_chat_to_nickname"
            java.lang.String r4 = r4.getStringExtra(r1)
            if (r4 == 0) goto L_0x003b
            goto L_0x003d
        L_0x003b:
            java.lang.String r4 = ""
        L_0x003d:
            r3.chatToNickname = r4
            java.lang.String r4 = r3.chatToNickname
            if (r4 == 0) goto L_0x0051
            if (r4 == 0) goto L_0x004b
            boolean r4 = kotlin.text.StringsKt.isBlank(r4)
            if (r4 == 0) goto L_0x004c
        L_0x004b:
            r0 = 1
        L_0x004c:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
            goto L_0x0052
        L_0x0051:
            r4 = 0
        L_0x0052:
            boolean r4 = r4.booleanValue()
            if (r4 != 0) goto L_0x0061
            V extends com.jess.arms.mvp.IView r4 = r3.mRootView
            com.seven.movie.im.mvp.contract.ChatContract$View r4 = (com.seven.movie.im.mvp.contract.ChatContract.View) r4
            java.lang.String r0 = r3.chatToNickname
            r4.showChatNickname(r0)
        L_0x0061:
            boolean r4 = r3.isLf
            if (r4 == 0) goto L_0x0075
            com.seven.movie.im.mvp.model.db.mrg.ChatMgr r4 = new com.seven.movie.im.mvp.model.db.mrg.ChatMgr
            r0 = 2
            r4.<init>(r0)
            r3.mChatMgr = r4
            com.seven.movie.im.app.service.IMModelLfServiceImpl r4 = new com.seven.movie.im.app.service.IMModelLfServiceImpl
            r4.<init>()
            r3.mIMModelServiceImpl = r4
            goto L_0x0083
        L_0x0075:
            com.seven.movie.im.mvp.model.db.mrg.ChatMgr r4 = new com.seven.movie.im.mvp.model.db.mrg.ChatMgr
            r4.<init>(r2)
            r3.mChatMgr = r4
            com.seven.movie.im.app.service.IMModelServiceImpl r4 = new com.seven.movie.im.app.service.IMModelServiceImpl
            r4.<init>()
            r3.mIMModelServiceImpl = r4
        L_0x0083:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.im.mvp.presenter.ChatPresenter.initParameter(android.content.Intent):void");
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
        this.mAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.seven.movie.im.mvp.presenter.ChatPresenter$addItemClickListener$1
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
                if (id == R.id.iv_chat_me_msg_status) {
                    Intrinsics.checkNotNullExpressionValue(adapter, "adapter");
                    Object obj = adapter.getData().get(i);
                    if (obj != null) {
                        MsgInfo msgInfo = (MsgInfo) obj;
                        if (msgInfo.getMsgSendStatus() == 3) {
                            ChatPresenter.this.setClickResetPosition(i);
                            ChatMgr mChatMgr = ChatPresenter.this.getMChatMgr();
                            if (mChatMgr != null) {
                                mChatMgr.sendMsg(msgInfo);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.im.mvp.model.entity.req.MsgInfo");
                }
                int i2 = 0;
                if (id == R.id.rciv_chat_me_img) {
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
                            View findViewById = view.findViewById(R.id.rciv_chat_me_img);
                            Intrinsics.checkNotNullExpressionValue(findViewById, "view.findViewById(R.id.rciv_chat_me_img)");
                            final ImageView imageView = (ImageView) findViewById;
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(arrayList2.get(i2));
                            mPopupWindowService2 = ChatPresenter.this.getMPopupWindowService();
                            ChatContract.View mRootView = ChatPresenter.access$getMRootView$p(ChatPresenter.this);
                            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
                            mPopupWindowService2.largeImageViewerPopupView(mRootView.getHActivity(), imageView, i2, arrayList4, false, new ImageSelectCallBack() { // from class: com.seven.movie.im.mvp.presenter.ChatPresenter$addItemClickListener$1.2
                                @Override // com.seven.movie.commonservice.im.service.ImageSelectCallBack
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
                int i5 = R.id.rciv_chat_me_video;
                if (id == i5) {
                    View findViewById2 = view.findViewById(i5);
                    Intrinsics.checkNotNullExpressionValue(findViewById2, "view.findViewById(R.id.rciv_chat_me_video)");
                    ImageView imageView2 = (ImageView) findViewById2;
                    Intrinsics.checkNotNullExpressionValue(adapter, "adapter");
                    Object obj5 = adapter.getData().get(i);
                    if (obj5 != null) {
                        mPlayerBizService2 = ChatPresenter.this.getMPlayerBizService();
                        String vodPath = ((MsgInfo) obj5).getVodPath();
                        if (vodPath == null) {
                            vodPath = "";
                        }
                        mPlayerBizService2.showPlayerViewer(vodPath, imageView2);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.im.mvp.model.entity.req.MsgInfo");
                } else if (id == R.id.rciv_chat_from_img) {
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
                            View findViewById3 = view.findViewById(R.id.rciv_chat_from_img);
                            Intrinsics.checkNotNullExpressionValue(findViewById3, "view.findViewById(R.id.rciv_chat_from_img)");
                            final ImageView imageView3 = (ImageView) findViewById3;
                            ArrayList arrayList8 = new ArrayList();
                            arrayList8.add(arrayList6.get(i2));
                            mPopupWindowService = ChatPresenter.this.getMPopupWindowService();
                            ChatContract.View mRootView2 = ChatPresenter.access$getMRootView$p(ChatPresenter.this);
                            Intrinsics.checkNotNullExpressionValue(mRootView2, "mRootView");
                            mPopupWindowService.largeImageViewerPopupView(mRootView2.getHActivity(), imageView3, i2, arrayList8, false, new ImageSelectCallBack() { // from class: com.seven.movie.im.mvp.presenter.ChatPresenter$addItemClickListener$1.4
                                @Override // com.seven.movie.commonservice.im.service.ImageSelectCallBack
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
                    int i8 = R.id.rciv_chat_from_video;
                    if (id == i8) {
                        View findViewById4 = view.findViewById(i8);
                        Intrinsics.checkNotNullExpressionValue(findViewById4, "view.findViewById(R.id.rciv_chat_from_video)");
                        ImageView imageView4 = (ImageView) findViewById4;
                        Intrinsics.checkNotNullExpressionValue(adapter, "adapter");
                        Object obj9 = adapter.getData().get(i);
                        if (obj9 != null) {
                            mPlayerBizService = ChatPresenter.this.getMPlayerBizService();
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
        ChatMgr chatMgr;
        this.requestDataType = i;
        ChatInfo chatInfo = new ChatInfo(null, null, null, null, 0L, 0, null, 0, 0, 511, null);
        chatInfo.setOtherUid(this.chatUid);
        if (i == 1) {
            ChatMgr chatMgr2 = this.mChatMgr;
            if (chatMgr2 != null) {
                chatMgr2.initChat(chatInfo, this);
            }
            ChatMgr chatMgr3 = this.mChatMgr;
            if (chatMgr3 != null) {
                chatMgr3.enterChat();
            }
            IMService.INSTANCE.startChatWithAnyone(chatInfo);
        } else if (i == 2 && (chatMgr = this.mChatMgr) != null) {
            chatMgr.chatOldMsg();
        }
    }

    public static /* synthetic */ void replyMsg$default(ChatPresenter chatPresenter, String str, int i, String str2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = "";
        }
        chatPresenter.replyMsg(str, i, str2);
    }

    public final void replyMsg(@NotNull String msg, int i, @NotNull String vodThumbnailImgPath) {
        String str;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(vodThumbnailImgPath, "vodThumbnailImgPath");
        MsgInfo msgInfo = new MsgInfo(null, null, null, null, 0, 0, 0, 0L, 0, 0, null, 0, 0, 0, 0, false, 65535, null);
        msgInfo.setChatId(this.chatId);
        msgInfo.setToUid(this.chatUid);
        msgInfo.setDataType(i);
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        msgInfo.setFromUid(sessionManager.getUserId());
        SessionManager sessionManager2 = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager2, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = sessionManager2.getSessionUser();
        if (sessionUser == null || (str = sessionUser.getAvatarPath()) == null) {
            str = "";
        }
        msgInfo.setAvatarUrl(str);
        msgInfo.setMsgSendStatus(0);
        msgInfo.setSendTime(System.currentTimeMillis());
        if (i == 0) {
            msgInfo.setContent(msg);
        } else if (i == 1) {
            msgInfo.setImgPath(msg);
        } else if (i == 2) {
            msgInfo.setVodPath(msg);
            msgInfo.setImgPath(vodThumbnailImgPath);
        } else if (i != 3) {
            msgInfo.setContent(msg);
        } else {
            msgInfo.setContent(msg);
        }
        ChatMgr chatMgr = this.mChatMgr;
        if (chatMgr != null) {
            chatMgr.sendMsg(msgInfo);
        }
    }

    @Override // com.seven.movie.im.mvp.model.db.listener.IChatMsgListener
    public void enterChat(int i, @Nullable List<MsgInfo> list) {
        String str;
        String str2;
        String str3;
        EnterChatResult enterChatResult;
        EnterChatResult enterChatResult2;
        EnterChatResult enterChatResult3;
        EnterChatResult enterChatResult4;
        if (i == 1) {
            ChatContract.View view = (ChatContract.View) this.mRootView;
            if (view != null) {
                view.showLoadingView();
            }
        } else if (i == 2) {
            ChatContract.View view2 = (ChatContract.View) this.mRootView;
            if (view2 != null) {
                view2.showErrorView();
            }
        } else if (i == 3) {
            handlerResponse(this.requestDataType, list);
            ChatContract.View view3 = (ChatContract.View) this.mRootView;
            if (view3 != null) {
                view3.hiddenLoading();
            }
            BasePageReq basePageReq = this.mPageEngine.getmPage();
            Intrinsics.checkNotNullExpressionValue(basePageReq, "mPageEngine.getmPage()");
            basePageReq.setPageSize(30);
            this.mStatusViewUse.showNoNextPage(6);
            if (!(list == null || list.isEmpty())) {
                BaseQuickAdapter mAdapter = this.mAdapter;
                Intrinsics.checkNotNullExpressionValue(mAdapter, "mAdapter");
                ((ChatContract.View) this.mRootView).showMsgListPosition(mAdapter.getData().size() - 1);
            }
            ChatMgr chatMgr = this.mChatMgr;
            String systemTip = (chatMgr == null || (enterChatResult4 = chatMgr.getEnterChatResult()) == null) ? null : enterChatResult4.getSystemTip();
            if (systemTip != null) {
                ((ChatContract.View) this.mRootView).showNotice(systemTip);
            }
            ChatMgr chatMgr2 = this.mChatMgr;
            if (chatMgr2 == null || (enterChatResult3 = chatMgr2.getEnterChatResult()) == null || (str = enterChatResult3.getAvatarUrl()) == null) {
                str = "";
            }
            this.fromAvatar = str;
            ChatMgr chatMgr3 = this.mChatMgr;
            if (chatMgr3 == null || (enterChatResult2 = chatMgr3.getEnterChatResult()) == null || (str2 = enterChatResult2.getNickName()) == null) {
                str2 = "";
            }
            this.chatToNickname = str2;
            ((ChatContract.View) this.mRootView).showChatNickname(this.chatToNickname);
            ChatMgr chatMgr4 = this.mChatMgr;
            if (chatMgr4 == null || (enterChatResult = chatMgr4.getEnterChatResult()) == null || (str3 = enterChatResult.getChatId()) == null) {
                str3 = "";
            }
            this.chatId = str3;
        }
    }

    @Override // com.seven.movie.im.mvp.model.db.listener.IChatMsgListener
    public void isBlock(boolean z) {
        ((ChatContract.View) this.mRootView).setEndView(z);
    }

    @Override // com.seven.movie.im.mvp.model.db.listener.IChatMsgListener
    public void oldMsgChat(int i, @Nullable List<MsgInfo> list) {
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
                CollectionsKt__MutableCollectionsJVMKt.sortWith(list, new Comparator<T>() { // from class: com.seven.movie.im.mvp.presenter.ChatPresenter$oldMsgChat$$inlined$sortBy$1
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
            addAdapterData(0, list);
        }
    }

    @Override // com.seven.movie.im.mvp.model.db.listener.IChatMsgListener
    public void newMsgChat(int i, @Nullable List<MsgInfo> list) {
        if (!(i == 1 || i == 2 || i != 3)) {
            if (!(list == null || list.isEmpty())) {
                addAdapterData(list);
                BaseQuickAdapter mAdapter = this.mAdapter;
                Intrinsics.checkNotNullExpressionValue(mAdapter, "mAdapter");
                ((ChatContract.View) this.mRootView).showMsgListPosition(mAdapter.getData().size() - 1);
                ((ChatContract.View) this.mRootView).hiddenLoading();
            }
        }
    }

    @Override // com.seven.movie.im.mvp.model.db.listener.IChatMsgListener
    public void sendMsgChat(final int i, @Nullable final MsgInfo msgInfo) {
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        ((ChatContract.View) mRootView).getHActivity().runOnUiThread(new Runnable() { // from class: com.seven.movie.im.mvp.presenter.ChatPresenter$sendMsgChat$1
            /* JADX WARN: Code restructure failed: missing block: B:42:0x0093, code lost:
                r4 = ((com.seven.movie.common.base.HLWBasePagePresenter) r5.this$0).mAdapter;
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void run() {
                /*
                    r5 = this;
                    int r0 = r2
                    r1 = 0
                    r2 = 1
                    r3 = 3
                    if (r0 == r2) goto L_0x0073
                    r2 = 2
                    if (r0 == r2) goto L_0x0059
                    if (r0 == r3) goto L_0x000e
                    goto L_0x00e7
                L_0x000e:
                    com.seven.movie.im.mvp.presenter.ChatPresenter r0 = com.seven.movie.im.mvp.presenter.ChatPresenter.this
                    com.chad.library.adapter.base.BaseQuickAdapter r0 = com.seven.movie.im.mvp.presenter.ChatPresenter.access$getMAdapter$p(r0)
                    if (r0 == 0) goto L_0x0026
                    java.util.List r0 = r0.getData()
                    if (r0 == 0) goto L_0x0026
                    com.seven.movie.im.mvp.presenter.ChatPresenter r1 = com.seven.movie.im.mvp.presenter.ChatPresenter.this
                    int r1 = r1.getSendMsgPosition()
                    java.lang.Object r1 = r0.get(r1)
                L_0x0026:
                    if (r1 == 0) goto L_0x0051
                    com.seven.movie.im.mvp.model.entity.req.MsgInfo r1 = (com.seven.movie.im.mvp.model.entity.req.MsgInfo) r1
                    com.seven.movie.im.mvp.model.entity.req.MsgInfo r0 = r3
                    if (r0 == 0) goto L_0x0033
                    int r0 = r0.getMsgId()
                    goto L_0x0034
                L_0x0033:
                    r0 = 0
                L_0x0034:
                    r1.setMsgId(r0)
                    com.seven.movie.im.mvp.model.entity.req.MsgInfo r0 = r3
                    if (r0 == 0) goto L_0x003e
                    r0.setMsgSendStatus(r2)
                L_0x003e:
                    com.seven.movie.im.mvp.presenter.ChatPresenter r0 = com.seven.movie.im.mvp.presenter.ChatPresenter.this
                    com.chad.library.adapter.base.BaseQuickAdapter r0 = com.seven.movie.im.mvp.presenter.ChatPresenter.access$getMAdapter$p(r0)
                    if (r0 == 0) goto L_0x00e7
                    com.seven.movie.im.mvp.presenter.ChatPresenter r1 = com.seven.movie.im.mvp.presenter.ChatPresenter.this
                    int r1 = r1.getSendMsgPosition()
                    r0.notifyItemChanged(r1)
                    goto L_0x00e7
                L_0x0051:
                    java.lang.NullPointerException r0 = new java.lang.NullPointerException
                    java.lang.String r1 = "null cannot be cast to non-null type com.seven.movie.im.mvp.model.entity.req.MsgInfo"
                    r0.<init>(r1)
                    throw r0
                L_0x0059:
                    com.seven.movie.im.mvp.model.entity.req.MsgInfo r0 = r3
                    if (r0 == 0) goto L_0x0060
                    r0.setMsgSendStatus(r3)
                L_0x0060:
                    com.seven.movie.im.mvp.presenter.ChatPresenter r0 = com.seven.movie.im.mvp.presenter.ChatPresenter.this
                    com.chad.library.adapter.base.BaseQuickAdapter r0 = com.seven.movie.im.mvp.presenter.ChatPresenter.access$getMAdapter$p(r0)
                    if (r0 == 0) goto L_0x00e7
                    com.seven.movie.im.mvp.presenter.ChatPresenter r1 = com.seven.movie.im.mvp.presenter.ChatPresenter.this
                    int r1 = r1.getSendMsgPosition()
                    r0.notifyItemChanged(r1)
                    goto L_0x00e7
                L_0x0073:
                    com.seven.movie.im.mvp.model.entity.req.MsgInfo r0 = r3
                    if (r0 == 0) goto L_0x007f
                    int r0 = r0.getMsgSendStatus()
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                L_0x007f:
                    com.seven.movie.im.mvp.model.entity.req.MsgInfo r0 = r3
                    if (r0 == 0) goto L_0x0086
                    r0.setMsgSendStatus(r2)
                L_0x0086:
                    if (r1 != 0) goto L_0x0089
                    goto L_0x008f
                L_0x0089:
                    int r0 = r1.intValue()
                    if (r0 == r3) goto L_0x009e
                L_0x008f:
                    com.seven.movie.im.mvp.model.entity.req.MsgInfo r0 = r3
                    if (r0 == 0) goto L_0x009e
                    com.seven.movie.im.mvp.presenter.ChatPresenter r4 = com.seven.movie.im.mvp.presenter.ChatPresenter.this
                    com.chad.library.adapter.base.BaseQuickAdapter r4 = com.seven.movie.im.mvp.presenter.ChatPresenter.access$getMAdapter$p(r4)
                    if (r4 == 0) goto L_0x009e
                    r4.addData(r0)
                L_0x009e:
                    com.seven.movie.im.mvp.presenter.ChatPresenter r0 = com.seven.movie.im.mvp.presenter.ChatPresenter.this
                    if (r1 != 0) goto L_0x00a3
                    goto L_0x00b0
                L_0x00a3:
                    int r1 = r1.intValue()
                    if (r1 != r3) goto L_0x00b0
                    com.seven.movie.im.mvp.presenter.ChatPresenter r1 = com.seven.movie.im.mvp.presenter.ChatPresenter.this
                    int r1 = r1.getClickResetPosition()
                    goto L_0x00c4
                L_0x00b0:
                    com.seven.movie.im.mvp.presenter.ChatPresenter r1 = com.seven.movie.im.mvp.presenter.ChatPresenter.this
                    com.chad.library.adapter.base.BaseQuickAdapter r1 = com.seven.movie.im.mvp.presenter.ChatPresenter.access$getMAdapter$p(r1)
                    java.lang.String r3 = "mAdapter"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
                    java.util.List r1 = r1.getData()
                    int r1 = r1.size()
                    int r1 = r1 - r2
                L_0x00c4:
                    r0.setSendMsgPosition(r1)
                    com.seven.movie.im.mvp.presenter.ChatPresenter r0 = com.seven.movie.im.mvp.presenter.ChatPresenter.this
                    com.seven.movie.im.mvp.contract.ChatContract$View r0 = com.seven.movie.im.mvp.presenter.ChatPresenter.access$getMRootView$p(r0)
                    com.seven.movie.im.mvp.presenter.ChatPresenter r1 = com.seven.movie.im.mvp.presenter.ChatPresenter.this
                    int r1 = r1.getSendMsgPosition()
                    r0.showMsgListPosition(r1)
                    com.seven.movie.im.mvp.presenter.ChatPresenter r0 = com.seven.movie.im.mvp.presenter.ChatPresenter.this
                    com.chad.library.adapter.base.BaseQuickAdapter r0 = com.seven.movie.im.mvp.presenter.ChatPresenter.access$getMAdapter$p(r0)
                    if (r0 == 0) goto L_0x00e7
                    com.seven.movie.im.mvp.presenter.ChatPresenter r1 = com.seven.movie.im.mvp.presenter.ChatPresenter.this
                    int r1 = r1.getSendMsgPosition()
                    r0.notifyItemChanged(r1)
                L_0x00e7:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.im.mvp.presenter.ChatPresenter$sendMsgChat$1.run():void");
            }
        });
    }

    public final void sendPicOrVideo() {
        this.iUploadManager.addImageOrCamera();
    }

    @Override // com.seven.movie.im.mvp.model.db.listener.IChatMsgListener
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

    public final boolean getBlackout() {
        EnterChatResult enterChatResult;
        if (this.isBlackout == null) {
            ChatMgr chatMgr = this.mChatMgr;
            this.isBlackout = (chatMgr == null || (enterChatResult = chatMgr.getEnterChatResult()) == null) ? null : Boolean.valueOf(enterChatResult.getBlock());
        }
        Boolean bool = this.isBlackout;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void blackout(boolean z) {
        IMChatService iMChatService = this.mIMModelServiceImpl;
        if (iMChatService != null) {
            iMChatService.blockUser(this.chatUid, z, new NetModelCallback<Object>() { // from class: com.seven.movie.im.mvp.presenter.ChatPresenter$blackout$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onSuccess(@Nullable Object obj) {
                    EnterChatResult enterChatResult;
                    ChatPresenter chatPresenter = ChatPresenter.this;
                    Boolean isBlackout = chatPresenter.isBlackout();
                    Intrinsics.checkNotNull(isBlackout);
                    chatPresenter.setBlackout(Boolean.valueOf(!isBlackout.booleanValue()));
                    ChatMgr mChatMgr = ChatPresenter.this.getMChatMgr();
                    if (mChatMgr != null && (enterChatResult = mChatMgr.getEnterChatResult()) != null) {
                        Boolean isBlackout2 = ChatPresenter.this.isBlackout();
                        Intrinsics.checkNotNull(isBlackout2);
                        enterChatResult.setBlock(isBlackout2.booleanValue());
                    }
                }
            });
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void onDestroy() {
        super.onDestroy();
        ChatMgr chatMgr = this.mChatMgr;
        if (chatMgr != null) {
            chatMgr.clear();
        }
    }

    @Nullable
    public List<MsgInfo> convertPageData(@Nullable List<MsgInfo> list) {
        if (list != null && list.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(list, new Comparator<T>() { // from class: com.seven.movie.im.mvp.presenter.ChatPresenter$convertPageData$$inlined$sortBy$1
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
}
