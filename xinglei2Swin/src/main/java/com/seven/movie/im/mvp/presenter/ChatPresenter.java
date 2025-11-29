package com.seven.movie.im.mvp.presenter;

import android.content.Intent;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.mvp.IView;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonsdk.core.RouterHub.ChatComponent;
import com.seven.movie.commonservice.ad.service.PlayerBizService;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.im.bean.ChatInfo;
import com.seven.movie.im.app.service.IMChatService;
import com.seven.movie.im.app.service.IMModelLfServiceImpl;
import com.seven.movie.im.app.service.IMModelServiceImpl;
import com.seven.movie.im.app.service.IUploadManager;
import com.seven.movie.im.mvp.contract.ChatContract$Model;
import com.seven.movie.im.mvp.contract.ChatContract$View;
import com.seven.movie.im.mvp.model.db.listener.IChatMsgListener;
import com.seven.movie.im.mvp.model.db.mrg.ChatMgr;
import com.seven.movie.im.mvp.model.db.service.IMService;
import com.seven.movie.im.mvp.model.entity.EnterChatResult;
import com.seven.movie.im.mvp.model.entity.req.MsgInfo;
import com.seven.movie.im.mvp.ui.adapter.ChatAdapter;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 d2\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00012\u00020\u0006:\u0001dB\u0017\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\b\u0010C\u001a\u00020DH\u0002J\u000e\u0010E\u001a\u00020D2\u0006\u0010E\u001a\u00020$J \u0010F\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010G\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0014J \u0010H\u001a\u00020D2\u0006\u0010I\u001a\u00020\u00142\u000e\u0010J\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0016J\u000e\u0010K\u001a\b\u0012\u0002\b\u0003\u0018\u00010LH\u0014J\u0006\u0010M\u001a\u00020$J\b\u0010N\u001a\u00020DH\u0016J\u0012\u0010O\u001a\u00020D2\b\u0010P\u001a\u0004\u0018\u00010QH\u0014J\u0010\u0010R\u001a\u00020D2\u0006\u0010S\u001a\u00020$H\u0016J\u0010\u0010T\u001a\u00020D2\u0006\u0010U\u001a\u00020\u0014H\u0016J \u0010V\u001a\u00020D2\u0006\u0010I\u001a\u00020\u00142\u000e\u0010J\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0016J \u0010W\u001a\u00020D2\u0006\u0010I\u001a\u00020\u00142\u000e\u0010J\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0016J\b\u0010X\u001a\u00020DH\u0016J\u0012\u0010Y\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010ZH\u0014J\u0010\u0010[\u001a\u00020D2\u0006\u0010\\\u001a\u00020\u0014H\u0016J \u0010]\u001a\u00020D2\u0006\u0010^\u001a\u00020\u000b2\u0006\u0010_\u001a\u00020\u00142\b\b\u0002\u0010`\u001a\u00020\u000bJ\u001a\u0010a\u001a\u00020D2\u0006\u0010I\u001a\u00020\u00142\b\u0010b\u001a\u0004\u0018\u00010\u0005H\u0016J\u0006\u0010c\u001a\u00020DR\u001a\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\u001a\u0010\u001c\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u000fR\u0011\u0010\u001f\u001a\u00020 ¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u001e\u0010#\u001a\u0004\u0018\u00010$X\u000e¢\u0006\u0010\n\u0002\u0010(\u001a\u0004\b#\u0010%\"\u0004\b&\u0010'R\u001a\u0010)\u001a\u00020$X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u0010-\u001a\u0004\u0018\u00010.X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u0010\u00103\u001a\u0004\u0018\u000104X\u000e¢\u0006\u0002\n\u0000R\u001b\u00105\u001a\u0002068BX\u0002¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b7\u00108R\u001b\u0010;\u001a\u00020<8BX\u0002¢\u0006\f\n\u0004\b?\u0010:\u001a\u0004\b=\u0010>R\u001a\u0010@\u001a\u00020\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0016\"\u0004\bB\u0010\u0018¨\u0006e"}, d2 = {"Lcom/seven/movie/im/mvp/presenter/ChatPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/im/mvp/contract/ChatContract$Model;", "Lcom/seven/movie/im/mvp/contract/ChatContract$View;", "", "Lcom/seven/movie/im/mvp/model/entity/req/MsgInfo;", "Lcom/seven/movie/im/mvp/model/db/listener/IChatMsgListener;", "model", "rootView", "(Lcom/seven/movie/im/mvp/contract/ChatContract$Model;Lcom/seven/movie/im/mvp/contract/ChatContract$View;)V", "chatId", "", "getChatId", "()Ljava/lang/String;", "setChatId", "(Ljava/lang/String;)V", "chatToNickname", "getChatToNickname", "setChatToNickname", "chatUid", "", "getChatUid", "()I", "setChatUid", "(I)V", "clickResetPosition", "getClickResetPosition", "setClickResetPosition", "fromAvatar", "getFromAvatar", "setFromAvatar", "iUploadManager", "Lcom/seven/movie/im/app/service/IUploadManager;", "getIUploadManager", "()Lcom/seven/movie/im/app/service/IUploadManager;", "isBlackout", "", "()Ljava/lang/Boolean;", "setBlackout", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "isLf", "()Z", "setLf", "(Z)V", "mChatMgr", "Lcom/seven/movie/im/mvp/model/db/mrg/ChatMgr;", "getMChatMgr", "()Lcom/seven/movie/im/mvp/model/db/mrg/ChatMgr;", "setMChatMgr", "(Lcom/seven/movie/im/mvp/model/db/mrg/ChatMgr;)V", "mIMModelServiceImpl", "Lcom/seven/movie/im/app/service/IMChatService;", "mPlayerBizService", "Lcom/seven/movie/commonservice/ad/service/PlayerBizService;", "getMPlayerBizService", "()Lcom/seven/movie/commonservice/ad/service/PlayerBizService;", "mPlayerBizService$delegate", "Lkotlin/Lazy;", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getMPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mPopupWindowService$delegate", "sendMsgPosition", "getSendMsgPosition", "setSendMsgPosition", "addItemClickListener", "", "blackout", "convertPageData", "l", "enterChat", "requestStatus", "msgInfos", "exePageRequest", "Lio/reactivex/Observable;", "getBlackout", "init", "initParameter", "dataBundle", "Landroid/content/Intent;", "isBlock", "block", "loadData", "requestDataType", "newMsgChat", "oldMsgChat", "onDestroy", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "removeMsgChat", "msgId", "replyMsg", "msg", "contentType", "vodThumbnailImgPath", "sendMsgChat", "msgInfo", "sendPicOrVideo", "Companion", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ChatPresenter extends HLWBasePagePresenter<ChatContract$Model, ChatContract$View, List<MsgInfo>> implements IChatMsgListener {
    @NotNull
    public static final String ARGS_CHAT_TO_NICKNAME = "args_chat_to_nickname";
    public static final ChatPresenter$Companion Companion = new ChatPresenter$Companion(null);
    @NotNull
    private String chatId;
    @NotNull
    private String chatToNickname;
    private int chatUid;
    private int clickResetPosition;
    @NotNull
    private String fromAvatar;
    @NotNull
    private final IUploadManager iUploadManager;
    @Nullable
    private Boolean isBlackout;
    private boolean isLf;
    @Nullable
    private ChatMgr mChatMgr;
    private IMChatService mIMModelServiceImpl;
    private final Lazy mPlayerBizService$delegate = LazyKt.lazy(ChatPresenter$mPlayerBizService$2.INSTANCE);
    private final Lazy mPopupWindowService$delegate = LazyKt.lazy(ChatPresenter$mPopupWindowService$2.INSTANCE);
    private int sendMsgPosition;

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

    public ChatPresenter(@Nullable ChatContract$Model chatContract$Model, @NotNull ChatContract$View chatContract$View) {
        Intrinsics.checkNotNullParameter(chatContract$View, "rootView");
        super(chatContract$Model, chatContract$View);
        chatContract$Model = "";
        this.chatId = chatContract$Model;
        this.chatToNickname = chatContract$Model;
        this.fromAvatar = chatContract$Model;
        chatContract$View = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(chatContract$View, "mRootView");
        chatContract$View = chatContract$View.getHActivity();
        Intrinsics.checkNotNullExpressionValue(chatContract$View, "mRootView.hActivity");
        this.iUploadManager = new IUploadManager(chatContract$View);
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

    protected void initParameter(@Nullable Intent intent) {
        super.initParameter(intent);
        boolean z = false;
        this.isLf = intent != null ? intent.getBooleanExtra(ApiConstant.IS_LOUFENG, false) : false;
        this.mPageEngine.newBuilder().setPageSize(20).setDefaultPage(1).builder();
        this.chatUid = intent != null ? intent.getIntExtra(ChatComponent.ARGS_CHAT_SESSION_FROM_UID, 0) : 0;
        if (intent != null) {
            intent = intent.getStringExtra(ARGS_CHAT_TO_NICKNAME);
            if (intent != null) {
                this.chatToNickname = intent;
                intent = this.chatToNickname;
                if (intent == null) {
                    if (intent == null || StringsKt.isBlank(intent) != null) {
                        z = true;
                    }
                    intent = Boolean.valueOf(z);
                } else {
                    intent = null;
                }
                if (intent.booleanValue() == null) {
                    ((ChatContract$View) this.mRootView).showChatNickname(this.chatToNickname);
                }
                if (this.isLf == null) {
                    this.mChatMgr = new ChatMgr(2);
                    this.mIMModelServiceImpl = new IMModelLfServiceImpl();
                }
                this.mChatMgr = new ChatMgr(1);
                this.mIMModelServiceImpl = new IMModelServiceImpl();
                return;
            }
        }
        intent = "";
        this.chatToNickname = intent;
        intent = this.chatToNickname;
        if (intent == null) {
            intent = null;
        } else {
            z = true;
            intent = Boolean.valueOf(z);
        }
        if (intent.booleanValue() == null) {
            ((ChatContract$View) this.mRootView).showChatNickname(this.chatToNickname);
        }
        if (this.isLf == null) {
            this.mChatMgr = new ChatMgr(1);
            this.mIMModelServiceImpl = new IMModelServiceImpl();
            return;
        }
        this.mChatMgr = new ChatMgr(2);
        this.mIMModelServiceImpl = new IMModelLfServiceImpl();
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
        this.mAdapter.setOnItemChildClickListener(new ChatPresenter$addItemClickListener$1(this));
    }

    public void loadData(int i) {
        this.requestDataType = i;
        ChatInfo chatInfo = new ChatInfo(null, null, null, null, 0, 0, null, 0, 0, 511, null);
        chatInfo.setOtherUid(this.chatUid);
        if (i == 1) {
            i = this.mChatMgr;
            if (i != 0) {
                i.initChat(chatInfo, this);
            }
            i = this.mChatMgr;
            if (i != 0) {
                i.enterChat();
            }
            IMService.INSTANCE.startChatWithAnyone(chatInfo);
        } else if (i == 2) {
            i = this.mChatMgr;
            if (i != 0) {
                i.chatOldMsg();
            }
        }
    }

    public static /* synthetic */ void replyMsg$default(ChatPresenter chatPresenter, String str, int i, String str2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = "";
        }
        chatPresenter.replyMsg(str, i, str2);
    }

    public final void replyMsg(@NotNull String str, int i, @NotNull String str2) {
        String avatarPath;
        ChatMgr chatMgr;
        String str3 = str;
        int i2 = i;
        String str4 = str2;
        Intrinsics.checkNotNullParameter(str3, "msg");
        Intrinsics.checkNotNullParameter(str4, "vodThumbnailImgPath");
        MsgInfo msgInfo = new MsgInfo(null, null, null, null, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, 0, false, 65535, null);
        msgInfo.setChatId(this.chatId);
        msgInfo.setToUid(this.chatUid);
        msgInfo.setDataType(i2);
        ISessionUser iSessionUser = SessionManager.getDefault();
        String str5 = "MMKVSessionManager.getDefault()";
        Intrinsics.checkNotNullExpressionValue(iSessionUser, str5);
        msgInfo.setFromUid(iSessionUser.getUserId());
        iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, str5);
        SessionUser sessionUser = iSessionUser.getSessionUser();
        if (sessionUser != null) {
            avatarPath = sessionUser.getAvatarPath();
            if (avatarPath != null) {
                msgInfo.setAvatarUrl(avatarPath);
                msgInfo.setMsgSendStatus(0);
                msgInfo.setSendTime(System.currentTimeMillis());
                if (i2 != 0) {
                    msgInfo.setContent(str3);
                } else if (i2 != 1) {
                    msgInfo.setImgPath(str3);
                } else if (i2 != 2) {
                    msgInfo.setVodPath(str3);
                    msgInfo.setImgPath(str4);
                } else if (i2 == 3) {
                    msgInfo.setContent(str3);
                } else {
                    msgInfo.setContent(str3);
                }
                chatMgr = r0.mChatMgr;
                if (chatMgr != null) {
                    chatMgr.sendMsg(msgInfo);
                }
            }
        }
        avatarPath = "";
        msgInfo.setAvatarUrl(avatarPath);
        msgInfo.setMsgSendStatus(0);
        msgInfo.setSendTime(System.currentTimeMillis());
        if (i2 != 0) {
            msgInfo.setContent(str3);
        } else if (i2 != 1) {
            msgInfo.setImgPath(str3);
        } else if (i2 != 2) {
            msgInfo.setVodPath(str3);
            msgInfo.setImgPath(str4);
        } else if (i2 == 3) {
            msgInfo.setContent(str3);
        } else {
            msgInfo.setContent(str3);
        }
        chatMgr = r0.mChatMgr;
        if (chatMgr != null) {
            chatMgr.sendMsg(msgInfo);
        }
    }

    public void enterChat(int i, @Nullable List<MsgInfo> list) {
        ChatContract$View chatContract$View;
        if (i == 1) {
            chatContract$View = (ChatContract$View) this.mRootView;
            if (chatContract$View != null) {
                chatContract$View.showLoadingView();
            }
        } else if (i == 2) {
            chatContract$View = (ChatContract$View) this.mRootView;
            if (chatContract$View != null) {
                chatContract$View.showErrorView();
            }
        } else if (i == 3) {
            handlerResponse(this.requestDataType, list);
            chatContract$View = (ChatContract$View) this.mRootView;
            if (chatContract$View != null) {
                chatContract$View.hiddenLoading();
            }
            i = this.mPageEngine.getmPage();
            Intrinsics.checkNotNullExpressionValue(i, "mPageEngine.getmPage()");
            i.setPageSize(30);
            this.mStatusViewUse.showNoNextPage(6);
            if (list != null) {
                if (list.isEmpty() == 0) {
                    i = 0;
                    if (i == 0) {
                        chatContract$View = (ChatContract$View) this.mRootView;
                        list = this.mAdapter;
                        Intrinsics.checkNotNullExpressionValue(list, "mAdapter");
                        chatContract$View.showMsgListPosition(list.getData().size() - 1);
                    }
                    i = this.mChatMgr;
                    if (i != 0) {
                        i = i.getEnterChatResult();
                        if (i != 0) {
                            i = i.getSystemTip();
                            if (i != 0) {
                                ((ChatContract$View) this.mRootView).showNotice(i);
                            }
                            i = this.mChatMgr;
                            list = "";
                            if (i != 0) {
                                i = i.getEnterChatResult();
                                if (i != 0) {
                                    i = i.getAvatarUrl();
                                    if (i != 0) {
                                        this.fromAvatar = i;
                                        i = this.mChatMgr;
                                        if (i != 0) {
                                            i = i.getEnterChatResult();
                                            if (i != 0) {
                                                i = i.getNickName();
                                                if (i != 0) {
                                                    this.chatToNickname = i;
                                                    ((ChatContract$View) this.mRootView).showChatNickname(this.chatToNickname);
                                                    i = this.mChatMgr;
                                                    if (i != 0) {
                                                        i = i.getEnterChatResult();
                                                        if (i != 0) {
                                                            i = i.getChatId();
                                                            if (i != 0) {
                                                                this.chatId = i;
                                                            }
                                                        }
                                                    }
                                                    i = list;
                                                    this.chatId = i;
                                                }
                                            }
                                        }
                                        i = list;
                                        this.chatToNickname = i;
                                        ((ChatContract$View) this.mRootView).showChatNickname(this.chatToNickname);
                                        i = this.mChatMgr;
                                        if (i != 0) {
                                            i = i.getEnterChatResult();
                                            if (i != 0) {
                                                i = i.getChatId();
                                                if (i != 0) {
                                                    this.chatId = i;
                                                }
                                            }
                                        }
                                        i = list;
                                        this.chatId = i;
                                    }
                                }
                            }
                            i = list;
                            this.fromAvatar = i;
                            i = this.mChatMgr;
                            if (i != 0) {
                                i = i.getEnterChatResult();
                                if (i != 0) {
                                    i = i.getNickName();
                                    if (i != 0) {
                                        this.chatToNickname = i;
                                        ((ChatContract$View) this.mRootView).showChatNickname(this.chatToNickname);
                                        i = this.mChatMgr;
                                        if (i != 0) {
                                            i = i.getEnterChatResult();
                                            if (i != 0) {
                                                i = i.getChatId();
                                                if (i != 0) {
                                                    this.chatId = i;
                                                }
                                            }
                                        }
                                        i = list;
                                        this.chatId = i;
                                    }
                                }
                            }
                            i = list;
                            this.chatToNickname = i;
                            ((ChatContract$View) this.mRootView).showChatNickname(this.chatToNickname);
                            i = this.mChatMgr;
                            if (i != 0) {
                                i = i.getEnterChatResult();
                                if (i != 0) {
                                    i = i.getChatId();
                                    if (i != 0) {
                                        this.chatId = i;
                                    }
                                }
                            }
                            i = list;
                            this.chatId = i;
                        }
                    }
                    i = 0;
                    if (i != 0) {
                        ((ChatContract$View) this.mRootView).showNotice(i);
                    }
                    i = this.mChatMgr;
                    list = "";
                    if (i != 0) {
                        i = i.getEnterChatResult();
                        if (i != 0) {
                            i = i.getAvatarUrl();
                            if (i != 0) {
                                this.fromAvatar = i;
                                i = this.mChatMgr;
                                if (i != 0) {
                                    i = i.getEnterChatResult();
                                    if (i != 0) {
                                        i = i.getNickName();
                                        if (i != 0) {
                                            this.chatToNickname = i;
                                            ((ChatContract$View) this.mRootView).showChatNickname(this.chatToNickname);
                                            i = this.mChatMgr;
                                            if (i != 0) {
                                                i = i.getEnterChatResult();
                                                if (i != 0) {
                                                    i = i.getChatId();
                                                    if (i != 0) {
                                                        this.chatId = i;
                                                    }
                                                }
                                            }
                                            i = list;
                                            this.chatId = i;
                                        }
                                    }
                                }
                                i = list;
                                this.chatToNickname = i;
                                ((ChatContract$View) this.mRootView).showChatNickname(this.chatToNickname);
                                i = this.mChatMgr;
                                if (i != 0) {
                                    i = i.getEnterChatResult();
                                    if (i != 0) {
                                        i = i.getChatId();
                                        if (i != 0) {
                                            this.chatId = i;
                                        }
                                    }
                                }
                                i = list;
                                this.chatId = i;
                            }
                        }
                    }
                    i = list;
                    this.fromAvatar = i;
                    i = this.mChatMgr;
                    if (i != 0) {
                        i = i.getEnterChatResult();
                        if (i != 0) {
                            i = i.getNickName();
                            if (i != 0) {
                                this.chatToNickname = i;
                                ((ChatContract$View) this.mRootView).showChatNickname(this.chatToNickname);
                                i = this.mChatMgr;
                                if (i != 0) {
                                    i = i.getEnterChatResult();
                                    if (i != 0) {
                                        i = i.getChatId();
                                        if (i != 0) {
                                            this.chatId = i;
                                        }
                                    }
                                }
                                i = list;
                                this.chatId = i;
                            }
                        }
                    }
                    i = list;
                    this.chatToNickname = i;
                    ((ChatContract$View) this.mRootView).showChatNickname(this.chatToNickname);
                    i = this.mChatMgr;
                    if (i != 0) {
                        i = i.getEnterChatResult();
                        if (i != 0) {
                            i = i.getChatId();
                            if (i != 0) {
                                this.chatId = i;
                            }
                        }
                    }
                    i = list;
                    this.chatId = i;
                }
            }
            i = 1;
            if (i == 0) {
                chatContract$View = (ChatContract$View) this.mRootView;
                list = this.mAdapter;
                Intrinsics.checkNotNullExpressionValue(list, "mAdapter");
                chatContract$View.showMsgListPosition(list.getData().size() - 1);
            }
            i = this.mChatMgr;
            if (i != 0) {
                i = i.getEnterChatResult();
                if (i != 0) {
                    i = i.getSystemTip();
                    if (i != 0) {
                        ((ChatContract$View) this.mRootView).showNotice(i);
                    }
                    i = this.mChatMgr;
                    list = "";
                    if (i != 0) {
                        i = i.getEnterChatResult();
                        if (i != 0) {
                            i = i.getAvatarUrl();
                            if (i != 0) {
                                this.fromAvatar = i;
                                i = this.mChatMgr;
                                if (i != 0) {
                                    i = i.getEnterChatResult();
                                    if (i != 0) {
                                        i = i.getNickName();
                                        if (i != 0) {
                                            this.chatToNickname = i;
                                            ((ChatContract$View) this.mRootView).showChatNickname(this.chatToNickname);
                                            i = this.mChatMgr;
                                            if (i != 0) {
                                                i = i.getEnterChatResult();
                                                if (i != 0) {
                                                    i = i.getChatId();
                                                    if (i != 0) {
                                                        this.chatId = i;
                                                    }
                                                }
                                            }
                                            i = list;
                                            this.chatId = i;
                                        }
                                    }
                                }
                                i = list;
                                this.chatToNickname = i;
                                ((ChatContract$View) this.mRootView).showChatNickname(this.chatToNickname);
                                i = this.mChatMgr;
                                if (i != 0) {
                                    i = i.getEnterChatResult();
                                    if (i != 0) {
                                        i = i.getChatId();
                                        if (i != 0) {
                                            this.chatId = i;
                                        }
                                    }
                                }
                                i = list;
                                this.chatId = i;
                            }
                        }
                    }
                    i = list;
                    this.fromAvatar = i;
                    i = this.mChatMgr;
                    if (i != 0) {
                        i = i.getEnterChatResult();
                        if (i != 0) {
                            i = i.getNickName();
                            if (i != 0) {
                                this.chatToNickname = i;
                                ((ChatContract$View) this.mRootView).showChatNickname(this.chatToNickname);
                                i = this.mChatMgr;
                                if (i != 0) {
                                    i = i.getEnterChatResult();
                                    if (i != 0) {
                                        i = i.getChatId();
                                        if (i != 0) {
                                            this.chatId = i;
                                        }
                                    }
                                }
                                i = list;
                                this.chatId = i;
                            }
                        }
                    }
                    i = list;
                    this.chatToNickname = i;
                    ((ChatContract$View) this.mRootView).showChatNickname(this.chatToNickname);
                    i = this.mChatMgr;
                    if (i != 0) {
                        i = i.getEnterChatResult();
                        if (i != 0) {
                            i = i.getChatId();
                            if (i != 0) {
                                this.chatId = i;
                            }
                        }
                    }
                    i = list;
                    this.chatId = i;
                }
            }
            i = 0;
            if (i != 0) {
                ((ChatContract$View) this.mRootView).showNotice(i);
            }
            i = this.mChatMgr;
            list = "";
            if (i != 0) {
                i = i.getEnterChatResult();
                if (i != 0) {
                    i = i.getAvatarUrl();
                    if (i != 0) {
                        this.fromAvatar = i;
                        i = this.mChatMgr;
                        if (i != 0) {
                            i = i.getEnterChatResult();
                            if (i != 0) {
                                i = i.getNickName();
                                if (i != 0) {
                                    this.chatToNickname = i;
                                    ((ChatContract$View) this.mRootView).showChatNickname(this.chatToNickname);
                                    i = this.mChatMgr;
                                    if (i != 0) {
                                        i = i.getEnterChatResult();
                                        if (i != 0) {
                                            i = i.getChatId();
                                            if (i != 0) {
                                                this.chatId = i;
                                            }
                                        }
                                    }
                                    i = list;
                                    this.chatId = i;
                                }
                            }
                        }
                        i = list;
                        this.chatToNickname = i;
                        ((ChatContract$View) this.mRootView).showChatNickname(this.chatToNickname);
                        i = this.mChatMgr;
                        if (i != 0) {
                            i = i.getEnterChatResult();
                            if (i != 0) {
                                i = i.getChatId();
                                if (i != 0) {
                                    this.chatId = i;
                                }
                            }
                        }
                        i = list;
                        this.chatId = i;
                    }
                }
            }
            i = list;
            this.fromAvatar = i;
            i = this.mChatMgr;
            if (i != 0) {
                i = i.getEnterChatResult();
                if (i != 0) {
                    i = i.getNickName();
                    if (i != 0) {
                        this.chatToNickname = i;
                        ((ChatContract$View) this.mRootView).showChatNickname(this.chatToNickname);
                        i = this.mChatMgr;
                        if (i != 0) {
                            i = i.getEnterChatResult();
                            if (i != 0) {
                                i = i.getChatId();
                                if (i != 0) {
                                    this.chatId = i;
                                }
                            }
                        }
                        i = list;
                        this.chatId = i;
                    }
                }
            }
            i = list;
            this.chatToNickname = i;
            ((ChatContract$View) this.mRootView).showChatNickname(this.chatToNickname);
            i = this.mChatMgr;
            if (i != 0) {
                i = i.getEnterChatResult();
                if (i != 0) {
                    i = i.getChatId();
                    if (i != 0) {
                        this.chatId = i;
                    }
                }
            }
            i = list;
            this.chatId = i;
        }
    }

    public void isBlock(boolean z) {
        ((ChatContract$View) this.mRootView).setEndView(z);
    }

    public void oldMsgChat(int i, @Nullable List<MsgInfo> list) {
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
                        CollectionsKt.sortWith(list, new ChatPresenter$oldMsgChat$$inlined$sortBy$1());
                    }
                    addAdapterData(0, list);
                }
            }
        }
        obj = 1;
        if (obj == null) {
            CollectionsKt.sortWith(list, new ChatPresenter$oldMsgChat$$inlined$sortBy$1());
            addAdapterData(0, list);
        }
    }

    public void newMsgChat(int i, @Nullable List<MsgInfo> list) {
        if (i != 1 && i != 2) {
            if (i == 3) {
                ChatContract$View chatContract$View;
                if (list != null) {
                    if (list.isEmpty() == 0) {
                        i = 0;
                        if (i == 0) {
                            addAdapterData(list);
                            chatContract$View = (ChatContract$View) this.mRootView;
                            list = this.mAdapter;
                            Intrinsics.checkNotNullExpressionValue(list, "mAdapter");
                            chatContract$View.showMsgListPosition(list.getData().size() - 1);
                            ((ChatContract$View) this.mRootView).hiddenLoading();
                        }
                    }
                }
                i = 1;
                if (i == 0) {
                    addAdapterData(list);
                    chatContract$View = (ChatContract$View) this.mRootView;
                    list = this.mAdapter;
                    Intrinsics.checkNotNullExpressionValue(list, "mAdapter");
                    chatContract$View.showMsgListPosition(list.getData().size() - 1);
                    ((ChatContract$View) this.mRootView).hiddenLoading();
                }
            }
        }
    }

    public void sendMsgChat(int i, @Nullable MsgInfo msgInfo) {
        IView iView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
        ((ChatContract$View) iView).getHActivity().runOnUiThread(new ChatPresenter$sendMsgChat$1(this, i, msgInfo));
    }

    public final void sendPicOrVideo() {
        this.iUploadManager.addImageOrCamera();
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

    public final boolean getBlackout() {
        Boolean valueOf;
        if (this.isBlackout == null) {
            ChatMgr chatMgr = this.mChatMgr;
            if (chatMgr != null) {
                EnterChatResult enterChatResult = chatMgr.getEnterChatResult();
                if (enterChatResult != null) {
                    valueOf = Boolean.valueOf(enterChatResult.getBlock());
                    this.isBlackout = valueOf;
                }
            }
            valueOf = null;
            this.isBlackout = valueOf;
        }
        valueOf = this.isBlackout;
        return valueOf != null ? valueOf.booleanValue() : false;
    }

    public final void blackout(boolean z) {
        IMChatService iMChatService = this.mIMModelServiceImpl;
        if (iMChatService != null) {
            iMChatService.blockUser(this.chatUid, z, new ChatPresenter$blackout$1(this));
        }
    }

    public void onDestroy() {
        super.onDestroy();
        ChatMgr chatMgr = this.mChatMgr;
        if (chatMgr != null) {
            chatMgr.clear();
        }
    }

    @Nullable
    protected List<MsgInfo> convertPageData(@Nullable List<MsgInfo> list) {
        if (list != null && list.size() > 1) {
            CollectionsKt.sortWith(list, new ChatPresenter$convertPageData$$inlined$sortBy$1());
        }
        return list;
    }
}
