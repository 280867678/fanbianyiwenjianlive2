package com.mixpanel.android.java_websocket;

import com.mixpanel.android.java_websocket.drafts.Draft;
import com.mixpanel.android.java_websocket.framing.Framedata;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.NotYetConnectedException;

/* loaded from: classes3.dex */
public interface WebSocket {

    /* renamed from: a */
    public static final int f26565a = 80;

    /* renamed from: b */
    public static final int f26566b = 443;

    /* loaded from: classes3.dex */
    public enum READYSTATE {
        NOT_YET_CONNECTED,
        CONNECTING,
        OPEN,
        CLOSING,
        CLOSED
    }

    /* loaded from: classes3.dex */
    public enum Role {
        CLIENT,
        SERVER
    }

    /* renamed from: a */
    void mo43149a();

    /* renamed from: a */
    void mo43148a(int i);

    /* renamed from: a */
    void mo43147a(int i, String str);

    /* renamed from: a */
    void mo43141a(Framedata.Opcode opcode, ByteBuffer byteBuffer, boolean z);

    /* renamed from: a */
    void mo43140a(Framedata framedata);

    /* renamed from: a */
    void mo43139a(String str) throws NotYetConnectedException;

    /* renamed from: a */
    void mo43138a(ByteBuffer byteBuffer) throws IllegalArgumentException, NotYetConnectedException;

    /* renamed from: a */
    void mo43135a(byte[] bArr) throws IllegalArgumentException, NotYetConnectedException;

    /* renamed from: b */
    void mo43133b(int i, String str);

    /* renamed from: b */
    boolean mo43134b();

    /* renamed from: c */
    InetSocketAddress mo43130c();

    /* renamed from: d */
    InetSocketAddress mo43127d();

    /* renamed from: e */
    boolean mo43125e();

    /* renamed from: f */
    boolean mo43123f();

    /* renamed from: g */
    boolean mo43121g();

    /* renamed from: h */
    boolean mo43120h();

    /* renamed from: i */
    boolean mo43119i();

    /* renamed from: j */
    Draft mo43118j();

    /* renamed from: k */
    READYSTATE mo43117k();

    /* renamed from: l */
    String mo43116l();
}
