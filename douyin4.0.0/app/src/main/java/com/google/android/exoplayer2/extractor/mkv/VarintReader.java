package com.google.android.exoplayer2.extractor.mkv;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.mkv.d */
/* loaded from: classes.dex */
final class VarintReader {

    /* renamed from: a */
    private static final int f16406a = 0;

    /* renamed from: b */
    private static final int f16407b = 1;

    /* renamed from: c */
    private static final long[] f16408c = {128, 64, 32, 16, 8, 4, 2, 1};

    /* renamed from: d */
    private final byte[] f16409d = new byte[8];

    /* renamed from: e */
    private int f16410e;

    /* renamed from: f */
    private int f16411f;

    /* renamed from: a */
    public void m25628a() {
        this.f16410e = 0;
        this.f16411f = 0;
    }

    /* renamed from: a */
    public long m25626a(ExtractorInput fVar, boolean z, boolean z2, int i) throws IOException, InterruptedException {
        if (this.f16410e == 0) {
            if (!fVar.mo25719a(this.f16409d, 0, 1, z)) {
                return -1L;
            }
            this.f16411f = m25627a(this.f16409d[0] & 255);
            if (this.f16411f != -1) {
                this.f16410e = 1;
            } else {
                throw new IllegalStateException("No valid varint length mask found");
            }
        }
        int i2 = this.f16411f;
        if (i2 > i) {
            this.f16410e = 0;
            return -2L;
        }
        if (i2 != 1) {
            fVar.mo25715b(this.f16409d, 1, i2 - 1);
        }
        this.f16410e = 0;
        return m25625a(this.f16409d, this.f16411f, z2);
    }

    /* renamed from: b */
    public int m25624b() {
        return this.f16411f;
    }

    /* renamed from: a */
    public static int m25627a(int i) {
        int i2 = 0;
        while (true) {
            long[] jArr = f16408c;
            if (i2 >= jArr.length) {
                return -1;
            }
            if ((jArr[i2] & i) != 0) {
                return i2 + 1;
            }
            i2++;
        }
    }

    /* renamed from: a */
    public static long m25625a(byte[] bArr, int i, boolean z) {
        long j = bArr[0] & 255;
        if (z) {
            j &= ~f16408c[i - 1];
        }
        for (int i2 = 1; i2 < i; i2++) {
            j = (j << 8) | (bArr[i2] & 255);
        }
        return j;
    }
}
