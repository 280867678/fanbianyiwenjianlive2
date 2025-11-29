package com.example.websocket.com.neovisionaries.p012ws.client;

/* renamed from: com.example.websocket.com.neovisionaries.ws.client.StateManager */
/* loaded from: classes.dex */
public class StateManager {
    public CloseInitiator mCloseInitiator = CloseInitiator.NONE;
    public WebSocketState mState = WebSocketState.CREATED;

    /* renamed from: com.example.websocket.com.neovisionaries.ws.client.StateManager$CloseInitiator */
    /* loaded from: classes.dex */
    public enum CloseInitiator {
        NONE,
        SERVER,
        CLIENT
    }

    public void changeToClosing(CloseInitiator closeInitiator) {
        this.mState = WebSocketState.CLOSING;
        if (this.mCloseInitiator == CloseInitiator.NONE) {
            this.mCloseInitiator = closeInitiator;
        }
    }

    public boolean getClosedByServer() {
        return this.mCloseInitiator == CloseInitiator.SERVER;
    }

    public WebSocketState getState() {
        return this.mState;
    }

    public void setState(WebSocketState webSocketState) {
        this.mState = webSocketState;
    }
}
