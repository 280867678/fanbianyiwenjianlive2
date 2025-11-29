package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.metadata.id3.Id3Decoder;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.util.pj */
/* loaded from: classes6.dex */
public final /* synthetic */ class C1752pj implements Id3Decoder.FramePredicate {
    public static final /* synthetic */ C1752pj OooO00o = new C1752pj();

    private /* synthetic */ C1752pj() {
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Decoder.FramePredicate
    public final boolean evaluate(int i, int i2, int i3, int i4, int i5) {
        return Mp3Extractor.OooO0O0(i, i2, i3, i4, i5);
    }
}
