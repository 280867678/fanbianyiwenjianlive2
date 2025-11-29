package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.util.C2493ab;

/* renamed from: com.google.android.exoplayer2.extractor.mp4.c */
/* loaded from: classes.dex */
final class FixedSampleSizeRechunker {

    /* renamed from: a */
    private static final int f14672a = 8192;

    /* compiled from: FixedSampleSizeRechunker.java */
    /* renamed from: com.google.android.exoplayer2.extractor.mp4.c$a */
    /* loaded from: classes.dex */
    public static final class C2182a {

        /* renamed from: a */
        public final long[] f14673a;

        /* renamed from: b */
        public final int[] f14674b;

        /* renamed from: c */
        public final int f14675c;

        /* renamed from: d */
        public final long[] f14676d;

        /* renamed from: e */
        public final int[] f14677e;

        /* renamed from: f */
        public final long f14678f;

        private C2182a(long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
            this.f14673a = jArr;
            this.f14674b = iArr;
            this.f14675c = i;
            this.f14676d = jArr2;
            this.f14677e = iArr2;
            this.f14678f = j;
        }
    }

    /* renamed from: a */
    public static C2182a m22928a(int i, long[] jArr, int[] iArr, long j) {
        int i2 = 8192 / i;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += C2493ab.m20390a(i4, i2);
        }
        long[] jArr2 = new long[i3];
        int[] iArr2 = new int[i3];
        long[] jArr3 = new long[i3];
        int[] iArr3 = new int[i3];
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < iArr.length; i8++) {
            int i9 = iArr[i8];
            long j2 = jArr[i8];
            while (i9 > 0) {
                int min = Math.min(i2, i9);
                jArr2[i6] = j2;
                iArr2[i6] = i * min;
                i7 = Math.max(i7, iArr2[i6]);
                jArr3[i6] = i5 * j;
                iArr3[i6] = 1;
                j2 += iArr2[i6];
                i5 += min;
                i9 -= min;
                i6++;
            }
        }
        return new C2182a(jArr2, iArr2, i7, jArr3, iArr3, j * i5);
    }

    private FixedSampleSizeRechunker() {
    }
}
