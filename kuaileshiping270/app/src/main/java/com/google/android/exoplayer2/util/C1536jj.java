package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.amr.AmrExtractor;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.util.jj */
/* loaded from: classes6.dex */
public final /* synthetic */ class C1536jj implements ExtractorsFactory {
    public static final /* synthetic */ C1536jj OooO00o = new C1536jj();

    private /* synthetic */ C1536jj() {
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final Extractor[] createExtractors() {
        return AmrExtractor.OooO00o();
    }
}
