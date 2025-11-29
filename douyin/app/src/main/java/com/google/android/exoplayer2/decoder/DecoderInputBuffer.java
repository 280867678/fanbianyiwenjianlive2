package com.google.android.exoplayer2.decoder;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class DecoderInputBuffer extends a {
    public static final int t0 = 0;
    public static final int u0 = 1;
    public static final int v0 = 2;
    public final b p0 = new b();
    public ByteBuffer q0;
    public long r0;
    private final int s0;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface BufferReplacementMode {
    }

    public DecoderInputBuffer(int i) {
        this.s0 = i;
    }

    private ByteBuffer g(int i) {
        int i2 = this.s0;
        if (i2 == 1) {
            return ByteBuffer.allocate(i);
        }
        if (i2 == 2) {
            return ByteBuffer.allocateDirect(i);
        }
        ByteBuffer byteBuffer = this.q0;
        int capacity = byteBuffer == null ? 0 : byteBuffer.capacity();
        throw new IllegalStateException("Buffer too small (" + capacity + " < " + i + ")");
    }

    public static DecoderInputBuffer l() {
        return new DecoderInputBuffer(0);
    }

    @Override // com.google.android.exoplayer2.decoder.a
    public void b() {
        super.b();
        ByteBuffer byteBuffer = this.q0;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    public void f(int i) throws IllegalStateException {
        ByteBuffer byteBuffer = this.q0;
        if (byteBuffer == null) {
            this.q0 = g(i);
            return;
        }
        int capacity = byteBuffer.capacity();
        int position = this.q0.position();
        int i2 = i + position;
        if (capacity < i2) {
            ByteBuffer g = g(i2);
            if (position > 0) {
                this.q0.position(0);
                this.q0.limit(position);
                g.put(this.q0);
            }
            this.q0 = g;
        }
    }

    public final void i() {
        this.q0.flip();
    }

    public final boolean j() {
        return d(1073741824);
    }

    public final boolean k() {
        return this.q0 == null && this.s0 == 0;
    }
}
