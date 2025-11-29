package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

/* loaded from: classes.dex */
public final class FlacFrameReader {

    /* loaded from: classes.dex */
    public static final class SampleNumberHolder {

        /* renamed from: a */
        public long f15061a;
    }

    /* renamed from: a */
    public static boolean m29355a(ParsableByteArray parsableByteArray, FlacStreamMetadata flacStreamMetadata, int i, SampleNumberHolder sampleNumberHolder) {
        int d = parsableByteArray.m25504d();
        long y = parsableByteArray.m25479y();
        long j = y >>> 16;
        if (j != i) {
            return false;
        }
        return m29353b((int) (15 & (y >> 4)), flacStreamMetadata) && m29360a((int) ((y >> 1) & 7), flacStreamMetadata) && !(((y & 1) > 1L ? 1 : ((y & 1) == 1L ? 0 : -1)) == 0) && m29354a(parsableByteArray, flacStreamMetadata, ((j & 1) > 1L ? 1 : ((j & 1) == 1L ? 0 : -1)) == 0, sampleNumberHolder) && m29356a(parsableByteArray, flacStreamMetadata, (int) ((y >> 12) & 15)) && m29351b(parsableByteArray, flacStreamMetadata, (int) ((y >> 8) & 15)) && m29357a(parsableByteArray, d);
    }

    /* renamed from: b */
    public static int m29352b(ParsableByteArray parsableByteArray, int i) {
        switch (i) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i - 2);
            case 6:
                return parsableByteArray.m25481w() + 1;
            case 7:
                return parsableByteArray.m25518C() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i - 8);
            default:
                return -1;
        }
    }

    /* renamed from: b */
    public static boolean m29353b(int i, FlacStreamMetadata flacStreamMetadata) {
        return i <= 7 ? i == flacStreamMetadata.f15071g - 1 : i <= 10 && flacStreamMetadata.f15071g == 2;
    }

    /* renamed from: b */
    public static boolean m29351b(ParsableByteArray parsableByteArray, FlacStreamMetadata flacStreamMetadata, int i) {
        int i2 = flacStreamMetadata.f15069e;
        if (i == 0) {
            return true;
        }
        if (i <= 11) {
            return i == flacStreamMetadata.f15070f;
        }
        if (i == 12) {
            return parsableByteArray.m25481w() * 1000 == i2;
        }
        if (i > 14) {
            return false;
        }
        int C = parsableByteArray.m25518C();
        if (i == 14) {
            C *= 10;
        }
        return C == i2;
    }

    /* renamed from: a */
    public static boolean m29358a(ExtractorInput extractorInput, FlacStreamMetadata flacStreamMetadata, int i, SampleNumberHolder sampleNumberHolder) throws IOException {
        long f = extractorInput.mo29237f();
        byte[] bArr = new byte[2];
        extractorInput.mo29322b(bArr, 0, 2);
        if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i) {
            extractorInput.mo29319e();
            extractorInput.mo29327a((int) (f - extractorInput.getPosition()));
            return false;
        }
        ParsableByteArray parsableByteArray = new ParsableByteArray(16);
        System.arraycopy(bArr, 0, parsableByteArray.m25506c(), 0, 2);
        parsableByteArray.m25501e(ExtractorUtil.m29365a(extractorInput, parsableByteArray.m25506c(), 2, 14));
        extractorInput.mo29319e();
        extractorInput.mo29327a((int) (f - extractorInput.getPosition()));
        return m29355a(parsableByteArray, flacStreamMetadata, i, sampleNumberHolder);
    }

    /* renamed from: a */
    public static long m29359a(ExtractorInput extractorInput, FlacStreamMetadata flacStreamMetadata) throws IOException {
        extractorInput.mo29319e();
        boolean z = true;
        extractorInput.mo29327a(1);
        byte[] bArr = new byte[1];
        extractorInput.mo29322b(bArr, 0, 1);
        if ((bArr[0] & 1) != 1) {
            z = false;
        }
        extractorInput.mo29327a(2);
        int i = z ? 7 : 6;
        ParsableByteArray parsableByteArray = new ParsableByteArray(i);
        parsableByteArray.m25501e(ExtractorUtil.m29365a(extractorInput, parsableByteArray.m25506c(), 0, i));
        extractorInput.mo29319e();
        SampleNumberHolder sampleNumberHolder = new SampleNumberHolder();
        if (m29354a(parsableByteArray, flacStreamMetadata, z, sampleNumberHolder)) {
            return sampleNumberHolder.f15061a;
        }
        throw new ParserException();
    }

    /* renamed from: a */
    public static boolean m29360a(int i, FlacStreamMetadata flacStreamMetadata) {
        return i == 0 || i == flacStreamMetadata.f15073i;
    }

    /* renamed from: a */
    public static boolean m29354a(ParsableByteArray parsableByteArray, FlacStreamMetadata flacStreamMetadata, boolean z, SampleNumberHolder sampleNumberHolder) {
        try {
            long D = parsableByteArray.m25517D();
            if (!z) {
                D *= flacStreamMetadata.f15066b;
            }
            sampleNumberHolder.f15061a = D;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m29356a(ParsableByteArray parsableByteArray, FlacStreamMetadata flacStreamMetadata, int i) {
        int b = m29352b(parsableByteArray, i);
        return b != -1 && b <= flacStreamMetadata.f15066b;
    }

    /* renamed from: a */
    public static boolean m29357a(ParsableByteArray parsableByteArray, int i) {
        return parsableByteArray.m25481w() == Util.m25289b(parsableByteArray.m25506c(), i, parsableByteArray.m25504d() - 1, 0);
    }
}
