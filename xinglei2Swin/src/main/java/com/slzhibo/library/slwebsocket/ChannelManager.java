package com.slzhibo.library.slwebsocket;

import com.slzhibo.library.slwebsocket.dispatch.dispatcher.Dispatcher;
import com.slzhibo.library.slwebsocket.dispatch.message.event.Event;
import com.slzhibo.library.slwebsocket.dispatch.message.event.OnCloseEvent;
import com.slzhibo.library.slwebsocket.dispatch.message.event.OnConnectEvent;
import com.slzhibo.library.slwebsocket.dispatch.message.event.OnDisConnectEvent;
import com.slzhibo.library.slwebsocket.dispatch.message.event.OnMessageEvent;
import com.slzhibo.library.slwebsocket.dispatch.message.event.OnRetryEvent;
import com.slzhibo.library.slwebsocket.protocol.ChannelCallback;
import com.slzhibo.library.slwebsocket.protocol.IWebSocket;
import com.slzhibo.library.utils.LogManager;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public class ChannelManager implements ChannelCallback {
    private Dispatcher<Event> eventDispatcher;
    private volatile long lastDelayTime;
    private volatile long lastRetryTimeStamp;
    private CountDownLatch latch;
    private WsConfig mConfig;
    private IWebSocket mWebSocket;
    private volatile long retryCount = 0;
    private volatile STATE state = STATE.IDLE;

    public enum STATE {
        IDLE,
        CONNECTING,
        CONNECTED
    }

    public ChannelManager(Dispatcher<Event> dispatcher) {
        this.eventDispatcher = dispatcher;
    }

    public void connect(IWebSocket iWebSocket, WsConfig wsConfig, boolean z) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[connect] reConnect=[");
        stringBuilder.append(z);
        stringBuilder.append("]");
        LogManager.t(stringBuilder.toString());
        if (!(this.state == STATE.CONNECTED || iWebSocket == null)) {
            if (wsConfig != null) {
                this.latch = new CountDownLatch(1);
                this.state = STATE.CONNECTING;
                try {
                    this.mWebSocket = iWebSocket;
                    this.mConfig = wsConfig;
                    if (z) {
                        iWebSocket.reconnect(wsConfig, this);
                    } else {
                        iWebSocket.connect(wsConfig, this);
                    }
                } catch (IWebSocket iWebSocket2) {
                    iWebSocket2.printStackTrace();
                    this.state = STATE.IDLE;
                }
                try {
                    this.latch.await(wsConfig.connectTimeout, TimeUnit.MILLISECONDS);
                } catch (IWebSocket iWebSocket22) {
                    iWebSocket22.printStackTrace();
                }
            }
        }
    }

    public void reconnect(long j) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[reconnect] retryCount=[");
        stringBuilder.append(j);
        stringBuilder.append("]");
        LogManager.t(stringBuilder.toString());
        if (this.state == STATE.CONNECTED) {
            LogManager.t("[reconnect] WsGo has been connected. skip");
        } else {
            connect(this.mWebSocket, this.mConfig, true);
        }
    }

    public void disconnect(int i, String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[disconnect] code=[");
        stringBuilder.append(i);
        stringBuilder.append("] reason=[");
        stringBuilder.append(str);
        stringBuilder.append("]");
        LogManager.t(stringBuilder.toString());
        IWebSocket iWebSocket = this.mWebSocket;
        if (iWebSocket != null) {
            iWebSocket.disconnect(i, str);
            this.mWebSocket = 0;
        }
    }

    public void send(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[send] ");
        stringBuilder.append(str);
        LogManager.t(stringBuilder.toString());
        IWebSocket iWebSocket = this.mWebSocket;
        if (iWebSocket != null) {
            iWebSocket.send(str);
        }
    }

    public void onConnect(IWebSocket iWebSocket) {
        LogManager.t("[onConnect] connect success");
        this.eventDispatcher.sendMessage(new OnConnectEvent());
        this.state = STATE.CONNECTED;
        this.retryCount = 0;
        this.mWebSocket = iWebSocket;
        this.latch.countDown();
    }

    public void onMessage(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[onMessage] ");
        stringBuilder.append(str);
        LogManager.t(stringBuilder.toString());
        this.eventDispatcher.sendMessage(new OnMessageEvent(str));
    }

    public void onClose(int i, String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[onClose] code=[");
        stringBuilder.append(i);
        stringBuilder.append("] reason=[");
        stringBuilder.append(str);
        stringBuilder.append("]");
        LogManager.t(stringBuilder.toString());
        this.eventDispatcher.sendMessage(new OnCloseEvent(i, str));
        this.state = STATE.IDLE;
        if (i != 1000) {
            sendReconnectMsg();
        }
        this.latch.countDown();
    }

    public void onDisconnect(Throwable th) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[onDisconnect] ");
        stringBuilder.append(th.getMessage());
        LogManager.t(stringBuilder.toString());
        this.eventDispatcher.sendMessage(new OnDisConnectEvent(th));
        this.state = STATE.IDLE;
        sendReconnectMsg();
        this.latch.countDown();
    }

    private synchronized void sendReconnectMsg() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.lastRetryTimeStamp < this.lastDelayTime) {
            LogManager.t("retry request too frequent, skip");
            return;
        }
        this.lastRetryTimeStamp = currentTimeMillis;
        this.lastDelayTime = this.mConfig.retryStrategy.onRetry(this.retryCount);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.retryCount);
        stringBuilder.append(" times reconnect try after ");
        stringBuilder.append(this.lastDelayTime);
        stringBuilder.append("ms");
        LogManager.t(stringBuilder.toString());
        long j = this.retryCount;
        this.retryCount = 1 + j;
        this.eventDispatcher.sendMessage(new OnRetryEvent(j, this.lastDelayTime));
    }
}
