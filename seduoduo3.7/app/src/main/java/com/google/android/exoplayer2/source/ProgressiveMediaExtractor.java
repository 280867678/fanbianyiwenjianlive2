package com.google.android.exoplayer2.source;

import android.net.Uri;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.upstream.DataReader;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public interface ProgressiveMediaExtractor {

    /* loaded from: classes.dex */
    public interface Factory {
        /* renamed from: a */
        ProgressiveMediaExtractor mo28123a();
    }

    /* renamed from: a */
    int mo28126a(PositionHolder positionHolder) throws IOException;

    /* renamed from: a */
    void mo28128a();

    /* renamed from: a */
    void mo28127a(long j, long j2);

    /* renamed from: a */
    void mo28125a(DataReader dataReader, Uri uri, Map<String, List<String>> map, long j, long j2, ExtractorOutput extractorOutput) throws IOException;

    /* renamed from: b */
    long mo28124b();

    void release();
}
