package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.util.C6812ad;

/* renamed from: com.google.android.exoplayer2.extractor.mp4.c */
/* loaded from: classes4.dex */
final class C6212c {

    /* renamed from: a */
    private static final int f19110a = 8192;

    /* renamed from: com.google.android.exoplayer2.extractor.mp4.c$a */
    /* loaded from: classes4.dex */
    public static final class C6214a {

        /* renamed from: a */
        public final long[] f19111a;

        /* renamed from: b */
        public final int[] f19112b;

        /* renamed from: c */
        public final int f19113c;

        /* renamed from: d */
        public final long[] f19114d;

        /* renamed from: e */
        public final int[] f19115e;

        /* renamed from: f */
        public final long f19116f;

        private C6214a(long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
            this.f19111a = jArr;
            this.f19112b = iArr;
            this.f19113c = i;
            this.f19114d = jArr2;
            this.f19115e = iArr2;
            this.f19116f = j;
        }
    }

    /* renamed from: a */
    public static C6214a m50245a(int i, long[] jArr, int[] iArr, long j) {
        int i2 = 8192 / i;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += C6812ad.m47798a(i4, i2);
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
        return new C6214a(jArr2, iArr2, i7, jArr3, iArr3, j * i5);
    }

    private C6212c() {
    }
}
