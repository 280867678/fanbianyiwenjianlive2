package com.google.android.exoplayer2.source;

import android.annotation.SuppressLint;
import android.media.MediaParser;
import android.net.Uri;
import android.util.Pair;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.source.ProgressiveMediaExtractor;
import com.google.android.exoplayer2.source.mediaparser.InputReaderAdapterV30;
import com.google.android.exoplayer2.source.mediaparser.OutputConsumerAdapterV30;
import com.google.android.exoplayer2.upstream.DataReader;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import p013c.p017b.p018a.p019a.p040j.C0954o;

/* loaded from: classes.dex */
public final class MediaParserExtractorAdapter implements ProgressiveMediaExtractor {

    /* renamed from: a */
    public static final ProgressiveMediaExtractor.Factory f16635a = C0954o.f6876a;

    /* renamed from: b */
    public final OutputConsumerAdapterV30 f16636b = new OutputConsumerAdapterV30();

    /* renamed from: c */
    public final InputReaderAdapterV30 f16637c = new InputReaderAdapterV30();

    /* renamed from: d */
    public final MediaParser f16638d = MediaParser.create(this.f16636b, new String[0]);

    /* renamed from: e */
    public String f16639e = "android.media.mediaparser.UNKNOWN";

    @SuppressLint({"WrongConstant"})
    public MediaParserExtractorAdapter() {
        this.f16638d.setParameter("android.media.mediaparser.eagerlyExposeTrackType", true);
        this.f16638d.setParameter("android.media.mediaparser.inBandCryptoInfo", true);
        this.f16638d.setParameter("android.media.mediaparser.includeSupplementalData", true);
    }

    @Override // com.google.android.exoplayer2.source.ProgressiveMediaExtractor
    /* renamed from: a */
    public void mo28125a(DataReader dataReader, Uri uri, Map<String, List<String>> map, long j, long j2, ExtractorOutput extractorOutput) throws IOException {
        this.f16636b.m27355a(extractorOutput);
        this.f16637c.m27360a(dataReader, j2);
        this.f16637c.m27361a(j);
        String parserName = this.f16638d.getParserName();
        if ("android.media.mediaparser.UNKNOWN".equals(parserName)) {
            this.f16638d.advance(this.f16637c);
            this.f16639e = this.f16638d.getParserName();
            this.f16636b.m27349b(this.f16639e);
        } else if (!parserName.equals(this.f16639e)) {
            this.f16639e = this.f16638d.getParserName();
            this.f16636b.m27349b(this.f16639e);
        }
    }

    @Override // com.google.android.exoplayer2.source.ProgressiveMediaExtractor
    /* renamed from: b */
    public long mo28124b() {
        return this.f16637c.m27359b();
    }

    @Override // com.google.android.exoplayer2.source.ProgressiveMediaExtractor
    public void release() {
        this.f16638d.release();
    }

    @Override // com.google.android.exoplayer2.source.ProgressiveMediaExtractor
    /* renamed from: a */
    public void mo28128a() {
        if ("android.media.mediaparser.Mp3Parser".equals(this.f16639e)) {
            this.f16636b.m27357a();
        }
    }

    @Override // com.google.android.exoplayer2.source.ProgressiveMediaExtractor
    /* renamed from: a */
    public void mo28127a(long j, long j2) {
        this.f16637c.m27361a(j);
        Pair<MediaParser.SeekPoint, MediaParser.SeekPoint> a = this.f16636b.m27356a(j2);
        this.f16638d.seek((MediaParser.SeekPoint) (((MediaParser.SeekPoint) a.second).position == j ? a.second : a.first));
    }

    @Override // com.google.android.exoplayer2.source.ProgressiveMediaExtractor
    /* renamed from: a */
    public int mo28126a(PositionHolder positionHolder) throws IOException {
        boolean advance = this.f16638d.advance(this.f16637c);
        positionHolder.f15088a = this.f16637c.m27362a();
        if (!advance) {
            return -1;
        }
        return positionHolder.f15088a != -1 ? 1 : 0;
    }
}
