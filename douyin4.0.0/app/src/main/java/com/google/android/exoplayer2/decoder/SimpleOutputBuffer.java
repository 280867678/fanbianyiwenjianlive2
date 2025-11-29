package com.google.android.exoplayer2.decoder;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: com.google.android.exoplayer2.decoder.g */
/* loaded from: classes.dex */
public class SimpleOutputBuffer extends OutputBuffer {

    /* renamed from: c */
    public ByteBuffer f15736c;

    /* renamed from: d */
    private final SimpleDecoder<?, SimpleOutputBuffer, ?> f15737d;

    public SimpleOutputBuffer(SimpleDecoder<?, SimpleOutputBuffer, ?> fVar) {
        this.f15737d = fVar;
    }

    /* renamed from: a */
    public ByteBuffer m25969a(long j, int i) {
        this.f15720a = j;
        ByteBuffer byteBuffer = this.f15736c;
        if (byteBuffer == null || byteBuffer.capacity() < i) {
            this.f15736c = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        }
        this.f15736c.position(0);
        this.f15736c.limit(i);
        return this.f15736c;
    }

    @Override // com.google.android.exoplayer2.decoder.Buffer
    /* renamed from: a */
    public void mo23761a() {
        super.mo23761a();
        ByteBuffer byteBuffer = this.f15736c;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    @Override // com.google.android.exoplayer2.decoder.OutputBuffer
    /* renamed from: e */
    public void mo23759e() {
        this.f15737d.mo23906a((SimpleDecoder<?, SimpleOutputBuffer, ?>) this);
    }
}
