package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.p029ts.TsExtractor;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.util.xj */
/* loaded from: classes6.dex */
public final /* synthetic */ class C2040xj implements ExtractorsFactory {
    public static final /* synthetic */ C2040xj OooO00o = new C2040xj();

    private /* synthetic */ C2040xj() {
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final Extractor[] createExtractors() {
        return TsExtractor.OooO00o();
    }
}
