package com.example.websocket.com.neovisionaries.p058ws.client;

import java.util.concurrent.Callable;

/* access modifiers changed from: package-private */
/* renamed from: com.example.websocket.com.neovisionaries.ws.client.Connectable */
public class Connectable implements Callable<WebSocket> {
    private final WebSocket mWebSocket;

    public Connectable(WebSocket webSocket) {
        this.mWebSocket = webSocket;
    }

    @Override // java.util.concurrent.Callable
    public WebSocket call() throws WebSocketException {
        return this.mWebSocket.connect();
    }
}
