package com.seven.movie.im.mvp.model.db.mrg;

import android.os.Handler;
import com.common.use.util.TimerHandler;
import com.seven.movie.commonservice.game.listener.ImMessageListener;
import com.seven.movie.commonservice.im.bean.SendOrderMsgReq;
import com.seven.movie.commonservice.im.service.SocketService;
import com.seven.movie.im.app.service.IMModelServiceImpl;
import com.seven.movie.im.mvp.model.ChatOrderMsgHelper;
import com.seven.movie.im.mvp.model.db.listener.IChatOrderMsgListener;
import com.seven.movie.im.mvp.model.db.service.IMService;
import com.seven.movie.im.mvp.model.entity.rep.EnterChatOrder;
import com.seven.movie.im.mvp.model.entity.rep.MsgOrderInfo;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001vB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010_\u001a\u00020`J\u0010\u0010a\u001a\u00020`2\b\u0010b\u001a\u0004\u0018\u00010?J\u0006\u0010c\u001a\u00020`J\u0006\u0010d\u001a\u00020`J\u0006\u0010e\u001a\u00020`J\u0006\u0010f\u001a\u00020`J\u0010\u0010g\u001a\u0004\u0018\u00010?2\u0006\u0010h\u001a\u000205J\u0018\u0010i\u001a\u00020`2\u0006\u0010Y\u001a\u00020Z2\b\u0010j\u001a\u0004\u0018\u00010#J\b\u0010k\u001a\u00020`H\u0002J\u000e\u0010l\u001a\u00020`2\u0006\u0010b\u001a\u00020?J\u0010\u0010m\u001a\u00020`2\b\u0010b\u001a\u0004\u0018\u00010?J\u0016\u0010n\u001a\u00020`2\u0006\u0010b\u001a\u00020?2\u0006\u0010o\u001a\u00020pJ\u0018\u0010q\u001a\u00020`2\u0006\u0010Y\u001a\u00020Z2\b\u0010j\u001a\u0004\u0018\u00010#J\u000e\u0010r\u001a\u00020`2\u0006\u0010s\u001a\u000205J\u000e\u0010t\u001a\u00020`2\u0006\u0010Y\u001a\u00020ZJ\u0006\u0010u\u001a\u00020`R\u001a\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0006\"\u0004\b\u0019\u0010\bR\u001a\u0010\u001a\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0006\"\u0004\b\u001b\u0010\bR\u001a\u0010\u001c\u001a\u00020\u001dX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\"\u001a\u0004\u0018\u00010#X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020)X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001c\u0010.\u001a\u0004\u0018\u00010/X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u00104\u001a\u000205X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001a\u0010:\u001a\u000205X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u00107\"\u0004\b<\u00109R*\u0010=\u001a\u0012\u0012\u0004\u0012\u00020?0>j\b\u0012\u0004\u0012\u00020?`@X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001b\u0010E\u001a\u00020F8FX\u0002¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bG\u0010HR\u001a\u0010K\u001a\u000205X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u00107\"\u0004\bM\u00109R\u001a\u0010N\u001a\u00020OX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u001a\u0010T\u001a\u000205X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u00107\"\u0004\bV\u00109R\u0012\u0010W\u001a\u00060XR\u00020\u0000X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010Y\u001a\u00020ZX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^¨\u0006w"}, d2 = {"Lcom/seven/movie/im/mvp/model/db/mrg/ChatOrderMgr;", "", "()V", "chatHasNewMsg", "", "getChatHasNewMsg", "()Z", "setChatHasNewMsg", "(Z)V", "enterChatResult", "Lcom/seven/movie/im/mvp/model/entity/rep/EnterChatOrder;", "getEnterChatResult", "()Lcom/seven/movie/im/mvp/model/entity/rep/EnterChatOrder;", "setEnterChatResult", "(Lcom/seven/movie/im/mvp/model/entity/rep/EnterChatOrder;)V", "hasOldMsg", "getHasOldMsg", "setHasOldMsg", "imMessageListener", "Lcom/seven/movie/commonservice/game/listener/ImMessageListener;", "getImMessageListener", "()Lcom/seven/movie/commonservice/game/listener/ImMessageListener;", "setImMessageListener", "(Lcom/seven/movie/commonservice/game/listener/ImMessageListener;)V", "isNeedWatchMsg", "setNeedWatchMsg", "isSocketLogin", "setSocketLogin", "mChatMsgHelper", "Lcom/seven/movie/im/mvp/model/ChatOrderMsgHelper;", "getMChatMsgHelper", "()Lcom/seven/movie/im/mvp/model/ChatOrderMsgHelper;", "setMChatMsgHelper", "(Lcom/seven/movie/im/mvp/model/ChatOrderMsgHelper;)V", "mIChatMsgListener", "Lcom/seven/movie/im/mvp/model/db/listener/IChatOrderMsgListener;", "getMIChatMsgListener", "()Lcom/seven/movie/im/mvp/model/db/listener/IChatOrderMsgListener;", "setMIChatMsgListener", "(Lcom/seven/movie/im/mvp/model/db/listener/IChatOrderMsgListener;)V", "mIMModelService", "Lcom/seven/movie/im/app/service/IMModelServiceImpl;", "getMIMModelService", "()Lcom/seven/movie/im/app/service/IMModelServiceImpl;", "setMIMModelService", "(Lcom/seven/movie/im/app/service/IMModelServiceImpl;)V", "mTimerHandler", "Lcom/common/use/util/TimerHandler;", "getMTimerHandler", "()Lcom/common/use/util/TimerHandler;", "setMTimerHandler", "(Lcom/common/use/util/TimerHandler;)V", "maxMsgId", "", "getMaxMsgId", "()I", "setMaxMsgId", "(I)V", "minMsgId", "getMinMsgId", "setMinMsgId", "sendingMsgs", "Ljava/util/ArrayList;", "Lcom/seven/movie/im/mvp/model/entity/rep/MsgOrderInfo;", "Lkotlin/collections/ArrayList;", "getSendingMsgs", "()Ljava/util/ArrayList;", "setSendingMsgs", "(Ljava/util/ArrayList;)V", "socketService", "Lcom/seven/movie/commonservice/im/service/SocketService;", "getSocketService", "()Lcom/seven/movie/commonservice/im/service/SocketService;", "socketService$delegate", "Lkotlin/Lazy;", "tagMsg", "getTagMsg", "setTagMsg", "watchMsgHandler", "Landroid/os/Handler;", "getWatchMsgHandler", "()Landroid/os/Handler;", "setWatchMsgHandler", "(Landroid/os/Handler;)V", "watchMsgTimeout", "getWatchMsgTimeout", "setWatchMsgTimeout", "watchNewMsgRunnable", "Lcom/seven/movie/im/mvp/model/db/mrg/ChatOrderMgr$WatchNewMsgRunnable;", "workCode", "", "getWorkCode", "()Ljava/lang/String;", "setWorkCode", "(Ljava/lang/String;)V", "chatNewMsg", "", "chatNewMsg1", "msgInfo", "chatOldMsg", "clear", "cycleChatNewMsg", "enterChat", "getMsgInfo", "msgTag", "initChat", "chatMsgListener", "initMessageListener", "sendMsg", "sendMsgSuccessData", "sendSocketMsg", "sendOrderMsgReq", "Lcom/seven/movie/commonservice/im/bean/SendOrderMsgReq;", "startChat", "startWatchNewMsg", "watchMsgType", "statisticalNoReadMsg", "watchChatMsg", "WatchNewMsgRunnable", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ChatOrderMgr {
    private boolean chatHasNewMsg;
    @Nullable
    private EnterChatOrder enterChatResult;
    private boolean hasOldMsg = true;
    @Nullable
    private ImMessageListener imMessageListener;
    private boolean isNeedWatchMsg;
    private boolean isSocketLogin;
    @NotNull
    private ChatOrderMsgHelper mChatMsgHelper = new ChatOrderMsgHelper();
    @Nullable
    private IChatOrderMsgListener mIChatMsgListener;
    @NotNull
    private IMModelServiceImpl mIMModelService = new IMModelServiceImpl();
    @Nullable
    private TimerHandler mTimerHandler;
    private int maxMsgId;
    private int minMsgId;
    @NotNull
    private ArrayList<MsgOrderInfo> sendingMsgs = new ArrayList();
    @NotNull
    private final Lazy socketService$delegate = LazyKt.lazy(ChatOrderMgr$socketService$2.INSTANCE);
    private int tagMsg = 1000;
    @NotNull
    private Handler watchMsgHandler = new Handler();
    private int watchMsgTimeout = 10000;
    private WatchNewMsgRunnable watchNewMsgRunnable = new WatchNewMsgRunnable();
    @NotNull
    private String workCode = "";

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/seven/movie/im/mvp/model/db/mrg/ChatOrderMgr$WatchNewMsgRunnable;", "Ljava/lang/Runnable;", "(Lcom/seven/movie/im/mvp/model/db/mrg/ChatOrderMgr;)V", "run", "", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
    public final class WatchNewMsgRunnable implements Runnable {
        public void run() {
            ChatOrderMgr.this.chatNewMsg();
        }
    }

    @NotNull
    public final SocketService getSocketService() {
        return (SocketService) this.socketService$delegate.getValue();
    }

    public final void watchChatMsg() {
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

    public final void startChat(@NotNull String str, @Nullable IChatOrderMsgListener iChatOrderMsgListener) {
        Intrinsics.checkNotNullParameter(str, "workCode");
        clear();
        initChat(str, iChatOrderMsgListener);
        enterChat();
    }

    public final void initChat(@NotNull String str, @Nullable IChatOrderMsgListener iChatOrderMsgListener) {
        Intrinsics.checkNotNullParameter(str, "workCode");
        this.workCode = str;
        this.mIChatMsgListener = iChatOrderMsgListener;
        this.isSocketLogin = getSocketService().isSocketLogin();
        initMessageListener();
    }

    private final void initMessageListener() {
        this.imMessageListener = new ChatOrderMgr$initMessageListener$1(this);
    }

    public final void enterChat() {
        IChatOrderMsgListener iChatOrderMsgListener = this.mIChatMsgListener;
        if (iChatOrderMsgListener != null) {
            iChatOrderMsgListener.enterChat(1, null);
        }
        this.mIMModelService.enterWorkOrderChat(this.workCode, new ChatOrderMgr$enterChat$1(this));
    }

    public final void startWatchNewMsg(int i) {
        if (i == 0) {
            chatNewMsg();
        } else if (i == 1) {
            IMService.INSTANCE.setWATCH_CHAT_MSG_TIMEOUT(this.watchMsgTimeout);
            watchChatMsg();
        }
    }

    public final void statisticalNoReadMsg(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "workCode");
        this.mIMModelService.workOrderMsgRead(str, new ChatOrderMgr$statisticalNoReadMsg$1());
    }

    public final void chatNewMsg() {
        IChatOrderMsgListener iChatOrderMsgListener = this.mIChatMsgListener;
        if (iChatOrderMsgListener != null) {
            iChatOrderMsgListener.newMsgChat(1, null);
        }
        this.mIMModelService.chatOrderNewMsgPage(this.workCode, this.maxMsgId, new ChatOrderMgr$chatNewMsg$1(this));
    }

    public final void chatNewMsg1(@Nullable MsgOrderInfo msgOrderInfo) {
        IChatOrderMsgListener iChatOrderMsgListener = this.mIChatMsgListener;
        if (iChatOrderMsgListener != null) {
            iChatOrderMsgListener.newMsgChat(1, null);
        }
        this.mIMModelService.chatOrderNewMsgPage(this.workCode, this.maxMsgId, new ChatOrderMgr$chatNewMsg1$1(this, msgOrderInfo));
    }

    public final void cycleChatNewMsg() {
        if (this.isNeedWatchMsg) {
            this.watchMsgHandler.postDelayed(this.watchNewMsgRunnable, (long) this.watchMsgTimeout);
        }
    }

    public final void chatOldMsg() {
        IChatOrderMsgListener iChatOrderMsgListener;
        if (this.hasOldMsg) {
            iChatOrderMsgListener = this.mIChatMsgListener;
            if (iChatOrderMsgListener != null) {
                iChatOrderMsgListener.oldMsgChat(1, null);
            }
            this.mIMModelService.chatOrderOldMsgPage(this.workCode, this.minMsgId, new ChatOrderMgr$chatOldMsg$1(this));
            return;
        }
        iChatOrderMsgListener = this.mIChatMsgListener;
        if (iChatOrderMsgListener != null) {
            iChatOrderMsgListener.oldMsgChat(4, null);
        }
    }

    public final void sendMsg(@NotNull MsgOrderInfo msgOrderInfo) {
        Intrinsics.checkNotNullParameter(msgOrderInfo, "msgInfo");
        SendOrderMsgReq sendOrderMsgReq = new SendOrderMsgReq();
        String content = msgOrderInfo.getContent();
        if (content == null) {
            content = "";
        }
        sendOrderMsgReq.setContent(content);
        sendOrderMsgReq.setImgPath(msgOrderInfo.getImgPath());
        sendOrderMsgReq.setType(msgOrderInfo.getType());
        sendOrderMsgReq.setVodPath(msgOrderInfo.getVodPath());
        sendOrderMsgReq.setWorkCode(msgOrderInfo.getWorkCode());
        IChatOrderMsgListener iChatOrderMsgListener = this.mIChatMsgListener;
        if (iChatOrderMsgListener != null) {
            iChatOrderMsgListener.sendMsgChat(1, msgOrderInfo);
        }
        if (this.isSocketLogin) {
            sendSocketMsg(msgOrderInfo, sendOrderMsgReq);
        } else {
            this.mIMModelService.sendOrderMsg(sendOrderMsgReq, new ChatOrderMgr$sendMsg$1(this, msgOrderInfo));
        }
    }

    public final void sendMsgSuccessData(@Nullable MsgOrderInfo msgOrderInfo) {
        Object arrayList = new ArrayList();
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
                return;
            }
            if (arrayList.isEmpty() == null) {
                this.maxMsgId = this.mChatMsgHelper.getFilterMaxMsgId(arrayList);
            }
        }
    }

    public final void sendSocketMsg(@NotNull MsgOrderInfo msgOrderInfo, @NotNull SendOrderMsgReq sendOrderMsgReq) {
        Intrinsics.checkNotNullParameter(msgOrderInfo, "msgInfo");
        Intrinsics.checkNotNullParameter(sendOrderMsgReq, "sendOrderMsgReq");
        int i = this.tagMsg;
        this.tagMsg = i + 1;
        msgOrderInfo.setMsgTag(i);
        getSocketService().sendWorkOrderMessage(sendOrderMsgReq, msgOrderInfo.getMsgTag());
        this.sendingMsgs.add(msgOrderInfo);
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
        Iterable iterable = this.sendingMsgs;
        Object arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (true) {
            int i2 = 1;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((MsgOrderInfo) next).getMsgTag() != i) {
                i2 = 0;
            }
            if (i2 != 0) {
                arrayList.add(next);
            }
        }
        return (arrayList.isEmpty() ^ 1) != 0 ? (MsgOrderInfo) arrayList.get(0) : 0;
    }
}
