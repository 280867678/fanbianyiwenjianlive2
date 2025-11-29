package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.util.C2855ab;

/* renamed from: com.google.android.exoplayer2.extractor.mp4.c */
/* loaded from: classes.dex */
final class FixedSampleSizeRechunker {

    /* renamed from: a */
    private static final int f16698a = 8192;

    /* compiled from: FixedSampleSizeRechunker.java */
    /* renamed from: com.google.android.exoplayer2.extractor.mp4.c$a */
    /* loaded from: classes.dex */
    public static final class C2544a {

        /* renamed from: a */
        public final long[] f16699a;

        /* renamed from: b */
        public final int[] f16700b;

        /* renamed from: c */
        public final int f16701c;

        /* renamed from: d */
        public final long[] f16702d;

        /* renamed from: e */
        public final int[] f16703e;

        /* renamed from: f */
        public final long f16704f;

        private C2544a(long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
            this.f16699a = jArr;
            this.f16700b = iArr;
            this.f16701c = i;
            this.f16702d = jArr2;
            this.f16703e = iArr2;
            this.f16704f = j;
        }
    }

    /* renamed from: a */
    public static C2544a m25513a(int i, long[] jArr, int[] iArr, long j) {
        int i2 = 8192 / i;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += C2855ab.m22975a(i4, i2);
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
        return new C2544a(jArr2, iArr2, i7, jArr3, iArr3, j * i5);
    }

    private FixedSampleSizeRechunker() {
    }
}
