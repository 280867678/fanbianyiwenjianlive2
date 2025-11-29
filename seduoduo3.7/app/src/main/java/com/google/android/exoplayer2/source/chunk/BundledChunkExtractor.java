package com.google.android.exoplayer2.source.chunk;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.extractor.DummyTrackOutput;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.extractor.rawcc.RawCcExtractor;
import com.google.android.exoplayer2.source.chunk.ChunkExtractor;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.List;
import p013c.p017b.p018a.p019a.p040j.p042b.C0923a;

/* loaded from: classes.dex */
public final class BundledChunkExtractor implements ExtractorOutput, ChunkExtractor {

    /* renamed from: a */
    public static final ChunkExtractor.Factory f16930a = C0923a.f6819a;

    /* renamed from: b */
    public static final PositionHolder f16931b = new PositionHolder();

    /* renamed from: c */
    public final Extractor f16932c;

    /* renamed from: d */
    public final int f16933d;

    /* renamed from: e */
    public final Format f16934e;

    /* renamed from: f */
    public final SparseArray<BindingTrackOutput> f16935f = new SparseArray<>();

    /* renamed from: g */
    public boolean f16936g;
    @Nullable

    /* renamed from: h */
    public ChunkExtractor.TrackOutputProvider f16937h;

    /* renamed from: i */
    public long f16938i;

    /* renamed from: j */
    public SeekMap f16939j;

    /* renamed from: k */
    public Format[] f16940k;

    public BundledChunkExtractor(Extractor extractor, int i, Format format) {
        this.f16932c = extractor;
        this.f16933d = i;
        this.f16934e = format;
    }

