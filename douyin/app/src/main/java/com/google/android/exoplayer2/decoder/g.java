package com.google.android.exoplayer2.decoder;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: SimpleOutputBuffer.java */
/* loaded from: classes.dex */
public class g extends e {
    private final f<?, g, ?> r0;
    public ByteBuffer s0;

    public g(f<?, g, ?> fVar) {
        this.r0 = fVar;
    }

    public ByteBuffer a(long j, int i) {
        this.p0 = j;
        ByteBuffer byteBuffer = this.s0;
        if (byteBuffer == null || byteBuffer.capacity() < i) {
            this.s0 = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        }
        this.s0.position(0);
        this.s0.limit(i);
        return this.s0;
    }

    @Override // com.google.android.exoplayer2.decoder.a
    public void b() {
        super.b();
        ByteBuffer byteBuffer = this.s0;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    @Override // com.google.android.exoplayer2.decoder.e
    public void i() {
        this.r0.a((f<?, g, ?>) this);
    }
}
