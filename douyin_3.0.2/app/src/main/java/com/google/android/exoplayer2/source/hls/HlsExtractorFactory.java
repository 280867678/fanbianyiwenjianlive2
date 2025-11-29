package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.hls.g */
/* loaded from: classes.dex */
public interface HlsExtractorFactory {

    /* renamed from: j */
    public static final HlsExtractorFactory f16313j = new DefaultHlsExtractorFactory();

    /* renamed from: a */
    Pair<Extractor, Boolean> mo21778a(Extractor eVar, Uri uri, Format format, List<Format> list, DrmInitData drmInitData, TimestampAdjuster yVar);
}
