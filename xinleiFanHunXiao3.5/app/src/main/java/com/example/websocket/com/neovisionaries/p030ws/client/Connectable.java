package com.example.websocket.com.neovisionaries.p030ws.client;

import java.util.concurrent.Callable;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.example.websocket.com.neovisionaries.ws.client.Connectable */
/* loaded from: classes7.dex */
public class Connectable implements Callable<WebSocket> {
    private final WebSocket mWebSocket;

    public Connectable(WebSocket webSocket) {
        this.mWebSocket = webSocket;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public WebSocket call() throws WebSocketException {
        return this.mWebSocket.connect();
    }
}
