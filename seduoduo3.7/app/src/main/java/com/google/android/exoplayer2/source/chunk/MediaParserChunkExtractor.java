package com.google.android.exoplayer2.source.chunk;

import android.annotation.SuppressLint;
import android.media.MediaParser;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.extractor.DummyTrackOutput;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.chunk.ChunkExtractor;
import com.google.android.exoplayer2.source.mediaparser.InputReaderAdapterV30;
import com.google.android.exoplayer2.source.mediaparser.MediaParserUtil;
import com.google.android.exoplayer2.source.mediaparser.OutputConsumerAdapterV30;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p013c.p017b.p018a.p019a.p040j.p042b.C0924b;

/* loaded from: classes.dex */
public final class MediaParserChunkExtractor implements ChunkExtractor {

    /* renamed from: a */
    public static final ChunkExtractor.Factory f17000a = C0924b.f6820a;

    /* renamed from: b */
    public final OutputConsumerAdapterV30 f17001b;

    /* renamed from: c */
    public final InputReaderAdapterV30 f17002c = new InputReaderAdapterV30();

    /* renamed from: d */
    public final MediaParser f17003d;

    /* renamed from: e */
    public final TrackOutputProviderAdapter f17004e;

    /* renamed from: f */
    public final DummyTrackOutput f17005f;

    /* renamed from: g */
    public long f17006g;
    @Nullable

    /* renamed from: h */
    public ChunkExtractor.TrackOutputProvider f17007h;
    @Nullable

    /* renamed from: i */
    public Format[] f17008i;

    /* loaded from: classes.dex */
    private class TrackOutputProviderAdapter implements ExtractorOutput {
        public TrackOutputProviderAdapter() {
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
        /* renamed from: a */
        public TrackOutput mo27185a(int i, int i2) {
            return MediaParserChunkExtractor.this.f17007h != null ? MediaParserChunkExtractor.this.f17007h.mo27899a(i, i2) : MediaParserChunkExtractor.this.f17005f;
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
        /* renamed from: a */
        public void mo27182a(SeekMap seekMap) {
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
        /* renamed from: a */
        public void mo27186a() {
            MediaParserChunkExtractor mediaParserChunkExtractor = MediaParserChunkExtractor.this;
            mediaParserChunkExtractor.f17008i = mediaParserChunkExtractor.f17001b.m27347d();
        }
    }

    @SuppressLint({"WrongConstant"})
    public MediaParserChunkExtractor(int i, Format format, List<Format> list) {
        this.f17001b = new OutputConsumerAdapterV30(format, i, true);
        String str = format.f13931k;
        Assertions.m25717a(str);
        String str2 = MimeTypes.m25566l(str) ? "android.media.mediaparser.MatroskaParser" : "android.media.mediaparser.FragmentedMp4Parser";
        this.f17001b.m27349b(str2);
        this.f17003d = MediaParser.createByName(str2, this.f17001b);
        this.f17003d.setParameter("android.media.mediaparser.matroska.disableCuesSeeking", true);
        this.f17003d.setParameter("android.media.mediaparser.inBandCryptoInfo", true);
        this.f17003d.setParameter("android.media.mediaparser.includeSupplementalData", true);
        this.f17003d.setParameter("android.media.mediaparser.eagerlyExposeTrackType", true);
        this.f17003d.setParameter("android.media.mediaparser.exposeDummySeekMap", true);
        this.f17003d.setParameter("android.media.mediaParser.exposeChunkIndexAsMediaFormat", true);
        this.f17003d.setParameter("android.media.mediaParser.overrideInBandCaptionDeclarations", true);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            arrayList.add(MediaParserUtil.m27358a(list.get(i2)));
        }
        this.f17003d.setParameter("android.media.mediaParser.exposeCaptionFormats", arrayList);
        this.f17001b.m27352a(list);
        this.f17004e = new TrackOutputProviderAdapter();
        this.f17005f = new DummyTrackOutput();
        this.f17006g = -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkExtractor
    public void release() {
        this.f17003d.release();
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkExtractor
    @Nullable
    /* renamed from: b */
    public ChunkIndex mo27857b() {
        return this.f17001b.m27351b();
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkExtractor
    @Nullable
    /* renamed from: c */
    public Format[] mo27855c() {
        return this.f17008i;
    }

    /* renamed from: a */
    public static /* synthetic */ ChunkExtractor m27862a(int i, Format format, boolean z, List list, TrackOutput trackOutput) {
        if (!MimeTypes.m25565m(format.f13931k)) {
            return new MediaParserChunkExtractor(i, format, list);
        }
        Log.m25592d("MediaPrsrChunkExtractor", "Ignoring an unsupported text track.");
        return null;
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkExtractor
    /* renamed from: a */
    public void mo27860a(@Nullable ChunkExtractor.TrackOutputProvider trackOutputProvider, long j, long j2) {
        this.f17007h = trackOutputProvider;
        this.f17001b.m27350b(j2);
        this.f17001b.m27355a(this.f17004e);
        this.f17006g = j;
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkExtractor
    /* renamed from: a */
    public boolean mo27861a(ExtractorInput extractorInput) throws IOException {
        m27863a();
        this.f17002c.m27360a(extractorInput, extractorInput.getLength());
        return this.f17003d.advance(this.f17002c);
    }

    /* renamed from: a */
    public final void m27863a() {
        MediaParser.SeekMap c = this.f17001b.m27348c();
        long j = this.f17006g;
        if (j != -9223372036854775807L && c != null) {
            this.f17003d.seek((MediaParser.SeekPoint) c.getSeekPoints(j).first);
            this.f17006g = -9223372036854775807L;
        }
    }
}
