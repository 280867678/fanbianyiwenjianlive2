package com.slzhibo.library.slwebsocket.impl;

import com.example.websocket.com.neovisionaries.ws.client.WebSocket;
import com.example.websocket.com.neovisionaries.ws.client.WebSocketAdapter;
import com.example.websocket.com.neovisionaries.ws.client.WebSocketException;
import com.example.websocket.com.neovisionaries.ws.client.WebSocketFactory;
import com.example.websocket.com.neovisionaries.ws.client.WebSocketFrame;
import com.slzhibo.library.slwebsocket.WsConfig;
import com.slzhibo.library.slwebsocket.protocol.ChannelCallback;
import com.slzhibo.library.slwebsocket.protocol.IWebSocket;
import java.util.List;
import java.util.Map;

public class SLWebSocketImpl implements IWebSocket {
    private WebSocket mWebSocket;

    public static class Factory implements com.slzhibo.library.slwebsocket.protocol.IWebSocket.Factory {
        public IWebSocket create() {
            return new SLWebSocketImpl();
        }
    }

    public void reconnect(WsConfig wsConfig, ChannelCallback channelCallback) {
    }

    public void connect(WsConfig wsConfig, final ChannelCallback channelCallback) {
        try {
            this.mWebSocket = new WebSocketFactory().createSocket(wsConfig.url, (int) wsConfig.connectTimeout).setFrameQueueSize(5).addListener(new WebSocketAdapter() {
                public void onTextMessage(WebSocket webSocket, String str) throws Exception {
                    channelCallback.onMessage(str);
                }

                public void onConnected(WebSocket webSocket, Map<String, List<String>> map) throws Exception {
                    channelCallback.onConnect(SLWebSocketImpl.this);
                }

                public void onConnectError(WebSocket webSocket, WebSocketException webSocketException) throws Exception {
                    channelCallback.onDisconnect(webSocketException);
                }

                public void onDisconnected(WebSocket webSocket, WebSocketFrame webSocketFrame, WebSocketFrame webSocketFrame2, boolean z) throws Exception {
                    channelCallback.onClose(null, webSocketFrame2.getCloseReason());
                }
            }).connectAsynchronously();
        } catch (WsConfig wsConfig2) {
            wsConfig2.printStackTrace();
        }
    }

    public boolean disconnect(int i, String str) {
        i = this.mWebSocket;
        if (i == 0) {
            return false;
        }
        i.disconnect();
        return true;
    }

    public boolean send(String str) {
        WebSocket webSocket = this.mWebSocket;
        if (webSocket == null) {
            return null;
        }
        webSocket.sendText(str);
        return true;
    }

    public static IWebSocket create() {
        return new Factory().create();
    }
}
