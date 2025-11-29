package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.util.oj */
/* loaded from: classes6.dex */
public final /* synthetic */ class C1716oj implements ExtractorsFactory {
    public static final /* synthetic */ C1716oj OooO00o = new C1716oj();

    private /* synthetic */ C1716oj() {
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final Extractor[] createExtractors() {
        return Mp3Extractor.OooO00o();
    }
}
