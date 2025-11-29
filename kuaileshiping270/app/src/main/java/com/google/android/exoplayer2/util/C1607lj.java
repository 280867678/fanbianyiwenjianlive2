package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.flac.FlacExtractor;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.util.lj */
/* loaded from: classes6.dex */
public final /* synthetic */ class C1607lj implements ExtractorsFactory {
    public static final /* synthetic */ C1607lj OooO00o = new C1607lj();

    private /* synthetic */ C1607lj() {
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final Extractor[] createExtractors() {
        return FlacExtractor.OooO00o();
    }
}
