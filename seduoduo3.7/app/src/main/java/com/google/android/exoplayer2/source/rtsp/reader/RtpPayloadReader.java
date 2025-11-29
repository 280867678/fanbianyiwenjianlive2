package com.google.android.exoplayer2.source.rtsp.reader;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* loaded from: classes.dex */
public interface RtpPayloadReader {

    /* loaded from: classes.dex */
    public interface Factory {
    }

    /* renamed from: a */
    void mo27053a(long j, int i);

    /* renamed from: a */
    void mo27052a(long j, long j2);

    /* renamed from: a */
    void mo27051a(ExtractorOutput extractorOutput, int i);

    /* renamed from: a */
    void mo27050a(ParsableByteArray parsableByteArray, long j, int i, boolean z) throws ParserException;
}
