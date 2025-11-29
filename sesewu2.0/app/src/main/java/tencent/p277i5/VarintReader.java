package tencent.p277i5;

import tencent.p120d5.ExtractorInput;

/* renamed from: tencent.i5.g */
/* loaded from: classes.dex */
public final class VarintReader {

    /* renamed from: d */
    public static final long[] f10770d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* renamed from: a */
    public final byte[] f10771a = new byte[8];

    /* renamed from: b */
    public int f10772b;

    /* renamed from: c */
    public int f10773c;

    /* renamed from: a */
    public static long m8148a(byte[] bArr, int i, boolean z) {
        long j = bArr[0] & 255;
        if (z) {
            j &= ~f10770d[i - 1];
        }
        for (int i2 = 1; i2 < i; i2++) {
            j = (j << 8) | (bArr[i2] & 255);
        }
        return j;
    }

    /* renamed from: b */
    public static int m8147b(int i) {
        int i2 = 0;
        while (true) {
            long[] jArr = f10770d;
            if (i2 >= jArr.length) {
                return -1;
            }
            if ((jArr[i2] & i) != 0) {
                return i2 + 1;
            }
            i2++;
        }
    }

    /* renamed from: c */
    public long m8146c(ExtractorInput hVar, boolean z, boolean z2, int i) {
        if (this.f10772b == 0) {
            if (!hVar.mo8341f(this.f10771a, 0, 1, z)) {
                return -1L;
            }
            int b = m8147b(this.f10771a[0] & 255);
            this.f10773c = b;
            if (b != -1) {
                this.f10772b = 1;
            } else {
                throw new IllegalStateException("No valid varint length mask found");
            }
        }
        int i2 = this.f10773c;
        if (i2 > i) {
            this.f10772b = 0;
            return -2L;
        }
        if (i2 != 1) {
            hVar.readFully(this.f10771a, 1, i2 - 1);
        }
        this.f10772b = 0;
        return m8148a(this.f10771a, this.f10773c, z2);
    }
}
