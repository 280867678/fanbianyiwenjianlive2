package com.seven.movie.p084im.mvp.model.socket;

import android.text.TextUtils;
import com.common.use.util.ToastUtils;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.seven.movie.commonres.utils.BytesUtils;
import com.seven.movie.commonservice.game.listener.SocketListener;
import com.seven.movie.commonservice.p071im.bean.SendMessageInfo;
import com.slzhibo.library.analytics.AopConstants;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import timber.log.Timber;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u0000 \u008b\u00012\u00020\u0001:\b\u008a\u0001\u008b\u0001\u008c\u0001\u008d\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010n\u001a\u00020o2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00010@J\b\u0010q\u001a\u00020oH\u0002J\b\u0010r\u001a\u00020oH\u0002J\u0014\u0010s\u001a\u00020t2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00010@J\u001c\u0010u\u001a\b\u0012\u0004\u0012\u00020\u00010@2\u0006\u0010c\u001a\u00020\\2\u0006\u0010h\u001a\u00020-J\f\u0010v\u001a\b\u0012\u0004\u0012\u00020\u00010@J\u0016\u0010w\u001a\u00020x2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00010@H\u0002J\u0016\u0010y\u001a\u00020\\2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00010@H\u0002J\u0006\u0010z\u001a\u00020oJ\b\u0010{\u001a\u00020oH\u0002J\b\u0010|\u001a\u00020oH\u0002J\u0006\u0010}\u001a\u00020oJ\u0016\u0010~\u001a\u00020o2\u0006\u0010c\u001a\u00020\\2\u0006\u0010h\u001a\u00020-J\u0006\u0010\u007f\u001a\u00020oJ\u0007\u0010\u0080\u0001\u001a\u00020oJ\u0007\u0010\u0081\u0001\u001a\u00020oJ\t\u0010\u0082\u0001\u001a\u00020oH\u0002J\u0015\u0010\u0083\u0001\u001a\u00020o2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00010@J\u0017\u0010\u0084\u0001\u001a\u00020o2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00010@H\u0002J\u0010\u0010\u0085\u0001\u001a\u00020o2\u0007\u0010\u0086\u0001\u001a\u00020\\J\u000f\u0010\u0087\u0001\u001a\u00020o2\u0006\u0010]\u001a\u00020^J\u0012\u0010\u0088\u0001\u001a\u00020o2\u0007\u0010\u0089\u0001\u001a\u00020-H\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\b\u0018\u00010\nR\u00020\u0000X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010#\"\u0004\b$\u0010%R\u001a\u0010&\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010#\"\u0004\b'\u0010%R\u001a\u0010(\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010#\"\u0004\b)\u0010%R\u001a\u0010*\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010#\"\u0004\b+\u0010%R\u001a\u0010,\u001a\u00020-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R \u00102\u001a\b\u0018\u000103R\u00020\u0000X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001c\u00108\u001a\u0004\u0018\u000109X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R&\u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010@0?X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR&\u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010@0?X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010B\"\u0004\bG\u0010DR\u001c\u0010H\u001a\u0004\u0018\u00010IX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR \u0010N\u001a\b\u0018\u00010OR\u00020\u0000X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u001c\u0010T\u001a\u0004\u0018\u000109X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010;\"\u0004\bV\u0010=R\u000e\u0010W\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010X\u001a\u0004\u0018\u000109X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010;\"\u0004\bZ\u0010=R\u000e\u0010[\u001a\u00020\\X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010]\u001a\u0004\u0018\u00010^X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\u001c\u0010c\u001a\u0004\u0018\u00010\\X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\u001e\u0010h\u001a\u0004\u0018\u00010-X\u0086\u000e¢\u0006\u0010\n\u0002\u0010m\u001a\u0004\bi\u0010j\"\u0004\bk\u0010l¨\u0006\u008e\u0001"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/socket/SocketManager;", "", "()V", "bufferedInputStream", "Ljava/io/BufferedInputStream;", "getBufferedInputStream", "()Ljava/io/BufferedInputStream;", "setBufferedInputStream", "(Ljava/io/BufferedInputStream;)V", "checkConnectTask", "Lcom/seven/movie/im/mvp/model/socket/SocketManager$CheckConnectTask;", "getCheckConnectTask", "()Lcom/seven/movie/im/mvp/model/socket/SocketManager$CheckConnectTask;", "setCheckConnectTask", "(Lcom/seven/movie/im/mvp/model/socket/SocketManager$CheckConnectTask;)V", "clientSocket", "Ljava/net/Socket;", "getClientSocket", "()Ljava/net/Socket;", "setClientSocket", "(Ljava/net/Socket;)V", "connectStatus", "", "getConnectStatus", "()I", "setConnectStatus", "(I)V", "inputStream", "Ljava/io/InputStream;", "getInputStream", "()Ljava/io/InputStream;", "setInputStream", "(Ljava/io/InputStream;)V", "isFirstConnect", "", "()Z", "setFirstConnect", "(Z)V", "isLogin", "setLogin", "isLoopMessage", "setLoopMessage", "isShutSocket", "setShutSocket", "lastPongSendTime", "", "getLastPongSendTime", "()J", "setLastPongSendTime", "(J)V", "loginTask", "Lcom/seven/movie/im/mvp/model/socket/SocketManager$LoginTask;", "getLoginTask", "()Lcom/seven/movie/im/mvp/model/socket/SocketManager$LoginTask;", "setLoginTask", "(Lcom/seven/movie/im/mvp/model/socket/SocketManager$LoginTask;)V", "loginTimer", "Ljava/util/Timer;", "getLoginTimer", "()Ljava/util/Timer;", "setLoginTimer", "(Ljava/util/Timer;)V", "mSendQueue", "Ljava/util/Queue;", "Lcom/seven/movie/commonservice/im/bean/SendMessageInfo;", "getMSendQueue", "()Ljava/util/Queue;", "setMSendQueue", "(Ljava/util/Queue;)V", "mSendingQueue", "getMSendingQueue", "setMSendingQueue", "outputStream", "Ljava/io/DataOutputStream;", "getOutputStream", "()Ljava/io/DataOutputStream;", "setOutputStream", "(Ljava/io/DataOutputStream;)V", "pongTask", "Lcom/seven/movie/im/mvp/model/socket/SocketManager$PongTask;", "getPongTask", "()Lcom/seven/movie/im/mvp/model/socket/SocketManager$PongTask;", "setPongTask", "(Lcom/seven/movie/im/mvp/model/socket/SocketManager$PongTask;)V", "pongTimer", "getPongTimer", "setPongTimer", "port", "reConnectTimer", "getReConnectTimer", "setReConnectTimer", "serverIp", "", "socketListener", "Lcom/seven/movie/commonservice/game/listener/SocketListener;", "getSocketListener", "()Lcom/seven/movie/commonservice/game/listener/SocketListener;", "setSocketListener", "(Lcom/seven/movie/commonservice/game/listener/SocketListener;)V", "token", "getToken", "()Ljava/lang/String;", "setToken", "(Ljava/lang/String;)V", "userId", "getUserId", "()Ljava/lang/Long;", "setUserId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "addMessage", "", "sendMessageInfo", "checkConnectTime", "checkSendingMessage", "getBodyText", "", "getLoginMessageInfo", "getPingMessageInfo", "getSendMessage", "Ljava/nio/ByteBuffer;", "getSendMessage1", "initInfo", "initLoginTimer", "initPongTimer", "initSocketClient", "loginMessage", "loginSuccess", "loopMessage", "onConnectDisconnect", "onReConnectDisconnect", "removeMessage", "sendMessage", "setIpAndPort", "tcp", "setListener", "sleep", AopConstants.TIME_KEY, "CheckConnectTask", "Companion", "LoginTask", "PongTask", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.model.socket.SocketManager */
/* loaded from: classes13.dex */
public final class SocketManager {
    public static final Companion Companion = new Companion(null);
    public static final short FEEDBACK_FEED_BACK_SEND_MESSAGE = 1003;
    public static final short FEEDBACK_SEND_MESSAGE = 11001;
    public static final short LF_SEND_MESSAGE = 11002;
    public static final short LOGIN = 10002;
    public static final short MESSAGE = 11000;
    public static final short PONG = 10001;
    public static final short RESPONSE_FEED_BACK_RECEIVE_DELETE_MESSAGE = 1005;
    public static final short RESPONSE_FEED_BACK_RECEIVE_MESSAGE = 1004;
    public static final short RESPONSE_LF_NOTICE_RECEIVE_MESSAGE = 1007;
    public static final short RESPONSE_LF_RECEIVE_MESSAGE = 1006;
    public static final short RESPONSE_LOGIN = 2;
    public static final short RESPONSE_NOTICE_SUCCESS_MESSAGE = 1002;
    public static final short RESPONSE_NO_LOGIN_SEND_MESSAGE = 3;
    public static final short RESPONSE_PONG = 1;
    public static final short RESPONSE_RECEIVE_MESSAGE = 1001;
    public static final short RESPONSE_SEND_MESSAGE = 1000;
    @Nullable
    private BufferedInputStream bufferedInputStream;
    @Nullable
    private CheckConnectTask checkConnectTask;
    @Nullable
    private Socket clientSocket;
    private int connectStatus;
    @Nullable
    private InputStream inputStream;
    private boolean isLogin;
    private boolean isShutSocket;
    private long lastPongSendTime;
    @Nullable
    private LoginTask loginTask;
    @Nullable
    private Timer loginTimer;
    @Nullable
    private DataOutputStream outputStream;
    @Nullable
    private PongTask pongTask;
    @Nullable
    private Timer pongTimer;
    private int port;
    @Nullable
    private Timer reConnectTimer;
    @Nullable
    private SocketListener socketListener;
    @Nullable
    private String token;
    @NotNull
    private Queue<SendMessageInfo<Object>> mSendQueue = new LinkedList();
    @NotNull
    private Queue<SendMessageInfo<Object>> mSendingQueue = new LinkedList();
    private String serverIp = "";
    @Nullable
    private Long userId = 0L;
    private boolean isFirstConnect = true;
    private boolean isLoopMessage = true;

