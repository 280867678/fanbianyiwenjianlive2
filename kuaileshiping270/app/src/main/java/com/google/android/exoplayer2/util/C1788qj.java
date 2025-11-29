package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.util.qj */
/* loaded from: classes6.dex */
public final /* synthetic */ class C1788qj implements ExtractorsFactory {
    public static final /* synthetic */ C1788qj OooO00o = new C1788qj();

    private /* synthetic */ C1788qj() {
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final Extractor[] createExtractors() {
        return FragmentedMp4Extractor.OooO00o();
    }
}
