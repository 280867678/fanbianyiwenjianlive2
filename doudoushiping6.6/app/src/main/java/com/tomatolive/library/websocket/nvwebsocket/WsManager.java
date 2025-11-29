package com.tomatolive.library.websocket.nvwebsocket;

import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.blankj.utilcode.util.NetworkUtils;
import com.example.websocket.com.neovisionaries.p158ws.client.WebSocket;
import com.example.websocket.com.neovisionaries.p158ws.client.WebSocketAdapter;
import com.example.websocket.com.neovisionaries.p158ws.client.WebSocketException;
import com.example.websocket.com.neovisionaries.p158ws.client.WebSocketFactory;
import com.example.websocket.com.neovisionaries.p158ws.client.WebSocketFrame;
import com.tomatolive.library.TomatoLiveSDK;
import com.tomatolive.library.http.utils.EncryptUtil;
import com.tomatolive.library.model.GiftItemEntity;
import com.tomatolive.library.model.SendMessageEntity;
import com.tomatolive.library.utils.LogManager;
import com.tomatolive.library.websocket.interfaces.BackgroundSocketCallBack;
import com.tomatolive.library.websocket.interfaces.OnWebSocketStatusListener;
import com.tomatolive.library.websocket.nvwebsocket.WsManager;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p471f.C17800b;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes5.dex */
public class WsManager {
    private static final int CONNECT_TIMEOUT = 30000;
    private static final int FRAME_QUEUE_SIZE = 5;
    private static final String SEND_HEAT = "ping";
    private volatile long HEART_BEAT_TIME;
    private BackgroundSocketCallBack backgroundSocketCallBack;
    private boolean isAnimFinished;
    private boolean isClose;
    private boolean isReconnect;
    private Runnable mReconnectTask;
    private WsStatus mStatus;
    private WebSocket mWebSocket;
    private AbstractC17789b onDisDisposable;
    private AbstractC17789b onErrorDisposable;
    private Handler reConnHandler;
    private HandlerThread reConnThread;
    private AtomicInteger reconnectCount;
    private ScheduledExecutorService scheduledExecutorService;
    private String socketUrl;
    private AbstractC17789b timeOut;
    private OnWebSocketStatusListener webSocketStatusListener;
    private WsReceiver wsReceiver;
    private WsSender wsSender;

