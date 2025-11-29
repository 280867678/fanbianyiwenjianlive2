package com.example.websocket.com.neovisionaries.p058ws.client;

/* access modifiers changed from: package-private */
/* renamed from: com.example.websocket.com.neovisionaries.ws.client.PongSender */
public class PongSender extends PeriodicalFrameSender {
    private static final String TIMER_NAME = "PongSender";

    public PongSender(WebSocket webSocket, PayloadGenerator payloadGenerator) {
        super(webSocket, TIMER_NAME, payloadGenerator);
    }

    /* access modifiers changed from: protected */
    @Override // com.example.websocket.com.neovisionaries.p058ws.client.PeriodicalFrameSender
    public WebSocketFrame createFrame(byte[] bArr) {
        return WebSocketFrame.createPongFrame(bArr);
    }
}
