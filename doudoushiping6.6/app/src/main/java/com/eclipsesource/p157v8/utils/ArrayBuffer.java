package com.eclipsesource.p157v8.utils;

import com.eclipsesource.p157v8.C4580V8;
import com.eclipsesource.p157v8.V8ArrayBuffer;
import java.nio.ByteBuffer;

/* renamed from: com.eclipsesource.v8.utils.ArrayBuffer */
/* loaded from: classes2.dex */
public class ArrayBuffer {
    private V8ArrayBuffer arrayBuffer;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArrayBuffer(V8ArrayBuffer v8ArrayBuffer) {
        this.arrayBuffer = (V8ArrayBuffer) v8ArrayBuffer.twin().setWeak();
    }

    public ArrayBuffer(C4580V8 v8, ByteBuffer byteBuffer) {
        V8ArrayBuffer v8ArrayBuffer = new V8ArrayBuffer(v8, byteBuffer);
        try {
            this.arrayBuffer = (V8ArrayBuffer) v8ArrayBuffer.twin().setWeak();
        } finally {
            v8ArrayBuffer.close();
        }
    }

    public boolean isAvailable() {
        return !this.arrayBuffer.isReleased();
    }

    public V8ArrayBuffer getV8ArrayBuffer() {
        return this.arrayBuffer.twin();
    }
}