    /* renamed from: a */
    public static /* synthetic */ ChunkExtractor m27906a(int i, Format format, boolean z, List list, TrackOutput trackOutput) {
        Extractor extractor;
        String str = format.f13931k;
        if (MimeTypes.m25565m(str)) {
            if (!"application/x-rawcc".equals(str)) {
                return null;
            }
            extractor = new RawCcExtractor(format);
        } else if (MimeTypes.m25566l(str)) {
            extractor = new MatroskaExtractor(1);
        } else {
            extractor = new FragmentedMp4Extractor(z ? 4 : 0, null, null, list, trackOutput);
        }
        return new BundledChunkExtractor(extractor, i, format);
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkExtractor
    @Nullable
    /* renamed from: b */
    public ChunkIndex mo27857b() {
        SeekMap seekMap = this.f16939j;
        if (seekMap instanceof ChunkIndex) {
            return (ChunkIndex) seekMap;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkExtractor
    @Nullable
    /* renamed from: c */
    public Format[] mo27855c() {
        return this.f16940k;
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkExtractor
    public void release() {
        this.f16932c.release();
    }

    /* loaded from: classes.dex */
    private static final class BindingTrackOutput implements TrackOutput {

        /* renamed from: a */
        public final int f16941a;

        /* renamed from: b */
        public final int f16942b;
        @Nullable

        /* renamed from: c */
        public final Format f16943c;

        /* renamed from: d */
        public final DummyTrackOutput f16944d = new DummyTrackOutput();

        /* renamed from: e */
        public Format f16945e;

        /* renamed from: f */
        public TrackOutput f16946f;

        /* renamed from: g */
        public long f16947g;

        public BindingTrackOutput(int i, int i2, @Nullable Format format) {
            this.f16941a = i;
            this.f16942b = i2;
            this.f16943c = format;
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* renamed from: a */
        public /* synthetic */ int mo27490a(DataReader dataReader, int i, boolean z) throws IOException {
            return p013c.p017b.p018a.p019a.p024e.TrackOutput.m35958a(this, dataReader, i, z);
        }

        /* renamed from: a */
        public void m27905a(@Nullable ChunkExtractor.TrackOutputProvider trackOutputProvider, long j) {
            if (trackOutputProvider == null) {
                this.f16946f = this.f16944d;
                return;
            }
            this.f16947g = j;
            this.f16946f = trackOutputProvider.mo27899a(this.f16941a, this.f16942b);
            Format format = this.f16945e;
            if (format != null) {
                this.f16946f.mo27492a(format);
            }
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* renamed from: a */
        public /* synthetic */ void mo27488a(ParsableByteArray parsableByteArray, int i) {
            p013c.p017b.p018a.p019a.p024e.TrackOutput.m35957a(this, parsableByteArray, i);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* renamed from: a */
        public void mo27492a(Format format) {
            Format format2 = this.f16943c;
            if (format2 != null) {
                format = format.m30536c(format2);
            }
            this.f16945e = format;
            TrackOutput trackOutput = this.f16946f;
            Util.m25335a(trackOutput);
            trackOutput.mo27492a(this.f16945e);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* renamed from: a */
        public int mo27489a(DataReader dataReader, int i, boolean z, int i2) throws IOException {
            TrackOutput trackOutput = this.f16946f;
            Util.m25335a(trackOutput);
            return trackOutput.mo27490a(dataReader, i, z);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* renamed from: a */
        public void mo27487a(ParsableByteArray parsableByteArray, int i, int i2) {
            TrackOutput trackOutput = this.f16946f;
            Util.m25335a(trackOutput);
            trackOutput.mo27488a(parsableByteArray, i);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* renamed from: a */
        public void mo27486a(long j, int i, int i2, int i3, @Nullable TrackOutput.CryptoData cryptoData) {
            long j2 = this.f16947g;
            if (j2 != -9223372036854775807L && j >= j2) {
                this.f16946f = this.f16944d;
            }
            TrackOutput trackOutput = this.f16946f;
            Util.m25335a(trackOutput);
            trackOutput.mo27486a(j, i, i2, i3, cryptoData);
        }
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkExtractor
    /* renamed from: a */
    public void mo27860a(@Nullable ChunkExtractor.TrackOutputProvider trackOutputProvider, long j, long j2) {
        this.f16937h = trackOutputProvider;
        this.f16938i = j2;
        if (!this.f16936g) {
            this.f16932c.mo27314a(this);
            if (j != -9223372036854775807L) {
                this.f16932c.mo27317a(0L, j);
            }
            this.f16936g = true;
            return;
        }
        Extractor extractor = this.f16932c;
        if (j == -9223372036854775807L) {
            j = 0;
        }
        extractor.mo27317a(0L, j);
        for (int i = 0; i < this.f16935f.size(); i++) {
            this.f16935f.valueAt(i).m27905a(trackOutputProvider, j2);
        }
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkExtractor
    /* renamed from: a */
    public boolean mo27861a(ExtractorInput extractorInput) throws IOException {
        int a = this.f16932c.mo27315a(extractorInput, f16931b);
        Assertions.m25710b(a != 1);
        return a == 0;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    /* renamed from: a */
    public TrackOutput mo27185a(int i, int i2) {
        BindingTrackOutput bindingTrackOutput = this.f16935f.get(i);
        if (bindingTrackOutput == null) {
            Assertions.m25710b(this.f16940k == null);
            bindingTrackOutput = new BindingTrackOutput(i, i2, i2 == this.f16933d ? this.f16934e : null);
            bindingTrackOutput.m27905a(this.f16937h, this.f16938i);
            this.f16935f.put(i, bindingTrackOutput);
        }
        return bindingTrackOutput;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    /* renamed from: a */
    public void mo27186a() {
        Format[] formatArr = new Format[this.f16935f.size()];
        for (int i = 0; i < this.f16935f.size(); i++) {
            Format format = this.f16935f.valueAt(i).f16945e;
            Assertions.m25712b(format);
            formatArr[i] = format;
        }
        this.f16940k = formatArr;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    /* renamed from: a */
    public void mo27182a(SeekMap seekMap) {
        this.f16939j = seekMap;
    }
}
