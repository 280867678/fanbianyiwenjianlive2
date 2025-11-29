package com.example.websocket.com.neovisionaries.p030ws.client;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.example.websocket.com.neovisionaries.ws.client.FinishThread */
/* loaded from: classes7.dex */
public class FinishThread extends WebSocketThread {
    public FinishThread(WebSocket webSocket) {
        super("FinishThread", webSocket, ThreadType.FINISH_THREAD);
    }

    @Override // com.example.websocket.com.neovisionaries.p030ws.client.WebSocketThread
    public void runMain() {
        this.mWebSocket.finish();
    }
}
