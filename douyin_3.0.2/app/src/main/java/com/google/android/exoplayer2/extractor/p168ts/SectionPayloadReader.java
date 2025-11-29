package com.google.android.exoplayer2.extractor.p168ts;

import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.p168ts.TsPayloadReader;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;

/* renamed from: com.google.android.exoplayer2.extractor.ts.q */
/* loaded from: classes.dex */
public interface SectionPayloadReader {
    /* renamed from: a */
    void mo22796a(ParsableByteArray qVar);

    /* renamed from: a */
    void mo22795a(TimestampAdjuster yVar, ExtractorOutput gVar, TsPayloadReader.C2201d dVar);
}
