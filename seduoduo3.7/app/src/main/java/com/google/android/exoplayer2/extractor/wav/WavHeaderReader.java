package com.google.android.exoplayer2.extractor.wav;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

/* loaded from: classes.dex */
public final class WavHeaderReader {

    /* loaded from: classes.dex */
    private static final class ChunkHeader {

        /* renamed from: a */
        public final int f16034a;

        /* renamed from: b */
        public final long f16035b;

        public ChunkHeader(int i, long j) {
            this.f16034a = i;
            this.f16035b = j;
        }

        /* renamed from: a */
        public static ChunkHeader m28722a(ExtractorInput extractorInput, ParsableByteArray parsableByteArray) throws IOException {
            extractorInput.mo29322b(parsableByteArray.m25506c(), 0, 8);
            parsableByteArray.m25499f(0);
            return new ChunkHeader(parsableByteArray.m25494j(), parsableByteArray.m25488p());
        }
    }

    @Nullable
    /* renamed from: a */
    public static WavHeader m28724a(ExtractorInput extractorInput) throws IOException {
        byte[] bArr;
        Assertions.m25717a(extractorInput);
        ParsableByteArray parsableByteArray = new ParsableByteArray(16);
        if (ChunkHeader.m28722a(extractorInput, parsableByteArray).f16034a != 1380533830) {
            return null;
        }
        extractorInput.mo29322b(parsableByteArray.m25506c(), 0, 4);
        parsableByteArray.m25499f(0);
        int j = parsableByteArray.m25494j();
        if (j != 1463899717) {
            StringBuilder sb = new StringBuilder(36);
            sb.append("Unsupported RIFF format: ");
            sb.append(j);
            Log.m25596b("WavHeaderReader", sb.toString());
            return null;
        }
        ChunkHeader a = ChunkHeader.m28722a(extractorInput, parsableByteArray);
        while (a.f16034a != 1718449184) {
            extractorInput.mo29327a((int) a.f16035b);
            a = ChunkHeader.m28722a(extractorInput, parsableByteArray);
        }
        Assertions.m25710b(a.f16035b >= 16);
        extractorInput.mo29322b(parsableByteArray.m25506c(), 0, 16);
        parsableByteArray.m25499f(0);
        int r = parsableByteArray.m25486r();
        int r2 = parsableByteArray.m25486r();
        int q = parsableByteArray.m25487q();
        int q2 = parsableByteArray.m25487q();
        int r3 = parsableByteArray.m25486r();
        int r4 = parsableByteArray.m25486r();
        int i = ((int) a.f16035b) - 16;
        if (i > 0) {
            byte[] bArr2 = new byte[i];
            extractorInput.mo29322b(bArr2, 0, i);
            bArr = bArr2;
        } else {
            bArr = Util.f19582f;
        }
        return new WavHeader(r, r2, q, q2, r3, r4, bArr);
    }

    /* renamed from: b */
    public static Pair<Long, Long> m28723b(ExtractorInput extractorInput) throws IOException {
        Assertions.m25717a(extractorInput);
        extractorInput.mo29319e();
        ParsableByteArray parsableByteArray = new ParsableByteArray(8);
        ChunkHeader a = ChunkHeader.m28722a(extractorInput, parsableByteArray);
        while (true) {
            int i = a.f16034a;
            if (i != 1684108385) {
                if (!(i == 1380533830 || i == 1718449184)) {
                    StringBuilder sb = new StringBuilder(39);
                    sb.append("Ignoring unknown WAV chunk: ");
                    sb.append(i);
                    Log.m25592d("WavHeaderReader", sb.toString());
                }
                long j = a.f16035b + 8;
                if (a.f16034a == 1380533830) {
                    j = 12;
                }
                if (j <= 2147483647L) {
                    extractorInput.mo29320c((int) j);
                    a = ChunkHeader.m28722a(extractorInput, parsableByteArray);
                } else {
                    int i2 = a.f16034a;
                    StringBuilder sb2 = new StringBuilder(51);
                    sb2.append("Chunk is too large (~2GB+) to skip; id: ");
                    sb2.append(i2);
                    throw new ParserException(sb2.toString());
                }
            } else {
                extractorInput.mo29320c(8);
                long position = extractorInput.getPosition();
                long j2 = a.f16035b + position;
                long length = extractorInput.getLength();
                if (length != -1 && j2 > length) {
                    StringBuilder sb3 = new StringBuilder(69);
                    sb3.append("Data exceeds input length: ");
                    sb3.append(j2);
                    sb3.append(", ");
                    sb3.append(length);
                    Log.m25592d("WavHeaderReader", sb3.toString());
                    j2 = length;
                }
                return Pair.create(Long.valueOf(position), Long.valueOf(j2));
            }
        }
    }
}
