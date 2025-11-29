package com.seven.movie.p084im.mvp.model.p086db.mrg;

import android.os.Handler;
import com.common.use.util.TimerHandler;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.game.listener.ImMessageListener;
import com.seven.movie.commonservice.p071im.bean.DeleteMessageInfo;
import com.seven.movie.commonservice.p071im.bean.FeedBackReceiveMessageInfo;
import com.seven.movie.commonservice.p071im.bean.SendMessageInfo;
import com.seven.movie.commonservice.p071im.bean.SendOrderMsgReq;
import com.seven.movie.commonservice.p071im.bean.SocketMessageInfo;
import com.seven.movie.commonservice.p071im.service.SocketService;
import com.seven.movie.p084im.app.service.IMModelServiceImpl;
import com.seven.movie.p084im.mvp.model.ChatOrderMsgHelper;
import com.seven.movie.p084im.mvp.model.entity.rep.EnterChatOrder;
import com.seven.movie.p084im.mvp.model.entity.rep.MsgOrderInfo;
import com.seven.movie.p084im.mvp.model.p086db.listener.IChatOrderMsgListener;
import com.seven.movie.p084im.mvp.model.p086db.service.IMService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001vB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010_\u001a\u00020`J\u0010\u0010a\u001a\u00020`2\b\u0010b\u001a\u0004\u0018\u00010?J\u0006\u0010c\u001a\u00020`J\u0006\u0010d\u001a\u00020`J\u0006\u0010e\u001a\u00020`J\u0006\u0010f\u001a\u00020`J\u0010\u0010g\u001a\u0004\u0018\u00010?2\u0006\u0010h\u001a\u000205J\u0018\u0010i\u001a\u00020`2\u0006\u0010Y\u001a\u00020Z2\b\u0010j\u001a\u0004\u0018\u00010#J\b\u0010k\u001a\u00020`H\u0002J\u000e\u0010l\u001a\u00020`2\u0006\u0010b\u001a\u00020?J\u0010\u0010m\u001a\u00020`2\b\u0010b\u001a\u0004\u0018\u00010?J\u0016\u0010n\u001a\u00020`2\u0006\u0010b\u001a\u00020?2\u0006\u0010o\u001a\u00020pJ\u0018\u0010q\u001a\u00020`2\u0006\u0010Y\u001a\u00020Z2\b\u0010j\u001a\u0004\u0018\u00010#J\u000e\u0010r\u001a\u00020`2\u0006\u0010s\u001a\u000205J\u000e\u0010t\u001a\u00020`2\u0006\u0010Y\u001a\u00020ZJ\u0006\u0010u\u001a\u00020`R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0006\"\u0004\b\u0019\u0010\bR\u001a\u0010\u001a\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0006\"\u0004\b\u001b\u0010\bR\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\"\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001c\u0010.\u001a\u0004\u0018\u00010/X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u00104\u001a\u000205X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001a\u0010:\u001a\u000205X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u00107\"\u0004\b<\u00109R*\u0010=\u001a\u0012\u0012\u0004\u0012\u00020?0>j\b\u0012\u0004\u0012\u00020?`@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001b\u0010E\u001a\u00020F8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bG\u0010HR\u001a\u0010K\u001a\u000205X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u00107\"\u0004\bM\u00109R\u001a\u0010N\u001a\u00020OX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u001a\u0010T\u001a\u000205X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u00107\"\u0004\bV\u00109R\u0012\u0010W\u001a\u00060XR\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010Y\u001a\u00020ZX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^¨\u0006w"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/db/mrg/ChatOrderMgr;", "", "()V", "chatHasNewMsg", "", "getChatHasNewMsg", "()Z", "setChatHasNewMsg", "(Z)V", "enterChatResult", "Lcom/seven/movie/im/mvp/model/entity/rep/EnterChatOrder;", "getEnterChatResult", "()Lcom/seven/movie/im/mvp/model/entity/rep/EnterChatOrder;", "setEnterChatResult", "(Lcom/seven/movie/im/mvp/model/entity/rep/EnterChatOrder;)V", "hasOldMsg", "getHasOldMsg", "setHasOldMsg", "imMessageListener", "Lcom/seven/movie/commonservice/game/listener/ImMessageListener;", "getImMessageListener", "()Lcom/seven/movie/commonservice/game/listener/ImMessageListener;", "setImMessageListener", "(Lcom/seven/movie/commonservice/game/listener/ImMessageListener;)V", "isNeedWatchMsg", "setNeedWatchMsg", "isSocketLogin", "setSocketLogin", "mChatMsgHelper", "Lcom/seven/movie/im/mvp/model/ChatOrderMsgHelper;", "getMChatMsgHelper", "()Lcom/seven/movie/im/mvp/model/ChatOrderMsgHelper;", "setMChatMsgHelper", "(Lcom/seven/movie/im/mvp/model/ChatOrderMsgHelper;)V", "mIChatMsgListener", "Lcom/seven/movie/im/mvp/model/db/listener/IChatOrderMsgListener;", "getMIChatMsgListener", "()Lcom/seven/movie/im/mvp/model/db/listener/IChatOrderMsgListener;", "setMIChatMsgListener", "(Lcom/seven/movie/im/mvp/model/db/listener/IChatOrderMsgListener;)V", "mIMModelService", "Lcom/seven/movie/im/app/service/IMModelServiceImpl;", "getMIMModelService", "()Lcom/seven/movie/im/app/service/IMModelServiceImpl;", "setMIMModelService", "(Lcom/seven/movie/im/app/service/IMModelServiceImpl;)V", "mTimerHandler", "Lcom/common/use/util/TimerHandler;", "getMTimerHandler", "()Lcom/common/use/util/TimerHandler;", "setMTimerHandler", "(Lcom/common/use/util/TimerHandler;)V", "maxMsgId", "", "getMaxMsgId", "()I", "setMaxMsgId", "(I)V", "minMsgId", "getMinMsgId", "setMinMsgId", "sendingMsgs", "Ljava/util/ArrayList;", "Lcom/seven/movie/im/mvp/model/entity/rep/MsgOrderInfo;", "Lkotlin/collections/ArrayList;", "getSendingMsgs", "()Ljava/util/ArrayList;", "setSendingMsgs", "(Ljava/util/ArrayList;)V", "socketService", "Lcom/seven/movie/commonservice/im/service/SocketService;", "getSocketService", "()Lcom/seven/movie/commonservice/im/service/SocketService;", "socketService$delegate", "Lkotlin/Lazy;", "tagMsg", "getTagMsg", "setTagMsg", "watchMsgHandler", "Landroid/os/Handler;", "getWatchMsgHandler", "()Landroid/os/Handler;", "setWatchMsgHandler", "(Landroid/os/Handler;)V", "watchMsgTimeout", "getWatchMsgTimeout", "setWatchMsgTimeout", "watchNewMsgRunnable", "Lcom/seven/movie/im/mvp/model/db/mrg/ChatOrderMgr$WatchNewMsgRunnable;", "workCode", "", "getWorkCode", "()Ljava/lang/String;", "setWorkCode", "(Ljava/lang/String;)V", "chatNewMsg", "", "chatNewMsg1", "msgInfo", "chatOldMsg", "clear", "cycleChatNewMsg", "enterChat", "getMsgInfo", "msgTag", "initChat", "chatMsgListener", "initMessageListener", "sendMsg", "sendMsgSuccessData", "sendSocketMsg", "sendOrderMsgReq", "Lcom/seven/movie/commonservice/im/bean/SendOrderMsgReq;", "startChat", "startWatchNewMsg", "watchMsgType", "statisticalNoReadMsg", "watchChatMsg", "WatchNewMsgRunnable", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.model.db.mrg.ChatOrderMgr */
/* loaded from: classes13.dex */
public final class ChatOrderMgr {
    private boolean chatHasNewMsg;
    @Nullable
    private EnterChatOrder enterChatResult;
    @Nullable
    private ImMessageListener imMessageListener;
    private boolean isNeedWatchMsg;
    private boolean isSocketLogin;
    @Nullable
    private IChatOrderMsgListener mIChatMsgListener;
    @Nullable
    private TimerHandler mTimerHandler;
    private int maxMsgId;
    private int minMsgId;
    @NotNull
    private final Lazy socketService$delegate;
    @NotNull
    private IMModelServiceImpl mIMModelService = new IMModelServiceImpl();
    @NotNull
    private String workCode = "";
    @NotNull
    private ChatOrderMsgHelper mChatMsgHelper = new ChatOrderMsgHelper();
    private boolean hasOldMsg = true;
    private int watchMsgTimeout = 10000;
    @NotNull
    private Handler watchMsgHandler = new Handler();
    @NotNull
    private ArrayList<MsgOrderInfo> sendingMsgs = new ArrayList<>();
    private int tagMsg = 1000;
    private WatchNewMsgRunnable watchNewMsgRunnable = new WatchNewMsgRunnable();

