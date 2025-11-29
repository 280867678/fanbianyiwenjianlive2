package e.j.a.a.m0.v;

import e.j.a.a.w0.i0;

/* compiled from: FixedSampleSizeRechunker.java */
/* loaded from: classes.dex */
public final class f {

    /* compiled from: FixedSampleSizeRechunker.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final long[] f9393a;

        /* renamed from: b  reason: collision with root package name */
        public final int[] f9394b;

        /* renamed from: c  reason: collision with root package name */
        public final int f9395c;

        /* renamed from: d  reason: collision with root package name */
        public final long[] f9396d;

        /* renamed from: e  reason: collision with root package name */
        public final int[] f9397e;

        /* renamed from: f  reason: collision with root package name */
        public final long f9398f;

        public b(long[] jArr, int[] iArr, int i2, long[] jArr2, int[] iArr2, long j) {
            this.f9393a = jArr;
            this.f9394b = iArr;
            this.f9395c = i2;
            this.f9396d = jArr2;
            this.f9397e = iArr2;
            this.f9398f = j;
        }
    }

    public static b a(int i2, long[] jArr, int[] iArr, long j) {
        int i3 = 8192 / i2;
        int i4 = 0;
        for (int i5 : iArr) {
            i4 += i0.a(i5, i3);
        }
        long[] jArr2 = new long[i4];
        int[] iArr2 = new int[i4];
        long[] jArr3 = new long[i4];
        int[] iArr3 = new int[i4];
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < iArr.length; i9++) {
            int i10 = iArr[i9];
            long j2 = jArr[i9];
            while (i10 > 0) {
                int min = Math.min(i3, i10);
                jArr2[i7] = j2;
                iArr2[i7] = i2 * min;
                i8 = Math.max(i8, iArr2[i7]);
                jArr3[i7] = i6 * j;
                iArr3[i7] = 1;
                j2 += iArr2[i7];
                i6 += min;
                i10 -= min;
                i7++;
            }
        }
        return new b(jArr2, iArr2, i8, jArr3, iArr3, j * i6);
    }
}
