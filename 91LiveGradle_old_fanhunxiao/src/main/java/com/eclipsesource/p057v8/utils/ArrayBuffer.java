package com.eclipsesource.p057v8.utils;

import com.eclipsesource.p057v8.C1274V8;
import com.eclipsesource.p057v8.V8ArrayBuffer;
import java.nio.ByteBuffer;

/* renamed from: com.eclipsesource.v8.utils.ArrayBuffer */
public class ArrayBuffer {
    private V8ArrayBuffer arrayBuffer;

    ArrayBuffer(V8ArrayBuffer v8ArrayBuffer) {
        this.arrayBuffer = (V8ArrayBuffer) v8ArrayBuffer.twin().setWeak();
    }

    public ArrayBuffer(C1274V8 v8, ByteBuffer byteBuffer) {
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