    @NotNull
    public final SocketService getSocketService() {
        return (SocketService) this.socketService$delegate.getValue();
    }

    public final void watchChatMsg() {
    }

    public ChatOrderMgr() {
        Lazy lazy;
        lazy = LazyKt__LazyJVMKt.lazy(ChatOrderMgr$socketService$2.INSTANCE);
        this.socketService$delegate = lazy;
    }

    @NotNull
    public final IMModelServiceImpl getMIMModelService() {
        return this.mIMModelService;
    }

    public final void setMIMModelService(@NotNull IMModelServiceImpl iMModelServiceImpl) {
        Intrinsics.checkNotNullParameter(iMModelServiceImpl, "<set-?>");
        this.mIMModelService = iMModelServiceImpl;
    }

    @NotNull
    public final String getWorkCode() {
        return this.workCode;
    }

    public final void setWorkCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.workCode = str;
    }

    @Nullable
    public final TimerHandler getMTimerHandler() {
        return this.mTimerHandler;
    }

    public final void setMTimerHandler(@Nullable TimerHandler timerHandler) {
        this.mTimerHandler = timerHandler;
    }

    @NotNull
    public final ChatOrderMsgHelper getMChatMsgHelper() {
        return this.mChatMsgHelper;
    }

    public final void setMChatMsgHelper(@NotNull ChatOrderMsgHelper chatOrderMsgHelper) {
        Intrinsics.checkNotNullParameter(chatOrderMsgHelper, "<set-?>");
        this.mChatMsgHelper = chatOrderMsgHelper;
    }

    @Nullable
    public final IChatOrderMsgListener getMIChatMsgListener() {
        return this.mIChatMsgListener;
    }

    public final void setMIChatMsgListener(@Nullable IChatOrderMsgListener iChatOrderMsgListener) {
        this.mIChatMsgListener = iChatOrderMsgListener;
    }

    public final int getMaxMsgId() {
        return this.maxMsgId;
    }

    public final void setMaxMsgId(int i) {
        this.maxMsgId = i;
    }

    public final int getMinMsgId() {
        return this.minMsgId;
    }

    public final void setMinMsgId(int i) {
        this.minMsgId = i;
    }

    @Nullable
    public final EnterChatOrder getEnterChatResult() {
        return this.enterChatResult;
    }

    public final void setEnterChatResult(@Nullable EnterChatOrder enterChatOrder) {
        this.enterChatResult = enterChatOrder;
    }

    public final boolean getHasOldMsg() {
        return this.hasOldMsg;
    }

    public final void setHasOldMsg(boolean z) {
        this.hasOldMsg = z;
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

    public final boolean isNeedWatchMsg() {
        return this.isNeedWatchMsg;
    }

    public final void setNeedWatchMsg(boolean z) {
        this.isNeedWatchMsg = z;
    }

    public final boolean getChatHasNewMsg() {
        return this.chatHasNewMsg;
    }

    public final void setChatHasNewMsg(boolean z) {
        this.chatHasNewMsg = z;
    }

    @NotNull
    public final ArrayList<MsgOrderInfo> getSendingMsgs() {
        return this.sendingMsgs;
    }

    public final void setSendingMsgs(@NotNull ArrayList<MsgOrderInfo> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.sendingMsgs = arrayList;
    }

    @Nullable
    public final ImMessageListener getImMessageListener() {
        return this.imMessageListener;
    }

    public final void setImMessageListener(@Nullable ImMessageListener imMessageListener) {
        this.imMessageListener = imMessageListener;
    }

    public final int getTagMsg() {
        return this.tagMsg;
    }

    public final void setTagMsg(int i) {
        this.tagMsg = i;
    }

    public final boolean isSocketLogin() {
        return this.isSocketLogin;
    }

    public final void setSocketLogin(boolean z) {
        this.isSocketLogin = z;
    }

    public final void startChat(@NotNull String workCode, @Nullable IChatOrderMsgListener iChatOrderMsgListener) {
        Intrinsics.checkNotNullParameter(workCode, "workCode");
        clear();
        initChat(workCode, iChatOrderMsgListener);
        enterChat();
    }

    public final void initChat(@NotNull String workCode, @Nullable IChatOrderMsgListener iChatOrderMsgListener) {
        Intrinsics.checkNotNullParameter(workCode, "workCode");
        this.workCode = workCode;
        this.mIChatMsgListener = iChatOrderMsgListener;
        this.isSocketLogin = getSocketService().isSocketLogin();
        initMessageListener();
    }

    private final void initMessageListener() {
        this.imMessageListener = new ImMessageListener() { // from class: com.seven.movie.im.mvp.model.db.mrg.ChatOrderMgr$initMessageListener$1
            @Override // com.seven.movie.commonservice.game.listener.ImMessageListener
            public void loginSuccess() {
            }

            @Override // com.seven.movie.commonservice.game.listener.ImMessageListener
            public void receiveMessage(@NotNull SocketMessageInfo sendMesageInfo) {
                Intrinsics.checkNotNullParameter(sendMesageInfo, "sendMesageInfo");
            }

            @Override // com.seven.movie.commonservice.game.listener.ImMessageListener
            public void sendMessageSuccess(@NotNull SendMessageInfo<Object> sendMessageInfo) {
                Intrinsics.checkNotNullParameter(sendMessageInfo, "sendMessageInfo");
            }

            @Override // com.seven.movie.commonservice.game.listener.ImMessageListener
            public void sendMessageError(@NotNull SocketMessageInfo sendMesageInfo) {
                Intrinsics.checkNotNullParameter(sendMesageInfo, "sendMesageInfo");
                MsgOrderInfo msgInfo = ChatOrderMgr.this.getMsgInfo((int) sendMesageInfo.getMsgId());
                IChatOrderMsgListener mIChatMsgListener = ChatOrderMgr.this.getMIChatMsgListener();
                if (mIChatMsgListener != null) {
                    mIChatMsgListener.sendMsgChat(2, msgInfo);
                }
            }

            @Override // com.seven.movie.commonservice.game.listener.ImMessageListener
            public void feedbackReceiveMessage(@NotNull FeedBackReceiveMessageInfo feedBackReceiveMessageInfo) {
                Intrinsics.checkNotNullParameter(feedBackReceiveMessageInfo, "feedBackReceiveMessageInfo");
                MsgOrderInfo msgOrderInfo = new MsgOrderInfo(null, null, false, 0, 0L, 0, null, 0, null, 0, 0, null, null, 8191, null);
                String content = feedBackReceiveMessageInfo.getContent();
                if (content == null) {
                    content = "";
                }
                msgOrderInfo.setContent(content);
                String vodPath = feedBackReceiveMessageInfo.getVodPath();
                if (vodPath == null) {
                    vodPath = "";
                }
                msgOrderInfo.setVodPath(vodPath);
                if (feedBackReceiveMessageInfo.getType() == 2) {
                    String imgPath = feedBackReceiveMessageInfo.getImgPath();
                    if (imgPath == null) {
                        imgPath = "";
                    }
                    msgOrderInfo.setCoverPath(imgPath);
                } else if (feedBackReceiveMessageInfo.getType() == 1) {
                    String imgPath2 = feedBackReceiveMessageInfo.getImgPath();
                    if (imgPath2 == null) {
                        imgPath2 = "";
                    }
                    msgOrderInfo.setImgPath(imgPath2);
                }
                msgOrderInfo.setType(feedBackReceiveMessageInfo.getType());
                msgOrderInfo.setMsgId((int) feedBackReceiveMessageInfo.getMsgId());
                msgOrderInfo.setMe(feedBackReceiveMessageInfo.isMe());
                msgOrderInfo.setSendTime(feedBackReceiveMessageInfo.getSendTime());
                String workCode = feedBackReceiveMessageInfo.getWorkCode();
                if (workCode == null) {
                    workCode = "";
                }
                msgOrderInfo.setWorkCode(workCode);
                ArrayList arrayList = new ArrayList();
                arrayList.add(msgOrderInfo);
                int filterMaxMsgId = ChatOrderMgr.this.getMChatMsgHelper().getFilterMaxMsgId(arrayList);
                if (ChatOrderMgr.this.getMaxMsgId() + 1 != filterMaxMsgId) {
                    ChatOrderMgr.this.chatNewMsg1(new MsgOrderInfo(null, null, false, 0, 0L, 0, null, 0, null, 0, 0, null, null, 8191, null));
                    return;
                }
                ChatOrderMgr.this.setMaxMsgId(filterMaxMsgId);
                IChatOrderMsgListener mIChatMsgListener = ChatOrderMgr.this.getMIChatMsgListener();
                if (mIChatMsgListener != null) {
                    mIChatMsgListener.newMsgChat(3, arrayList);
                }
                ChatOrderMgr.this.statisticalNoReadMsg(msgOrderInfo.getWorkCode());
                if (!arrayList.isEmpty()) {
                    ChatOrderMgr chatOrderMgr = ChatOrderMgr.this;
                    chatOrderMgr.setMaxMsgId(chatOrderMgr.getMChatMsgHelper().getFilterMaxMsgId(arrayList));
                }
                if (ChatOrderMgr.this.getChatHasNewMsg()) {
                    ChatOrderMgr chatOrderMgr2 = ChatOrderMgr.this;
                    chatOrderMgr2.setMinMsgId(chatOrderMgr2.getMChatMsgHelper().getFilterMinMsgId(arrayList));
                    ChatOrderMgr.this.setChatHasNewMsg(false);
                }
            }

            @Override // com.seven.movie.commonservice.game.listener.ImMessageListener
            public void feedbackSendMessage(@NotNull SendMessageInfo<Object> sendMessageInfo) {
                Intrinsics.checkNotNullParameter(sendMessageInfo, "sendMessageInfo");
                MsgOrderInfo msgInfo = ChatOrderMgr.this.getMsgInfo(sendMessageInfo.getSeq());
                if (msgInfo != null) {
                    msgInfo.setMsgId(sendMessageInfo.getMsgId());
                }
                ChatOrderMgr.this.sendMsgSuccessData(msgInfo);
            }

            @Override // com.seven.movie.commonservice.game.listener.ImMessageListener
            public void feedbackDeleteMessage(@NotNull DeleteMessageInfo deleteMessageInfo) {
                IChatOrderMsgListener mIChatMsgListener;
                Intrinsics.checkNotNullParameter(deleteMessageInfo, "deleteMessageInfo");
                if (Intrinsics.areEqual(ChatOrderMgr.this.getWorkCode(), deleteMessageInfo.getWorkCode()) && (mIChatMsgListener = ChatOrderMgr.this.getMIChatMsgListener()) != null) {
                    mIChatMsgListener.removeMsgChat(deleteMessageInfo.getMsgIdList());
                }
            }
        };
    }

    public final void enterChat() {
        IChatOrderMsgListener iChatOrderMsgListener = this.mIChatMsgListener;
        if (iChatOrderMsgListener != null) {
            iChatOrderMsgListener.enterChat(1, null);
        }
        this.mIMModelService.enterWorkOrderChat(this.workCode, new NetModelCallback<EnterChatOrder>() { // from class: com.seven.movie.im.mvp.model.db.mrg.ChatOrderMgr$enterChat$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@Nullable EnterChatOrder enterChatOrder) {
                List<MsgOrderInfo> list;
                String workCode;
                boolean z = true;
                ChatOrderMgr.this.setNeedWatchMsg(true);
                if (enterChatOrder == null || (list = enterChatOrder.getLastMsgList()) == null) {
                    list = new ArrayList<>();
                }
                ChatOrderMgr.this.setEnterChatResult(enterChatOrder);
                ChatOrderMgr.this.setWatchMsgTimeout(10000);
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(list);
                ChatOrderMgr chatOrderMgr = ChatOrderMgr.this;
                chatOrderMgr.setMaxMsgId(chatOrderMgr.getMChatMsgHelper().getFilterMaxMsgId(arrayList));
                ChatOrderMgr chatOrderMgr2 = ChatOrderMgr.this;
                chatOrderMgr2.setMinMsgId(chatOrderMgr2.getMChatMsgHelper().getFilterMinMsgId(arrayList));
                ChatOrderMgr.this.setHasOldMsg(arrayList.size() >= 1);
                ChatOrderMgr chatOrderMgr3 = ChatOrderMgr.this;
                if (arrayList.size() != 0) {
                    z = false;
                }
                chatOrderMgr3.setChatHasNewMsg(z);
                IChatOrderMsgListener mIChatMsgListener = ChatOrderMgr.this.getMIChatMsgListener();
                if (mIChatMsgListener != null) {
                    mIChatMsgListener.enterChat(3, enterChatOrder);
                }
                if (!(enterChatOrder == null || (workCode = enterChatOrder.getWorkCode()) == null)) {
                    ChatOrderMgr.this.statisticalNoReadMsg(workCode);
                }
                if (ChatOrderMgr.this.isSocketLogin()) {
                    SocketService socketService = ChatOrderMgr.this.getSocketService();
                    ImMessageListener imMessageListener = ChatOrderMgr.this.getImMessageListener();
                    Intrinsics.checkNotNull(imMessageListener);
                    socketService.addListener(imMessageListener);
                    return;
                }
                ChatOrderMgr.this.startWatchNewMsg(0);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                IChatOrderMsgListener mIChatMsgListener = ChatOrderMgr.this.getMIChatMsgListener();
                if (mIChatMsgListener != null) {
                    mIChatMsgListener.enterChat(2, null);
                }
            }
        });
    }

    public final void startWatchNewMsg(int i) {
        if (i == 0) {
            chatNewMsg();
        } else if (i == 1) {
            IMService.INSTANCE.setWATCH_CHAT_MSG_TIMEOUT(this.watchMsgTimeout);
            watchChatMsg();
        }
    }

    public final void statisticalNoReadMsg(@NotNull String workCode) {
        Intrinsics.checkNotNullParameter(workCode, "workCode");
        this.mIMModelService.workOrderMsgRead(workCode, new NetModelCallback<Object>() { // from class: com.seven.movie.im.mvp.model.db.mrg.ChatOrderMgr$statisticalNoReadMsg$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onSuccess(@Nullable Object obj) {
            }
        });
    }

    public final void chatNewMsg() {
        IChatOrderMsgListener iChatOrderMsgListener = this.mIChatMsgListener;
        if (iChatOrderMsgListener != null) {
            iChatOrderMsgListener.newMsgChat(1, null);
        }
        this.mIMModelService.chatOrderNewMsgPage(this.workCode, this.maxMsgId, new NetModelCallback<List<MsgOrderInfo>>() { // from class: com.seven.movie.im.mvp.model.db.mrg.ChatOrderMgr$chatNewMsg$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@Nullable List<MsgOrderInfo> list) {
                IChatOrderMsgListener mIChatMsgListener = ChatOrderMgr.this.getMIChatMsgListener();
                if (mIChatMsgListener != null) {
                    mIChatMsgListener.newMsgChat(3, list);
                }
                if (!(list == null || list.isEmpty())) {
                    ChatOrderMgr chatOrderMgr = ChatOrderMgr.this;
                    chatOrderMgr.setMaxMsgId(chatOrderMgr.getMChatMsgHelper().getFilterMaxMsgId(list));
                }
                ChatOrderMgr.this.cycleChatNewMsg();
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                IChatOrderMsgListener mIChatMsgListener = ChatOrderMgr.this.getMIChatMsgListener();
                if (mIChatMsgListener != null) {
                    mIChatMsgListener.newMsgChat(2, null);
                }
                ChatOrderMgr.this.cycleChatNewMsg();
            }
        });
    }

    public final void chatNewMsg1(@Nullable final MsgOrderInfo msgOrderInfo) {
        IChatOrderMsgListener iChatOrderMsgListener = this.mIChatMsgListener;
        if (iChatOrderMsgListener != null) {
            iChatOrderMsgListener.newMsgChat(1, null);
        }
        this.mIMModelService.chatOrderNewMsgPage(this.workCode, this.maxMsgId, new NetModelCallback<List<MsgOrderInfo>>() { // from class: com.seven.movie.im.mvp.model.db.mrg.ChatOrderMgr$chatNewMsg1$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@Nullable List<MsgOrderInfo> list) {
                IChatOrderMsgListener mIChatMsgListener;
                MsgOrderInfo msgOrderInfo2 = msgOrderInfo;
                boolean z = false;
                int msgId = msgOrderInfo2 != null ? msgOrderInfo2.getMsgId() : 0;
                if (!(msgId == 0 || (mIChatMsgListener = ChatOrderMgr.this.getMIChatMsgListener()) == null)) {
                    mIChatMsgListener.removeMsgChat(msgId);
                }
                IChatOrderMsgListener mIChatMsgListener2 = ChatOrderMgr.this.getMIChatMsgListener();
                if (mIChatMsgListener2 != null) {
                    mIChatMsgListener2.newMsgChat(3, list);
                }
                ChatOrderMgr chatOrderMgr = ChatOrderMgr.this;
                chatOrderMgr.statisticalNoReadMsg(chatOrderMgr.getWorkCode());
                if (list == null || list.isEmpty()) {
                    z = true;
                }
                if (!z) {
                    ChatOrderMgr chatOrderMgr2 = ChatOrderMgr.this;
                    if (msgId == 0) {
                        msgId = chatOrderMgr2.getMChatMsgHelper().getFilterMaxMsgId(list);
                    }
                    chatOrderMgr2.setMaxMsgId(msgId);
                }
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                IChatOrderMsgListener mIChatMsgListener = ChatOrderMgr.this.getMIChatMsgListener();
                if (mIChatMsgListener != null) {
                    mIChatMsgListener.newMsgChat(2, null);
                }
            }
        });
    }

    public final void cycleChatNewMsg() {
        if (this.isNeedWatchMsg) {
            this.watchMsgHandler.postDelayed(this.watchNewMsgRunnable, this.watchMsgTimeout);
        }
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/db/mrg/ChatOrderMgr$WatchNewMsgRunnable;", "Ljava/lang/Runnable;", "(Lcom/seven/movie/im/mvp/model/db/mrg/ChatOrderMgr;)V", "run", "", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.im.mvp.model.db.mrg.ChatOrderMgr$WatchNewMsgRunnable */
    /* loaded from: classes13.dex */
    public final class WatchNewMsgRunnable implements Runnable {
        public WatchNewMsgRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ChatOrderMgr.this.chatNewMsg();
        }
    }

    public final void chatOldMsg() {
        if (!this.hasOldMsg) {
            IChatOrderMsgListener iChatOrderMsgListener = this.mIChatMsgListener;
            if (iChatOrderMsgListener != null) {
                iChatOrderMsgListener.oldMsgChat(4, null);
                return;
            }
            return;
        }
        IChatOrderMsgListener iChatOrderMsgListener2 = this.mIChatMsgListener;
        if (iChatOrderMsgListener2 != null) {
            iChatOrderMsgListener2.oldMsgChat(1, null);
        }
        this.mIMModelService.chatOrderOldMsgPage(this.workCode, this.minMsgId, new NetModelCallback<List<MsgOrderInfo>>() { // from class: com.seven.movie.im.mvp.model.db.mrg.ChatOrderMgr$chatOldMsg$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@Nullable List<MsgOrderInfo> list) {
                boolean z = false;
                ChatOrderMgr.this.setHasOldMsg((list != null ? list.size() : 0) >= 30);
                if (list == null || list.isEmpty()) {
                    z = true;
                }
                if (!z) {
                    ChatOrderMgr chatOrderMgr = ChatOrderMgr.this;
                    chatOrderMgr.setMinMsgId(chatOrderMgr.getMChatMsgHelper().getFilterMinMsgId(list));
                }
                ChatOrderMgr chatOrderMgr2 = ChatOrderMgr.this;
                chatOrderMgr2.statisticalNoReadMsg(chatOrderMgr2.getWorkCode());
                IChatOrderMsgListener mIChatMsgListener = ChatOrderMgr.this.getMIChatMsgListener();
                if (mIChatMsgListener != null) {
                    mIChatMsgListener.oldMsgChat(3, list);
                }
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                IChatOrderMsgListener mIChatMsgListener = ChatOrderMgr.this.getMIChatMsgListener();
                if (mIChatMsgListener != null) {
                    mIChatMsgListener.oldMsgChat(2, null);
                }
            }
        });
    }

    public final void sendMsg(@NotNull final MsgOrderInfo msgInfo) {
        Intrinsics.checkNotNullParameter(msgInfo, "msgInfo");
        SendOrderMsgReq sendOrderMsgReq = new SendOrderMsgReq();
        String content = msgInfo.getContent();
        if (content == null) {
            content = "";
        }
        sendOrderMsgReq.setContent(content);
        sendOrderMsgReq.setImgPath(msgInfo.getImgPath());
        sendOrderMsgReq.setType(msgInfo.getType());
        sendOrderMsgReq.setVodPath(msgInfo.getVodPath());
        sendOrderMsgReq.setWorkCode(msgInfo.getWorkCode());
        IChatOrderMsgListener iChatOrderMsgListener = this.mIChatMsgListener;
        if (iChatOrderMsgListener != null) {
            iChatOrderMsgListener.sendMsgChat(1, msgInfo);
        }
        if (this.isSocketLogin) {
            sendSocketMsg(msgInfo, sendOrderMsgReq);
        } else {
            this.mIMModelService.sendOrderMsg(sendOrderMsgReq, new NetModelCallback<Object>() { // from class: com.seven.movie.im.mvp.model.db.mrg.ChatOrderMgr$sendMsg$1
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
                    MsgOrderInfo msgOrderInfo = msgInfo;
                    if (obj == null) {
                        obj = 0;
                    }
                    if (obj != null) {
                        msgOrderInfo.setMsgId((int) ((Double) obj).doubleValue());
                        ChatOrderMgr.this.sendMsgSuccessData(msgInfo);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Double");
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                    IChatOrderMsgListener mIChatMsgListener = ChatOrderMgr.this.getMIChatMsgListener();
                    if (mIChatMsgListener != null) {
                        mIChatMsgListener.sendMsgChat(2, msgInfo);
                    }
                }
            });
        }
    }

    public final void sendMsgSuccessData(@Nullable MsgOrderInfo msgOrderInfo) {
        ArrayList arrayList = new ArrayList();
        if (msgOrderInfo != null) {
            if (this.chatHasNewMsg) {
                this.minMsgId = msgOrderInfo.getMsgId();
                this.chatHasNewMsg = false;
            }
            msgOrderInfo.setMsgSendStatus(2);
            arrayList.add(msgOrderInfo);
            IChatOrderMsgListener iChatOrderMsgListener = this.mIChatMsgListener;
            if (iChatOrderMsgListener != null) {
                iChatOrderMsgListener.sendMsgChat(3, msgOrderInfo);
            }
            if (this.maxMsgId + 1 != this.mChatMsgHelper.getFilterMaxMsgId(arrayList)) {
                chatNewMsg1(msgOrderInfo);
            } else if (!arrayList.isEmpty()) {
                this.maxMsgId = this.mChatMsgHelper.getFilterMaxMsgId(arrayList);
            }
        }
    }

    public final void sendSocketMsg(@NotNull MsgOrderInfo msgInfo, @NotNull SendOrderMsgReq sendOrderMsgReq) {
        Intrinsics.checkNotNullParameter(msgInfo, "msgInfo");
        Intrinsics.checkNotNullParameter(sendOrderMsgReq, "sendOrderMsgReq");
        int i = this.tagMsg;
        this.tagMsg = i + 1;
        msgInfo.setMsgTag(i);
        getSocketService().sendWorkOrderMessage(sendOrderMsgReq, msgInfo.getMsgTag());
        this.sendingMsgs.add(msgInfo);
    }

    public final void clear() {
        TimerHandler timerHandler = this.mTimerHandler;
        if (timerHandler != null) {
            timerHandler.cancelTime();
        }
        this.mTimerHandler = null;
        this.isNeedWatchMsg = false;
        this.watchMsgHandler.removeCallbacks(this.watchNewMsgRunnable);
        this.enterChatResult = null;
        this.hasOldMsg = true;
        this.maxMsgId = 0;
        this.minMsgId = 0;
        if (this.imMessageListener != null) {
            SocketService socketService = getSocketService();
            ImMessageListener imMessageListener = this.imMessageListener;
            Intrinsics.checkNotNull(imMessageListener);
            socketService.removeListener(imMessageListener);
        }
    }

    @Nullable
    public final MsgOrderInfo getMsgInfo(int i) {
        ArrayList<MsgOrderInfo> arrayList = this.sendingMsgs;
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = arrayList.iterator();
        while (true) {
            boolean z = true;
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (((MsgOrderInfo) next).getMsgTag() != i) {
                z = false;
            }
            if (z) {
                arrayList2.add(next);
            }
        }
        if (!arrayList2.isEmpty()) {
            return (MsgOrderInfo) arrayList2.get(0);
        }
        return null;
    }
}
