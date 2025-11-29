package com.google.android.exoplayer2.extractor.p337ts;

import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.p337ts.TsPayloadReader;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;

/* renamed from: com.google.android.exoplayer2.extractor.ts.SectionPayloadReader */
/* loaded from: classes.dex */
public interface SectionPayloadReader {
    /* renamed from: a */
    void mo28753a(ParsableByteArray parsableByteArray);

    /* renamed from: a */
    void mo28751a(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator);
}
