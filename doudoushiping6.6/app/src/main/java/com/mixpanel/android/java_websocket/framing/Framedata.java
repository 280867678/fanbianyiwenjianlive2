package com.mixpanel.android.java_websocket.framing;

import com.mixpanel.android.java_websocket.exceptions.InvalidFrameException;
import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public interface Framedata {

    /* loaded from: classes3.dex */
    public enum Opcode {
        CONTINUOUS,
        TEXT,
        BINARY,
        PING,
        PONG,
        CLOSING
    }

    /* renamed from: a */
    void mo43090a(Framedata framedata) throws InvalidFrameException;

    /* renamed from: c */
    ByteBuffer mo43086c();

    /* renamed from: d */
    boolean mo43085d();

    /* renamed from: e */
    boolean mo43084e();

    /* renamed from: f */
    Opcode mo43083f();
}
