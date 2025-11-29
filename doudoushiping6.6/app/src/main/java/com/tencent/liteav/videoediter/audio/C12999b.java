package com.tencent.liteav.videoediter.audio;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: com.tencent.liteav.videoediter.audio.b */
/* loaded from: classes5.dex */
public class C12999b {
    /* renamed from: a */
    public static short[] m27553a(ByteBuffer byteBuffer, int i) {
        if (byteBuffer == null) {
            return null;
        }
        short[] sArr = new short[i / 2];
        byteBuffer.order(ByteOrder.nativeOrder()).asShortBuffer().get(sArr);
        return sArr;
    }

    /* renamed from: a */
    public static ByteBuffer m27551a(short[] sArr) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(sArr.length * 2);
        allocateDirect.order(ByteOrder.nativeOrder()).asShortBuffer().put(sArr);
        allocateDirect.position(0);
        return allocateDirect;
    }

    /* renamed from: a */
    public static ByteBuffer m27552a(ByteBuffer byteBuffer, short[] sArr) {
        int length = sArr.length * 2;
        if (byteBuffer == null || byteBuffer.capacity() < length) {
            return m27551a(sArr);
        }
        byteBuffer.position(0);
        byteBuffer.order(ByteOrder.nativeOrder()).asShortBuffer().put(sArr);
        byteBuffer.limit(length);
        return byteBuffer;
    }
}
