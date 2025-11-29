package org.java_websocket.p587f;

import java.nio.ByteBuffer;

/* renamed from: org.java_websocket.f.b */
/* loaded from: classes.dex */
public class C21164b {
    private C21164b() {
    }

    /* renamed from: a */
    public static int m2636a(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        if (byteBuffer == null || byteBuffer2 == null) {
            throw new IllegalArgumentException();
        }
        int remaining = byteBuffer.remaining();
        int remaining2 = byteBuffer2.remaining();
        if (remaining > remaining2) {
            int min = Math.min(remaining, remaining2);
            byteBuffer.limit(min);
            byteBuffer2.put(byteBuffer);
            return min;
        }
        byteBuffer2.put(byteBuffer);
        return remaining;
    }

    /* renamed from: a */
    public static ByteBuffer m2637a() {
        return ByteBuffer.allocate(0);
    }
}
