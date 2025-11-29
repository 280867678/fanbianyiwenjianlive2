package com.google.android.exoplayer2.source.mediaparser;

import android.annotation.SuppressLint;
import android.media.MediaCodec;
import android.media.MediaParser;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.extractor.DummyExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

@SuppressLint({"Override"})
/* loaded from: classes.dex */
public final class OutputConsumerAdapterV30 implements MediaParser.OutputConsumer {

    /* renamed from: a */
    public static final Pair<MediaParser.SeekPoint, MediaParser.SeekPoint> f17617a = Pair.create(MediaParser.SeekPoint.START, MediaParser.SeekPoint.START);

    /* renamed from: b */
    public static final Pattern f17618b = Pattern.compile("pattern \\(encrypt: (\\d+), skip: (\\d+)\\)");

    /* renamed from: c */
    public final ArrayList<TrackOutput> f17619c;

    /* renamed from: d */
    public final ArrayList<Format> f17620d;

    /* renamed from: e */
    public final ArrayList<MediaCodec.CryptoInfo> f17621e;

    /* renamed from: f */
    public final ArrayList<TrackOutput.CryptoData> f17622f;

    /* renamed from: g */
    public final DataReaderAdapter f17623g;

    /* renamed from: h */
    public final boolean f17624h;

    /* renamed from: i */
    public final int f17625i;
    @Nullable

    /* renamed from: j */
    public final Format f17626j;

    /* renamed from: k */
    public ExtractorOutput f17627k;
    @Nullable

    /* renamed from: l */
    public MediaParser.SeekMap f17628l;
    @Nullable

    /* renamed from: m */
    public MediaParser.SeekMap f17629m;
    @Nullable

    /* renamed from: n */
    public String f17630n;
    @Nullable

    /* renamed from: o */
    public ChunkIndex f17631o;
    @Nullable

    /* renamed from: p */
    public TimestampAdjuster f17632p;

    /* renamed from: q */
    public List<Format> f17633q;

    /* renamed from: r */
    public long f17634r;

    /* renamed from: s */
    public boolean f17635s;

    /* renamed from: t */
    public boolean f17636t;

    /* loaded from: classes.dex */
    private static final class DataReaderAdapter implements DataReader {
        @Nullable

        /* renamed from: a */
        public MediaParser.InputReader f17637a;

        public DataReaderAdapter() {
        }

        @Override // com.google.android.exoplayer2.upstream.DataReader
        public int read(byte[] bArr, int i, int i2) throws IOException {
            MediaParser.InputReader inputReader = this.f17637a;
            Util.m25335a(inputReader);
            return inputReader.read(bArr, i, i2);
        }
    }

    /* loaded from: classes.dex */
    private static final class SeekMapAdapter implements SeekMap {

        /* renamed from: a */
        public final MediaParser.SeekMap f17638a;

