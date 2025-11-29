package p063c.p118i.p119a.p120a.p129i2.p136k0;

import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.i2.k0.h */
/* loaded from: classes.dex */
final class C1944h {

    /* renamed from: c.i.a.a.i2.k0.h$b */
    /* loaded from: classes.dex */
    public static final class C1946b {

        /* renamed from: a */
        public final long[] f8371a;

        /* renamed from: b */
        public final int[] f8372b;

        /* renamed from: c */
        public final int f8373c;

        /* renamed from: d */
        public final long[] f8374d;

        /* renamed from: e */
        public final int[] f8375e;

        /* renamed from: f */
        public final long f8376f;

        private C1946b(long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
            this.f8371a = jArr;
            this.f8372b = iArr;
            this.f8373c = i;
            this.f8374d = jArr2;
            this.f8375e = iArr2;
            this.f8376f = j;
        }
    }

    /* renamed from: a */
    public static C1946b m19306a(int i, long[] jArr, int[] iArr, long j) {
        int i2 = 8192 / i;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += C2476p0.m17383k(i4, i2);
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
        return new C1946b(jArr2, iArr2, i7, jArr3, iArr3, j * i5);
    }
}
