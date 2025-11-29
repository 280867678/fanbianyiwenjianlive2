package com.seven.movie.p084im.mvp.model.socket;

import android.app.Activity;
import android.os.Build;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.game.listener.ImMessageListener;
import com.seven.movie.commonservice.p071im.bean.SendMessageInfo;
import com.seven.movie.commonservice.p071im.bean.SendOrderMsgReq;
import com.seven.movie.commonservice.p071im.bean.SocketMessageInfo;
import com.seven.movie.p084im.mvp.model.socket.request.ChatMessageInfo;
import com.seven.movie.p084im.mvp.model.socket.request.LoginInfo;
import com.seven.movie.p084im.mvp.model.socket.response.ResponseLogin;
import com.seven.movie.p084im.mvp.model.socket.response.ResponseMessage;
import com.seven.movie.p084im.mvp.model.socket.response.ResponseNoLoginSendMessage;
import com.seven.movie.p084im.mvp.model.socket.response.ResponseReceiveMessage;
import com.seven.movie.p084im.mvp.model.socket.response.ResponseRecharge;
import com.seven.movie.p084im.mvp.model.socket.response.feedback.ResponseFeedBackDeleteReceiveMessage;
import com.seven.movie.p084im.mvp.model.socket.response.feedback.ResponseFeedBackReceiveMessage;
import com.seven.movie.p084im.mvp.model.socket.response.feedback.ResponseFeedBackSendMessage;
import com.seven.movie.p084im.websocket.HSocketListener;
import com.seven.movie.p084im.websocket.HSocketSendListener;
import com.seven.movie.p084im.websocket.WebSocketInfo;
import com.seven.movie.p084im.websocket.WebSocketManager;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\n\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 r2\u00020\u0001:\u0002rsB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020\u0005J\u000e\u0010T\u001a\u00020F2\u0006\u0010U\u001a\u00020FJ&\u0010V\u001a\u00020R2\u0006\u0010W\u001a\u00020F2\u0006\u0010E\u001a\u00020F2\u0006\u0010K\u001a\u00020L2\u0006\u0010X\u001a\u00020\u0011J\u0006\u0010Y\u001a\u00020\fJ\b\u0010Z\u001a\u00020RH\u0016J\u0006\u0010[\u001a\u00020RJ\u001a\u0010\\\u001a\u00020R2\u0006\u0010]\u001a\u00020^2\b\u0010_\u001a\u0004\u0018\u00010FH\u0016J\u0012\u0010`\u001a\u00020R2\b\u0010a\u001a\u0004\u0018\u00010FH\u0016J\b\u0010b\u001a\u00020RH\u0016J\u0006\u0010c\u001a\u00020RJ\u000e\u0010d\u001a\u00020R2\u0006\u0010S\u001a\u00020\u0005J\u0018\u0010e\u001a\u00020R2\u0006\u0010f\u001a\u00020g2\u0006\u0010U\u001a\u00020FH\u0002J\u001e\u0010h\u001a\u00020R2\u0006\u0010U\u001a\u00020F2\u0006\u0010i\u001a\u00020L2\u0006\u0010j\u001a\u00020^J\u0016\u0010k\u001a\u00020R2\u0006\u0010E\u001a\u00020F2\u0006\u0010i\u001a\u00020LJ\u001e\u0010l\u001a\u00020R2\u0006\u0010U\u001a\u00020F2\u0006\u0010i\u001a\u00020L2\u0006\u0010j\u001a\u00020^J\u0016\u0010m\u001a\u00020R2\u0006\u0010n\u001a\u00020o2\u0006\u0010j\u001a\u00020^J\u0018\u0010p\u001a\u00020R2\u0006\u0010U\u001a\u00020F2\u0006\u0010q\u001a\u00020^H\u0002R*\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010!\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u001b\u001a\u0004\b#\u0010$R\u001b\u0010&\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u001b\u001a\u0004\b(\u0010)R\u001b\u0010+\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010\u001b\u001a\u0004\b-\u0010.R\u001b\u00100\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010\u001b\u001a\u0004\b2\u00103R\u001b\u00105\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010\u001b\u001a\u0004\b7\u00108R\u001b\u0010:\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010\u001b\u001a\u0004\b<\u0010=R\u001a\u0010?\u001a\u00020@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001c\u0010E\u001a\u0004\u0018\u00010FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u001a\u0010K\u001a\u00020LX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010N\"\u0004\bO\u0010P¨\u0006t"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/socket/MessageManager;", "Lcom/seven/movie/im/websocket/HSocketListener;", "()V", "imMessageListeners", "Ljava/util/ArrayList;", "Lcom/seven/movie/commonservice/game/listener/ImMessageListener;", "Lkotlin/collections/ArrayList;", "getImMessageListeners", "()Ljava/util/ArrayList;", "setImMessageListeners", "(Ljava/util/ArrayList;)V", "isLogin", "", "()Z", "setLogin", "(Z)V", "messageListener", "Lcom/seven/movie/im/mvp/model/socket/MessageManager$MessageListener;", "getMessageListener", "()Lcom/seven/movie/im/mvp/model/socket/MessageManager$MessageListener;", "setMessageListener", "(Lcom/seven/movie/im/mvp/model/socket/MessageManager$MessageListener;)V", "responseFeedBackDeleteReceiveMessage", "Lcom/seven/movie/im/mvp/model/socket/response/feedback/ResponseFeedBackDeleteReceiveMessage;", "getResponseFeedBackDeleteReceiveMessage", "()Lcom/seven/movie/im/mvp/model/socket/response/feedback/ResponseFeedBackDeleteReceiveMessage;", "responseFeedBackDeleteReceiveMessage$delegate", "Lkotlin/Lazy;", "responseFeedBackReceiveMessage", "Lcom/seven/movie/im/mvp/model/socket/response/feedback/ResponseFeedBackReceiveMessage;", "getResponseFeedBackReceiveMessage", "()Lcom/seven/movie/im/mvp/model/socket/response/feedback/ResponseFeedBackReceiveMessage;", "responseFeedBackReceiveMessage$delegate", "responseFeedBackSendMessage", "Lcom/seven/movie/im/mvp/model/socket/response/feedback/ResponseFeedBackSendMessage;", "getResponseFeedBackSendMessage", "()Lcom/seven/movie/im/mvp/model/socket/response/feedback/ResponseFeedBackSendMessage;", "responseFeedBackSendMessage$delegate", "responseLogin", "Lcom/seven/movie/im/mvp/model/socket/response/ResponseLogin;", "getResponseLogin", "()Lcom/seven/movie/im/mvp/model/socket/response/ResponseLogin;", "responseLogin$delegate", "responseMessage", "Lcom/seven/movie/im/mvp/model/socket/response/ResponseMessage;", "getResponseMessage", "()Lcom/seven/movie/im/mvp/model/socket/response/ResponseMessage;", "responseMessage$delegate", "responseNoLoginSendMessage", "Lcom/seven/movie/im/mvp/model/socket/response/ResponseNoLoginSendMessage;", "getResponseNoLoginSendMessage", "()Lcom/seven/movie/im/mvp/model/socket/response/ResponseNoLoginSendMessage;", "responseNoLoginSendMessage$delegate", "responseReceiveMessage", "Lcom/seven/movie/im/mvp/model/socket/response/ResponseReceiveMessage;", "getResponseReceiveMessage", "()Lcom/seven/movie/im/mvp/model/socket/response/ResponseReceiveMessage;", "responseReceiveMessage$delegate", "responseRecharge", "Lcom/seven/movie/im/mvp/model/socket/response/ResponseRecharge;", "getResponseRecharge", "()Lcom/seven/movie/im/mvp/model/socket/response/ResponseRecharge;", "responseRecharge$delegate", "socketManager", "Lcom/seven/movie/im/mvp/model/socket/SocketManager;", "getSocketManager", "()Lcom/seven/movie/im/mvp/model/socket/SocketManager;", "setSocketManager", "(Lcom/seven/movie/im/mvp/model/socket/SocketManager;)V", "token", "", "getToken", "()Ljava/lang/String;", "setToken", "(Ljava/lang/String;)V", "userId", "", "getUserId", "()J", "setUserId", "(J)V", "addImListener", "", "imMessageListener", "getPingMessage", "text", "init", "webSocketAddress", "messageManager", "isSocketLogin", "onConnect", "onConnectDisconnect", "onError", "errorCode", "", "errorMsg", "onMessage", EventBusHub.RED.MESSAGE, "onReconnect", "removeAllListener", "removeImListener", "responseData", "cmd", "", "sendLFMessage", "toUid", "msgId", "sendLoginMessage", "sendMessage", "sendWorkOrderMessage", "sendOrderMsgReq", "Lcom/seven/movie/commonservice/im/bean/SendOrderMsgReq;", "webSocketSendMessage", "seqId", "Companion", "MessageListener", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.model.socket.MessageManager */
/* loaded from: classes13.dex */
public final class MessageManager implements HSocketListener {
    public static final Companion Companion = new Companion(null);
    @NotNull
    public static final String ERROR_CODE_LOGIN_IM_MAINTAIN = "2066";
    @NotNull
    public static final String ERROR_CODE_LOGIN_TOKEN = "1";
    @NotNull
    public static final String ERROR_CODE_SEND_MESSAGE_BLACKLIST_ERROR = "2080";
    @NotNull
    public static final String ERROR_CODE_SEND_MESSAGE_ERROR = "2064";
    private boolean isLogin;
    @Nullable
    private MessageListener messageListener;
    @Nullable
    private String token;
    private long userId;
    @NotNull
    private SocketManager socketManager = new SocketManager();
    @NotNull
    private ArrayList<ImMessageListener> imMessageListeners = new ArrayList<>();
    private final Lazy responseLogin$delegate = LazyKt.lazy(MessageManager$responseLogin$2.INSTANCE);
    private final Lazy responseNoLoginSendMessage$delegate = LazyKt.lazy(MessageManager$responseNoLoginSendMessage$2.INSTANCE);
    private final Lazy responseMessage$delegate = LazyKt.lazy(MessageManager$responseMessage$2.INSTANCE);
    private final Lazy responseReceiveMessage$delegate = LazyKt.lazy(MessageManager$responseReceiveMessage$2.INSTANCE);
    private final Lazy responseRecharge$delegate = LazyKt.lazy(MessageManager$responseRecharge$2.INSTANCE);
    private final Lazy responseFeedBackReceiveMessage$delegate = LazyKt.lazy(MessageManager$responseFeedBackReceiveMessage$2.INSTANCE);
    private final Lazy responseFeedBackSendMessage$delegate = LazyKt.lazy(MessageManager$responseFeedBackSendMessage$2.INSTANCE);
    private final Lazy responseFeedBackDeleteReceiveMessage$delegate = LazyKt.lazy(MessageManager$responseFeedBackDeleteReceiveMessage$2.INSTANCE);

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/socket/MessageManager$MessageListener;", "", "loginTokenError", "", "refreshUserInfo", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.im.mvp.model.socket.MessageManager$MessageListener */
    /* loaded from: classes13.dex */
    public interface MessageListener {
        void loginTokenError();

        void refreshUserInfo();
    }

    private final ResponseFeedBackDeleteReceiveMessage getResponseFeedBackDeleteReceiveMessage() {
        return (ResponseFeedBackDeleteReceiveMessage) this.responseFeedBackDeleteReceiveMessage$delegate.getValue();
    }

    private final ResponseFeedBackReceiveMessage getResponseFeedBackReceiveMessage() {
        return (ResponseFeedBackReceiveMessage) this.responseFeedBackReceiveMessage$delegate.getValue();
    }

    private final ResponseFeedBackSendMessage getResponseFeedBackSendMessage() {
        return (ResponseFeedBackSendMessage) this.responseFeedBackSendMessage$delegate.getValue();
    }

    private final ResponseLogin getResponseLogin() {
        return (ResponseLogin) this.responseLogin$delegate.getValue();
    }

    private final ResponseMessage getResponseMessage() {
        return (ResponseMessage) this.responseMessage$delegate.getValue();
    }

    private final ResponseNoLoginSendMessage getResponseNoLoginSendMessage() {
        return (ResponseNoLoginSendMessage) this.responseNoLoginSendMessage$delegate.getValue();
    }

    private final ResponseReceiveMessage getResponseReceiveMessage() {
        return (ResponseReceiveMessage) this.responseReceiveMessage$delegate.getValue();
    }

    private final ResponseRecharge getResponseRecharge() {
        return (ResponseRecharge) this.responseRecharge$delegate.getValue();
    }

    @NotNull
    public final SocketManager getSocketManager() {
        return this.socketManager;
    }

    public final void setSocketManager(@NotNull SocketManager socketManager) {
        Intrinsics.checkNotNullParameter(socketManager, "<set-?>");
        this.socketManager = socketManager;
    }

    @Nullable
    public final MessageListener getMessageListener() {
        return this.messageListener;
    }

    public final void setMessageListener(@Nullable MessageListener messageListener) {
        this.messageListener = messageListener;
    }

    @NotNull
    public final ArrayList<ImMessageListener> getImMessageListeners() {
        return this.imMessageListeners;
    }

    public final void setImMessageListeners(@NotNull ArrayList<ImMessageListener> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.imMessageListeners = arrayList;
    }

    public final boolean isLogin() {
        return this.isLogin;
    }

    public final void setLogin(boolean z) {
        this.isLogin = z;
    }

    @Nullable
    public final String getToken() {
        return this.token;
    }

    public final void setToken(@Nullable String str) {
        this.token = str;
    }

    public final long getUserId() {
        return this.userId;
    }

    public final void setUserId(long j) {
        this.userId = j;
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/socket/MessageManager$Companion;", "", "()V", "ERROR_CODE_LOGIN_IM_MAINTAIN", "", "ERROR_CODE_LOGIN_TOKEN", "ERROR_CODE_SEND_MESSAGE_BLACKLIST_ERROR", "ERROR_CODE_SEND_MESSAGE_ERROR", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.im.mvp.model.socket.MessageManager$Companion */
    /* loaded from: classes13.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void init(@NotNull String webSocketAddress, @NotNull String token, long j, @NotNull MessageListener messageManager) {
        boolean startsWith$default;
        Intrinsics.checkNotNullParameter(webSocketAddress, "webSocketAddress");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        this.messageListener = messageManager;
        this.token = token;
        this.userId = j;
        if (Build.VERSION.SDK_INT < 24) {
            startsWith$default = StringsKt__StringsJVMKt.startsWith$default(webSocketAddress, "wss", false, 2, null);
            if (startsWith$default) {
                webSocketAddress = StringsKt__StringsJVMKt.replaceFirst$default(webSocketAddress, "wss", "ws", false, 4, (Object) null);
            }
        }
        WebSocketManager.INSTANCE.initServer(new WebSocketInfo(webSocketAddress + "/touch", 0, 0L, getPingMessage(""), 6, null));
        WebSocketManager.INSTANCE.setSocketListener(this);
    }

    @Override // com.seven.movie.p084im.websocket.HSocketListener
    public void onConnect() {
        if (!TextUtils.isEmpty(this.token)) {
            String str = this.token;
            Intrinsics.checkNotNull(str);
            sendLoginMessage(str, this.userId);
            return;
        }
        MessageListener messageListener = this.messageListener;
        if (messageListener != null) {
            messageListener.loginTokenError();
        }
    }

    @Override // com.seven.movie.p084im.websocket.HSocketListener
    public void onReconnect() {
        if (!TextUtils.isEmpty(this.token)) {
            String str = this.token;
            Intrinsics.checkNotNull(str);
            sendLoginMessage(str, this.userId);
            return;
        }
        MessageListener messageListener = this.messageListener;
        if (messageListener != null) {
            messageListener.loginTokenError();
        }
    }

    public final void sendMessage(@NotNull String text, long j, int i) {
        Intrinsics.checkNotNullParameter(text, "text");
        SendMessageInfo sendMessageInfo = new SendMessageInfo();
        ChatMessageInfo chatMessageInfo = new ChatMessageInfo(j, text);
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        sendMessageInfo.setUid(sessionManager.getUserId());
        sendMessageInfo.setBody(chatMessageInfo);
        sendMessageInfo.setCmd((short) 11000);
        sendMessageInfo.setSeq(i);
        sendMessageInfo.setType((byte) 0);
        sendMessageInfo.setClientVer((short) 0);
        String json = new Gson().toJson(sendMessageInfo);
        Intrinsics.checkNotNullExpressionValue(json, "Gson().toJson(sendMessageInfo)");
        webSocketSendMessage(json, i);
    }

    public final void sendLFMessage(@NotNull String text, long j, int i) {
        Intrinsics.checkNotNullParameter(text, "text");
        SendMessageInfo sendMessageInfo = new SendMessageInfo();
        ChatMessageInfo chatMessageInfo = new ChatMessageInfo(j, text);
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        sendMessageInfo.setUid(sessionManager.getUserId());
        sendMessageInfo.setBody(chatMessageInfo);
        sendMessageInfo.setCmd(SocketManager.LF_SEND_MESSAGE);
        sendMessageInfo.setSeq(i);
        sendMessageInfo.setType((byte) 0);
        sendMessageInfo.setClientVer((short) 0);
        String json = new Gson().toJson(sendMessageInfo);
        Intrinsics.checkNotNullExpressionValue(json, "Gson().toJson(sendMessageInfo)");
        webSocketSendMessage(json, i);
    }

    public final void sendLoginMessage(@NotNull String token, long j) {
        Intrinsics.checkNotNullParameter(token, "token");
        SendMessageInfo sendMessageInfo = new SendMessageInfo();
        LoginInfo loginInfo = new LoginInfo(j, token);
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        sendMessageInfo.setUid(sessionManager.getUserId());
        sendMessageInfo.setBody(loginInfo);
        sendMessageInfo.setCmd((short) 10002);
        sendMessageInfo.setSeq(0);
        sendMessageInfo.setType((byte) 0);
        sendMessageInfo.setClientVer((short) 0);
        String json = new Gson().toJson(sendMessageInfo);
        Intrinsics.checkNotNullExpressionValue(json, "Gson().toJson(sendMessageInfo)");
        webSocketSendMessage(json, 0);
    }

    public final void sendWorkOrderMessage(@NotNull SendOrderMsgReq sendOrderMsgReq, int i) {
        Intrinsics.checkNotNullParameter(sendOrderMsgReq, "sendOrderMsgReq");
        SendMessageInfo sendMessageInfo = new SendMessageInfo();
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        sendMessageInfo.setUid(sessionManager.getUserId());
        sendMessageInfo.setBody(sendOrderMsgReq);
        sendMessageInfo.setCmd((short) 11001);
        sendMessageInfo.setSeq(i);
        sendMessageInfo.setType((byte) 0);
        sendMessageInfo.setClientVer((short) 0);
        String json = new Gson().toJson(sendMessageInfo);
        Intrinsics.checkNotNullExpressionValue(json, "Gson().toJson(sendMessageInfo)");
        webSocketSendMessage(json, i);
    }

    @NotNull
    public final String getPingMessage(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        SendMessageInfo sendMessageInfo = new SendMessageInfo();
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        sendMessageInfo.setUid(sessionManager.getUserId());
        sendMessageInfo.setBody(text);
        sendMessageInfo.setCmd((short) 10001);
        sendMessageInfo.setSeq(0);
        sendMessageInfo.setType((byte) 0);
        sendMessageInfo.setClientVer((short) 0);
        String json = new Gson().toJson(sendMessageInfo);
        Intrinsics.checkNotNullExpressionValue(json, "Gson().toJson(sendMessageInfo)");
        return json;
    }

    private final void webSocketSendMessage(String str, final int i) {
        WebSocketManager.INSTANCE.sendMsg(str, new HSocketSendListener() { // from class: com.seven.movie.im.mvp.model.socket.MessageManager$webSocketSendMessage$1
            @Override // com.seven.movie.p084im.websocket.HSocketSendListener
            public void onSuccess() {
            }

            /* JADX WARN: Type inference failed for: r15v0, types: [T, com.seven.movie.commonservice.im.bean.SocketMessageInfo] */
            @Override // com.seven.movie.p084im.websocket.HSocketSendListener
            public void onError(int i2, @Nullable String str2) {
                for (final ImMessageListener imMessageListener : MessageManager.this.getImMessageListeners()) {
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = new SocketMessageInfo(0L, 0L, 0L, null, null, 0L, 0, null, null, 511, null);
                    ((SocketMessageInfo) objectRef.element).setMsgId(i);
                    AppManager appManager = AppManager.getAppManager();
                    Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                    Activity topActivity = appManager.getTopActivity();
                    if (topActivity != null) {
                        topActivity.runOnUiThread(new Runnable() { // from class: com.seven.movie.im.mvp.model.socket.MessageManager$webSocketSendMessage$1$onError$1$2
                            @Override // java.lang.Runnable
                            public final void run() {
                                ImMessageListener.this.sendMessageError((SocketMessageInfo) objectRef.element);
                            }
                        });
                    }
                }
            }
        });
    }

    private final void responseData(short s, String str) {
        if (s == 1) {
            return;
        }
        if (s == 2) {
            getResponseLogin().responseData(str, this, this.messageListener, this.imMessageListeners);
        } else if (s != 3) {
            switch (s) {
                case 1000:
                case 1006:
                    getResponseMessage().responseData(str, this.imMessageListeners);
                    return;
                case 1001:
                case 1007:
                    getResponseReceiveMessage().responseData(str, s, this.imMessageListeners);
                    return;
                case 1002:
                    getResponseRecharge().responseData(str, this.messageListener);
                    return;
                case 1003:
                    getResponseFeedBackSendMessage().responseData(str, this.imMessageListeners);
                    return;
                case 1004:
                    getResponseFeedBackReceiveMessage().responseData(str, this.imMessageListeners);
                    return;
                case 1005:
                    getResponseFeedBackDeleteReceiveMessage().responseData(str, this.imMessageListeners);
                    return;
                default:
                    return;
            }
        } else {
            getResponseNoLoginSendMessage().responseData(this.messageListener);
        }
    }

    public final void addImListener(@NotNull ImMessageListener imMessageListener) {
        Intrinsics.checkNotNullParameter(imMessageListener, "imMessageListener");
        this.imMessageListeners.add(imMessageListener);
    }

    public final void removeImListener(@NotNull ImMessageListener imMessageListener) {
        Intrinsics.checkNotNullParameter(imMessageListener, "imMessageListener");
        this.imMessageListeners.remove(imMessageListener);
    }

    public final void removeAllListener() {
        this.imMessageListeners.clear();
    }

    public final void onConnectDisconnect() {
        WebSocketManager.INSTANCE.closeSocket();
    }

    public final boolean isSocketLogin() {
        return this.isLogin;
    }

    @Override // com.seven.movie.p084im.websocket.HSocketListener
    public void onMessage(@Nullable String str) {
        JSONObject jSONObject = new JSONObject(str);
        int i = jSONObject.getInt("seq");
        short s = (short) jSONObject.getInt("cmd");
        if (i > 0) {
            WebSocketManager.INSTANCE.deleteSendingMessage(i);
        }
        if (str == null) {
            str = "";
        }
        responseData(s, str);
    }

    @Override // com.seven.movie.p084im.websocket.HSocketListener
    public void onError(int i, @Nullable String str) {
        this.isLogin = false;
    }
}
