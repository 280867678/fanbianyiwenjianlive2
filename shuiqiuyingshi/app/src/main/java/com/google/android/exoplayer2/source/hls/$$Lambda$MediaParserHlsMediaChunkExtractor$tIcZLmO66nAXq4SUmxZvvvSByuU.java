package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import java.util.List;
import java.util.Map;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.source.hls.-$$Lambda$MediaParserHlsMediaChunkExtractor$tIcZLmO66nAXq4SUmxZvvvSByuU  reason: invalid class name */
/* loaded from: classes7.dex */
public final /* synthetic */ class $$Lambda$MediaParserHlsMediaChunkExtractor$tIcZLmO66nAXq4SUmxZvvvSByuU implements HlsExtractorFactory {
    public static final /* synthetic */ $$Lambda$MediaParserHlsMediaChunkExtractor$tIcZLmO66nAXq4SUmxZvvvSByuU INSTANCE = new $$Lambda$MediaParserHlsMediaChunkExtractor$tIcZLmO66nAXq4SUmxZvvvSByuU();

    private /* synthetic */ $$Lambda$MediaParserHlsMediaChunkExtractor$tIcZLmO66nAXq4SUmxZvvvSByuU() {
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsExtractorFactory
    /* renamed from: createExtractor */
    public final HlsMediaChunkExtractor mo360createExtractor(Uri uri, Format format, List list, TimestampAdjuster timestampAdjuster, Map map, ExtractorInput extractorInput) {
        return MediaParserHlsMediaChunkExtractor.lambda$static$0(uri, format, list, timestampAdjuster, map, extractorInput);
    }
}
