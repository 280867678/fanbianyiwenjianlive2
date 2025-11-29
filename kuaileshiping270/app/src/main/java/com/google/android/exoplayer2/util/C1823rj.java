package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.mp4.Mp4Extractor;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.util.rj */
/* loaded from: classes6.dex */
public final /* synthetic */ class C1823rj implements ExtractorsFactory {
    public static final /* synthetic */ C1823rj OooO00o = new C1823rj();

    private /* synthetic */ C1823rj() {
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final Extractor[] createExtractors() {
        return Mp4Extractor.OooO00o();
    }
}
