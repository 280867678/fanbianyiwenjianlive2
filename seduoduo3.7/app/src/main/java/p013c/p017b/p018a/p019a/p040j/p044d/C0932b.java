package p013c.p017b.p018a.p019a.p040j.p044d;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.source.hls.HlsExtractorFactory;
import com.google.android.exoplayer2.source.hls.HlsMediaChunkExtractor;
import com.google.android.exoplayer2.source.hls.MediaParserHlsMediaChunkExtractor;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import java.util.List;
import java.util.Map;

/* compiled from: lambda */
/* renamed from: c.b.a.a.j.d.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C0932b implements HlsExtractorFactory {

    /* renamed from: a */
    public static final /* synthetic */ C0932b f6832a = new C0932b();

    private /* synthetic */ C0932b() {
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsExtractorFactory
    /* renamed from: a */
    public final HlsMediaChunkExtractor mo27581a(Uri uri, Format format, List list, TimestampAdjuster timestampAdjuster, Map map, ExtractorInput extractorInput) {
        return MediaParserHlsMediaChunkExtractor.m27476a(uri, format, list, timestampAdjuster, map, extractorInput);
    }
}
