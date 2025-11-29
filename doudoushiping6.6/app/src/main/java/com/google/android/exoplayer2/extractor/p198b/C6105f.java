package com.google.android.exoplayer2.extractor.p198b;

import com.google.android.exoplayer2.extractor.AbstractC6140f;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.b.f */
/* loaded from: classes4.dex */
final class C6105f {

    /* renamed from: a */
    private static final int f18272a = 0;

    /* renamed from: b */
    private static final int f18273b = 1;

    /* renamed from: c */
    private static final long[] f18274c = {128, 64, 32, 16, 8, 4, 2, 1};

    /* renamed from: d */
    private final byte[] f18275d = new byte[8];

    /* renamed from: e */
    private int f18276e;

    /* renamed from: f */
    private int f18277f;

    /* renamed from: a */
    public void m50541a() {
        this.f18276e = 0;
        this.f18277f = 0;
    }

    /* renamed from: a */
    public long m50539a(AbstractC6140f fVar, boolean z, boolean z2, int i) throws IOException, InterruptedException {
        if (this.f18276e == 0) {
            if (!fVar.mo50442a(this.f18275d, 0, 1, z)) {
                return -1L;
            }
            this.f18277f = m50540a(this.f18275d[0] & 255);
            if (this.f18277f != -1) {
                this.f18276e = 1;
            } else {
                throw new IllegalStateException("No valid varint length mask found");
            }
        }
        int i2 = this.f18277f;
        if (i2 > i) {
            this.f18276e = 0;
            return -2L;
        }
        if (i2 != 1) {
            fVar.mo50438b(this.f18275d, 1, i2 - 1);
        }
        this.f18276e = 0;
        return m50538a(this.f18275d, this.f18277f, z2);
    }

    /* renamed from: b */
    public int m50537b() {
        return this.f18277f;
    }

    /* renamed from: a */
    public static int m50540a(int i) {
        int i2 = 0;
        while (true) {
            long[] jArr = f18274c;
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
    public static long m50538a(byte[] bArr, int i, boolean z) {
        long j = bArr[0] & 255;
        if (z) {
            j &= f18274c[i - 1] ^ (-1);
        }
        for (int i2 = 1; i2 < i; i2++) {
            j = (j << 8) | (bArr[i2] & 255);
        }
        return j;
    }
}
