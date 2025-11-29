package com.mixpanel.android.java_websocket;

import com.mixpanel.android.java_websocket.drafts.Draft;
import com.mixpanel.android.java_websocket.exceptions.InvalidDataException;
import com.mixpanel.android.java_websocket.framing.Framedata;
import com.mixpanel.android.java_websocket.p274b.AbstractC8291a;
import com.mixpanel.android.java_websocket.p274b.AbstractC8296f;
import com.mixpanel.android.java_websocket.p274b.AbstractC8298h;
import com.mixpanel.android.java_websocket.p274b.AbstractC8299i;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;

/* renamed from: com.mixpanel.android.java_websocket.f */
/* loaded from: classes3.dex */
public interface AbstractC8311f {
    /* renamed from: a */
    AbstractC8299i mo43107a(WebSocket webSocket, Draft draft, AbstractC8291a aVar) throws InvalidDataException;

    /* renamed from: a */
    String mo43113a(WebSocket webSocket) throws InvalidDataException;

    /* renamed from: a */
    void mo43112a(WebSocket webSocket, int i, String str);

    /* renamed from: a */
    void mo43111a(WebSocket webSocket, int i, String str, boolean z);

    /* renamed from: a */
    void mo43110a(WebSocket webSocket, AbstractC8291a aVar) throws InvalidDataException;

    /* renamed from: a */
    void mo43109a(WebSocket webSocket, AbstractC8291a aVar, AbstractC8298h hVar) throws InvalidDataException;

    /* renamed from: a */
    void mo43108a(WebSocket webSocket, AbstractC8296f fVar);

    /* renamed from: a */
    void mo43106a(WebSocket webSocket, Framedata framedata);

    /* renamed from: a */
    void mo43105a(WebSocket webSocket, Exception exc);

    /* renamed from: a */
    void mo43104a(WebSocket webSocket, String str);

    /* renamed from: a */
    void mo43103a(WebSocket webSocket, ByteBuffer byteBuffer);

    /* renamed from: b */
    void mo43102b(WebSocket webSocket);

    /* renamed from: b */
    void mo43101b(WebSocket webSocket, int i, String str, boolean z);

    /* renamed from: b */
    void mo43100b(WebSocket webSocket, Framedata framedata);

    /* renamed from: c */
    InetSocketAddress mo43099c(WebSocket webSocket);

    /* renamed from: c */
    void mo43098c(WebSocket webSocket, Framedata framedata);

    /* renamed from: d */
    InetSocketAddress mo43097d(WebSocket webSocket);
}
