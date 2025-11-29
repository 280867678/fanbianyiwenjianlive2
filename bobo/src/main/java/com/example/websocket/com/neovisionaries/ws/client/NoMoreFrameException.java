package com.example.websocket.com.neovisionaries.ws.client;

/* access modifiers changed from: package-private */
public class NoMoreFrameException extends WebSocketException {
    private static final long serialVersionUID = 1;

    public NoMoreFrameException() {
        super(WebSocketError.NO_MORE_FRAME, "No more WebSocket frame from the server.");
    }
}
