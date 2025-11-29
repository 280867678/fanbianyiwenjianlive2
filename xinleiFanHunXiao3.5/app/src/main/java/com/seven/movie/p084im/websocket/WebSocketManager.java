package com.seven.movie.p084im.websocket;

import android.os.Handler;
import android.os.Looper;
import com.common.use.util.TimerHandler;
import com.facebook.common.util.UriUtil;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.seven.movie.commonsdk.core.EventBusHub;
import java.net.URI;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.java_websocket.drafts.Draft_6455;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import timber.log.Timber;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u00106\u001a\u000207J\u0006\u00108\u001a\u00020\u0010J\u0006\u00109\u001a\u000207J\u0006\u0010:\u001a\u000207J\u000e\u0010;\u001a\u0002072\u0006\u0010<\u001a\u00020\u0016J\b\u0010=\u001a\u000207H\u0002J\b\u0010>\u001a\u000207H\u0002J\u000e\u0010?\u001a\u0002072\u0006\u00100\u001a\u000201J\b\u0010@\u001a\u000207H\u0016J\u001a\u0010A\u001a\u0002072\u0006\u0010B\u001a\u00020\u00162\b\u0010C\u001a\u0004\u0018\u00010DH\u0016J\u0012\u0010E\u001a\u0002072\b\u0010F\u001a\u0004\u0018\u00010DH\u0016J\b\u0010G\u001a\u000207H\u0016J\b\u0010H\u001a\u000207H\u0002J\b\u0010I\u001a\u000207H\u0002J\u0016\u0010J\u001a\u0002072\u0006\u0010K\u001a\u00020D2\u0006\u0010L\u001a\u00020\u0019R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013RN\u0010\u0014\u001a6\u0012\u0004\u0012\u00020\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00170\u0015j\u001a\u0012\u0004\u0012\u00020\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017`\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010%\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001c\u0010*\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\f\"\u0004\b,\u0010\u000eR\u001a\u0010-\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0006\"\u0004\b/\u0010\bR\u001a\u00100\u001a\u000201X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105¨\u0006M"}, m104d2 = {"Lcom/seven/movie/im/websocket/WebSocketManager;", "Lcom/seven/movie/im/websocket/HSocketListener;", "()V", "delayHandler", "Landroid/os/Handler;", "getDelayHandler", "()Landroid/os/Handler;", "setDelayHandler", "(Landroid/os/Handler;)V", "heartTimerHandler", "Lcom/common/use/util/TimerHandler;", "getHeartTimerHandler", "()Lcom/common/use/util/TimerHandler;", "setHeartTimerHandler", "(Lcom/common/use/util/TimerHandler;)V", "isWebSocketConnect", "", "()Z", "setWebSocketConnect", "(Z)V", "sendingMessage", "Ljava/util/HashMap;", "", "Lkotlin/Pair;", "", "Lcom/seven/movie/im/websocket/HSocketSendListener;", "Lkotlin/collections/HashMap;", "getSendingMessage", "()Ljava/util/HashMap;", "setSendingMessage", "(Ljava/util/HashMap;)V", "socketClient", "Lcom/seven/movie/im/websocket/HSocketClient;", "getSocketClient", "()Lcom/seven/movie/im/websocket/HSocketClient;", "setSocketClient", "(Lcom/seven/movie/im/websocket/HSocketClient;)V", "socketListener", "getSocketListener", "()Lcom/seven/movie/im/websocket/HSocketListener;", "setSocketListener", "(Lcom/seven/movie/im/websocket/HSocketListener;)V", "timerHandler", "getTimerHandler", "setTimerHandler", "uiHandler", "getUiHandler", "setUiHandler", "webSocketInfo", "Lcom/seven/movie/im/websocket/WebSocketInfo;", "getWebSocketInfo", "()Lcom/seven/movie/im/websocket/WebSocketInfo;", "setWebSocketInfo", "(Lcom/seven/movie/im/websocket/WebSocketInfo;)V", "checkMessage", "", "checkSocketConnected", "closeSocket", "connect", "deleteSendingMessage", "seq", "handHeartBeatRate", "heartBeatRate", "initServer", "onConnect", "onError", "errorCode", "errorMsg", "", "onMessage", EventBusHub.RED.MESSAGE, "onReconnect", "reconnect", "sendHartBeat", "sendMsg", UriUtil.LOCAL_CONTENT_SCHEME, "sendListener", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.websocket.WebSocketManager */
/* loaded from: classes13.dex */
public final class WebSocketManager implements HSocketListener {
    @Nullable
    private static TimerHandler heartTimerHandler;
    private static boolean isWebSocketConnect;
    @Nullable
    private static HSocketClient socketClient;
    @Nullable
    private static HSocketListener socketListener;
    @Nullable
    private static TimerHandler timerHandler;
    @NotNull
    public static WebSocketInfo webSocketInfo;
    public static final WebSocketManager INSTANCE = new WebSocketManager();
    @NotNull
    private static Handler delayHandler = new Handler();
    @NotNull
    private static Handler uiHandler = new Handler(Looper.getMainLooper());
    @NotNull
    private static HashMap<Integer, Pair<Long, HSocketSendListener>> sendingMessage = new HashMap<>();

    private WebSocketManager() {
    }

    @Nullable
    public final HSocketClient getSocketClient() {
        return socketClient;
    }

    public final void setSocketClient(@Nullable HSocketClient hSocketClient) {
        socketClient = hSocketClient;
    }

    public final boolean isWebSocketConnect() {
        return isWebSocketConnect;
    }

    public final void setWebSocketConnect(boolean z) {
        isWebSocketConnect = z;
    }

    @Nullable
    public final HSocketListener getSocketListener() {
        return socketListener;
    }

    public final void setSocketListener(@Nullable HSocketListener hSocketListener) {
        socketListener = hSocketListener;
    }

    @NotNull
    public final WebSocketInfo getWebSocketInfo() {
        WebSocketInfo webSocketInfo2 = webSocketInfo;
        if (webSocketInfo2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webSocketInfo");
        }
        return webSocketInfo2;
    }

    public final void setWebSocketInfo(@NotNull WebSocketInfo webSocketInfo2) {
        Intrinsics.checkNotNullParameter(webSocketInfo2, "<set-?>");
        webSocketInfo = webSocketInfo2;
    }

    @Nullable
    public final TimerHandler getHeartTimerHandler() {
        return heartTimerHandler;
    }

    public final void setHeartTimerHandler(@Nullable TimerHandler timerHandler2) {
        heartTimerHandler = timerHandler2;
    }

    @NotNull
    public final Handler getDelayHandler() {
        return delayHandler;
    }

    public final void setDelayHandler(@NotNull Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "<set-?>");
        delayHandler = handler;
    }

    @NotNull
    public final Handler getUiHandler() {
        return uiHandler;
    }

    public final void setUiHandler(@NotNull Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "<set-?>");
        uiHandler = handler;
    }

    @NotNull
    public final HashMap<Integer, Pair<Long, HSocketSendListener>> getSendingMessage() {
        return sendingMessage;
    }

    public final void setSendingMessage(@NotNull HashMap<Integer, Pair<Long, HSocketSendListener>> hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "<set-?>");
        sendingMessage = hashMap;
    }

    @Nullable
    public final TimerHandler getTimerHandler() {
        return timerHandler;
    }

    public final void setTimerHandler(@Nullable TimerHandler timerHandler2) {
        timerHandler = timerHandler2;
    }

    public final void initServer(@NotNull final WebSocketInfo webSocketInfo2) {
        Intrinsics.checkNotNullParameter(webSocketInfo2, "webSocketInfo");
        webSocketInfo = webSocketInfo2;
        closeSocket();
        new Thread(new Runnable() { // from class: com.seven.movie.im.websocket.WebSocketManager$initServer$1
            @Override // java.lang.Runnable
            public final void run() {
                if (WebSocketManager.INSTANCE.getSocketClient() == null) {
                    WebSocketManager.INSTANCE.setSocketClient(new HSocketClient(URI.create(WebSocketInfo.this.getServerUri()), new Draft_6455(), null, WebSocketInfo.this.getConnectTimeout()));
                }
                HSocketClient socketClient2 = WebSocketManager.INSTANCE.getSocketClient();
                if (socketClient2 != null) {
                    socketClient2.setSocketListener(WebSocketManager.INSTANCE);
                }
                WebSocketManager.INSTANCE.connect();
            }
        }).start();
    }

    public final void connect() {
        try {
            HSocketClient hSocketClient = socketClient;
            isWebSocketConnect = hSocketClient != null ? hSocketClient.connectBlocking() : false;
            Timber.Tree tag = Timber.tag("WebSocket");
            tag.mo18i("isWebSocketConnect:" + isWebSocketConnect, new Object[0]);
            new Thread(WebSocketManager$connect$1.INSTANCE).start();
        } catch (Exception e) {
            e.printStackTrace();
            HSocketListener hSocketListener = socketListener;
            if (hSocketListener != null) {
                hSocketListener.onError(99, "连接错误");
            }
            isWebSocketConnect = false;
        }
    }

    public final void sendMsg(@NotNull String content, @NotNull HSocketSendListener sendListener) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(sendListener, "sendListener");
        if (!checkSocketConnected()) {
            sendListener.onError(100, "连接关闭");
            return;
        }
        int i = new JSONObject(content).getInt("seq");
        if (i > 0) {
            sendingMessage.put(Integer.valueOf(i), new Pair<>(Long.valueOf(System.currentTimeMillis()), sendListener));
        }
        try {
            Timber.Tree tag = Timber.tag("WebSocket");
            tag.mo18i("sendMsg: " + content, new Object[0]);
            HSocketClient hSocketClient = socketClient;
            if (hSocketClient != null) {
                hSocketClient.send(content);
            }
            sendListener.onSuccess();
        } catch (Exception e) {
            e.printStackTrace();
            sendListener.onError(101, e.getMessage());
        }
    }

    public final boolean checkSocketConnected() {
        HSocketClient hSocketClient;
        HSocketClient hSocketClient2 = socketClient;
        return (hSocketClient2 == null || !hSocketClient2.isClosed()) && (hSocketClient = socketClient) != null && hSocketClient.isOpen();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void heartBeatRate() {
        Looper.prepare();
        WebSocketInfo webSocketInfo2 = webSocketInfo;
        if (webSocketInfo2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webSocketInfo");
        }
        heartTimerHandler = new TimerHandler(Integer.MAX_VALUE, webSocketInfo2.getHeartBeatRate());
        TimerHandler timerHandler2 = heartTimerHandler;
        if (timerHandler2 != null) {
            timerHandler2.setExecTimerListener(WebSocketManager$heartBeatRate$1.INSTANCE);
        }
        TimerHandler timerHandler3 = heartTimerHandler;
        if (timerHandler3 != null) {
            timerHandler3.startTime();
        }
        checkMessage();
        Looper.loop();
    }

    public final void deleteSendingMessage(int i) {
        sendingMessage.remove(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handHeartBeatRate() {
        if (!checkSocketConnected()) {
            Timber.tag("WebSocket").mo18i(" start reconnect.", new Object[0]);
            reconnect();
            return;
        }
        sendHartBeat();
    }

    private final void reconnect() {
        try {
            HSocketClient hSocketClient = socketClient;
            if (hSocketClient != null) {
                hSocketClient.setNowReconnect(true);
            }
            HSocketClient hSocketClient2 = socketClient;
            if (hSocketClient2 != null) {
                hSocketClient2.reconnect();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final void sendHartBeat() {
        WebSocketInfo webSocketInfo2 = webSocketInfo;
        if (webSocketInfo2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webSocketInfo");
        }
        sendMsg(webSocketInfo2.getHeartBeatMsg(), new HSocketSendListener() { // from class: com.seven.movie.im.websocket.WebSocketManager$sendHartBeat$1
            @Override // com.seven.movie.p084im.websocket.HSocketSendListener
            public void onError(int i, @Nullable String str) {
            }

            @Override // com.seven.movie.p084im.websocket.HSocketSendListener
            public void onSuccess() {
            }
        });
    }

    public final void closeSocket() {
        try {
            HSocketClient hSocketClient = socketClient;
            if (hSocketClient != null) {
                hSocketClient.closeBlocking();
            }
            socketClient = null;
            TimerHandler timerHandler2 = heartTimerHandler;
            if (timerHandler2 != null) {
                timerHandler2.cancelTime();
            }
            heartTimerHandler = null;
            TimerHandler timerHandler3 = timerHandler;
            if (timerHandler3 != null) {
                timerHandler3.cancelTime();
            }
            timerHandler = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void checkMessage() {
        Timber.tag("WebSocket").mo18i("checkMessage start", new Object[0]);
        timerHandler = new TimerHandler(Integer.MAX_VALUE, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        TimerHandler timerHandler2 = timerHandler;
        if (timerHandler2 != null) {
            timerHandler2.setExecTimerListener(WebSocketManager$checkMessage$1.INSTANCE);
        }
        TimerHandler timerHandler3 = timerHandler;
        if (timerHandler3 != null) {
            timerHandler3.startTime();
        }
    }

    @Override // com.seven.movie.p084im.websocket.HSocketListener
    public void onConnect() {
        HSocketListener hSocketListener = socketListener;
        if (hSocketListener != null) {
            hSocketListener.onConnect();
        }
    }

    @Override // com.seven.movie.p084im.websocket.HSocketListener
    public void onReconnect() {
        HSocketListener hSocketListener = socketListener;
        if (hSocketListener != null) {
            hSocketListener.onReconnect();
        }
    }

    @Override // com.seven.movie.p084im.websocket.HSocketListener
    public void onMessage(@Nullable String str) {
        HSocketListener hSocketListener = socketListener;
        if (hSocketListener != null) {
            hSocketListener.onMessage(str);
        }
    }

    @Override // com.seven.movie.p084im.websocket.HSocketListener
    public void onError(int i, @Nullable String str) {
        HSocketListener hSocketListener = socketListener;
        if (hSocketListener != null) {
            hSocketListener.onError(i, str);
        }
    }
}
