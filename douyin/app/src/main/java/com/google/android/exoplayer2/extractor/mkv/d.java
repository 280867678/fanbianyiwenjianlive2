package com.google.android.exoplayer2.extractor.mkv;

import com.google.android.exoplayer2.e0.f;
import java.io.IOException;

/* compiled from: VarintReader.java */
/* loaded from: classes.dex */
final class d {

    /* renamed from: d  reason: collision with root package name */
    private static final int f4738d = 0;
    private static final int e = 1;
    private static final long[] f = {128, 64, 32, 16, 8, 4, 2, 1};

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f4739a = new byte[8];

    /* renamed from: b  reason: collision with root package name */
    private int f4740b;

    /* renamed from: c  reason: collision with root package name */
    private int f4741c;

    public long a(f fVar, boolean z, boolean z2, int i) throws IOException, InterruptedException {
        if (this.f4740b == 0) {
            if (!fVar.a(this.f4739a, 0, 1, z)) {
                return -1L;
            }
            this.f4741c = a(this.f4739a[0] & 255);
            if (this.f4741c != -1) {
                this.f4740b = 1;
            } else {
                throw new IllegalStateException("No valid varint length mask found");
            }
        }
        int i2 = this.f4741c;
        if (i2 > i) {
            this.f4740b = 0;
            return -2L;
        }
        if (i2 != 1) {
            fVar.readFully(this.f4739a, 1, i2 - 1);
        }
        this.f4740b = 0;
        return a(this.f4739a, this.f4741c, z2);
    }

    public void b() {
        this.f4740b = 0;
        this.f4741c = 0;
    }

    public int a() {
        return this.f4741c;
    }

    public static int a(int i) {
        int i2 = 0;
        while (true) {
            long[] jArr = f;
            if (i2 >= jArr.length) {
                return -1;
            }
            if ((jArr[i2] & i) != 0) {
                return i2 + 1;
            }
            i2++;
        }
    }

    public static long a(byte[] bArr, int i, boolean z) {
        long j = bArr[0] & 255;
        if (z) {
            j &= ~f[i - 1];
        }
        for (int i2 = 1; i2 < i; i2++) {
            j = (j << 8) | (bArr[i2] & 255);
        }
        return j;
    }
}
