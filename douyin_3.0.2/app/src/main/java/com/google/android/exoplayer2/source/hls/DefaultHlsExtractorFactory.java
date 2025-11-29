package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.extractor.p168ts.Ac3Extractor;
import com.google.android.exoplayer2.extractor.p168ts.AdtsExtractor;
import com.google.android.exoplayer2.extractor.p168ts.DefaultTsPayloadReaderFactory;
import com.google.android.exoplayer2.extractor.p168ts.TsExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.hls.d */
/* loaded from: classes.dex */
public final class DefaultHlsExtractorFactory implements HlsExtractorFactory {

    /* renamed from: a */
    public static final String f16278a = ".aac";

    /* renamed from: b */
    public static final String f16279b = ".ac3";

    /* renamed from: c */
    public static final String f16280c = ".ec3";

    /* renamed from: d */
    public static final String f16281d = ".mp3";

    /* renamed from: e */
    public static final String f16282e = ".mp4";

    /* renamed from: f */
    public static final String f16283f = ".m4";

    /* renamed from: g */
    public static final String f16284g = ".mp4";

    /* renamed from: h */
    public static final String f16285h = ".vtt";

    /* renamed from: i */
    public static final String f16286i = ".webvtt";

    @Override // com.google.android.exoplayer2.source.hls.HlsExtractorFactory
    /* renamed from: a */
    public Pair<Extractor, Boolean> mo21778a(Extractor eVar, Uri uri, Format format, List<Format> list, DrmInitData drmInitData, TimestampAdjuster yVar) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            lastPathSegment = "";
        }
        boolean z = false;
        if (MimeTypes.f18403O.equals(format.f13187h) || lastPathSegment.endsWith(f16286i) || lastPathSegment.endsWith(f16285h)) {
            eVar = new WebvttExtractor(format.f13179A, yVar);
        } else if (lastPathSegment.endsWith(f16278a)) {
            eVar = new AdtsExtractor();
            z = true;
        } else if (lastPathSegment.endsWith(f16279b) || lastPathSegment.endsWith(f16280c)) {
            eVar = new Ac3Extractor();
            z = true;
        } else if (lastPathSegment.endsWith(f16281d)) {
            eVar = new Mp3Extractor(0, 0L);
            z = true;
        } else if (eVar == null) {
            if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(f16283f, lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5)) {
                eVar = new FragmentedMp4Extractor(0, yVar, null, drmInitData, list != null ? list : Collections.emptyList());
            } else {
                int i = 16;
                if (list != null) {
                    i = 48;
                } else {
                    list = Collections.emptyList();
                }
                String str = format.f13184e;
                if (!TextUtils.isEmpty(str)) {
                    if (!MimeTypes.f18444r.equals(MimeTypes.m20242f(str))) {
                        i |= 2;
                    }
                    if (!MimeTypes.f18434h.equals(MimeTypes.m20243e(str))) {
                        i |= 4;
                    }
                }
                eVar = new TsExtractor(2, yVar, new DefaultTsPayloadReaderFactory(i, list));
            }
        }
        return Pair.create(eVar, Boolean.valueOf(z));
    }
}
