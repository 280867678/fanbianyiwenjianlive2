package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.wav.WavExtractor;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.util.yj */
/* loaded from: classes6.dex */
public final /* synthetic */ class C2077yj implements ExtractorsFactory {
    public static final /* synthetic */ C2077yj OooO00o = new C2077yj();

    private /* synthetic */ C2077yj() {
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final Extractor[] createExtractors() {
        return WavExtractor.OooO00o();
    }
}
