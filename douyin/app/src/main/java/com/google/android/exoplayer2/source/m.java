package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.l;
import java.io.IOException;

/* compiled from: EmptySampleStream.java */
/* loaded from: classes.dex */
public final class m implements x {
    @Override // com.google.android.exoplayer2.source.x
    public int a(l lVar, DecoderInputBuffer decoderInputBuffer, boolean z) {
        decoderInputBuffer.e(4);
        return -4;
    }

    @Override // com.google.android.exoplayer2.source.x
    public void a() throws IOException {
    }

    @Override // com.google.android.exoplayer2.source.x
    public int d(long j) {
        return 0;
    }

    @Override // com.google.android.exoplayer2.source.x
    public boolean isReady() {
        return true;
    }
}
