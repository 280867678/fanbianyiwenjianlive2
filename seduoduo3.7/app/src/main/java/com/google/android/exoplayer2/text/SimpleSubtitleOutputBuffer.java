package com.google.android.exoplayer2.text;

import com.google.android.exoplayer2.decoder.OutputBuffer;

/* loaded from: classes.dex */
public final class SimpleSubtitleOutputBuffer extends SubtitleOutputBuffer {

    /* renamed from: f */
    public final OutputBuffer.Owner<SubtitleOutputBuffer> f18046f;

    public SimpleSubtitleOutputBuffer(OutputBuffer.Owner<SubtitleOutputBuffer> owner) {
        this.f18046f = owner;
    }

    @Override // com.google.android.exoplayer2.decoder.OutputBuffer
    /* renamed from: h */
    public final void mo25122h() {
        this.f18046f.mo29577a(this);
    }
}
