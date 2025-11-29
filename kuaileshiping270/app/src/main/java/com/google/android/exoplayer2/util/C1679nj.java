package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.util.nj */
/* loaded from: classes6.dex */
public final /* synthetic */ class C1679nj implements ExtractorsFactory {
    public static final /* synthetic */ C1679nj OooO00o = new C1679nj();

    private /* synthetic */ C1679nj() {
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final Extractor[] createExtractors() {
        return MatroskaExtractor.OooO00o();
    }
}
