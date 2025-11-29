package com.mixpanel.android.java_websocket;

import com.mixpanel.android.java_websocket.drafts.Draft;
import com.mixpanel.android.java_websocket.exceptions.InvalidDataException;
import com.mixpanel.android.java_websocket.exceptions.InvalidHandshakeException;
import com.mixpanel.android.java_websocket.framing.C8315d;
import com.mixpanel.android.java_websocket.framing.Framedata;
import com.mixpanel.android.java_websocket.p274b.AbstractC8291a;
import com.mixpanel.android.java_websocket.p274b.AbstractC8298h;
import com.mixpanel.android.java_websocket.p274b.AbstractC8299i;
import com.mixpanel.android.java_websocket.p274b.C8295e;
import java.net.InetSocketAddress;

/* renamed from: com.mixpanel.android.java_websocket.c */
/* loaded from: classes3.dex */
public abstract class AbstractC8300c implements AbstractC8311f {
    @Override // com.mixpanel.android.java_websocket.AbstractC8311f
    /* renamed from: a */
    public void mo43110a(WebSocket webSocket, AbstractC8291a aVar) throws InvalidDataException {
    }

    @Override // com.mixpanel.android.java_websocket.AbstractC8311f
    /* renamed from: a */
    public void mo43109a(WebSocket webSocket, AbstractC8291a aVar, AbstractC8298h hVar) throws InvalidDataException {
    }

    @Override // com.mixpanel.android.java_websocket.AbstractC8311f
    /* renamed from: a */
    public void mo43106a(WebSocket webSocket, Framedata framedata) {
    }

    @Override // com.mixpanel.android.java_websocket.AbstractC8311f
    /* renamed from: c */
    public void mo43098c(WebSocket webSocket, Framedata framedata) {
    }

    @Override // com.mixpanel.android.java_websocket.AbstractC8311f
    /* renamed from: a */
    public AbstractC8299i mo43107a(WebSocket webSocket, Draft draft, AbstractC8291a aVar) throws InvalidDataException {
        return new C8295e();
    }

    @Override // com.mixpanel.android.java_websocket.AbstractC8311f
    /* renamed from: b */
    public void mo43100b(WebSocket webSocket, Framedata framedata) {
        C8315d dVar = new C8315d(framedata);
        dVar.mo43091a(Framedata.Opcode.PONG);
        webSocket.mo43140a(dVar);
    }

    @Override // com.mixpanel.android.java_websocket.AbstractC8311f
    /* renamed from: a */
    public String mo43113a(WebSocket webSocket) throws InvalidDataException {
        InetSocketAddress d = webSocket.mo43127d();
        if (d != null) {
            StringBuffer stringBuffer = new StringBuffer(90);
            stringBuffer.append("<cross-domain-policy><allow-access-from domain=\"*\" to-ports=\"");
            stringBuffer.append(d.getPort());
            stringBuffer.append("\" /></cross-domain-policy>\u0000");
            return stringBuffer.toString();
        }
        throw new InvalidHandshakeException("socket not bound");
    }
}
