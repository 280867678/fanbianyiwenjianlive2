package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.p029ts.Ac4Extractor;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.util.uj */
/* loaded from: classes6.dex */
public final /* synthetic */ class C1930uj implements ExtractorsFactory {
    public static final /* synthetic */ C1930uj OooO00o = new C1930uj();

    private /* synthetic */ C1930uj() {
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final Extractor[] createExtractors() {
        return Ac4Extractor.OooO00o();
    }
}
