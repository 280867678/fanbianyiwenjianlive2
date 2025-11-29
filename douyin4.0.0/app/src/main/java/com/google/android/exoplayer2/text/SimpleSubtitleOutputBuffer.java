package com.google.android.exoplayer2.text;

/* renamed from: com.google.android.exoplayer2.text.b */
/* loaded from: classes.dex */
final class SimpleSubtitleOutputBuffer extends SubtitleOutputBuffer {

    /* renamed from: c */
    private final SimpleSubtitleDecoder f19240c;

    public SimpleSubtitleOutputBuffer(SimpleSubtitleDecoder aVar) {
        this.f19240c = aVar;
    }

    @Override // com.google.android.exoplayer2.text.SubtitleOutputBuffer, com.google.android.exoplayer2.decoder.OutputBuffer
    /* renamed from: e */
    public final void mo23759e() {
        this.f19240c.mo23906a((SubtitleOutputBuffer) this);
    }
}
