package com.google.android.exoplayer2.source.hls;

import android.annotation.SuppressLint;
import android.media.MediaFormat;
import android.media.MediaParser;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.source.mediaparser.InputReaderAdapterV30;
import com.google.android.exoplayer2.source.mediaparser.MediaParserUtil;
import com.google.android.exoplayer2.source.mediaparser.OutputConsumerAdapterV30;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.FileTypes;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import p013c.p017b.p018a.p019a.p040j.p044d.C0932b;

/* loaded from: classes.dex */
public final class MediaParserHlsMediaChunkExtractor implements HlsMediaChunkExtractor {

    /* renamed from: a */
    public static final HlsExtractorFactory f17441a = C0932b.f6832a;

    /* renamed from: b */
    public final OutputConsumerAdapterV30 f17442b;

    /* renamed from: c */
    public final InputReaderAdapterV30 f17443c = new InputReaderAdapterV30();

    /* renamed from: d */
    public final MediaParser f17444d;

    /* renamed from: e */
    public final Format f17445e;

    /* renamed from: f */
    public final boolean f17446f;

    /* renamed from: g */
    public final ImmutableList<MediaFormat> f17447g;

    /* renamed from: h */
    public int f17448h;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class PeekingInputReader implements MediaParser.SeekableInputReader {

        /* renamed from: a */
        public final ExtractorInput f17449a;

        /* renamed from: b */
        public int f17450b;

        public PeekingInputReader(ExtractorInput extractorInput) {
            this.f17449a = extractorInput;
        }
    }

    public MediaParserHlsMediaChunkExtractor(MediaParser mediaParser, OutputConsumerAdapterV30 outputConsumerAdapterV30, Format format, boolean z, ImmutableList<MediaFormat> immutableList, int i) {
        this.f17444d = mediaParser;
        this.f17442b = outputConsumerAdapterV30;
        this.f17446f = z;
        this.f17447g = immutableList;
        this.f17445e = format;
        this.f17448h = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ HlsMediaChunkExtractor m27476a(Uri uri, Format format, List list, TimestampAdjuster timestampAdjuster, Map map, ExtractorInput extractorInput) throws IOException {
        List list2 = list;
        if (FileTypes.m25632a(format.f13932l) == 13) {
            return new BundledHlsMediaChunkExtractor(new WebvttExtractor(format.f13923c, timestampAdjuster), format, timestampAdjuster);
        }
        boolean z = list2 != null;
        ImmutableList.Builder n = ImmutableList.m18413n();
        if (list2 != null) {
            for (int i = 0; i < list.size(); i++) {
                n.mo18319a((ImmutableList.Builder) MediaParserUtil.m27358a((Format) list.get(i)));
            }
        } else {
            n.mo18319a((ImmutableList.Builder) MediaParserUtil.m27358a(new Format.Builder().m30504f("application/cea-608").m30531a()));
        }
        ImmutableList a = n.m18411a();
        OutputConsumerAdapterV30 outputConsumerAdapterV30 = new OutputConsumerAdapterV30();
        if (list2 == null) {
            list2 = ImmutableList.m18412o();
        }
        outputConsumerAdapterV30.m27352a(list2);
        outputConsumerAdapterV30.m27354a(timestampAdjuster);
        MediaParser a2 = m27477a(outputConsumerAdapterV30, format, z, a, "android.media.mediaparser.FragmentedMp4Parser", "android.media.mediaparser.Ac3Parser", "android.media.mediaparser.Ac4Parser", "android.media.mediaparser.AdtsParser", "android.media.mediaparser.Mp3Parser", "android.media.mediaparser.TsParser");
        PeekingInputReader peekingInputReader = new PeekingInputReader(extractorInput);
        a2.advance(peekingInputReader);
        outputConsumerAdapterV30.m27349b(a2.getParserName());
        return new MediaParserHlsMediaChunkExtractor(a2, outputConsumerAdapterV30, format, z, a, peekingInputReader.f17450b);
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsMediaChunkExtractor
    /* renamed from: b */
    public boolean mo27473b() {
        String parserName = this.f17444d.getParserName();
        return "android.media.mediaparser.FragmentedMp4Parser".equals(parserName) || "android.media.mediaparser.TsParser".equals(parserName);
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsMediaChunkExtractor
    /* renamed from: c */
    public boolean mo27472c() {
        String parserName = this.f17444d.getParserName();
        return "android.media.mediaparser.Ac3Parser".equals(parserName) || "android.media.mediaparser.Ac4Parser".equals(parserName) || "android.media.mediaparser.AdtsParser".equals(parserName) || "android.media.mediaparser.Mp3Parser".equals(parserName);
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsMediaChunkExtractor
    /* renamed from: d */
    public HlsMediaChunkExtractor mo27471d() {
        Assertions.m25710b(!mo27473b());
        return new MediaParserHlsMediaChunkExtractor(m27477a(this.f17442b, this.f17445e, this.f17446f, this.f17447g, this.f17444d.getParserName()), this.f17442b, this.f17445e, this.f17446f, this.f17447g, 0);
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsMediaChunkExtractor
    /* renamed from: a */
    public void mo27474a(ExtractorOutput extractorOutput) {
        this.f17442b.m27355a(extractorOutput);
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsMediaChunkExtractor
    /* renamed from: a */
    public boolean mo27475a(ExtractorInput extractorInput) throws IOException {
        extractorInput.mo29320c(this.f17448h);
        this.f17448h = 0;
        this.f17443c.m27360a(extractorInput, extractorInput.getLength());
        return this.f17444d.advance(this.f17443c);
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsMediaChunkExtractor
    /* renamed from: a */
    public void mo27478a() {
        this.f17444d.seek(MediaParser.SeekPoint.START);
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: a */
    public static MediaParser m27477a(MediaParser.OutputConsumer outputConsumer, Format format, boolean z, ImmutableList<MediaFormat> immutableList, String... strArr) {
        MediaParser mediaParser;
        if (strArr.length == 1) {
            mediaParser = MediaParser.createByName(strArr[0], outputConsumer);
        } else {
            mediaParser = MediaParser.create(outputConsumer, strArr);
        }
        mediaParser.setParameter("android.media.mediaParser.exposeCaptionFormats", immutableList);
        mediaParser.setParameter("android.media.mediaParser.overrideInBandCaptionDeclarations", Boolean.valueOf(z));
        mediaParser.setParameter("android.media.mediaparser.inBandCryptoInfo", true);
        mediaParser.setParameter("android.media.mediaparser.eagerlyExposeTrackType", true);
        mediaParser.setParameter("android.media.mediaparser.ignoreTimestampOffset", true);
        mediaParser.setParameter("android.media.mediaparser.ts.ignoreSpliceInfoStream", true);
        mediaParser.setParameter("android.media.mediaparser.ts.mode", "hls");
        String str = format.f13929i;
        if (!TextUtils.isEmpty(str)) {
            if (!"audio/mp4a-latm".equals(MimeTypes.m25581a(str))) {
                mediaParser.setParameter("android.media.mediaparser.ts.ignoreAacStream", true);
            }
            if (!"video/avc".equals(MimeTypes.m25568j(str))) {
                mediaParser.setParameter("android.media.mediaparser.ts.ignoreAvcStream", true);
            }
        }
        return mediaParser;
    }
}
