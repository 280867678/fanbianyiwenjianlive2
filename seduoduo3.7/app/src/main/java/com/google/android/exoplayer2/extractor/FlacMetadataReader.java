package com.google.android.exoplayer2.extractor;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.FlacStreamMetadata;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Decoder;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.common.base.Charsets;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class FlacMetadataReader {

    /* loaded from: classes.dex */
    public static final class FlacStreamMetadataHolder {
        @Nullable

        /* renamed from: a */
        public FlacStreamMetadata f15062a;

        public FlacStreamMetadataHolder(@Nullable FlacStreamMetadata flacStreamMetadata) {
            this.f15062a = flacStreamMetadata;
        }
    }

    @Nullable
    /* renamed from: a */
    public static Metadata m29347a(ExtractorInput extractorInput, boolean z) throws IOException {
        Metadata a = new Id3Peeker().m29314a(extractorInput, z ? null : Id3Decoder.f16267a);
        if (a == null || a.m28504a() == 0) {
            return null;
        }
        return a;
    }

    @Nullable
    /* renamed from: b */
    public static Metadata m29343b(ExtractorInput extractorInput, boolean z) throws IOException {
        extractorInput.mo29319e();
        long f = extractorInput.mo29237f();
        Metadata a = m29347a(extractorInput, z);
        extractorInput.mo29320c((int) (extractorInput.mo29237f() - f));
        return a;
    }

    /* renamed from: c */
    public static FlacStreamMetadata m29342c(ExtractorInput extractorInput) throws IOException {
        byte[] bArr = new byte[38];
        extractorInput.readFully(bArr, 0, 38);
        return new FlacStreamMetadata(bArr, 4);
    }

    /* renamed from: d */
    public static void m29340d(ExtractorInput extractorInput) throws IOException {
        ParsableByteArray parsableByteArray = new ParsableByteArray(4);
        extractorInput.readFully(parsableByteArray.m25506c(), 0, 4);
        if (parsableByteArray.m25479y() != 1716281667) {
            throw new ParserException("Failed to read FLAC stream marker.");
        }
    }

    /* renamed from: a */
    public static boolean m29350a(ExtractorInput extractorInput) throws IOException {
        ParsableByteArray parsableByteArray = new ParsableByteArray(4);
        extractorInput.mo29322b(parsableByteArray.m25506c(), 0, 4);
        return parsableByteArray.m25479y() == 1716281667;
    }

    /* renamed from: c */
    public static List<String> m29341c(ExtractorInput extractorInput, int i) throws IOException {
        ParsableByteArray parsableByteArray = new ParsableByteArray(i);
        extractorInput.readFully(parsableByteArray.m25506c(), 0, i);
        parsableByteArray.m25497g(4);
        return Arrays.asList(VorbisUtil.m29301a(parsableByteArray, false, false).f15110b);
    }

    /* renamed from: b */
    public static int m29345b(ExtractorInput extractorInput) throws IOException {
        extractorInput.mo29319e();
        ParsableByteArray parsableByteArray = new ParsableByteArray(2);
        extractorInput.mo29322b(parsableByteArray.m25506c(), 0, 2);
        int C = parsableByteArray.m25518C();
        if ((C >> 2) == 16382) {
            extractorInput.mo29319e();
            return C;
        }
        extractorInput.mo29319e();
        throw new ParserException("First frame does not start with sync code.");
    }

    /* renamed from: a */
    public static boolean m29348a(ExtractorInput extractorInput, FlacStreamMetadataHolder flacStreamMetadataHolder) throws IOException {
        extractorInput.mo29319e();
        ParsableBitArray parsableBitArray = new ParsableBitArray(new byte[4]);
        extractorInput.mo29322b(parsableBitArray.f19520a, 0, 4);
        boolean f = parsableBitArray.m25522f();
        int a = parsableBitArray.m25538a(7);
        int a2 = parsableBitArray.m25538a(24) + 4;
        if (a == 0) {
            flacStreamMetadataHolder.f15062a = m29342c(extractorInput);
        } else {
            FlacStreamMetadata flacStreamMetadata = flacStreamMetadataHolder.f15062a;
            if (flacStreamMetadata == null) {
                throw new IllegalArgumentException();
            } else if (a == 3) {
                flacStreamMetadataHolder.f15062a = flacStreamMetadata.m29335a(m29344b(extractorInput, a2));
            } else if (a == 4) {
                flacStreamMetadataHolder.f15062a = flacStreamMetadata.m29328b(m29341c(extractorInput, a2));
            } else if (a == 6) {
                flacStreamMetadataHolder.f15062a = flacStreamMetadata.m29333a(Collections.singletonList(m29349a(extractorInput, a2)));
            } else {
                extractorInput.mo29320c(a2);
            }
        }
        return f;
    }

    /* renamed from: b */
    public static FlacStreamMetadata.SeekTable m29344b(ExtractorInput extractorInput, int i) throws IOException {
        ParsableByteArray parsableByteArray = new ParsableByteArray(i);
        extractorInput.readFully(parsableByteArray.m25506c(), 0, i);
        return m29346a(parsableByteArray);
    }

    /* renamed from: a */
    public static FlacStreamMetadata.SeekTable m29346a(ParsableByteArray parsableByteArray) {
        parsableByteArray.m25497g(1);
        int z = parsableByteArray.m25478z();
        long d = parsableByteArray.m25504d() + z;
        int i = z / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long s = parsableByteArray.m25485s();
            if (s == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = s;
            jArr2[i2] = parsableByteArray.m25485s();
            parsableByteArray.m25497g(2);
            i2++;
        }
        parsableByteArray.m25497g((int) (d - parsableByteArray.m25504d()));
        return new FlacStreamMetadata.SeekTable(jArr, jArr2);
    }

    /* renamed from: a */
    public static PictureFrame m29349a(ExtractorInput extractorInput, int i) throws IOException {
        ParsableByteArray parsableByteArray = new ParsableByteArray(i);
        extractorInput.readFully(parsableByteArray.m25506c(), 0, i);
        parsableByteArray.m25497g(4);
        int j = parsableByteArray.m25494j();
        String a = parsableByteArray.m25513a(parsableByteArray.m25494j(), Charsets.f24388a);
        String c = parsableByteArray.m25505c(parsableByteArray.m25494j());
        int j2 = parsableByteArray.m25494j();
        int j3 = parsableByteArray.m25494j();
        int j4 = parsableByteArray.m25494j();
        int j5 = parsableByteArray.m25494j();
        int j6 = parsableByteArray.m25494j();
        byte[] bArr = new byte[j6];
        parsableByteArray.m25509a(bArr, 0, j6);
        return new PictureFrame(j, a, c, j2, j3, j4, j5, bArr);
    }
}
