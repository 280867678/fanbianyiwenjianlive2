package com.mixpanel.android.java_websocket.framing;

import com.mixpanel.android.java_websocket.exceptions.InvalidDataException;
import com.mixpanel.android.java_websocket.framing.Framedata;
import java.nio.ByteBuffer;

/* renamed from: com.mixpanel.android.java_websocket.framing.c */
/* loaded from: classes3.dex */
public interface AbstractC8314c extends Framedata {
    /* renamed from: a */
    void mo43091a(Framedata.Opcode opcode);

    /* renamed from: a */
    void mo43089a(ByteBuffer byteBuffer) throws InvalidDataException;

    /* renamed from: a */
    void mo43088a(boolean z);

    /* renamed from: b */
    void mo43087b(boolean z);
}
