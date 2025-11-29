package org.java_websocket.framing;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public interface Framedata {

    /* loaded from: classes.dex */
    public enum Opcode {
        CONTINUOUS,
        TEXT,
        BINARY,
        PING,
        PONG,
        CLOSING
    }

    /* renamed from: a */
    void mo2620a(Framedata framedata);

    /* renamed from: d */
    ByteBuffer mo2616d();

    /* renamed from: e */
    boolean mo2614e();

    /* renamed from: f */
    boolean mo2612f();

    /* renamed from: g */
    boolean mo2611g();

    /* renamed from: h */
    boolean mo2610h();

    /* renamed from: i */
    boolean mo2609i();

    /* renamed from: j */
    Opcode mo2608j();
}
