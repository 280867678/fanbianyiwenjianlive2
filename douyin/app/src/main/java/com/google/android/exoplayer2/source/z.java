package com.google.android.exoplayer2.source;

import java.util.Arrays;
import java.util.Random;

/* compiled from: ShuffleOrder.java */
/* loaded from: classes.dex */
public interface z {

    /* compiled from: ShuffleOrder.java */
    /* loaded from: classes.dex */
    public static class a implements z {

        /* renamed from: a  reason: collision with root package name */
        private final Random f5329a;

        /* renamed from: b  reason: collision with root package name */
        private final int[] f5330b;

        /* renamed from: c  reason: collision with root package name */
        private final int[] f5331c;

        public a(int i) {
            this(i, new Random());
        }

        @Override // com.google.android.exoplayer2.source.z
        public int a() {
            return this.f5330b.length;
        }

        @Override // com.google.android.exoplayer2.source.z
        public int b(int i) {
            int i2 = this.f5331c[i] - 1;
            if (i2 >= 0) {
                return this.f5330b[i2];
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.z
        public int c(int i) {
            int i2 = this.f5331c[i] + 1;
            int[] iArr = this.f5330b;
            if (i2 < iArr.length) {
                return iArr[i2];
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.z
        public z d() {
            return new a(0, new Random(this.f5329a.nextLong()));
        }

        public a(int i, long j) {
            this(i, new Random(j));
        }

        @Override // com.google.android.exoplayer2.source.z
        public z a(int i, int i2) {
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int i3 = 0;
            while (i3 < i2) {
                iArr[i3] = this.f5329a.nextInt(this.f5330b.length + 1);
                int i4 = i3 + 1;
                int nextInt = this.f5329a.nextInt(i4);
                iArr2[i3] = iArr2[nextInt];
                iArr2[nextInt] = i3 + i;
                i3 = i4;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.f5330b.length + i2];
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < this.f5330b.length + i2; i7++) {
                if (i5 >= i2 || i6 != iArr[i5]) {
                    i6++;
                    iArr3[i7] = this.f5330b[i6];
                    if (iArr3[i7] >= i) {
                        iArr3[i7] = iArr3[i7] + i2;
                    }
                } else {
                    i5++;
                    iArr3[i7] = iArr2[i5];
                }
            }
            return new a(iArr3, new Random(this.f5329a.nextLong()));
        }

        private a(int i, Random random) {
            this(a(i, random), random);
        }

        @Override // com.google.android.exoplayer2.source.z
        public int b() {
            int[] iArr = this.f5330b;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.z
        public int c() {
            int[] iArr = this.f5330b;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        private a(int[] iArr, Random random) {
            this.f5330b = iArr;
            this.f5329a = random;
            this.f5331c = new int[iArr.length];
            for (int i = 0; i < iArr.length; i++) {
                this.f5331c[iArr[i]] = i;
            }
        }

        @Override // com.google.android.exoplayer2.source.z
        public z a(int i) {
            int[] iArr = new int[this.f5330b.length - 1];
            int i2 = 0;
            boolean z = false;
            while (true) {
                int[] iArr2 = this.f5330b;
                if (i2 >= iArr2.length) {
                    return new a(iArr, new Random(this.f5329a.nextLong()));
                }
                if (iArr2[i2] == i) {
                    z = true;
                } else {
                    int i3 = z ? i2 - 1 : i2;
                    int[] iArr3 = this.f5330b;
                    iArr[i3] = iArr3[i2] > i ? iArr3[i2] - 1 : iArr3[i2];
                }
                i2++;
            }
        }

        private static int[] a(int i, Random random) {
            int[] iArr = new int[i];
            int i2 = 0;
            while (i2 < i) {
                int i3 = i2 + 1;
                int nextInt = random.nextInt(i3);
                iArr[i2] = iArr[nextInt];
                iArr[nextInt] = i2;
                i2 = i3;
            }
            return iArr;
        }
    }

    /* compiled from: ShuffleOrder.java */
    /* loaded from: classes.dex */
    public static final class b implements z {

        /* renamed from: a  reason: collision with root package name */
        private final int f5332a;

        public b(int i) {
            this.f5332a = i;
        }

        @Override // com.google.android.exoplayer2.source.z
        public int a() {
            return this.f5332a;
        }

        @Override // com.google.android.exoplayer2.source.z
        public int b() {
            return this.f5332a > 0 ? 0 : -1;
        }

        @Override // com.google.android.exoplayer2.source.z
        public int b(int i) {
            int i2 = i - 1;
            if (i2 >= 0) {
                return i2;
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.z
        public int c(int i) {
            int i2 = i + 1;
            if (i2 < this.f5332a) {
                return i2;
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.z
        public z d() {
            return new b(0);
        }

        @Override // com.google.android.exoplayer2.source.z
        public z a(int i, int i2) {
            return new b(this.f5332a + i2);
        }

        @Override // com.google.android.exoplayer2.source.z
        public int c() {
            int i = this.f5332a;
            if (i > 0) {
                return i - 1;
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.z
        public z a(int i) {
            return new b(this.f5332a - 1);
        }
    }

    int a();

    z a(int i);

    z a(int i, int i2);

    int b();

    int b(int i);

    int c();

    int c(int i);

    z d();
}
