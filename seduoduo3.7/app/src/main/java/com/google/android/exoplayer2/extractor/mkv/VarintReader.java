package com.google.android.exoplayer2.extractor.mkv;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import java.io.IOException;

/* loaded from: classes.dex */
public final class VarintReader {

    /* renamed from: a */
    public static final long[] f15347a = {128, 64, 32, 16, 8, 4, 2, 1};

    /* renamed from: b */
    public final byte[] f15348b = new byte[8];

    /* renamed from: c */
    public int f15349c;

    /* renamed from: d */
    public int f15350d;

    /* renamed from: a */
    public long m29159a(ExtractorInput extractorInput, boolean z, boolean z2, int i) throws IOException {
        if (this.f15349c == 0) {
            if (!extractorInput.mo29321b(this.f15348b, 0, 1, z)) {
                return -1L;
            }
            this.f15350d = m29160a(this.f15348b[0] & 255);
            if (this.f15350d != -1) {
                this.f15349c = 1;
            } else {
                throw new IllegalStateException("No valid varint length mask found");
            }
        }
        int i2 = this.f15350d;
        if (i2 > i) {
            this.f15349c = 0;
            return -2L;
        }
        if (i2 != 1) {
            extractorInput.readFully(this.f15348b, 1, i2 - 1);
        }
        this.f15349c = 0;
        return m29158a(this.f15348b, this.f15350d, z2);
    }

    /* renamed from: b */
    public void m29157b() {
        this.f15349c = 0;
        this.f15350d = 0;
    }

    /* renamed from: a */
    public int m29161a() {
        return this.f15350d;
    }

    /* renamed from: a */
    public static int m29160a(int i) {
        int i2 = 0;
        while (true) {
            long[] jArr = f15347a;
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
    public static long m29158a(byte[] bArr, int i, boolean z) {
        long j = bArr[0] & 255;
        if (z) {
            j &= ~f15347a[i - 1];
        }
        for (int i2 = 1; i2 < i; i2++) {
            j = (j << 8) | (bArr[i2] & 255);
        }
        return j;
    }
}
