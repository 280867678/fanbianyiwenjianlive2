package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.util.Util;

/* loaded from: classes.dex */
public final class FixedSampleSizeRechunker {

    /* loaded from: classes.dex */
    public static final class Results {

        /* renamed from: a */
        public final long[] f15424a;

        /* renamed from: b */
        public final int[] f15425b;

        /* renamed from: c */
        public final int f15426c;

        /* renamed from: d */
        public final long[] f15427d;

        /* renamed from: e */
        public final int[] f15428e;

        /* renamed from: f */
        public final long f15429f;

        public Results(long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
            this.f15424a = jArr;
            this.f15425b = iArr;
            this.f15426c = i;
            this.f15427d = jArr2;
            this.f15428e = iArr2;
            this.f15429f = j;
        }
    }

    /* renamed from: a */
    public static Results m29087a(int i, long[] jArr, int[] iArr, long j) {
        int i2 = 8192 / i;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += Util.m25362a(i4, i2);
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
        return new Results(jArr2, iArr2, i7, jArr3, iArr3, j * i5);
    }
}
