package com.google.android.exoplayer2.source.hls;

import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.extractor.p337ts.Ac3Extractor;
import com.google.android.exoplayer2.extractor.p337ts.Ac4Extractor;
import com.google.android.exoplayer2.extractor.p337ts.AdtsExtractor;
import com.google.android.exoplayer2.extractor.p337ts.TsExtractor;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import java.io.IOException;

/* loaded from: classes.dex */
public final class BundledHlsMediaChunkExtractor implements HlsMediaChunkExtractor {

    /* renamed from: a */
    public static final PositionHolder f17248a = new PositionHolder();
    @VisibleForTesting

    /* renamed from: b */
    public final Extractor f17249b;

    /* renamed from: c */
    public final Format f17250c;

    /* renamed from: d */
    public final TimestampAdjuster f17251d;

    public BundledHlsMediaChunkExtractor(Extractor extractor, Format format, TimestampAdjuster timestampAdjuster) {
        this.f17249b = extractor;
        this.f17250c = format;
        this.f17251d = timestampAdjuster;
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsMediaChunkExtractor
    /* renamed from: a */
    public void mo27474a(ExtractorOutput extractorOutput) {
        this.f17249b.mo27314a(extractorOutput);
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsMediaChunkExtractor
    /* renamed from: b */
    public boolean mo27473b() {
        Extractor extractor = this.f17249b;
        return (extractor instanceof TsExtractor) || (extractor instanceof FragmentedMp4Extractor);
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsMediaChunkExtractor
    /* renamed from: c */
    public boolean mo27472c() {
        Extractor extractor = this.f17249b;
        return (extractor instanceof AdtsExtractor) || (extractor instanceof Ac3Extractor) || (extractor instanceof Ac4Extractor) || (extractor instanceof Mp3Extractor);
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsMediaChunkExtractor
    /* renamed from: d */
    public HlsMediaChunkExtractor mo27471d() {
        Extractor extractor;
        Assertions.m25710b(!mo27473b());
        Extractor extractor2 = this.f17249b;
        if (extractor2 instanceof WebvttExtractor) {
            extractor = new WebvttExtractor(this.f17250c.f13923c, this.f17251d);
        } else if (extractor2 instanceof AdtsExtractor) {
            extractor = new AdtsExtractor();
        } else if (extractor2 instanceof Ac3Extractor) {
            extractor = new Ac3Extractor();
        } else if (extractor2 instanceof Ac4Extractor) {
            extractor = new Ac4Extractor();
        } else if (extractor2 instanceof Mp3Extractor) {
            extractor = new Mp3Extractor();
        } else {
            String valueOf = String.valueOf(extractor2.getClass().getSimpleName());
            throw new IllegalStateException(valueOf.length() != 0 ? "Unexpected extractor type for recreation: ".concat(valueOf) : new String("Unexpected extractor type for recreation: "));
        }
        return new BundledHlsMediaChunkExtractor(extractor, this.f17250c, this.f17251d);
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsMediaChunkExtractor
    /* renamed from: a */
    public boolean mo27475a(ExtractorInput extractorInput) throws IOException {
        return this.f17249b.mo27315a(extractorInput, f17248a) == 0;
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsMediaChunkExtractor
    /* renamed from: a */
    public void mo27478a() {
        this.f17249b.mo27317a(0L, 0L);
    }
}
