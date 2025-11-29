package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.p029ts.AdtsExtractor;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.util.vj */
/* loaded from: classes6.dex */
public final /* synthetic */ class C1967vj implements ExtractorsFactory {
    public static final /* synthetic */ C1967vj OooO00o = new C1967vj();

    private /* synthetic */ C1967vj() {
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final Extractor[] createExtractors() {
        return AdtsExtractor.OooO00o();
    }
}
