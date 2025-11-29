package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.p029ts.Ac3Extractor;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.util.tj */
/* loaded from: classes6.dex */
public final /* synthetic */ class C1895tj implements ExtractorsFactory {
    public static final /* synthetic */ C1895tj OooO00o = new C1895tj();

    private /* synthetic */ C1895tj() {
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final Extractor[] createExtractors() {
        return Ac3Extractor.OooO00o();
    }
}
