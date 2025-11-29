package com.google.android.exoplayer2.text;

/* renamed from: com.google.android.exoplayer2.text.b */
/* loaded from: classes.dex */
final class SimpleSubtitleOutputBuffer extends SubtitleOutputBuffer {

    /* renamed from: c */
    private final SimpleSubtitleDecoder f17214c;

    public SimpleSubtitleOutputBuffer(SimpleSubtitleDecoder aVar) {
        this.f17214c = aVar;
    }

    @Override // com.google.android.exoplayer2.text.SubtitleOutputBuffer, com.google.android.exoplayer2.decoder.OutputBuffer
    /* renamed from: e */
    public final void mo21174e() {
        this.f17214c.mo21321a((SubtitleOutputBuffer) this);
    }
}
