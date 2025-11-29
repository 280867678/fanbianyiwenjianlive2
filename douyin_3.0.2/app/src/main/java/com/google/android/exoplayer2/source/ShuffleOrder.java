package com.google.android.exoplayer2.source;

import java.util.Arrays;
import java.util.Random;

/* renamed from: com.google.android.exoplayer2.source.z */
/* loaded from: classes.dex */
public interface ShuffleOrder {
    /* renamed from: a */
    int mo21340a();

    /* renamed from: a */
    int mo21339a(int i);

    /* renamed from: a */
    ShuffleOrder mo21338a(int i, int i2);

    /* renamed from: b */
    int mo21337b();

    /* renamed from: b */
    int mo21336b(int i);

    /* renamed from: c */
    int mo21335c();

    /* renamed from: c */
    ShuffleOrder mo21334c(int i);

    /* renamed from: d */
    ShuffleOrder mo21333d();

    /* compiled from: ShuffleOrder.java */
    /* renamed from: com.google.android.exoplayer2.source.z$a */
    /* loaded from: classes.dex */
    public static class C2400a implements ShuffleOrder {

        /* renamed from: a */
        private final Random f16936a;

        /* renamed from: b */
        private final int[] f16937b;

        /* renamed from: c */
        private final int[] f16938c;

        public C2400a(int i) {
            this(i, new Random());
        }

        public C2400a(int i, long j) {
            this(i, new Random(j));
        }

        private C2400a(int i, Random random) {
            this(m21341a(i, random), random);
        }

        private C2400a(int[] iArr, Random random) {
            this.f16937b = iArr;
            this.f16936a = random;
            this.f16938c = new int[iArr.length];
            for (int i = 0; i < iArr.length; i++) {
                this.f16938c[iArr[i]] = i;
            }
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: a */
        public int mo21340a() {
            return this.f16937b.length;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: a */
        public int mo21339a(int i) {
            int i2 = this.f16938c[i] + 1;
            int[] iArr = this.f16937b;
            if (i2 < iArr.length) {
                return iArr[i2];
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: b */
        public int mo21336b(int i) {
            int i2 = this.f16938c[i] - 1;
            if (i2 >= 0) {
                return this.f16937b[i2];
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: b */
        public int mo21337b() {
            int[] iArr = this.f16937b;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: c */
        public int mo21335c() {
            int[] iArr = this.f16937b;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: a */
        public ShuffleOrder mo21338a(int i, int i2) {
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int i3 = 0;
            while (i3 < i2) {
                iArr[i3] = this.f16936a.nextInt(this.f16937b.length + 1);
                int i4 = i3 + 1;
                int nextInt = this.f16936a.nextInt(i4);
                iArr2[i3] = iArr2[nextInt];
                iArr2[nextInt] = i3 + i;
                i3 = i4;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.f16937b.length + i2];
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < this.f16937b.length + i2; i7++) {
                if (i5 >= i2 || i6 != iArr[i5]) {
                    i6++;
                    iArr3[i7] = this.f16937b[i6];
                    if (iArr3[i7] >= i) {
                        iArr3[i7] = iArr3[i7] + i2;
                    }
                } else {
                    i5++;
                    iArr3[i7] = iArr2[i5];
                }
            }
            return new C2400a(iArr3, new Random(this.f16936a.nextLong()));
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: c */
        public ShuffleOrder mo21334c(int i) {
            int[] iArr = new int[this.f16937b.length - 1];
            int i2 = 0;
            boolean z = false;
            while (true) {
                int[] iArr2 = this.f16937b;
                if (i2 >= iArr2.length) {
                    return new C2400a(iArr, new Random(this.f16936a.nextLong()));
                }
                if (iArr2[i2] == i) {
                    z = true;
                } else {
                    int i3 = z ? i2 - 1 : i2;
                    int[] iArr3 = this.f16937b;
                    iArr[i3] = iArr3[i2] > i ? iArr3[i2] - 1 : iArr3[i2];
                }
                i2++;
            }
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: d */
        public ShuffleOrder mo21333d() {
            return new C2400a(0, new Random(this.f16936a.nextLong()));
        }

        /* renamed from: a */
        private static int[] m21341a(int i, Random random) {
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
    /* renamed from: com.google.android.exoplayer2.source.z$b */
    /* loaded from: classes.dex */
    public static final class C2401b implements ShuffleOrder {

        /* renamed from: a */
        private final int f16939a;

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: b */
        public int mo21336b(int i) {
            int i2 = i - 1;
            if (i2 >= 0) {
                return i2;
            }
            return -1;
        }

        public C2401b(int i) {
            this.f16939a = i;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: a */
        public int mo21340a() {
            return this.f16939a;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: a */
        public int mo21339a(int i) {
            int i2 = i + 1;
            if (i2 < this.f16939a) {
                return i2;
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: b */
        public int mo21337b() {
            int i = this.f16939a;
            if (i > 0) {
                return i - 1;
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: c */
        public int mo21335c() {
            return this.f16939a > 0 ? 0 : -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: a */
        public ShuffleOrder mo21338a(int i, int i2) {
            return new C2401b(this.f16939a + i2);
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: c */
        public ShuffleOrder mo21334c(int i) {
            return new C2401b(this.f16939a - 1);
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: d */
        public ShuffleOrder mo21333d() {
            return new C2401b(0);
        }
    }
}
