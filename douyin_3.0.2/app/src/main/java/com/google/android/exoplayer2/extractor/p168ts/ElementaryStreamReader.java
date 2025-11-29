package com.google.android.exoplayer2.extractor.p168ts;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.p168ts.TsPayloadReader;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* renamed from: com.google.android.exoplayer2.extractor.ts.g */
/* loaded from: classes.dex */
public interface ElementaryStreamReader {
    /* renamed from: a */
    void mo22820a();

    /* renamed from: a */
    void mo22819a(long j, boolean z);

    /* renamed from: a */
    void mo22818a(ExtractorOutput gVar, TsPayloadReader.C2201d dVar);

    /* renamed from: a */
    void mo22817a(ParsableByteArray qVar) throws ParserException;

    /* renamed from: b */
    void mo22816b();
}
