package p067e.p170j.p171a.p172a.p179m0.p184v;

import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.m0.v.f */
/* loaded from: classes.dex */
public final class FixedSampleSizeRechunker {

    /* compiled from: FixedSampleSizeRechunker.java */
    /* renamed from: e.j.a.a.m0.v.f$b */
    /* loaded from: classes.dex */
    public static final class C4435b {

        /* renamed from: a */
        public final long[] f14231a;

        /* renamed from: b */
        public final int[] f14232b;

        /* renamed from: c */
        public final int f14233c;

        /* renamed from: d */
        public final long[] f14234d;

        /* renamed from: e */
        public final int[] f14235e;

        /* renamed from: f */
        public final long f14236f;

        public C4435b(long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
            this.f14231a = jArr;
            this.f14232b = iArr;
            this.f14233c = i;
            this.f14234d = jArr2;
            this.f14235e = iArr2;
            this.f14236f = j;
        }
    }

    /* renamed from: a */
    public static C4435b m8136a(int i, long[] jArr, int[] iArr, long j) {
        int i2 = 8192 / i;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += C4643i0.m6284a(i4, i2);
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
        return new C4435b(jArr2, iArr2, i7, jArr3, iArr3, j * i5);
    }
}