    @Nullable
    public final Socket getClientSocket() {
        return this.clientSocket;
    }

    public final void setClientSocket(@Nullable Socket socket) {
        this.clientSocket = socket;
    }

    @Nullable
    public final DataOutputStream getOutputStream() {
        return this.outputStream;
    }

    public final void setOutputStream(@Nullable DataOutputStream dataOutputStream) {
        this.outputStream = dataOutputStream;
    }

    @Nullable
    public final InputStream getInputStream() {
        return this.inputStream;
    }

    public final void setInputStream(@Nullable InputStream inputStream) {
        this.inputStream = inputStream;
    }

    @Nullable
    public final BufferedInputStream getBufferedInputStream() {
        return this.bufferedInputStream;
    }

    public final void setBufferedInputStream(@Nullable BufferedInputStream bufferedInputStream) {
        this.bufferedInputStream = bufferedInputStream;
    }

    @Nullable
    public final Timer getReConnectTimer() {
        return this.reConnectTimer;
    }

    public final void setReConnectTimer(@Nullable Timer timer) {
        this.reConnectTimer = timer;
    }

    @Nullable
    public final Timer getLoginTimer() {
        return this.loginTimer;
    }

    public final void setLoginTimer(@Nullable Timer timer) {
        this.loginTimer = timer;
    }

