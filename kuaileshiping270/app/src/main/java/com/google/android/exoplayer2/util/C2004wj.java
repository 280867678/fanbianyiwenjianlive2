package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.p029ts.PsExtractor;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.util.wj */
/* loaded from: classes6.dex */
public final /* synthetic */ class C2004wj implements ExtractorsFactory {
    public static final /* synthetic */ C2004wj OooO00o = new C2004wj();

    private /* synthetic */ C2004wj() {
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final Extractor[] createExtractors() {
        return PsExtractor.OooO00o();
    }
}
