package com.seven.movie.p084im.mvp.model.p086db.mrg;

import android.os.Handler;
import android.os.Looper;
import com.common.use.util.TimerHandler;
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
import com.seven.movie.p084im.mvp.model.ChatMsgHelper;
import com.seven.movie.p084im.mvp.model.entity.EnterChatResult;
import com.seven.movie.p084im.mvp.model.entity.req.MsgInfo;
import com.seven.movie.p084im.mvp.model.p086db.ChatDB;
import com.seven.movie.p084im.mvp.model.p086db.listener.IChatMsgListener;
import com.seven.movie.p084im.mvp.model.p086db.service.IMService;
import com.slzhibo.library.utils.LogConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010!\n\u0002\b\u0005\u0018\u0000 |2\u00020\u0001:\u0002|}B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010d\u001a\u00020eJ\u0010\u0010f\u001a\u00020e2\b\u0010g\u001a\u0004\u0018\u00010JJ\u0006\u0010h\u001a\u00020eJ\u0006\u0010i\u001a\u00020eJ\u0006\u0010j\u001a\u00020eJ\u0006\u0010k\u001a\u00020eJ\u0010\u0010l\u001a\u0004\u0018\u00010J2\u0006\u0010m\u001a\u00020\u0003J\u001a\u0010n\u001a\u00020e2\b\u0010o\u001a\u0004\u0018\u00010%2\b\u0010p\u001a\u0004\u0018\u000101J\b\u0010q\u001a\u00020eH\u0002J\u000e\u0010r\u001a\u00020e2\u0006\u0010g\u001a\u00020JJ\u0010\u0010s\u001a\u00020e2\b\u0010g\u001a\u0004\u0018\u00010JJ\u000e\u0010t\u001a\u00020e2\u0006\u0010g\u001a\u00020JJ\u000e\u0010u\u001a\u00020e2\u0006\u0010v\u001a\u00020\u0003J\u001e\u0010w\u001a\u00020e2\u000e\u0010x\u001a\n\u0012\u0004\u0012\u00020J\u0018\u00010y2\u0006\u0010z\u001a\u00020\u0015J\u0006\u0010{\u001a\u00020eR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u0004R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0017\"\u0004\b!\u0010\u0019R\u001a\u0010\"\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0017\"\u0004\b#\u0010\u0019R\u001c\u0010$\u001a\u0004\u0018\u00010%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010*\u001a\u00020+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001c\u00100\u001a\u0004\u0018\u000101X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001a\u00106\u001a\u000207X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001c\u0010<\u001a\u0004\u0018\u00010=X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001a\u0010B\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\f\"\u0004\bD\u0010\u0004R\u001a\u0010E\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\f\"\u0004\bG\u0010\u0004R*\u0010H\u001a\u0012\u0012\u0004\u0012\u00020J0Ij\b\u0012\u0004\u0012\u00020J`KX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u001b\u0010P\u001a\u00020Q8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bR\u0010SR\u001a\u0010V\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010\f\"\u0004\bX\u0010\u0004R\u001a\u0010Y\u001a\u00020ZX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u001a\u0010_\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010\f\"\u0004\ba\u0010\u0004R\u0012\u0010b\u001a\u00060cR\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006~"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/db/mrg/ChatMgr;", "", LogConstants.CHAT_TYPE, "", "(I)V", "chatDb", "Lcom/seven/movie/im/mvp/model/db/ChatDB;", "getChatDb", "()Lcom/seven/movie/im/mvp/model/db/ChatDB;", "setChatDb", "(Lcom/seven/movie/im/mvp/model/db/ChatDB;)V", "getChatType", "()I", "setChatType", "enterChatResult", "Lcom/seven/movie/im/mvp/model/entity/EnterChatResult;", "getEnterChatResult", "()Lcom/seven/movie/im/mvp/model/entity/EnterChatResult;", "setEnterChatResult", "(Lcom/seven/movie/im/mvp/model/entity/EnterChatResult;)V", "hasOldMsg", "", "getHasOldMsg", "()Z", "setHasOldMsg", "(Z)V", "imMessageListener", "Lcom/seven/movie/commonservice/game/listener/ImMessageListener;", "getImMessageListener", "()Lcom/seven/movie/commonservice/game/listener/ImMessageListener;", "setImMessageListener", "(Lcom/seven/movie/commonservice/game/listener/ImMessageListener;)V", "isNeedWatchMsg", "setNeedWatchMsg", "isSocketLogin", "setSocketLogin", "mChatInfo", "Lcom/seven/movie/commonservice/im/bean/ChatInfo;", "getMChatInfo", "()Lcom/seven/movie/commonservice/im/bean/ChatInfo;", "setMChatInfo", "(Lcom/seven/movie/commonservice/im/bean/ChatInfo;)V", "mChatMsgHelper", "Lcom/seven/movie/im/mvp/model/ChatMsgHelper;", "getMChatMsgHelper", "()Lcom/seven/movie/im/mvp/model/ChatMsgHelper;", "setMChatMsgHelper", "(Lcom/seven/movie/im/mvp/model/ChatMsgHelper;)V", "mIChatMsgListener", "Lcom/seven/movie/im/mvp/model/db/listener/IChatMsgListener;", "getMIChatMsgListener", "()Lcom/seven/movie/im/mvp/model/db/listener/IChatMsgListener;", "setMIChatMsgListener", "(Lcom/seven/movie/im/mvp/model/db/listener/IChatMsgListener;)V", "mIMModelService", "Lcom/seven/movie/im/app/service/IMChatService;", "getMIMModelService", "()Lcom/seven/movie/im/app/service/IMChatService;", "setMIMModelService", "(Lcom/seven/movie/im/app/service/IMChatService;)V", "mTimerHandler", "Lcom/common/use/util/TimerHandler;", "getMTimerHandler", "()Lcom/common/use/util/TimerHandler;", "setMTimerHandler", "(Lcom/common/use/util/TimerHandler;)V", "maxMsgId", "getMaxMsgId", "setMaxMsgId", "minMsgId", "getMinMsgId", "setMinMsgId", "sendingMsgs", "Ljava/util/ArrayList;", "Lcom/seven/movie/im/mvp/model/entity/req/MsgInfo;", "Lkotlin/collections/ArrayList;", "getSendingMsgs", "()Ljava/util/ArrayList;", "setSendingMsgs", "(Ljava/util/ArrayList;)V", "socketService", "Lcom/seven/movie/commonservice/im/service/SocketService;", "getSocketService", "()Lcom/seven/movie/commonservice/im/service/SocketService;", "socketService$delegate", "Lkotlin/Lazy;", "tagMsg", "getTagMsg", "setTagMsg", "watchMsgHandler", "Landroid/os/Handler;", "getWatchMsgHandler", "()Landroid/os/Handler;", "setWatchMsgHandler", "(Landroid/os/Handler;)V", "watchMsgTimeout", "getWatchMsgTimeout", "setWatchMsgTimeout", "watchNewMsgRunnable", "Lcom/seven/movie/im/mvp/model/db/mrg/ChatMgr$WatchNewMsgRunnable;", "chatNewMsg", "", "chatNewMsg1", "msgInfo", "chatOldMsg", "clear", "cycleChatNewMsg", "enterChat", "getMsgInfo", "msgTag", "initChat", "chatInfo", "chatMsgListener", "initMessageListener", "sendMsg", "sendMsgSuccessData", "sendSocketMsg", "startWatchNewMsg", "watchMsgType", "statisticalNoReadMsg", "data", "", "hasRecordCount", "watchChatMsg", "Companion", "WatchNewMsgRunnable", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.model.db.mrg.ChatMgr */
/* loaded from: classes13.dex */
public final class ChatMgr {
    public static final Companion Companion = new Companion(null);
    @NotNull
    public static final String IM_CHAT_KEY = "ick_";
    @NotNull
    public static final String IM_CHAT_KEY_INDEX = "c_k_index";
    @NotNull
    public static final String LF_IM_CHAT_KEY = "lfick_";
    @NotNull
    public static final String LF_IM_CHAT_KEY_INDEX = "lfc_k_index";
    @NotNull
    private ChatDB chatDb;
    private int chatType;
    @Nullable
    private EnterChatResult enterChatResult;
    @Nullable
    private ImMessageListener imMessageListener;
    private boolean isNeedWatchMsg;
    private boolean isSocketLogin;
    @Nullable
    private ChatInfo mChatInfo;
    @Nullable
    private IChatMsgListener mIChatMsgListener;
    @NotNull
    private IMChatService mIMModelService;
    @Nullable
    private TimerHandler mTimerHandler;
    private int maxMsgId;
    private int minMsgId;
    @NotNull
    private final Lazy socketService$delegate;
    @NotNull
    private ChatMsgHelper mChatMsgHelper = new ChatMsgHelper();
    private boolean hasOldMsg = true;
    private int watchMsgTimeout = 10000;
    @NotNull
    private Handler watchMsgHandler = new Handler(Looper.getMainLooper());
    @NotNull
    private ArrayList<MsgInfo> sendingMsgs = new ArrayList<>();
    private int tagMsg = 1000;
    private WatchNewMsgRunnable watchNewMsgRunnable = new WatchNewMsgRunnable();

    @NotNull
    public final SocketService getSocketService() {
        return (SocketService) this.socketService$delegate.getValue();
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/db/mrg/ChatMgr$Companion;", "", "()V", "IM_CHAT_KEY", "", "IM_CHAT_KEY_INDEX", "LF_IM_CHAT_KEY", "LF_IM_CHAT_KEY_INDEX", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.im.mvp.model.db.mrg.ChatMgr$Companion */
    /* loaded from: classes13.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @NotNull
    public final ChatDB getChatDb() {
        return this.chatDb;
    }

    public final void setChatDb(@NotNull ChatDB chatDB) {
        Intrinsics.checkNotNullParameter(chatDB, "<set-?>");
        this.chatDb = chatDB;
    }

    @NotNull
    public final IMChatService getMIMModelService() {
        return this.mIMModelService;
    }

    public final void setMIMModelService(@NotNull IMChatService iMChatService) {
        Intrinsics.checkNotNullParameter(iMChatService, "<set-?>");
        this.mIMModelService = iMChatService;
    }

    public final int getChatType() {
        return this.chatType;
    }

    public final void setChatType(int i) {
        this.chatType = i;
    }

    public ChatMgr(int i) {
        Lazy lazy;
        lazy = LazyKt__LazyJVMKt.lazy(ChatMgr$socketService$2.INSTANCE);
        this.socketService$delegate = lazy;
        this.chatType = i;
        if (i != 2) {
            this.chatDb = new ChatDB(IM_CHAT_KEY_INDEX, IM_CHAT_KEY);
            this.mIMModelService = new IMModelServiceImpl();
            return;
        }
        this.chatDb = new ChatDB(LF_IM_CHAT_KEY_INDEX, LF_IM_CHAT_KEY);
        this.mIMModelService = new IMModelLfServiceImpl();
    }

    @Nullable
    public final ChatInfo getMChatInfo() {
        return this.mChatInfo;
    }

    public final void setMChatInfo(@Nullable ChatInfo chatInfo) {
        this.mChatInfo = chatInfo;
    }

    @Nullable
    public final TimerHandler getMTimerHandler() {
        return this.mTimerHandler;
    }

    public final void setMTimerHandler(@Nullable TimerHandler timerHandler) {
        this.mTimerHandler = timerHandler;
    }

    @NotNull
    public final ChatMsgHelper getMChatMsgHelper() {
        return this.mChatMsgHelper;
    }

    public final void setMChatMsgHelper(@NotNull ChatMsgHelper chatMsgHelper) {
        Intrinsics.checkNotNullParameter(chatMsgHelper, "<set-?>");
        this.mChatMsgHelper = chatMsgHelper;
    }

    @Nullable
    public final IChatMsgListener getMIChatMsgListener() {
        return this.mIChatMsgListener;
    }

    public final void setMIChatMsgListener(@Nullable IChatMsgListener iChatMsgListener) {
        this.mIChatMsgListener = iChatMsgListener;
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
    public final EnterChatResult getEnterChatResult() {
        return this.enterChatResult;
    }

    public final void setEnterChatResult(@Nullable EnterChatResult enterChatResult) {
        this.enterChatResult = enterChatResult;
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

    @NotNull
    public final ArrayList<MsgInfo> getSendingMsgs() {
        return this.sendingMsgs;
    }

    public final void setSendingMsgs(@NotNull ArrayList<MsgInfo> arrayList) {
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

    public final void initChat(@Nullable ChatInfo chatInfo, @Nullable IChatMsgListener iChatMsgListener) {
        this.mChatInfo = chatInfo;
        this.mIChatMsgListener = iChatMsgListener;
        this.isSocketLogin = getSocketService().isSocketLogin();
        this.chatDb.initChat(chatInfo != null ? chatInfo.getOtherUid() : 0);
        initMessageListener();
    }

    private final void initMessageListener() {
        this.imMessageListener = new ImMessageListener() { // from class: com.seven.movie.im.mvp.model.db.mrg.ChatMgr$initMessageListener$1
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
            public void loginSuccess() {
            }

            @Override // com.seven.movie.commonservice.game.listener.ImMessageListener
            public void sendMessageSuccess(@NotNull SendMessageInfo<Object> sendMessageInfo) {
                Intrinsics.checkNotNullParameter(sendMessageInfo, "sendMessageInfo");
                MsgInfo msgInfo = ChatMgr.this.getMsgInfo(sendMessageInfo.getSeq());
                if (msgInfo != null) {
                    msgInfo.setMsgId(sendMessageInfo.getMsgId());
                }
                ChatMgr.this.sendMsgSuccessData(msgInfo);
            }

            @Override // com.seven.movie.commonservice.game.listener.ImMessageListener
            public void sendMessageError(@NotNull SocketMessageInfo sendMesageInfo) {
                Intrinsics.checkNotNullParameter(sendMesageInfo, "sendMesageInfo");
                MsgInfo msgInfo = ChatMgr.this.getMsgInfo((int) sendMesageInfo.getMsgId());
                IChatMsgListener mIChatMsgListener = ChatMgr.this.getMIChatMsgListener();
                if (mIChatMsgListener != null) {
                    mIChatMsgListener.sendMsgChat(2, msgInfo);
                }
            }

            @Override // com.seven.movie.commonservice.game.listener.ImMessageListener
            public void receiveMessage(@NotNull SocketMessageInfo sendMesageInfo) {
                Intrinsics.checkNotNullParameter(sendMesageInfo, "sendMesageInfo");
                MsgInfo msgInfo = new MsgInfo(null, null, null, null, 0, 0, 0, 0L, 0, 0, null, 0, 0, 0, 0, false, 65535, null);
                msgInfo.setToUid((int) sendMesageInfo.getToUid());
                String chatId = sendMesageInfo.getChatId();
                if (chatId == null) {
                    chatId = "";
                }
                msgInfo.setChatId(chatId);
                msgInfo.setFromUid((int) sendMesageInfo.getFromUid());
                msgInfo.setMsgId((int) sendMesageInfo.getMsgId());
                String content = sendMesageInfo.getContent();
                if (content == null) {
                    content = "";
                }
                msgInfo.setContent(content);
                msgInfo.setSendTime(sendMesageInfo.getSendTime());
                msgInfo.setReadFlag(0);
                msgInfo.setVodPath(sendMesageInfo.getVodPath());
                msgInfo.setImgPath(sendMesageInfo.getImgPath());
                msgInfo.setType(sendMesageInfo.getType());
                EnterChatResult enterChatResult = ChatMgr.this.getEnterChatResult();
                msgInfo.setAvatarUrl(enterChatResult != null ? enterChatResult.getAvatarUrl() : null);
                ChatMsgHelper mChatMsgHelper = ChatMgr.this.getMChatMsgHelper();
                ChatInfo mChatInfo = ChatMgr.this.getMChatInfo();
                if (mChatMsgHelper.filterChatId(mChatInfo != null ? mChatInfo.getOtherUid() : 0, msgInfo)) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(msgInfo);
                    int filterMaxMsgId = ChatMgr.this.getMChatMsgHelper().getFilterMaxMsgId(arrayList);
                    if (ChatMgr.this.getMaxMsgId() + 1 != filterMaxMsgId) {
                        ChatMgr.this.chatNewMsg1(new MsgInfo(null, null, null, null, 0, 0, 0, 0L, 0, 0, null, 0, 0, 0, 0, false, 65535, null));
                        return;
                    }
                    ChatMgr.this.setMaxMsgId(filterMaxMsgId);
                    IChatMsgListener mIChatMsgListener = ChatMgr.this.getMIChatMsgListener();
                    if (mIChatMsgListener != null) {
                        mIChatMsgListener.newMsgChat(3, arrayList);
                    }
                    ChatMgr.this.getChatDb().addChat(arrayList);
                    ChatMgr.this.statisticalNoReadMsg(arrayList, false);
                    if (!arrayList.isEmpty()) {
                        ChatMgr chatMgr = ChatMgr.this;
                        chatMgr.setMaxMsgId(chatMgr.getMChatMsgHelper().getFilterMaxMsgId(arrayList));
                    }
                }
            }
        };
    }

    public final void enterChat() {
        ChatInfo chatInfo = this.mChatInfo;
        int i = 0;
        int otherUid = chatInfo != null ? chatInfo.getOtherUid() : 0;
        IChatMsgListener iChatMsgListener = this.mIChatMsgListener;
        if (iChatMsgListener != null) {
            iChatMsgListener.enterChat(1, null);
        }
        int maxMsgId = this.chatDb.getMaxMsgId();
        if (maxMsgId != -1) {
            i = maxMsgId;
        }
        this.mIMModelService.enterChat(otherUid, i, new NetModelCallback<EnterChatResult>() { // from class: com.seven.movie.im.mvp.model.db.mrg.ChatMgr$enterChat$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@Nullable EnterChatResult enterChatResult) {
                List<MsgInfo> list;
                ChatMgr.this.setNeedWatchMsg(true);
                IChatMsgListener mIChatMsgListener = ChatMgr.this.getMIChatMsgListener();
                if (mIChatMsgListener != null) {
                    mIChatMsgListener.isBlock(enterChatResult != null ? enterChatResult.getBlock() : false);
                }
                if (enterChatResult == null || (list = enterChatResult.fetchMsgList()) == null) {
                    list = new ArrayList<>();
                }
                ChatMgr.this.setEnterChatResult(enterChatResult);
                ChatMgr.this.setWatchMsgTimeout((enterChatResult != null ? enterChatResult.getWatchSecond() : 10) * 1000);
                ArrayList arrayList = new ArrayList();
                if (ChatMgr.this.getChatDb().hasLocalData()) {
                    arrayList.addAll(ChatMgr.this.getChatDb().queryChatAll());
                }
                arrayList.addAll(list);
                ChatMgr.this.getChatDb().addChat(list);
                ChatMgr chatMgr = ChatMgr.this;
                chatMgr.setMaxMsgId(chatMgr.getMChatMsgHelper().getFilterMaxMsgId(arrayList));
                ChatMgr chatMgr2 = ChatMgr.this;
                chatMgr2.setMinMsgId(chatMgr2.getMChatMsgHelper().getFilterMinMsgId(arrayList));
                IChatMsgListener mIChatMsgListener2 = ChatMgr.this.getMIChatMsgListener();
                if (mIChatMsgListener2 != null) {
                    mIChatMsgListener2.enterChat(3, arrayList);
                }
                ChatMgr.this.statisticalNoReadMsg(list, true);
                if (ChatMgr.this.isSocketLogin()) {
                    SocketService socketService = ChatMgr.this.getSocketService();
                    ImMessageListener imMessageListener = ChatMgr.this.getImMessageListener();
                    Intrinsics.checkNotNull(imMessageListener);
                    socketService.addListener(imMessageListener);
                    return;
                }
                ChatMgr.this.startWatchNewMsg(0);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                IChatMsgListener mIChatMsgListener = ChatMgr.this.getMIChatMsgListener();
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

    public final void chatNewMsg() {
        String str;
        EnterChatResult enterChatResult = this.enterChatResult;
        if (enterChatResult == null || (str = enterChatResult.getChatId()) == null) {
            str = "";
        }
        IChatMsgListener iChatMsgListener = this.mIChatMsgListener;
        if (iChatMsgListener != null) {
            iChatMsgListener.newMsgChat(1, null);
        }
        this.mIMModelService.chatNewMsgPage(str, this.maxMsgId, new NetModelCallback<List<MsgInfo>>() { // from class: com.seven.movie.im.mvp.model.db.mrg.ChatMgr$chatNewMsg$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str2, String str3) {
                NetModelCallback.CC.$default$onFail(this, str2, str3);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str2) {
                IChatMsgListener mIChatMsgListener = ChatMgr.this.getMIChatMsgListener();
                if (mIChatMsgListener != null) {
                    mIChatMsgListener.newMsgChat(2, null);
                }
                ChatMgr.this.cycleChatNewMsg();
            }

            public void onSuccess(@Nullable List<MsgInfo> list) {
                if (list != null) {
                    for (MsgInfo msgInfo : list) {
                        EnterChatResult enterChatResult2 = ChatMgr.this.getEnterChatResult();
                        msgInfo.setAvatarUrl(enterChatResult2 != null ? enterChatResult2.getAvatarUrl() : null);
                    }
                }
                IChatMsgListener mIChatMsgListener = ChatMgr.this.getMIChatMsgListener();
                if (mIChatMsgListener != null) {
                    mIChatMsgListener.newMsgChat(3, list);
                }
                ChatMgr.this.getChatDb().addChat(list);
                boolean z = false;
                ChatMgr.this.statisticalNoReadMsg(list, false);
                if (list == null || list.isEmpty()) {
                    z = true;
                }
                if (!z) {
                    ChatMgr chatMgr = ChatMgr.this;
                    chatMgr.setMaxMsgId(chatMgr.getMChatMsgHelper().getFilterMaxMsgId(list));
                }
                ChatMgr.this.cycleChatNewMsg();
            }
        });
    }

    public final void chatNewMsg1(@Nullable final MsgInfo msgInfo) {
        String str;
        EnterChatResult enterChatResult = this.enterChatResult;
        if (enterChatResult == null || (str = enterChatResult.getChatId()) == null) {
            str = "";
        }
        this.mIMModelService.chatNewMsgPage(str, this.maxMsgId, new NetModelCallback<List<MsgInfo>>() { // from class: com.seven.movie.im.mvp.model.db.mrg.ChatMgr$chatNewMsg1$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str2) {
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str2, String str3) {
                NetModelCallback.CC.$default$onFail(this, str2, str3);
            }

            public void onSuccess(@Nullable List<MsgInfo> list) {
                IChatMsgListener mIChatMsgListener;
                if (list != null) {
                    for (MsgInfo msgInfo2 : list) {
                        EnterChatResult enterChatResult2 = ChatMgr.this.getEnterChatResult();
                        msgInfo2.setAvatarUrl(enterChatResult2 != null ? enterChatResult2.getAvatarUrl() : null);
                    }
                }
                MsgInfo msgInfo3 = msgInfo;
                boolean z = false;
                int msgId = msgInfo3 != null ? msgInfo3.getMsgId() : 0;
                if (!(msgId == 0 || (mIChatMsgListener = ChatMgr.this.getMIChatMsgListener()) == null)) {
                    mIChatMsgListener.removeMsgChat(msgId);
                }
                IChatMsgListener mIChatMsgListener2 = ChatMgr.this.getMIChatMsgListener();
                if (mIChatMsgListener2 != null) {
                    mIChatMsgListener2.newMsgChat(3, list);
                }
                ChatMgr.this.getChatDb().addChat(list);
                ChatMgr.this.statisticalNoReadMsg(list, false);
                if (list == null || list.isEmpty()) {
                    z = true;
                }
                if (!z) {
                    ChatMgr chatMgr = ChatMgr.this;
                    if (msgId == 0) {
                        msgId = chatMgr.getMChatMsgHelper().getFilterMaxMsgId(list);
                    }
                    chatMgr.setMaxMsgId(msgId);
                }
            }
        });
    }

    public final void cycleChatNewMsg() {
        if (this.isNeedWatchMsg) {
            this.watchMsgHandler.postDelayed(this.watchNewMsgRunnable, this.watchMsgTimeout);
        }
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/db/mrg/ChatMgr$WatchNewMsgRunnable;", "Ljava/lang/Runnable;", "(Lcom/seven/movie/im/mvp/model/db/mrg/ChatMgr;)V", "run", "", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.im.mvp.model.db.mrg.ChatMgr$WatchNewMsgRunnable */
    /* loaded from: classes13.dex */
    public final class WatchNewMsgRunnable implements Runnable {
        public WatchNewMsgRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ChatMgr.this.chatNewMsg();
        }
    }

    public final void watchChatMsg() {
        String str;
        EnterChatResult enterChatResult = this.enterChatResult;
        if (enterChatResult == null || (str = enterChatResult.getChatId()) == null) {
            str = "";
        }
        IChatMsgListener iChatMsgListener = this.mIChatMsgListener;
        if (iChatMsgListener != null) {
            iChatMsgListener.newMsgChat(1, null);
        }
        this.mIMModelService.watchChatMsg(str, this.maxMsgId, new NetModelCallback<List<MsgInfo>>() { // from class: com.seven.movie.im.mvp.model.db.mrg.ChatMgr$watchChatMsg$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str2, String str3) {
                NetModelCallback.CC.$default$onFail(this, str2, str3);
            }

            public void onSuccess(@Nullable List<MsgInfo> list) {
                IChatMsgListener mIChatMsgListener = ChatMgr.this.getMIChatMsgListener();
                if (mIChatMsgListener != null) {
                    mIChatMsgListener.newMsgChat(3, list);
                }
                if (!(list == null || list.isEmpty())) {
                    ChatMgr chatMgr = ChatMgr.this;
                    chatMgr.setMaxMsgId(chatMgr.getMChatMsgHelper().getFilterMaxMsgId(list));
                }
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str2) {
                IChatMsgListener mIChatMsgListener = ChatMgr.this.getMIChatMsgListener();
                if (mIChatMsgListener != null) {
                    mIChatMsgListener.newMsgChat(2, null);
                }
            }
        });
    }

    public final void chatOldMsg() {
        String str;
        EnterChatResult enterChatResult = this.enterChatResult;
        if (enterChatResult == null || (str = enterChatResult.getChatId()) == null) {
            str = "";
        }
        if (!this.hasOldMsg) {
            IChatMsgListener iChatMsgListener = this.mIChatMsgListener;
            if (iChatMsgListener != null) {
                iChatMsgListener.oldMsgChat(4, null);
                return;
            }
            return;
        }
        IChatMsgListener iChatMsgListener2 = this.mIChatMsgListener;
        if (iChatMsgListener2 != null) {
            iChatMsgListener2.oldMsgChat(1, null);
        }
        this.mIMModelService.chatOldMsgPage(str, this.minMsgId, new NetModelCallback<List<MsgInfo>>() { // from class: com.seven.movie.im.mvp.model.db.mrg.ChatMgr$chatOldMsg$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str2, String str3) {
                NetModelCallback.CC.$default$onFail(this, str2, str3);
            }

            public void onSuccess(@Nullable List<MsgInfo> list) {
                String str2;
                boolean z = false;
                if ((list != null ? list.size() : 0) < 30) {
                    ChatMgr.this.setHasOldMsg(false);
                }
                if (list == null || list.isEmpty()) {
                    z = true;
                }
                if (!z) {
                    ChatMgr chatMgr = ChatMgr.this;
                    chatMgr.setMinMsgId(chatMgr.getMChatMsgHelper().getFilterMinMsgId(list));
                }
                if (list != null) {
                    for (MsgInfo msgInfo : list) {
                        EnterChatResult enterChatResult2 = ChatMgr.this.getEnterChatResult();
                        if (enterChatResult2 == null || (str2 = enterChatResult2.getAvatarUrl()) == null) {
                            str2 = "";
                        }
                        msgInfo.setAvatarUrl(str2);
                    }
                }
                ChatMgr.this.getChatDb().addChat(list);
                ChatMgr.this.statisticalNoReadMsg(list, true);
                IChatMsgListener mIChatMsgListener = ChatMgr.this.getMIChatMsgListener();
                if (mIChatMsgListener != null) {
                    mIChatMsgListener.oldMsgChat(3, list);
                }
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str2) {
                IChatMsgListener mIChatMsgListener = ChatMgr.this.getMIChatMsgListener();
                if (mIChatMsgListener != null) {
                    mIChatMsgListener.oldMsgChat(2, null);
                }
            }
        });
    }

    public final void sendMsg(@NotNull final MsgInfo msgInfo) {
        Intrinsics.checkNotNullParameter(msgInfo, "msgInfo");
        int toUid = msgInfo.getToUid();
        String content = msgInfo.getContent();
        if (content == null) {
            content = "";
        }
        IChatMsgListener iChatMsgListener = this.mIChatMsgListener;
        if (iChatMsgListener != null) {
            iChatMsgListener.sendMsgChat(1, msgInfo);
        }
        if (this.isSocketLogin) {
            sendSocketMsg(msgInfo);
        } else {
            this.mIMModelService.sendMsg(toUid, content, new NetModelCallback<Object>() { // from class: com.seven.movie.im.mvp.model.db.mrg.ChatMgr$sendMsg$1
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
                    String obj2;
                    int parseDouble;
                    if (obj != null) {
                        try {
                            obj2 = obj.toString();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        if (obj2 != null) {
                            parseDouble = (int) Double.parseDouble(obj2);
                            msgInfo.setMsgId(parseDouble);
                            ChatMgr.this.sendMsgSuccessData(msgInfo);
                        }
                    }
                    parseDouble = 0;
                    msgInfo.setMsgId(parseDouble);
                    ChatMgr.this.sendMsgSuccessData(msgInfo);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                    IChatMsgListener mIChatMsgListener = ChatMgr.this.getMIChatMsgListener();
                    if (mIChatMsgListener != null) {
                        mIChatMsgListener.sendMsgChat(2, msgInfo);
                    }
                }
            });
        }
    }

    public final void sendMsgSuccessData(@Nullable MsgInfo msgInfo) {
        ArrayList arrayList = new ArrayList();
        if (msgInfo != null) {
            msgInfo.setMsgSendStatus(2);
            arrayList.add(msgInfo);
            this.chatDb.addChat(arrayList);
            IChatMsgListener iChatMsgListener = this.mIChatMsgListener;
            if (iChatMsgListener != null) {
                iChatMsgListener.sendMsgChat(3, msgInfo);
            }
            if (this.maxMsgId + 1 != this.mChatMsgHelper.getFilterMaxMsgId(arrayList)) {
                chatNewMsg1(msgInfo);
            } else if (!arrayList.isEmpty()) {
                this.maxMsgId = this.mChatMsgHelper.getFilterMaxMsgId(arrayList);
            }
        }
    }

    public final void sendSocketMsg(@NotNull MsgInfo msgInfo) {
        Intrinsics.checkNotNullParameter(msgInfo, "msgInfo");
        int i = this.tagMsg;
        this.tagMsg = i + 1;
        msgInfo.setMsgTag(i);
        this.sendingMsgs.add(msgInfo);
        SocketService socketService = getSocketService();
        String content = msgInfo.getContent();
        if (content == null) {
            content = "";
        }
        socketService.sendMessage(content, msgInfo.getToUid(), msgInfo.getMsgTag(), this.chatType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void statisticalNoReadMsg(@Nullable List<MsgInfo> list, final boolean z) {
        String str;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        List<Integer> filterNoReadMsgIds = this.mChatMsgHelper.getFilterNoReadMsgIds(list);
        T t = filterNoReadMsgIds;
        if (filterNoReadMsgIds == null) {
            t = new ArrayList();
        }
        objectRef.element = t;
        EnterChatResult enterChatResult = this.enterChatResult;
        if (enterChatResult == null || (str = enterChatResult.getChatId()) == null) {
            str = "";
        }
        List list2 = (List) objectRef.element;
        if (!(list2 == null || list2.isEmpty())) {
            this.mIMModelService.msgRead(str, (List) objectRef.element, new NetModelCallback<Object>() { // from class: com.seven.movie.im.mvp.model.db.mrg.ChatMgr$statisticalNoReadMsg$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str2) {
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str2, String str3) {
                    NetModelCallback.CC.$default$onFail(this, str2, str3);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onSuccess(@Nullable Object obj) {
                    if (z) {
                        IMService.INSTANCE.addReadMsgCount(((List) objectRef.element).size());
                    }
                }
            });
        }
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
        this.chatDb.clear();
    }

    @Nullable
    public final MsgInfo getMsgInfo(int i) {
        ArrayList<MsgInfo> arrayList = this.sendingMsgs;
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = arrayList.iterator();
        while (true) {
            boolean z = true;
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (((MsgInfo) next).getMsgTag() != i) {
                z = false;
            }
            if (z) {
                arrayList2.add(next);
            }
        }
        if (!arrayList2.isEmpty()) {
            return (MsgInfo) arrayList2.get(0);
        }
        return null;
    }
}
