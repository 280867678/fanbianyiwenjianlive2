package org.java_websocket;

import org.java_websocket.drafts.Draft;
import org.java_websocket.exceptions.InvalidDataException;
import org.java_websocket.framing.C21173g;
import org.java_websocket.framing.C21174h;
import org.java_websocket.framing.Framedata;
import org.java_websocket.p584c.AbstractC21140a;
import org.java_websocket.p584c.AbstractC21147h;
import org.java_websocket.p584c.AbstractC21148i;
import org.java_websocket.p584c.C21144e;

/* renamed from: org.java_websocket.f */
/* loaded from: classes.dex */
public abstract class AbstractC21160f implements AbstractC21178i {
    @Override // org.java_websocket.AbstractC21178i
    public void onWebsocketHandshakeReceivedAsClient(WebSocket webSocket, AbstractC21140a aVar, AbstractC21147h hVar) throws InvalidDataException {
    }

    @Override // org.java_websocket.AbstractC21178i
    public void onWebsocketHandshakeSentAsClient(WebSocket webSocket, AbstractC21140a aVar) throws InvalidDataException {
    }

    @Override // org.java_websocket.AbstractC21178i
    @Deprecated
    public void onWebsocketMessageFragment(WebSocket webSocket, Framedata framedata) {
    }

    @Override // org.java_websocket.AbstractC21178i
    public void onWebsocketPong(WebSocket webSocket, Framedata framedata) {
    }

    @Override // org.java_websocket.AbstractC21178i
    public AbstractC21148i onWebsocketHandshakeReceivedAsServer(WebSocket webSocket, Draft draft, AbstractC21140a aVar) throws InvalidDataException {
        return new C21144e();
    }

    @Override // org.java_websocket.AbstractC21178i
    public void onWebsocketPing(WebSocket webSocket, Framedata framedata) {
        webSocket.sendFrame(new C21174h((C21173g) framedata));
    }
}
