package com.google.android.exoplayer2.extractor.ogg;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.SeekMap;
import java.io.IOException;

/* loaded from: classes.dex */
public interface OggSeeker {
    /* renamed from: a */
    long mo28934a(ExtractorInput extractorInput) throws IOException;

    @Nullable
    /* renamed from: a */
    SeekMap mo28936a();

    /* renamed from: a */
    void mo28935a(long j);
}
