package com.google.android.exoplayer2.extractor.ogg;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.FlacFrameReader;
import com.google.android.exoplayer2.extractor.FlacMetadataReader;
import com.google.android.exoplayer2.extractor.FlacSeekTableSeekMap;
import com.google.android.exoplayer2.extractor.FlacStreamMetadata;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.ogg.StreamReader;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class FlacReader extends StreamReader {
    @Nullable

    /* renamed from: n */
    public FlacStreamMetadata f15578n;
    @Nullable

    /* renamed from: o */
    public FlacOggSeeker f15579o;

    /* renamed from: c */
    public static boolean m28962c(ParsableByteArray parsableByteArray) {
        return parsableByteArray.m25516a() >= 5 && parsableByteArray.m25481w() == 127 && parsableByteArray.m25479y() == 1179402563;
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.StreamReader
    /* renamed from: a */
    public void mo28928a(boolean z) {
        super.mo28928a(z);
        if (z) {
            this.f15578n = null;
            this.f15579o = null;
        }
    }

    /* renamed from: b */
    public final int m28963b(ParsableByteArray parsableByteArray) {
        int i = (parsableByteArray.m25506c()[2] & 255) >> 4;
        if (i == 6 || i == 7) {
            parsableByteArray.m25497g(4);
            parsableByteArray.m25517D();
        }
        int b = FlacFrameReader.m29352b(parsableByteArray, i);
        parsableByteArray.m25499f(0);
        return b;
    }

    /* loaded from: classes.dex */
    private static final class FlacOggSeeker implements OggSeeker {

        /* renamed from: a */
        public FlacStreamMetadata f15580a;

        /* renamed from: b */
        public FlacStreamMetadata.SeekTable f15581b;

        /* renamed from: c */
        public long f15582c = -1;

        /* renamed from: d */
        public long f15583d = -1;

        public FlacOggSeeker(FlacStreamMetadata flacStreamMetadata, FlacStreamMetadata.SeekTable seekTable) {
            this.f15580a = flacStreamMetadata;
            this.f15581b = seekTable;
        }

        @Override // com.google.android.exoplayer2.extractor.ogg.OggSeeker
        /* renamed from: a */
        public long mo28934a(ExtractorInput extractorInput) {
            long j = this.f15583d;
            if (j < 0) {
                return -1L;
            }
            long j2 = -(j + 2);
            this.f15583d = -1L;
            return j2;
        }

        /* renamed from: b */
        public void m28961b(long j) {
            this.f15582c = j;
        }

        @Override // com.google.android.exoplayer2.extractor.ogg.OggSeeker
        /* renamed from: a */
        public void mo28935a(long j) {
            long[] jArr = this.f15581b.f15077a;
            this.f15583d = jArr[Util.m25288b(jArr, j, true, true)];
        }

        @Override // com.google.android.exoplayer2.extractor.ogg.OggSeeker
        /* renamed from: a */
        public SeekMap mo28936a() {
            Assertions.m25710b(this.f15582c != -1);
            return new FlacSeekTableSeekMap(this.f15580a, this.f15582c);
        }
    }

    /* renamed from: a */
    public static boolean m28964a(byte[] bArr) {
        return bArr[0] == -1;
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.StreamReader
    /* renamed from: a */
    public long mo28931a(ParsableByteArray parsableByteArray) {
        if (!m28964a(parsableByteArray.m25506c())) {
            return -1L;
        }
        return m28963b(parsableByteArray);
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.StreamReader
    /* renamed from: a */
    public boolean mo28929a(ParsableByteArray parsableByteArray, long j, StreamReader.SetupData setupData) {
        byte[] c = parsableByteArray.m25506c();
        FlacStreamMetadata flacStreamMetadata = this.f15578n;
        if (flacStreamMetadata == null) {
            FlacStreamMetadata flacStreamMetadata2 = new FlacStreamMetadata(c, 17);
            this.f15578n = flacStreamMetadata2;
            setupData.f15619a = flacStreamMetadata2.m29331a(Arrays.copyOfRange(c, 9, parsableByteArray.m25502e()), (Metadata) null);
            return true;
        } else if ((c[0] & Byte.MAX_VALUE) == 3) {
            FlacStreamMetadata.SeekTable a = FlacMetadataReader.m29346a(parsableByteArray);
            FlacStreamMetadata a2 = flacStreamMetadata.m29335a(a);
            this.f15578n = a2;
            this.f15579o = new FlacOggSeeker(a2, a);
            return true;
        } else if (!m28964a(c)) {
            return true;
        } else {
            FlacOggSeeker flacOggSeeker = this.f15579o;
            if (flacOggSeeker != null) {
                flacOggSeeker.m28961b(j);
                setupData.f15620b = this.f15579o;
            }
            Assertions.m25717a(setupData.f15619a);
            return false;
        }
    }
}
