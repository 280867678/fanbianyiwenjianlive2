package com.google.android.exoplayer2.decoder;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.OutputBuffer;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class SimpleOutputBuffer extends OutputBuffer {

    /* renamed from: d */
    public final OutputBuffer.Owner<SimpleOutputBuffer> f14879d;
    @Nullable

    /* renamed from: e */
    public ByteBuffer f14880e;

    @Override // com.google.android.exoplayer2.decoder.Buffer
    /* renamed from: c */
    public void mo26949c() {
        super.mo26949c();
        ByteBuffer byteBuffer = this.f14880e;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    @Override // com.google.android.exoplayer2.decoder.OutputBuffer
    /* renamed from: h */
    public void mo25122h() {
        this.f14879d.mo29577a(this);
    }
}
