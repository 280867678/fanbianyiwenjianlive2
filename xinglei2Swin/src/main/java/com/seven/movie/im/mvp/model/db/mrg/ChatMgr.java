package com.seven.movie.im.mvp.model.db.mrg;

import android.os.Handler;
import android.os.Looper;
import com.common.use.util.TimerHandler;
import com.seven.movie.commonservice.game.listener.ImMessageListener;
import com.seven.movie.commonservice.im.bean.ChatInfo;
import com.seven.movie.commonservice.im.service.SocketService;
import com.seven.movie.im.app.service.IMChatService;
import com.seven.movie.im.app.service.IMModelLfServiceImpl;
import com.seven.movie.im.app.service.IMModelServiceImpl;
import com.seven.movie.im.mvp.model.ChatMsgHelper;
import com.seven.movie.im.mvp.model.db.ChatDB;
import com.seven.movie.im.mvp.model.db.listener.IChatMsgListener;
import com.seven.movie.im.mvp.model.db.service.IMService;
import com.seven.movie.im.mvp.model.entity.EnterChatResult;
import com.seven.movie.im.mvp.model.entity.req.MsgInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010!\n\u0002\b\u0005\u0018\u0000 |2\u00020\u0001:\u0002|}B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010d\u001a\u00020eJ\u0010\u0010f\u001a\u00020e2\b\u0010g\u001a\u0004\u0018\u00010JJ\u0006\u0010h\u001a\u00020eJ\u0006\u0010i\u001a\u00020eJ\u0006\u0010j\u001a\u00020eJ\u0006\u0010k\u001a\u00020eJ\u0010\u0010l\u001a\u0004\u0018\u00010J2\u0006\u0010m\u001a\u00020\u0003J\u001a\u0010n\u001a\u00020e2\b\u0010o\u001a\u0004\u0018\u00010%2\b\u0010p\u001a\u0004\u0018\u000101J\b\u0010q\u001a\u00020eH\u0002J\u000e\u0010r\u001a\u00020e2\u0006\u0010g\u001a\u00020JJ\u0010\u0010s\u001a\u00020e2\b\u0010g\u001a\u0004\u0018\u00010JJ\u000e\u0010t\u001a\u00020e2\u0006\u0010g\u001a\u00020JJ\u000e\u0010u\u001a\u00020e2\u0006\u0010v\u001a\u00020\u0003J\u001e\u0010w\u001a\u00020e2\u000e\u0010x\u001a\n\u0012\u0004\u0012\u00020J\u0018\u00010y2\u0006\u0010z\u001a\u00020\u0015J\u0006\u0010{\u001a\u00020eR\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u0004R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\u0015X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0017\"\u0004\b!\u0010\u0019R\u001a\u0010\"\u001a\u00020\u0015X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0017\"\u0004\b#\u0010\u0019R\u001c\u0010$\u001a\u0004\u0018\u00010%X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010*\u001a\u00020+X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001c\u00100\u001a\u0004\u0018\u000101X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001a\u00106\u001a\u000207X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001c\u0010<\u001a\u0004\u0018\u00010=X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001a\u0010B\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\f\"\u0004\bD\u0010\u0004R\u001a\u0010E\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\f\"\u0004\bG\u0010\u0004R*\u0010H\u001a\u0012\u0012\u0004\u0012\u00020J0Ij\b\u0012\u0004\u0012\u00020J`KX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u001b\u0010P\u001a\u00020Q8FX\u0002¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bR\u0010SR\u001a\u0010V\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010\f\"\u0004\bX\u0010\u0004R\u001a\u0010Y\u001a\u00020ZX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u001a\u0010_\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010\f\"\u0004\ba\u0010\u0004R\u0012\u0010b\u001a\u00060cR\u00020\u0000X\u000e¢\u0006\u0002\n\u0000¨\u0006~"}, d2 = {"Lcom/seven/movie/im/mvp/model/db/mrg/ChatMgr;", "", "chatType", "", "(I)V", "chatDb", "Lcom/seven/movie/im/mvp/model/db/ChatDB;", "getChatDb", "()Lcom/seven/movie/im/mvp/model/db/ChatDB;", "setChatDb", "(Lcom/seven/movie/im/mvp/model/db/ChatDB;)V", "getChatType", "()I", "setChatType", "enterChatResult", "Lcom/seven/movie/im/mvp/model/entity/EnterChatResult;", "getEnterChatResult", "()Lcom/seven/movie/im/mvp/model/entity/EnterChatResult;", "setEnterChatResult", "(Lcom/seven/movie/im/mvp/model/entity/EnterChatResult;)V", "hasOldMsg", "", "getHasOldMsg", "()Z", "setHasOldMsg", "(Z)V", "imMessageListener", "Lcom/seven/movie/commonservice/game/listener/ImMessageListener;", "getImMessageListener", "()Lcom/seven/movie/commonservice/game/listener/ImMessageListener;", "setImMessageListener", "(Lcom/seven/movie/commonservice/game/listener/ImMessageListener;)V", "isNeedWatchMsg", "setNeedWatchMsg", "isSocketLogin", "setSocketLogin", "mChatInfo", "Lcom/seven/movie/commonservice/im/bean/ChatInfo;", "getMChatInfo", "()Lcom/seven/movie/commonservice/im/bean/ChatInfo;", "setMChatInfo", "(Lcom/seven/movie/commonservice/im/bean/ChatInfo;)V", "mChatMsgHelper", "Lcom/seven/movie/im/mvp/model/ChatMsgHelper;", "getMChatMsgHelper", "()Lcom/seven/movie/im/mvp/model/ChatMsgHelper;", "setMChatMsgHelper", "(Lcom/seven/movie/im/mvp/model/ChatMsgHelper;)V", "mIChatMsgListener", "Lcom/seven/movie/im/mvp/model/db/listener/IChatMsgListener;", "getMIChatMsgListener", "()Lcom/seven/movie/im/mvp/model/db/listener/IChatMsgListener;", "setMIChatMsgListener", "(Lcom/seven/movie/im/mvp/model/db/listener/IChatMsgListener;)V", "mIMModelService", "Lcom/seven/movie/im/app/service/IMChatService;", "getMIMModelService", "()Lcom/seven/movie/im/app/service/IMChatService;", "setMIMModelService", "(Lcom/seven/movie/im/app/service/IMChatService;)V", "mTimerHandler", "Lcom/common/use/util/TimerHandler;", "getMTimerHandler", "()Lcom/common/use/util/TimerHandler;", "setMTimerHandler", "(Lcom/common/use/util/TimerHandler;)V", "maxMsgId", "getMaxMsgId", "setMaxMsgId", "minMsgId", "getMinMsgId", "setMinMsgId", "sendingMsgs", "Ljava/util/ArrayList;", "Lcom/seven/movie/im/mvp/model/entity/req/MsgInfo;", "Lkotlin/collections/ArrayList;", "getSendingMsgs", "()Ljava/util/ArrayList;", "setSendingMsgs", "(Ljava/util/ArrayList;)V", "socketService", "Lcom/seven/movie/commonservice/im/service/SocketService;", "getSocketService", "()Lcom/seven/movie/commonservice/im/service/SocketService;", "socketService$delegate", "Lkotlin/Lazy;", "tagMsg", "getTagMsg", "setTagMsg", "watchMsgHandler", "Landroid/os/Handler;", "getWatchMsgHandler", "()Landroid/os/Handler;", "setWatchMsgHandler", "(Landroid/os/Handler;)V", "watchMsgTimeout", "getWatchMsgTimeout", "setWatchMsgTimeout", "watchNewMsgRunnable", "Lcom/seven/movie/im/mvp/model/db/mrg/ChatMgr$WatchNewMsgRunnable;", "chatNewMsg", "", "chatNewMsg1", "msgInfo", "chatOldMsg", "clear", "cycleChatNewMsg", "enterChat", "getMsgInfo", "msgTag", "initChat", "chatInfo", "chatMsgListener", "initMessageListener", "sendMsg", "sendMsgSuccessData", "sendSocketMsg", "startWatchNewMsg", "watchMsgType", "statisticalNoReadMsg", "data", "", "hasRecordCount", "watchChatMsg", "Companion", "WatchNewMsgRunnable", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ChatMgr {
    public static final Companion Companion = new Companion();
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
    private boolean hasOldMsg = true;
    @Nullable
    private ImMessageListener imMessageListener;
    private boolean isNeedWatchMsg;
    private boolean isSocketLogin;
    @Nullable
    private ChatInfo mChatInfo;
    @NotNull
    private ChatMsgHelper mChatMsgHelper = new ChatMsgHelper();
    @Nullable
    private IChatMsgListener mIChatMsgListener;
    @NotNull
    private IMChatService mIMModelService;
    @Nullable
    private TimerHandler mTimerHandler;
    private int maxMsgId;
    private int minMsgId;
    @NotNull
    private ArrayList<MsgInfo> sendingMsgs = new ArrayList();
    @NotNull
    private final Lazy socketService$delegate = LazyKt.lazy(ChatMgr$socketService$2.INSTANCE);
    private int tagMsg = 1000;
    @NotNull
    private Handler watchMsgHandler = new Handler(Looper.getMainLooper());
    private int watchMsgTimeout = 10000;
    private WatchNewMsgRunnable watchNewMsgRunnable = new WatchNewMsgRunnable();

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/seven/movie/im/mvp/model/db/mrg/ChatMgr$Companion;", "", "()V", "IM_CHAT_KEY", "", "IM_CHAT_KEY_INDEX", "LF_IM_CHAT_KEY", "LF_IM_CHAT_KEY_INDEX", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/seven/movie/im/mvp/model/db/mrg/ChatMgr$WatchNewMsgRunnable;", "Ljava/lang/Runnable;", "(Lcom/seven/movie/im/mvp/model/db/mrg/ChatMgr;)V", "run", "", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
    public final class WatchNewMsgRunnable implements Runnable {
        public void run() {
            ChatMgr.this.chatNewMsg();
        }
    }

    @NotNull
    public final SocketService getSocketService() {
        return (SocketService) this.socketService$delegate.getValue();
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
        this.chatDb.initChat(chatInfo != null ? chatInfo.getOtherUid() : null);
        initMessageListener();
    }

    private final void initMessageListener() {
        this.imMessageListener = new ChatMgr$initMessageListener$1(this);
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
        this.mIMModelService.enterChat(otherUid, i, new ChatMgr$enterChat$1(this));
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
        String chatId;
        IChatMsgListener iChatMsgListener;
        EnterChatResult enterChatResult = this.enterChatResult;
        if (enterChatResult != null) {
            chatId = enterChatResult.getChatId();
            if (chatId != null) {
                iChatMsgListener = this.mIChatMsgListener;
                if (iChatMsgListener != null) {
                    iChatMsgListener.newMsgChat(1, null);
                }
                this.mIMModelService.chatNewMsgPage(chatId, this.maxMsgId, new ChatMgr$chatNewMsg$1(this));
            }
        }
        chatId = "";
        iChatMsgListener = this.mIChatMsgListener;
        if (iChatMsgListener != null) {
            iChatMsgListener.newMsgChat(1, null);
        }
        this.mIMModelService.chatNewMsgPage(chatId, this.maxMsgId, new ChatMgr$chatNewMsg$1(this));
    }

    public final void chatNewMsg1(@Nullable MsgInfo msgInfo) {
        String chatId;
        EnterChatResult enterChatResult = this.enterChatResult;
        if (enterChatResult != null) {
            chatId = enterChatResult.getChatId();
            if (chatId != null) {
                this.mIMModelService.chatNewMsgPage(chatId, this.maxMsgId, new ChatMgr$chatNewMsg1$1(this, msgInfo));
            }
        }
        chatId = "";
        this.mIMModelService.chatNewMsgPage(chatId, this.maxMsgId, new ChatMgr$chatNewMsg1$1(this, msgInfo));
    }

    public final void cycleChatNewMsg() {
        if (this.isNeedWatchMsg) {
            this.watchMsgHandler.postDelayed(this.watchNewMsgRunnable, (long) this.watchMsgTimeout);
        }
    }

    public final void watchChatMsg() {
        String chatId;
        IChatMsgListener iChatMsgListener;
        EnterChatResult enterChatResult = this.enterChatResult;
        if (enterChatResult != null) {
            chatId = enterChatResult.getChatId();
            if (chatId != null) {
                iChatMsgListener = this.mIChatMsgListener;
                if (iChatMsgListener != null) {
                    iChatMsgListener.newMsgChat(1, null);
                }
                this.mIMModelService.watchChatMsg(chatId, this.maxMsgId, new ChatMgr$watchChatMsg$1(this));
            }
        }
        chatId = "";
        iChatMsgListener = this.mIChatMsgListener;
        if (iChatMsgListener != null) {
            iChatMsgListener.newMsgChat(1, null);
        }
        this.mIMModelService.watchChatMsg(chatId, this.maxMsgId, new ChatMgr$watchChatMsg$1(this));
    }

    public final void chatOldMsg() {
        String chatId;
        IChatMsgListener iChatMsgListener;
        IChatMsgListener iChatMsgListener2;
        EnterChatResult enterChatResult = this.enterChatResult;
        if (enterChatResult != null) {
            chatId = enterChatResult.getChatId();
            if (chatId != null) {
                if (this.hasOldMsg) {
                    iChatMsgListener = this.mIChatMsgListener;
                    if (iChatMsgListener != null) {
                        iChatMsgListener.oldMsgChat(4, null);
                    }
                }
                iChatMsgListener2 = this.mIChatMsgListener;
                if (iChatMsgListener2 != null) {
                    iChatMsgListener2.oldMsgChat(1, null);
                }
                this.mIMModelService.chatOldMsgPage(chatId, this.minMsgId, new ChatMgr$chatOldMsg$1(this));
                return;
            }
        }
        chatId = "";
        if (this.hasOldMsg) {
            iChatMsgListener2 = this.mIChatMsgListener;
            if (iChatMsgListener2 != null) {
                iChatMsgListener2.oldMsgChat(1, null);
            }
            this.mIMModelService.chatOldMsgPage(chatId, this.minMsgId, new ChatMgr$chatOldMsg$1(this));
            return;
        }
        iChatMsgListener = this.mIChatMsgListener;
        if (iChatMsgListener != null) {
            iChatMsgListener.oldMsgChat(4, null);
        }
    }

    public final void sendMsg(@NotNull MsgInfo msgInfo) {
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
            this.mIMModelService.sendMsg(toUid, content, new ChatMgr$sendMsg$1(this, msgInfo));
        }
    }

    public final void sendMsgSuccessData(@Nullable MsgInfo msgInfo) {
        List arrayList = new ArrayList();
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
                return;
            }
            if (arrayList.isEmpty() == null) {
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
        socketService.sendMessage(content, (long) msgInfo.getToUid(), msgInfo.getMsgTag(), this.chatType);
    }

    public final void statisticalNoReadMsg(@Nullable List<MsgInfo> list, boolean z) {
        List list2;
        Object obj;
        ObjectRef objectRef = new ObjectRef();
        list = this.mChatMsgHelper.getFilterNoReadMsgIds(list);
        if (list == null) {
            list = new ArrayList();
        }
        objectRef.element = list;
        list = this.enterChatResult;
        if (list != null) {
            list = list.getChatId();
            if (list != null) {
                list2 = (List) objectRef.element;
                if (list2 != null) {
                    if (list2.isEmpty()) {
                        obj = null;
                        if (obj == null) {
                            this.mIMModelService.msgRead(list, (List) objectRef.element, new ChatMgr$statisticalNoReadMsg$1(z, objectRef));
                        }
                    }
                }
                obj = 1;
                if (obj == null) {
                    this.mIMModelService.msgRead(list, (List) objectRef.element, new ChatMgr$statisticalNoReadMsg$1(z, objectRef));
                }
            }
        }
        list = "";
        list2 = (List) objectRef.element;
        if (list2 != null) {
            if (list2.isEmpty()) {
                obj = null;
                if (obj == null) {
                    this.mIMModelService.msgRead(list, (List) objectRef.element, new ChatMgr$statisticalNoReadMsg$1(z, objectRef));
                }
            }
        }
        obj = 1;
        if (obj == null) {
            this.mIMModelService.msgRead(list, (List) objectRef.element, new ChatMgr$statisticalNoReadMsg$1(z, objectRef));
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
        Iterable iterable = this.sendingMsgs;
        Object arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (true) {
            int i2 = 1;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((MsgInfo) next).getMsgTag() != i) {
                i2 = 0;
            }
            if (i2 != 0) {
                arrayList.add(next);
            }
        }
        return (arrayList.isEmpty() ^ 1) != 0 ? (MsgInfo) arrayList.get(0) : 0;
    }
}
