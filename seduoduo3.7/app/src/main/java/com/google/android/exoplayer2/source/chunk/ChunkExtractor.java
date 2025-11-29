package com.google.android.exoplayer2.source.chunk;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import java.io.IOException;
import java.util.List;

/* loaded from: classes.dex */
public interface ChunkExtractor {

    /* loaded from: classes.dex */
    public interface Factory {
        @Nullable
        /* renamed from: a */
        ChunkExtractor mo27900a(int i, Format format, boolean z, List<Format> list, @Nullable TrackOutput trackOutput);
    }

    /* loaded from: classes.dex */
    public interface TrackOutputProvider {
        /* renamed from: a */
        TrackOutput mo27899a(int i, int i2);
    }

    /* renamed from: a */
    void mo27860a(@Nullable TrackOutputProvider trackOutputProvider, long j, long j2);

    /* renamed from: a */
    boolean mo27861a(ExtractorInput extractorInput) throws IOException;

    @Nullable
    /* renamed from: b */
    ChunkIndex mo27857b();

    @Nullable
    /* renamed from: c */
    Format[] mo27855c();

    void release();
}
