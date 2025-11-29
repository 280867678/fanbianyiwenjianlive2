package com.example.websocket.com.neovisionaries.p012ws.client;

import java.util.concurrent.Callable;

/* renamed from: com.example.websocket.com.neovisionaries.ws.client.Connectable */
/* loaded from: classes.dex */
public class Connectable implements Callable<WebSocket> {
    public final WebSocket mWebSocket;

    public Connectable(WebSocket webSocket) {
        this.mWebSocket = webSocket;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public WebSocket call() throws WebSocketException {
        return this.mWebSocket.connect();
    }
}