    private WsManager() {
        this.HEART_BEAT_TIME = 30000L;
        this.mStatus = WsStatus.INIT;
        this.reconnectCount = new AtomicInteger(0);
        this.socketUrl = "";
        this.isClose = false;
        this.mReconnectTask = new Runnable() { // from class: com.tomatolive.library.websocket.nvwebsocket.WsManager.1
            @Override // java.lang.Runnable
            public void run() {
                WsManager.this.closeSocket();
                try {
                    WsManager.this.mWebSocket = new WebSocketFactory().createSocket(WsManager.this.socketUrl, 30000).setFrameQueueSize(5).addListener(new WsListener()).connectAsynchronously();
                } catch (IOException e) {
                    e.printStackTrace();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        };
    }

    /* loaded from: classes5.dex */
    private static class SingletonHolder {
        private static final WsManager INSTANCE = new WsManager();

        private SingletonHolder() {
        }
    }

    public static WsManager getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public void setOnWebSocketListener(OnWebSocketStatusListener onWebSocketStatusListener) {
        this.webSocketStatusListener = onWebSocketStatusListener;
    }

    public WsStatus getSocketStatus() {
        return this.mStatus;
    }

    public void setOnBackgroundSocketCallBack(BackgroundSocketCallBack backgroundSocketCallBack) {
        this.backgroundSocketCallBack = backgroundSocketCallBack;
    }

    public void init(BackgroundSocketCallBack backgroundSocketCallBack, String str, long j) {
        try {
            if (!TextUtils.isEmpty(str)) {
                this.socketUrl = str;
            }
            this.isAnimFinished = true;
            this.isClose = false;
            this.isReconnect = false;
            this.HEART_BEAT_TIME = j;
            this.backgroundSocketCallBack = backgroundSocketCallBack;
            closeSocket();
            this.mWebSocket = new WebSocketFactory().createSocket(this.socketUrl, 30000).setFrameQueueSize(5).addListener(new WsListener()).connectAsynchronously();
            setStatus(WsStatus.CONNECTING);
            startService();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private boolean isShutdown() {
        ScheduledExecutorService scheduledExecutorService = this.scheduledExecutorService;
        return scheduledExecutorService == null || scheduledExecutorService.isShutdown();
    }

    public void shutdownTimerTask() {
        ScheduledExecutorService scheduledExecutorService = this.scheduledExecutorService;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdown();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendHeartBeat() {
        if (isShutdown()) {
            this.scheduledExecutorService = new ScheduledThreadPoolExecutor(1);
            this.scheduledExecutorService.scheduleAtFixedRate(new Runnable() { // from class: com.tomatolive.library.websocket.nvwebsocket.-$$Lambda$WsManager$WX9gjTWFof2zWHKAlqp1iK-fqCA
                @Override // java.lang.Runnable
                public final void run() {
                    WsManager.this.lambda$sendHeartBeat$0$WsManager();
                }
            }, 0L, this.HEART_BEAT_TIME, TimeUnit.MILLISECONDS);
        }
    }

    public /* synthetic */ void lambda$sendHeartBeat$0$WsManager() {
        if (this.wsSender != null && getSocketStatus() == WsStatus.CONNECT_SUCCESS) {
            this.wsSender.sendSocketMsg(SEND_HEAT);
        }
    }

    private void stopHeartBeat() {
        shutdownTimerTask();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class WsListener extends WebSocketAdapter {
        WsListener() {
        }

        @Override // com.example.websocket.com.neovisionaries.p158ws.client.WebSocketAdapter, com.example.websocket.com.neovisionaries.p158ws.client.WebSocketListener
        public void onTextMessage(WebSocket webSocket, String str) throws Exception {
            super.onTextMessage(webSocket, str);
            if (WsManager.this.wsReceiver != null) {
                String DESDecrypt = EncryptUtil.DESDecrypt(TomatoLiveSDK.getSingleton().ENCRYPT_SOCKET_KEY, str);
                WsManager.this.wsReceiver.putMsg(DESDecrypt);
                LogManager.m25256s("socket 接收：" + DESDecrypt);
            }
        }

        @Override // com.example.websocket.com.neovisionaries.p158ws.client.WebSocketAdapter, com.example.websocket.com.neovisionaries.p158ws.client.WebSocketListener
        public void onConnected(WebSocket webSocket, Map<String, List<String>> map) throws Exception {
            super.onConnected(webSocket, map);
            WsManager.this.sendHeartBeat();
            WsManager.this.setStatus(WsStatus.CONNECT_SUCCESS);
            WsManager.this.cancelReconnect();
            if (WsManager.this.webSocketStatusListener != null) {
                WsManager.this.webSocketStatusListener.onOpen(WsManager.this.isReconnect);
            }
        }

        @Override // com.example.websocket.com.neovisionaries.p158ws.client.WebSocketAdapter, com.example.websocket.com.neovisionaries.p158ws.client.WebSocketListener
        public void onConnectError(WebSocket webSocket, WebSocketException webSocketException) throws Exception {
            super.onConnectError(webSocket, webSocketException);
            WsManager.this.setStatus(WsStatus.CONNECT_FAIL);
            if (WsManager.this.webSocketStatusListener != null) {
                WsManager.this.webSocketStatusListener.onError(WsManager.this.isReconnect, webSocketException.getLocalizedMessage());
            }
            if (!WsManager.this.isClose) {
                WsManager.this.onErrorDisposable = AbstractC18590z.m15326b(2L, TimeUnit.SECONDS).m15126j(new AbstractC17773g() { // from class: com.tomatolive.library.websocket.nvwebsocket.-$$Lambda$WsManager$WsListener$l5fhFyZaPZnb4m29mc5qm02E_dU
                    @Override // io.reactivex.p468c.AbstractC17773g
                    public final void accept(Object obj) {
                        WsManager.WsListener.this.lambda$onConnectError$0$WsManager$WsListener((Long) obj);
                    }
                });
            }
        }

        public /* synthetic */ void lambda$onConnectError$0$WsManager$WsListener(Long l) throws Exception {
            WsManager.this.reconnect();
        }

        @Override // com.example.websocket.com.neovisionaries.p158ws.client.WebSocketAdapter, com.example.websocket.com.neovisionaries.p158ws.client.WebSocketListener
        public void onDisconnected(WebSocket webSocket, WebSocketFrame webSocketFrame, WebSocketFrame webSocketFrame2, boolean z) throws Exception {
            WsManager.this.setStatus(WsStatus.CONNECT_FAIL);
            if (!WsManager.this.isClose) {
                if (WsManager.this.webSocketStatusListener != null) {
                    WsManager.this.webSocketStatusListener.onError(WsManager.this.isReconnect, "onDisconnected");
                }
                WsManager.this.onDisDisposable = AbstractC18590z.m15326b(2L, TimeUnit.SECONDS).m15126j(new AbstractC17773g() { // from class: com.tomatolive.library.websocket.nvwebsocket.-$$Lambda$WsManager$WsListener$SlweQePqSHlyg_hfkgJEjF7jjVs
                    @Override // io.reactivex.p468c.AbstractC17773g
                    public final void accept(Object obj) {
                        WsManager.WsListener.this.lambda$onDisconnected$1$WsManager$WsListener((Long) obj);
                    }
                });
            } else if (WsManager.this.webSocketStatusListener != null) {
                WsManager.this.webSocketStatusListener.onClose();
            }
            super.onDisconnected(webSocket, webSocketFrame, webSocketFrame2, z);
        }

        public /* synthetic */ void lambda$onDisconnected$1$WsManager$WsListener(Long l) throws Exception {
            WsManager.this.reconnect();
        }
    }

    public void setStatus(WsStatus wsStatus) {
        this.mStatus = wsStatus;
    }

    public void reconnect() {
        if (!NetworkUtils.m60040b()) {
            this.reconnectCount.set(0);
            setStatus(WsStatus.CONNECT_FAIL);
            OnWebSocketStatusListener onWebSocketStatusListener = this.webSocketStatusListener;
            if (onWebSocketStatusListener != null) {
                onWebSocketStatusListener.reConnectCountOver();
            }
        } else if (getSocketStatus() == WsStatus.CONNECT_FAIL) {
            stopHeartBeat();
            this.reconnectCount.incrementAndGet();
            if (this.reconnectCount.get() > 1) {
                OnWebSocketStatusListener onWebSocketStatusListener2 = this.webSocketStatusListener;
                if (onWebSocketStatusListener2 != null) {
                    onWebSocketStatusListener2.reConnectCountOver();
                    return;
                }
                return;
            }
            setStatus(WsStatus.CONNECTING);
            this.isReconnect = true;
            if (this.webSocketStatusListener != null) {
                closeSocket();
                this.webSocketStatusListener.reConnecting();
            }
        }
    }

    public void reconnect(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.socketUrl = str;
        }
        if (this.timeOut == null) {
            this.timeOut = AbstractC18590z.m15326b(5L, TimeUnit.SECONDS).m15425a(C17800b.m17020b()).m15126j(new AbstractC17773g() { // from class: com.tomatolive.library.websocket.nvwebsocket.-$$Lambda$WsManager$5HjLzJx73MuV9Hy1_l0mM6A3cbk
                @Override // io.reactivex.p468c.AbstractC17773g
                public final void accept(Object obj) {
                    WsManager.this.lambda$reconnect$1$WsManager((Long) obj);
                }
            });
        }
        this.reConnHandler.post(this.mReconnectTask);
    }

    public /* synthetic */ void lambda$reconnect$1$WsManager(Long l) throws Exception {
        if (getSocketStatus() == WsStatus.CONNECTING) {
            this.reconnectCount.set(0);
            stopHeartBeat();
            setStatus(WsStatus.CONNECT_FAIL);
            OnWebSocketStatusListener onWebSocketStatusListener = this.webSocketStatusListener;
            if (onWebSocketStatusListener != null) {
                onWebSocketStatusListener.reConnectCountOver();
            }
        }
        this.timeOut = null;
    }

    private void startService() {
        if (this.wsSender == null) {
            this.wsSender = new WsSender(this);
            this.wsSender.startSendThread();
        }
        if (this.wsReceiver == null) {
            this.wsReceiver = new WsReceiver(this);
            this.wsReceiver.startReceiveThread();
        }
        HandlerThread handlerThread = this.reConnThread;
        if (handlerThread == null || !handlerThread.isAlive()) {
            this.reConnThread = new HandlerThread("reConn");
            this.reConnThread.setPriority(4);
            this.reConnThread.start();
            this.reConnHandler = new Handler(this.reConnThread.getLooper());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelReconnect() {
        this.reconnectCount.set(0);
        this.reConnHandler.removeCallbacks(this.mReconnectTask);
    }

    public void doSendMessage(String str) {
        WebSocket webSocket;
        if (str != null && (webSocket = this.mWebSocket) != null && webSocket.isOpen()) {
            try {
                LogManager.m25256s("socket 发送：" + str);
                if (TextUtils.equals(str, SEND_HEAT)) {
                    this.mWebSocket.sendText(str);
                } else {
                    this.mWebSocket.sendText(EncryptUtil.DESEncrypt(TomatoLiveSDK.getSingleton().ENCRYPT_SOCKET_KEY, str));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void closeSocket() {
        if (this.mWebSocket != null) {
            setStatus(WsStatus.CLOSE);
            this.mWebSocket.clearListeners();
            this.mWebSocket.disconnect();
            this.mWebSocket = null;
        }
    }

    public BackgroundSocketCallBack getBackgroundSocketCallBack() {
        return this.backgroundSocketCallBack;
    }

    public void setAnimFinish(boolean z) {
        this.isAnimFinished = z;
    }

    public boolean isBigAnimFinished() {
        return this.isAnimFinished;
    }

    private void closeDisposable(AbstractC17789b bVar) {
        if (bVar != null && !bVar.isDisposed()) {
            bVar.dispose();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0056, code lost:
        if (r4.webSocketStatusListener != null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0067, code lost:
        if (r4.webSocketStatusListener == null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0069, code lost:
        r4.webSocketStatusListener = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006b, code lost:
        closeSocket();
        r4.isClose = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0070, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void stopService() {
        /*
            r4 = this;
            r0 = 1
            r1 = 0
            io.reactivex.disposables.b r2 = r4.timeOut     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5b
            r4.closeDisposable(r2)     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5b
            r4.timeOut = r1     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5b
            io.reactivex.disposables.b r2 = r4.onDisDisposable     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5b
            r4.closeDisposable(r2)     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5b
            io.reactivex.disposables.b r2 = r4.onErrorDisposable     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5b
            r4.closeDisposable(r2)     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5b
            android.os.HandlerThread r2 = r4.reConnThread     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5b
            if (r2 == 0) goto L28
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5b
            r3 = 18
            if (r2 < r3) goto L23
            android.os.HandlerThread r2 = r4.reConnThread     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5b
            r2.quitSafely()     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5b
            goto L28
        L23:
            android.os.HandlerThread r2 = r4.reConnThread     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5b
            r2.quit()     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5b
        L28:
            android.os.Handler r2 = r4.reConnHandler     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5b
            if (r2 == 0) goto L33
            android.os.Handler r2 = r4.reConnHandler     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5b
            r2.removeCallbacksAndMessages(r1)     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5b
            r4.reConnHandler = r1     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5b
        L33:
            r4.stopHeartBeat()     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5b
            r4.scheduledExecutorService = r1     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5b
            com.tomatolive.library.websocket.nvwebsocket.WsSender r2 = r4.wsSender     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5b
            if (r2 == 0) goto L43
            com.tomatolive.library.websocket.nvwebsocket.WsSender r2 = r4.wsSender     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5b
            r2.stopSendThread()     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5b
            r4.wsSender = r1     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5b
        L43:
            com.tomatolive.library.websocket.nvwebsocket.WsReceiver r2 = r4.wsReceiver     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5b
            if (r2 == 0) goto L4e
            com.tomatolive.library.websocket.nvwebsocket.WsReceiver r2 = r4.wsReceiver     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5b
            r2.stopReceiveThread()     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5b
            r4.wsReceiver = r1     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5b
        L4e:
            com.tomatolive.library.websocket.interfaces.BackgroundSocketCallBack r2 = r4.backgroundSocketCallBack
            if (r2 == 0) goto L54
            r4.backgroundSocketCallBack = r1
        L54:
            com.tomatolive.library.websocket.interfaces.OnWebSocketStatusListener r2 = r4.webSocketStatusListener
            if (r2 == 0) goto L6b
            goto L69
        L59:
            r2 = move-exception
            goto L71
        L5b:
            r2 = move-exception
            r2.printStackTrace()     // Catch: java.lang.Throwable -> L59
            com.tomatolive.library.websocket.interfaces.BackgroundSocketCallBack r2 = r4.backgroundSocketCallBack
            if (r2 == 0) goto L65
            r4.backgroundSocketCallBack = r1
        L65:
            com.tomatolive.library.websocket.interfaces.OnWebSocketStatusListener r2 = r4.webSocketStatusListener
            if (r2 == 0) goto L6b
        L69:
            r4.webSocketStatusListener = r1
        L6b:
            r4.closeSocket()
            r4.isClose = r0
            return
        L71:
            com.tomatolive.library.websocket.interfaces.BackgroundSocketCallBack r3 = r4.backgroundSocketCallBack
            if (r3 == 0) goto L77
            r4.backgroundSocketCallBack = r1
        L77:
            com.tomatolive.library.websocket.interfaces.OnWebSocketStatusListener r3 = r4.webSocketStatusListener
            if (r3 == 0) goto L7d
            r4.webSocketStatusListener = r1
        L7d:
            r4.closeSocket()
            r4.isClose = r0
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tomatolive.library.websocket.nvwebsocket.WsManager.stopService():void");
    }

    public void clearAnimQueue() {
        WsReceiver wsReceiver = this.wsReceiver;
        if (wsReceiver != null) {
            wsReceiver.clearAnimQueue();
        }
    }

    public void addReceiveBigAnim(GiftItemEntity giftItemEntity) {
        WsReceiver wsReceiver = this.wsReceiver;
        if (wsReceiver != null) {
            wsReceiver.putReceiveBigAnim(giftItemEntity);
        }
    }

    public void addLocalAnim(GiftItemEntity giftItemEntity) {
        WsReceiver wsReceiver = this.wsReceiver;
        if (wsReceiver != null) {
            wsReceiver.putLocalAnimMsg(giftItemEntity);
        }
    }

    public void notifyAnim() {
        WsReceiver wsReceiver = this.wsReceiver;
        if (wsReceiver != null) {
            wsReceiver.notifyAnim();
        }
    }

    public void notifyBigAnim() {
        this.isAnimFinished = true;
        WsReceiver wsReceiver = this.wsReceiver;
        if (wsReceiver != null) {
            wsReceiver.notifyBigAnim();
        }
    }

    public void resetCount() {
        this.reconnectCount.set(0);
    }

    public void sendChatMessage(SendMessageEntity sendMessageEntity) {
        if (this.wsSender != null && sendMessageEntity != null) {
            this.wsSender.sendSocketMsg(MessageHelper.makeChatMessage(sendMessageEntity));
        }
    }

    public void sendNotifyMessage(SendMessageEntity sendMessageEntity) {
        if (this.wsSender != null && sendMessageEntity != null) {
            this.wsSender.sendSocketMsg(MessageHelper.makeNotifyMessage(sendMessageEntity));
        }
    }

    public void sendGiftMessage(SendMessageEntity sendMessageEntity) {
        if (this.wsSender != null && sendMessageEntity != null) {
            this.wsSender.sendSocketMsg(MessageHelper.makeGiftMessage(sendMessageEntity));
        }
    }

    public void sendEnterMessage(SendMessageEntity sendMessageEntity) {
        if (this.wsSender != null && sendMessageEntity != null) {
            this.wsSender.sendSocketMsg(MessageHelper.makeEnterMessage(sendMessageEntity));
        }
    }

    public void sendLeaveMessage(SendMessageEntity sendMessageEntity) {
        if (this.wsSender != null && sendMessageEntity != null) {
            this.wsSender.sendSocketMsg(MessageHelper.makeLeaveMessage(sendMessageEntity));
        }
    }

    public void sendShieldMessage(SendMessageEntity sendMessageEntity) {
        if (this.wsSender != null && sendMessageEntity != null) {
            this.wsSender.sendSocketMsg(MessageHelper.makeShieldMessage(sendMessageEntity));
        }
    }

    public void sendPostIntervalMessage(SendMessageEntity sendMessageEntity) {
        if (this.wsSender != null && sendMessageEntity != null) {
            this.wsSender.sendSocketMsg(MessageHelper.makePostIntervalMessage(sendMessageEntity));
        }
    }

    public void sendSpeakLevelMessage(SendMessageEntity sendMessageEntity) {
        if (this.wsSender != null && sendMessageEntity != null) {
            this.wsSender.sendSocketMsg(MessageHelper.makeSpeakLevelMessage(sendMessageEntity));
        }
    }

    public void sendBannedAllMessage(SendMessageEntity sendMessageEntity) {
        if (this.wsSender != null && sendMessageEntity != null) {
            this.wsSender.sendSocketMsg(MessageHelper.makeBannedAllMessage(sendMessageEntity));
        }
    }

    public void sendBannedMessage(SendMessageEntity sendMessageEntity) {
        if (this.wsSender != null && sendMessageEntity != null) {
            this.wsSender.sendSocketMsg(MessageHelper.makeBannedMessage(sendMessageEntity));
        }
    }

    public void sendSuperBannedMessage(SendMessageEntity sendMessageEntity) {
        if (this.wsSender != null && sendMessageEntity != null) {
            this.wsSender.sendSocketMsg(MessageHelper.makeSuperBannedMessage(sendMessageEntity));
        }
    }

    public void sendSuperGoOutMessage(SendMessageEntity sendMessageEntity) {
        if (this.wsSender != null && sendMessageEntity != null) {
            this.wsSender.sendSocketMsg(MessageHelper.makeSuperGoOutMessage(sendMessageEntity));
        }
    }

    public void sendGrabGiftBoxMessage(SendMessageEntity sendMessageEntity) {
        if (this.wsSender != null && sendMessageEntity != null) {
            this.wsSender.sendSocketMsg(MessageHelper.makeGrabGiftBoxMessage(sendMessageEntity));
        }
    }

    public void sendCtrlMessage(SendMessageEntity sendMessageEntity) {
        if (this.wsSender != null && sendMessageEntity != null) {
            this.wsSender.sendSocketMsg(MessageHelper.makeCtrlMessage(sendMessageEntity));
        }
    }

    public void sendKickOutMessage(SendMessageEntity sendMessageEntity) {
        if (this.wsSender != null && sendMessageEntity != null) {
            this.wsSender.sendSocketMsg(MessageHelper.makeGoOutMessage(sendMessageEntity));
        }
    }

    public void sendPropSendMessage(SendMessageEntity sendMessageEntity) {
        if (this.wsSender != null && sendMessageEntity != null) {
            this.wsSender.sendSocketMsg(MessageHelper.makePropSendMessage(sendMessageEntity));
        }
    }

    public void sendChatReceiptMessage(SendMessageEntity sendMessageEntity) {
        if (this.wsSender != null && sendMessageEntity != null) {
            this.wsSender.sendSocketMsg(MessageHelper.makeChatReceiptMessage(sendMessageEntity));
        }
    }

    public void sendUserPrivateMsgReceiptMessage(SendMessageEntity sendMessageEntity) {
        if (this.wsSender != null && sendMessageEntity != null) {
            this.wsSender.sendSocketMsg(MessageHelper.makeUserPrivateMsgMessage(sendMessageEntity));
        }
    }
}
