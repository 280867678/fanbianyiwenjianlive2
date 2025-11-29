package com.example.websocket.com.neovisionaries.p058ws.client;

/* access modifiers changed from: package-private */
/* renamed from: com.example.websocket.com.neovisionaries.ws.client.PingSender */
public class PingSender extends PeriodicalFrameSender {
    private static final String TIMER_NAME = "PingSender";

    public PingSender(WebSocket webSocket, PayloadGenerator payloadGenerator) {
        super(webSocket, TIMER_NAME, payloadGenerator);
    }

    /* access modifiers changed from: protected */
    @Override // com.example.websocket.com.neovisionaries.p058ws.client.PeriodicalFrameSender
    public WebSocketFrame createFrame(byte[] bArr) {
        return WebSocketFrame.createPingFrame(bArr);
    }
}
