package com.google.android.exoplayer2.extractor.p188ts;

import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.p188ts.TsPayloadReader;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;

/* renamed from: com.google.android.exoplayer2.extractor.ts.q */
/* loaded from: classes.dex */
public interface SectionPayloadReader {
    /* renamed from: a */
    void mo25381a(ParsableByteArray qVar);

    /* renamed from: a */
    void mo25380a(TimestampAdjuster yVar, ExtractorOutput gVar, TsPayloadReader.C2563d dVar);
}