        /* renamed from: a */
        public static SeekPoint m27346a(MediaParser.SeekPoint seekPoint) {
            return new SeekPoint(seekPoint.timeMicros, seekPoint.position);
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        /* renamed from: b */
        public boolean mo27345b() {
            return this.f17638a.isSeekable();
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        /* renamed from: c */
        public long mo27343c() {
            long durationMicros = this.f17638a.getDurationMicros();
            if (durationMicros != -2147483648L) {
                return durationMicros;
            }
            return -9223372036854775807L;
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        /* renamed from: b */
        public SeekMap.SeekPoints mo27344b(long j) {
            Pair<MediaParser.SeekPoint, MediaParser.SeekPoint> seekPoints = this.f17638a.getSeekPoints(j);
            Object obj = seekPoints.first;
            if (obj == seekPoints.second) {
                return new SeekMap.SeekPoints(m27346a((MediaParser.SeekPoint) obj));
            }
            return new SeekMap.SeekPoints(m27346a((MediaParser.SeekPoint) obj), m27346a((MediaParser.SeekPoint) seekPoints.second));
        }
    }

    public OutputConsumerAdapterV30() {
        this(null, 7, false);
    }

    /* renamed from: a */
    public void m27354a(TimestampAdjuster timestampAdjuster) {
        this.f17632p = timestampAdjuster;
    }

    /* renamed from: b */
    public void m27350b(long j) {
        this.f17634r = j;
    }

    @Nullable
    /* renamed from: c */
    public MediaParser.SeekMap m27348c() {
        return this.f17628l;
    }

    @Nullable
    /* renamed from: d */
    public Format[] m27347d() {
        if (!this.f17635s) {
            return null;
        }
        Format[] formatArr = new Format[this.f17620d.size()];
        for (int i = 0; i < this.f17620d.size(); i++) {
            Format format = this.f17620d.get(i);
            Assertions.m25717a(format);
            formatArr[i] = format;
        }
        return formatArr;
    }

    public OutputConsumerAdapterV30(@Nullable Format format, int i, boolean z) {
        this.f17624h = z;
        this.f17626j = format;
        this.f17625i = i;
        this.f17619c = new ArrayList<>();
        this.f17620d = new ArrayList<>();
        this.f17621e = new ArrayList<>();
        this.f17622f = new ArrayList<>();
        this.f17623g = new DataReaderAdapter();
        this.f17627k = new DummyExtractorOutput();
        this.f17634r = -9223372036854775807L;
        this.f17633q = ImmutableList.m18412o();
    }

    /* renamed from: a */
    public void m27355a(ExtractorOutput extractorOutput) {
        this.f17627k = extractorOutput;
    }

    @Nullable
    /* renamed from: b */
    public ChunkIndex m27351b() {
        return this.f17631o;
    }

    /* renamed from: a */
    public void m27352a(List<Format> list) {
        this.f17633q = list;
    }

    /* renamed from: b */
    public void m27349b(String str) {
        this.f17630n = m27353a(str);
    }

    /* renamed from: a */
    public void m27357a() {
        this.f17636t = true;
    }

    /* renamed from: a */
    public Pair<MediaParser.SeekPoint, MediaParser.SeekPoint> m27356a(long j) {
        MediaParser.SeekMap seekMap = this.f17629m;
        return seekMap != null ? seekMap.getSeekPoints(j) : f17617a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static String m27353a(String str) {
        char c;
        switch (str.hashCode()) {
            case -2063506020:
                if (str.equals("android.media.mediaparser.Mp4Parser")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1870824006:
                if (str.equals("android.media.mediaparser.OggParser")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case -1566427438:
                if (str.equals("android.media.mediaparser.TsParser")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case -900207883:
                if (str.equals("android.media.mediaparser.AdtsParser")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -589864617:
                if (str.equals("android.media.mediaparser.WavParser")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 52265814:
                if (str.equals("android.media.mediaparser.PsParser")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 116768877:
                if (str.equals("android.media.mediaparser.FragmentedMp4Parser")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 376876796:
                if (str.equals("android.media.mediaparser.Ac3Parser")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 703268017:
                if (str.equals("android.media.mediaparser.AmrParser")) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case 768643067:
                if (str.equals("android.media.mediaparser.FlacParser")) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case 965962719:
                if (str.equals("android.media.mediaparser.MatroskaParser")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 1264380477:
                if (str.equals("android.media.mediaparser.Ac4Parser")) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case 1343957595:
                if (str.equals("android.media.mediaparser.Mp3Parser")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 2063134683:
                if (str.equals("android.media.mediaparser.FlvParser")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                return "video/webm";
            case 1:
            case 2:
                return "video/mp4";
            case 3:
                return "audio/mpeg";
            case 4:
                return "audio/mp4a-latm";
            case 5:
                return "audio/ac3";
            case 6:
                return "video/mp2t";
            case 7:
                return "video/x-flv";
            case '\b':
                return "audio/ogg";
            case '\t':
                return "video/mp2p";
            case '\n':
                return "audio/raw";
            case 11:
                return "audio/amr";
            case '\f':
                return "audio/ac4";
            case '\r':
                return "audio/flac";
            default:
                String valueOf = String.valueOf(str);
                throw new IllegalArgumentException(valueOf.length() != 0 ? "Illegal parser name: ".concat(valueOf) : new String("Illegal parser name: "));
        }
    }
}
