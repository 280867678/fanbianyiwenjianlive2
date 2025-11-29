package p063c.p120j.p121a.p122a.p131i2.p138k0;

import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.i2.k0.h */
/* loaded from: classes.dex */
final class C1968h {

    /* renamed from: c.j.a.a.i2.k0.h$b */
    /* loaded from: classes.dex */
    public static final class C1970b {

        /* renamed from: a */
        public final long[] f8399a;

        /* renamed from: b */
        public final int[] f8400b;

        /* renamed from: c */
        public final int f8401c;

        /* renamed from: d */
        public final long[] f8402d;

        /* renamed from: e */
        public final int[] f8403e;

        /* renamed from: f */
        public final long f8404f;

        private C1970b(long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
            this.f8399a = jArr;
            this.f8400b = iArr;
            this.f8401c = i;
            this.f8402d = jArr2;
            this.f8403e = iArr2;
            this.f8404f = j;
        }
    }

    /* renamed from: a */
    public static C1970b m20313a(int i, long[] jArr, int[] iArr, long j) {
        int i2 = 8192 / i;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += C2500p0.m18390k(i4, i2);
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
        return new C1970b(jArr2, iArr2, i7, jArr3, iArr3, j * i5);
    }
}
