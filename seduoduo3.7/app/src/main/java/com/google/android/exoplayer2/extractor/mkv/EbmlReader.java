package com.google.android.exoplayer2.extractor.mkv;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import java.io.IOException;

/* loaded from: classes.dex */
public interface EbmlReader {
    /* renamed from: a */
    void mo29222a(EbmlProcessor ebmlProcessor);

    /* renamed from: a */
    boolean mo29223a(ExtractorInput extractorInput) throws IOException;

    void reset();
}
