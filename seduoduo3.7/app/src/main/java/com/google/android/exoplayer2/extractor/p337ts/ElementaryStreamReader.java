package com.google.android.exoplayer2.extractor.p337ts;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.p337ts.TsPayloadReader;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* renamed from: com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader */
/* loaded from: classes.dex */
public interface ElementaryStreamReader {
    /* renamed from: a */
    void mo28829a();

    /* renamed from: a */
    void mo28828a(long j, int i);

    /* renamed from: a */
    void mo28827a(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator);

    /* renamed from: a */
    void mo28826a(ParsableByteArray parsableByteArray) throws ParserException;

    /* renamed from: b */
    void mo28825b();
}
