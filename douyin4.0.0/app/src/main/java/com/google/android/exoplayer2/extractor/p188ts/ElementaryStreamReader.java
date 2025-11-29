package com.google.android.exoplayer2.extractor.p188ts;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.p188ts.TsPayloadReader;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* renamed from: com.google.android.exoplayer2.extractor.ts.g */
/* loaded from: classes.dex */
public interface ElementaryStreamReader {
    /* renamed from: a */
    void mo25405a();

    /* renamed from: a */
    void mo25404a(long j, boolean z);

    /* renamed from: a */
    void mo25403a(ExtractorOutput gVar, TsPayloadReader.C2563d dVar);

    /* renamed from: a */
    void mo25402a(ParsableByteArray qVar) throws ParserException;

    /* renamed from: b */
    void mo25401b();
}
