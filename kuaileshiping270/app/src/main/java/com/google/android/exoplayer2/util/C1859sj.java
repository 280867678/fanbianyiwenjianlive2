package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.ogg.OggExtractor;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.util.sj */
/* loaded from: classes6.dex */
public final /* synthetic */ class C1859sj implements ExtractorsFactory {
    public static final /* synthetic */ C1859sj OooO00o = new C1859sj();

    private /* synthetic */ C1859sj() {
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final Extractor[] createExtractors() {
        return OggExtractor.OooO00o();
    }
}
