package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.flv.FlvExtractor;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.util.mj */
/* loaded from: classes6.dex */
public final /* synthetic */ class C1642mj implements ExtractorsFactory {
    public static final /* synthetic */ C1642mj OooO00o = new C1642mj();

    private /* synthetic */ C1642mj() {
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final Extractor[] createExtractors() {
        return FlvExtractor.OooO00o();
    }
}
