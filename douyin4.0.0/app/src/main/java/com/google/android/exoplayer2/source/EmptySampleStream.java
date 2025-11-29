package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.m */
/* loaded from: classes.dex */
public final class EmptySampleStream implements SampleStream {
    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: a_ */
    public int mo23934a_(long j) {
        return 0;
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: b */
    public boolean mo23933b() {
        return true;
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: c */
    public void mo23932c() throws IOException {
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    /* renamed from: a */
    public int mo23935a(FormatHolder mVar, DecoderInputBuffer decoderInputBuffer, boolean z) {
        decoderInputBuffer.m25991d_(4);
        return -4;
    }
}