    @Nullable
    public final Timer getPongTimer() {
        return this.pongTimer;
    }

    public final void setPongTimer(@Nullable Timer timer) {
        this.pongTimer = timer;
    }

    public final int getConnectStatus() {
        return this.connectStatus;
    }

    public final void setConnectStatus(int i) {
        this.connectStatus = i;
    }

    @NotNull
    public final Queue<SendMessageInfo<Object>> getMSendQueue() {
        return this.mSendQueue;
    }

    public final void setMSendQueue(@NotNull Queue<SendMessageInfo<Object>> queue) {
        Intrinsics.checkNotNullParameter(queue, "<set-?>");
        this.mSendQueue = queue;
    }

    @NotNull
    public final Queue<SendMessageInfo<Object>> getMSendingQueue() {
        return this.mSendingQueue;
    }

    public final void setMSendingQueue(@NotNull Queue<SendMessageInfo<Object>> queue) {
        Intrinsics.checkNotNullParameter(queue, "<set-?>");
        this.mSendingQueue = queue;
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

    @Nullable
    public final Long getUserId() {
        return this.userId;
    }

    public final void setUserId(@Nullable Long l) {
        this.userId = l;
    }

    public final long getLastPongSendTime() {
        return this.lastPongSendTime;
    }

    public final void setLastPongSendTime(long j) {
        this.lastPongSendTime = j;
    }

    @Nullable
    public final SocketListener getSocketListener() {
        return this.socketListener;
    }

    public final void setSocketListener(@Nullable SocketListener socketListener) {
        this.socketListener = socketListener;
    }

    public final boolean isFirstConnect() {
        return this.isFirstConnect;
    }

    public final void setFirstConnect(boolean z) {
        this.isFirstConnect = z;
    }

    public final boolean isLoopMessage() {
        return this.isLoopMessage;
    }

    public final void setLoopMessage(boolean z) {
        this.isLoopMessage = z;
    }

    @Nullable
    public final PongTask getPongTask() {
        return this.pongTask;
    }

    public final void setPongTask(@Nullable PongTask pongTask) {
        this.pongTask = pongTask;
    }

    @Nullable
    public final LoginTask getLoginTask() {
        return this.loginTask;
    }

    public final void setLoginTask(@Nullable LoginTask loginTask) {
        this.loginTask = loginTask;
    }

    @Nullable
    public final CheckConnectTask getCheckConnectTask() {
        return this.checkConnectTask;
    }

    public final void setCheckConnectTask(@Nullable CheckConnectTask checkConnectTask) {
        this.checkConnectTask = checkConnectTask;
    }

    public final boolean isShutSocket() {
        return this.isShutSocket;
    }

    public final void setShutSocket(boolean z) {
        this.isShutSocket = z;
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0010\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/socket/SocketManager$Companion;", "", "()V", "FEEDBACK_FEED_BACK_SEND_MESSAGE", "", "FEEDBACK_SEND_MESSAGE", "LF_SEND_MESSAGE", "LOGIN", "MESSAGE", "PONG", "RESPONSE_FEED_BACK_RECEIVE_DELETE_MESSAGE", "RESPONSE_FEED_BACK_RECEIVE_MESSAGE", "RESPONSE_LF_NOTICE_RECEIVE_MESSAGE", "RESPONSE_LF_RECEIVE_MESSAGE", "RESPONSE_LOGIN", "RESPONSE_NOTICE_SUCCESS_MESSAGE", "RESPONSE_NO_LOGIN_SEND_MESSAGE", "RESPONSE_PONG", "RESPONSE_RECEIVE_MESSAGE", "RESPONSE_SEND_MESSAGE", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.im.mvp.model.socket.SocketManager$Companion */
    /* loaded from: classes13.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setIpAndPort(@NotNull String tcp) {
        boolean contains$default;
        List split$default;
        Intrinsics.checkNotNullParameter(tcp, "tcp");
        contains$default = StringsKt__StringsKt.contains$default((CharSequence) tcp, (CharSequence) ":", false, 2, (Object) null);
        if (contains$default) {
            split$default = StringsKt__StringsKt.split$default((CharSequence) tcp, new String[]{":"}, false, 0, 6, (Object) null);
            this.serverIp = (String) split$default.get(0);
            this.port = Integer.parseInt((String) split$default.get(1));
            return;
        }
        ToastUtils.showShort("socket连接地址错误 " + tcp);
    }

    public final void addMessage(@NotNull SendMessageInfo<Object> sendMessageInfo) {
        Intrinsics.checkNotNullParameter(sendMessageInfo, "sendMessageInfo");
        this.mSendQueue.add(sendMessageInfo);
    }

    public final void loginMessage(@NotNull String token, long j) {
        Intrinsics.checkNotNullParameter(token, "token");
        this.token = token;
        this.userId = Long.valueOf(j);
    }

    public final void loopMessage() {
        new Thread(new Runnable() { // from class: com.seven.movie.im.mvp.model.socket.SocketManager$loopMessage$1
            @Override // java.lang.Runnable
            public final void run() {
                while (SocketManager.this.isLoopMessage()) {
                    if (SocketManager.this.getConnectStatus() == 2 || SocketManager.this.getConnectStatus() == 1) {
                        if ((!SocketManager.this.getMSendQueue().isEmpty()) && SocketManager.this.getOutputStream() != null) {
                            SendMessageInfo<Object> poll = SocketManager.this.getMSendQueue().poll();
                            if (poll == null) {
                                SocketManager.this.sleep(100L);
                            } else {
                                if (poll.getCmd() > 0) {
                                    poll.setLastSendTime(System.currentTimeMillis());
                                    SocketManager.this.getMSendingQueue().add(poll);
                                }
                                SocketManager.this.sendMessage(poll);
                            }
                        }
                        SocketManager.this.sleep(100L);
                    } else {
                        SocketManager.this.sleep(100L);
                    }
                }
            }
        }).start();
    }

    public final void initSocketClient() {
        try {
            this.connectStatus = 1;
            if (!TextUtils.isEmpty(this.serverIp) && this.port != 0) {
                this.clientSocket = new Socket(this.serverIp, this.port);
                Socket socket = this.clientSocket;
                if (Intrinsics.areEqual((Object) (socket != null ? Boolean.valueOf(socket.isConnected()) : null), (Object) true)) {
                    Timber.tag("kkk").mo21e("socket连接成功", new Object[0]);
                    this.connectStatus = 2;
                    Socket socket2 = this.clientSocket;
                    this.outputStream = new DataOutputStream(socket2 != null ? socket2.getOutputStream() : null);
                    Socket socket3 = this.clientSocket;
                    this.inputStream = new DataInputStream(socket3 != null ? socket3.getInputStream() : null);
                    byte[] bArr = new byte[4];
                    while (true) {
                        InputStream inputStream = this.inputStream;
                        Integer valueOf = inputStream != null ? Integer.valueOf(inputStream.read(bArr)) : null;
                        Timber.Tree tag = Timber.tag("kkk");
                        tag.mo21e("readLength:" + valueOf, new Object[0]);
                        if (valueOf != null && valueOf.intValue() == -1) {
                            onReConnectDisconnect();
                            return;
                        }
                        int byteArrayToInt = BytesUtils.byteArrayToInt(bArr);
                        if (byteArrayToInt > 51200) {
                            sleep(100L);
                        } else {
                            byte[] bArr2 = new byte[byteArrayToInt];
                            this.bufferedInputStream = new BufferedInputStream(this.inputStream, byteArrayToInt);
                            ByteBuffer allocate = ByteBuffer.allocate(byteArrayToInt);
                            int i = byteArrayToInt;
                            while (true) {
                                BufferedInputStream bufferedInputStream = this.bufferedInputStream;
                                Integer valueOf2 = bufferedInputStream != null ? Integer.valueOf(bufferedInputStream.read(bArr2)) : null;
                                Intrinsics.checkNotNull(valueOf2);
                                valueOf2.intValue();
                                if (valueOf2.intValue() <= 0) {
                                    break;
                                }
                                int length = bArr2.length;
                                allocate.put(bArr2);
                                if (length == i) {
                                    break;
                                }
                                i -= length;
                                bArr2 = new byte[byteArrayToInt];
                            }
                            SocketListener socketListener = this.socketListener;
                            if (socketListener != null) {
                                socketListener.receiveMessage(bArr2);
                            }
                            sleep(100L);
                            Timber.tag("kkk").mo21e("接收数据结束", new Object[0]);
                        }
                    }
                } else {
                    checkConnectTime();
                }
            }
        } catch (Exception e) {
            if (!this.isShutSocket) {
                onReConnectDisconnect();
                Timber.tag("kkk").mo21e("Exception", new Object[0]);
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sleep(long j) {
        try {
            Thread.sleep(j);
        } catch (InterruptedException e) {
            if (!this.isShutSocket) {
                onReConnectDisconnect();
                e.printStackTrace();
            }
        }
    }

    public final void initInfo() {
        checkConnectTime();
        initLoginTimer();
    }

    private final void checkConnectTime() {
        Timer timer = this.reConnectTimer;
        if (timer != null) {
            timer.cancel();
        }
        Timer timer2 = this.reConnectTimer;
        if (timer2 != null) {
            timer2.purge();
        }
        CheckConnectTask checkConnectTask = this.checkConnectTask;
        if (checkConnectTask != null) {
            checkConnectTask.cancel();
        }
        this.reConnectTimer = new Timer();
        this.checkConnectTask = new CheckConnectTask();
        Timer timer3 = this.reConnectTimer;
        if (timer3 != null) {
            timer3.schedule(this.checkConnectTask, this.isFirstConnect ? 1L : DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }
        if (this.isFirstConnect) {
            this.isFirstConnect = false;
        }
    }

    private final void initLoginTimer() {
        Timer timer = this.loginTimer;
        if (timer != null) {
            timer.cancel();
        }
        LoginTask loginTask = this.loginTask;
        if (loginTask != null) {
            loginTask.cancel();
        }
        this.loginTimer = new Timer();
        this.loginTask = new LoginTask();
        Timer timer2 = this.loginTimer;
        if (timer2 != null) {
            timer2.schedule(this.loginTask, 3000L, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }
    }

    private final void initPongTimer() {
        Timer timer = this.pongTimer;
        if (timer != null) {
            timer.cancel();
        }
        PongTask pongTask = this.pongTask;
        if (pongTask != null) {
            pongTask.cancel();
        }
        this.pongTimer = new Timer();
        this.pongTask = new PongTask();
        Timer timer2 = this.pongTimer;
        if (timer2 != null) {
            timer2.schedule(this.pongTask, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendMessage(SendMessageInfo<Object> sendMessageInfo) {
        try {
            this.lastPongSendTime = System.currentTimeMillis();
            DataOutputStream dataOutputStream = this.outputStream;
            if (dataOutputStream != null) {
                dataOutputStream.write(getSendMessage(sendMessageInfo).array());
            }
            DataOutputStream dataOutputStream2 = this.outputStream;
            if (dataOutputStream2 != null) {
                dataOutputStream2.flush();
            }
        } catch (IOException e) {
            if (!this.isShutSocket) {
                onReConnectDisconnect();
                e.printStackTrace();
            }
        }
    }

    private final ByteBuffer getSendMessage(SendMessageInfo<Object> sendMessageInfo) {
        byte[] bodyText = getBodyText(sendMessageInfo);
        ByteBuffer sendBuffer = ByteBuffer.allocate(bodyText.length + 13);
        sendBuffer.putInt(bodyText.length + 9);
        sendBuffer.put((byte) 0);
        sendBuffer.putShort((short) 0);
        sendBuffer.putShort(sendMessageInfo.getCmd());
        sendBuffer.putInt(sendMessageInfo.getSeq());
        sendBuffer.put(bodyText);
        Timber.Tree tag = Timber.tag("kkk");
        StringBuilder sb = new StringBuilder();
        sb.append("sendMessage = ");
        byte[] array = sendBuffer.array();
        Intrinsics.checkNotNullExpressionValue(array, "sendBuffer.array()");
        sb.append(new String(array, Charsets.UTF_8));
        tag.mo21e(sb.toString(), new Object[0]);
        Intrinsics.checkNotNullExpressionValue(sendBuffer, "sendBuffer");
        return sendBuffer;
    }

    private final String getSendMessage1(SendMessageInfo<Object> sendMessageInfo) {
        byte[] bodyText = getBodyText(sendMessageInfo);
        ByteBuffer allocate = ByteBuffer.allocate(bodyText.length + 13);
        allocate.putInt(bodyText.length + 9);
        allocate.put((byte) 0);
        allocate.putShort((short) 0);
        allocate.putShort(sendMessageInfo.getCmd());
        allocate.putInt(sendMessageInfo.getSeq());
        allocate.put(bodyText);
        Timber.Tree tag = Timber.tag("kkk");
        StringBuilder sb = new StringBuilder();
        sb.append("sendMessage = ");
        byte[] array = allocate.array();
        Intrinsics.checkNotNullExpressionValue(array, "sendBuffer.array()");
        sb.append(new String(array, Charsets.UTF_8));
        tag.mo21e(sb.toString(), new Object[0]);
        return "";
    }

    @NotNull
    public final SendMessageInfo<Object> getLoginMessageInfo(@NotNull String token, long j) {
        Intrinsics.checkNotNullParameter(token, "token");
        SendMessageInfo<Object> sendMessageInfo = new SendMessageInfo<>();
        sendMessageInfo.setBody(token);
        sendMessageInfo.setUid(j);
        sendMessageInfo.setCmd((short) 10002);
        return sendMessageInfo;
    }

    @NotNull
    public final SendMessageInfo<Object> getPingMessageInfo() {
        SendMessageInfo<Object> sendMessageInfo = new SendMessageInfo<>();
        sendMessageInfo.setCmd((short) 10001);
        return sendMessageInfo;
    }

    @NotNull
    public final byte[] getBodyText(@NotNull SendMessageInfo<Object> sendMessageInfo) {
        Intrinsics.checkNotNullParameter(sendMessageInfo, "sendMessageInfo");
        byte[] bytes = "".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkSendingMessage() {
        SocketListener socketListener;
        if (this.mSendingQueue.size() != 0) {
            int size = this.mSendingQueue.size();
            while (true) {
                size--;
                if (size >= 0) {
                    SendMessageInfo<Object> poll = this.mSendingQueue.poll();
                    Intrinsics.checkNotNullExpressionValue(poll, "mSendingQueue.poll()");
                    SendMessageInfo<Object> sendMessageInfo = poll;
                    if (System.currentTimeMillis() - sendMessageInfo.getLastSendTime() > 5000 && (socketListener = this.socketListener) != null) {
                        socketListener.sendMessageError(sendMessageInfo);
                    }
                } else {
                    return;
                }
            }
        }
    }

    public final void removeMessage(@NotNull SendMessageInfo<Object> sendMessageInfo) {
        Intrinsics.checkNotNullParameter(sendMessageInfo, "sendMessageInfo");
        Iterator<SendMessageInfo<Object>> it2 = this.mSendingQueue.iterator();
        while (it2.hasNext()) {
            if (it2.next().getSeq() == sendMessageInfo.getSeq()) {
                it2.remove();
            }
        }
    }

    private final void onReConnectDisconnect() {
        onConnectDisconnect();
        initInfo();
    }

    public final void onConnectDisconnect() {
        try {
            this.isLoopMessage = false;
            this.connectStatus = 3;
            this.isLogin = false;
            Timer timer = this.reConnectTimer;
            if (timer != null) {
                timer.cancel();
            }
            Timer timer2 = this.reConnectTimer;
            if (timer2 != null) {
                timer2.purge();
            }
            this.reConnectTimer = null;
            CheckConnectTask checkConnectTask = this.checkConnectTask;
            if (checkConnectTask != null) {
                checkConnectTask.cancel();
            }
            this.checkConnectTask = null;
            Timer timer3 = this.loginTimer;
            if (timer3 != null) {
                timer3.cancel();
            }
            Timer timer4 = this.loginTimer;
            if (timer4 != null) {
                timer4.purge();
            }
            this.loginTimer = null;
            LoginTask loginTask = this.loginTask;
            if (loginTask != null) {
                loginTask.cancel();
            }
            this.loginTask = null;
            Timer timer5 = this.pongTimer;
            if (timer5 != null) {
                timer5.cancel();
            }
            Timer timer6 = this.pongTimer;
            if (timer6 != null) {
                timer6.purge();
            }
            this.pongTimer = null;
            PongTask pongTask = this.pongTask;
            if (pongTask != null) {
                pongTask.cancel();
            }
            this.pongTask = null;
            DataOutputStream dataOutputStream = this.outputStream;
            if (dataOutputStream != null) {
                dataOutputStream.close();
            }
            this.outputStream = null;
            InputStream inputStream = this.inputStream;
            if (inputStream != null) {
                inputStream.close();
            }
            this.inputStream = null;
            Socket socket = this.clientSocket;
            if (socket != null) {
                socket.close();
            }
            this.clientSocket = null;
            Iterator<SendMessageInfo<Object>> it2 = this.mSendQueue.iterator();
            if (it2 != null) {
                while (it2.hasNext()) {
                    SendMessageInfo<Object> next = it2.next();
                    SocketListener socketListener = this.socketListener;
                    if (socketListener != null) {
                        socketListener.sendMessageError(next);
                    }
                }
                this.mSendQueue.clear();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void setListener(@NotNull SocketListener socketListener) {
        Intrinsics.checkNotNullParameter(socketListener, "socketListener");
        this.socketListener = socketListener;
    }

    public final void loginSuccess() {
        this.isLogin = true;
        initPongTimer();
        loopMessage();
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/socket/SocketManager$CheckConnectTask;", "Ljava/util/TimerTask;", "(Lcom/seven/movie/im/mvp/model/socket/SocketManager;)V", "run", "", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.im.mvp.model.socket.SocketManager$CheckConnectTask */
    /* loaded from: classes13.dex */
    public final class CheckConnectTask extends TimerTask {
        public CheckConnectTask() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Timber.tag("kkk").mo18i("CheckConnectTask", new Object[0]);
            SocketManager.this.checkSendingMessage();
            if (SocketManager.this.getConnectStatus() != 2 && SocketManager.this.getConnectStatus() != 1) {
                SocketManager.this.setLoopMessage(true);
                SocketManager.this.initSocketClient();
            }
        }
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/socket/SocketManager$LoginTask;", "Ljava/util/TimerTask;", "(Lcom/seven/movie/im/mvp/model/socket/SocketManager;)V", "run", "", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.im.mvp.model.socket.SocketManager$LoginTask */
    /* loaded from: classes13.dex */
    public final class LoginTask extends TimerTask {
        public LoginTask() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Timber.tag("kkk").mo18i("LoginTask", new Object[0]);
            if (SocketManager.this.getConnectStatus() == 2 && !SocketManager.this.isLogin()) {
                SocketManager socketManager = SocketManager.this;
                String token = socketManager.getToken();
                if (token == null) {
                    token = "";
                }
                Long userId = SocketManager.this.getUserId();
                socketManager.sendMessage(socketManager.getLoginMessageInfo(token, userId != null ? userId.longValue() : 0L));
            }
        }
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/socket/SocketManager$PongTask;", "Ljava/util/TimerTask;", "(Lcom/seven/movie/im/mvp/model/socket/SocketManager;)V", "run", "", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.im.mvp.model.socket.SocketManager$PongTask */
    /* loaded from: classes13.dex */
    public final class PongTask extends TimerTask {
        public PongTask() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Timber.tag("kkk").mo18i("PongTimer", new Object[0]);
            SocketManager.this.checkSendingMessage();
            if (System.currentTimeMillis() - SocketManager.this.getLastPongSendTime() >= 10000) {
                SocketManager socketManager = SocketManager.this;
                socketManager.sendMessage(socketManager.getPingMessageInfo());
            }
        }
    }
}
