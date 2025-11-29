package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.extractor.p188ts.Ac3Extractor;
import com.google.android.exoplayer2.extractor.p188ts.AdtsExtractor;
import com.google.android.exoplayer2.extractor.p188ts.DefaultTsPayloadReaderFactory;
import com.google.android.exoplayer2.extractor.p188ts.TsExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.hls.d */
/* loaded from: classes.dex */
public final class DefaultHlsExtractorFactory implements HlsExtractorFactory {

    /* renamed from: a */
    public static final String f18304a = ".aac";

    /* renamed from: b */
    public static final String f18305b = ".ac3";

    /* renamed from: c */
    public static final String f18306c = ".ec3";

    /* renamed from: d */
    public static final String f18307d = ".mp3";

    /* renamed from: e */
    public static final String f18308e = ".mp4";

    /* renamed from: f */
    public static final String f18309f = ".m4";

    /* renamed from: g */
    public static final String f18310g = ".mp4";

    /* renamed from: h */
    public static final String f18311h = ".vtt";

    /* renamed from: i */
    public static final String f18312i = ".webvtt";

    @Override // com.google.android.exoplayer2.source.hls.HlsExtractorFactory
    /* renamed from: a */
    public Pair<Extractor, Boolean> mo24363a(Extractor eVar, Uri uri, Format format, List<Format> list, DrmInitData drmInitData, TimestampAdjuster yVar) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            lastPathSegment = "";
        }
        boolean z = false;
        if (MimeTypes.f20429O.equals(format.f15213h) || lastPathSegment.endsWith(f18312i) || lastPathSegment.endsWith(f18311h)) {
            eVar = new WebvttExtractor(format.f15205A, yVar);
        } else if (lastPathSegment.endsWith(f18304a)) {
            eVar = new AdtsExtractor();
            z = true;
        } else if (lastPathSegment.endsWith(f18305b) || lastPathSegment.endsWith(f18306c)) {
            eVar = new Ac3Extractor();
            z = true;
        } else if (lastPathSegment.endsWith(f18307d)) {
            eVar = new Mp3Extractor(0, 0L);
            z = true;
        } else if (eVar == null) {
            if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(f18309f, lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5)) {
                eVar = new FragmentedMp4Extractor(0, yVar, null, drmInitData, list != null ? list : Collections.emptyList());
            } else {
                int i = 16;
                if (list != null) {
                    i = 48;
                } else {
                    list = Collections.emptyList();
                }
                String str = format.f15210e;
                if (!TextUtils.isEmpty(str)) {
                    if (!MimeTypes.f20470r.equals(MimeTypes.m22827f(str))) {
                        i |= 2;
                    }
                    if (!MimeTypes.f20460h.equals(MimeTypes.m22828e(str))) {
                        i |= 4;
                    }
                }
                eVar = new TsExtractor(2, yVar, new DefaultTsPayloadReaderFactory(i, list));
            }
        }
        return Pair.create(eVar, Boolean.valueOf(z));
    }
}
