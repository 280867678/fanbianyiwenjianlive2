package com.google.android.exoplayer2.decoder;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: com.google.android.exoplayer2.decoder.g */
/* loaded from: classes.dex */
public class SimpleOutputBuffer extends OutputBuffer {

    /* renamed from: c */
    public ByteBuffer f13710c;

    /* renamed from: d */
    private final SimpleDecoder<?, SimpleOutputBuffer, ?> f13711d;

    public SimpleOutputBuffer(SimpleDecoder<?, SimpleOutputBuffer, ?> fVar) {
        this.f13711d = fVar;
    }

    /* renamed from: a */
    public ByteBuffer m23384a(long j, int i) {
        this.f13694a = j;
        ByteBuffer byteBuffer = this.f13710c;
        if (byteBuffer == null || byteBuffer.capacity() < i) {
            this.f13710c = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        }
        this.f13710c.position(0);
        this.f13710c.limit(i);
        return this.f13710c;
    }

    @Override // com.google.android.exoplayer2.decoder.Buffer
    /* renamed from: a */
    public void mo21176a() {
        super.mo21176a();
        ByteBuffer byteBuffer = this.f13710c;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    @Override // com.google.android.exoplayer2.decoder.OutputBuffer
    /* renamed from: e */
    public void mo21174e() {
        this.f13711d.mo21321a((SimpleDecoder<?, SimpleOutputBuffer, ?>) this);
    }
}
