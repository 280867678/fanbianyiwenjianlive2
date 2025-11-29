package com.google.android.exoplayer2.extractor.mkv;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.mkv.d */
/* loaded from: classes.dex */
final class VarintReader {

    /* renamed from: a */
    private static final int f14380a = 0;

    /* renamed from: b */
    private static final int f14381b = 1;

    /* renamed from: c */
    private static final long[] f14382c = {128, 64, 32, 16, 8, 4, 2, 1};

    /* renamed from: d */
    private final byte[] f14383d = new byte[8];

    /* renamed from: e */
    private int f14384e;

    /* renamed from: f */
    private int f14385f;

    /* renamed from: a */
    public void m23043a() {
        this.f14384e = 0;
        this.f14385f = 0;
    }

    /* renamed from: a */
    public long m23041a(ExtractorInput fVar, boolean z, boolean z2, int i) throws IOException, InterruptedException {
        if (this.f14384e == 0) {
            if (!fVar.mo23134a(this.f14383d, 0, 1, z)) {
                return -1L;
            }
            this.f14385f = m23042a(this.f14383d[0] & 255);
            if (this.f14385f != -1) {
                this.f14384e = 1;
            } else {
                throw new IllegalStateException("No valid varint length mask found");
            }
        }
        int i2 = this.f14385f;
        if (i2 > i) {
            this.f14384e = 0;
            return -2L;
        }
        if (i2 != 1) {
            fVar.mo23130b(this.f14383d, 1, i2 - 1);
        }
        this.f14384e = 0;
        return m23040a(this.f14383d, this.f14385f, z2);
    }

    /* renamed from: b */
    public int m23039b() {
        return this.f14385f;
    }

    /* renamed from: a */
    public static int m23042a(int i) {
        int i2 = 0;
        while (true) {
            long[] jArr = f14382c;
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
    public static long m23040a(byte[] bArr, int i, boolean z) {
        long j = bArr[0] & 255;
        if (z) {
            j &= ~f14382c[i - 1];
        }
        for (int i2 = 1; i2 < i; i2++) {
            j = (j << 8) | (bArr[i2] & 255);
        }
        return j;
    }
}
