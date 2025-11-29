package com.google.android.exoplayer2.source;

import java.util.Arrays;
import java.util.Random;

/* renamed from: com.google.android.exoplayer2.source.z */
/* loaded from: classes.dex */
public interface ShuffleOrder {
    /* renamed from: a */
    int mo23925a();

    /* renamed from: a */
    int mo23924a(int i);

    /* renamed from: a */
    ShuffleOrder mo23923a(int i, int i2);

    /* renamed from: b */
    int mo23922b();

    /* renamed from: b */
    int mo23921b(int i);

    /* renamed from: c */
    int mo23920c();

    /* renamed from: c */
    ShuffleOrder mo23919c(int i);

    /* renamed from: d */
    ShuffleOrder mo23918d();

    /* compiled from: ShuffleOrder.java */
    /* renamed from: com.google.android.exoplayer2.source.z$a */
    /* loaded from: classes.dex */
    public static class C2762a implements ShuffleOrder {

        /* renamed from: a */
        private final Random f18962a;

        /* renamed from: b */
        private final int[] f18963b;

        /* renamed from: c */
        private final int[] f18964c;

        public C2762a(int i) {
            this(i, new Random());
        }

        public C2762a(int i, long j) {
            this(i, new Random(j));
        }

        private C2762a(int i, Random random) {
            this(m23926a(i, random), random);
        }

        private C2762a(int[] iArr, Random random) {
            this.f18963b = iArr;
            this.f18962a = random;
            this.f18964c = new int[iArr.length];
            for (int i = 0; i < iArr.length; i++) {
                this.f18964c[iArr[i]] = i;
            }
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: a */
        public int mo23925a() {
            return this.f18963b.length;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: a */
        public int mo23924a(int i) {
            int i2 = this.f18964c[i] + 1;
            int[] iArr = this.f18963b;
            if (i2 < iArr.length) {
                return iArr[i2];
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: b */
        public int mo23921b(int i) {
            int i2 = this.f18964c[i] - 1;
            if (i2 >= 0) {
                return this.f18963b[i2];
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: b */
        public int mo23922b() {
            int[] iArr = this.f18963b;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: c */
        public int mo23920c() {
            int[] iArr = this.f18963b;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: a */
        public ShuffleOrder mo23923a(int i, int i2) {
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int i3 = 0;
            while (i3 < i2) {
                iArr[i3] = this.f18962a.nextInt(this.f18963b.length + 1);
                int i4 = i3 + 1;
                int nextInt = this.f18962a.nextInt(i4);
                iArr2[i3] = iArr2[nextInt];
                iArr2[nextInt] = i3 + i;
                i3 = i4;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.f18963b.length + i2];
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < this.f18963b.length + i2; i7++) {
                if (i5 >= i2 || i6 != iArr[i5]) {
                    i6++;
                    iArr3[i7] = this.f18963b[i6];
                    if (iArr3[i7] >= i) {
                        iArr3[i7] = iArr3[i7] + i2;
                    }
                } else {
                    i5++;
                    iArr3[i7] = iArr2[i5];
                }
            }
            return new C2762a(iArr3, new Random(this.f18962a.nextLong()));
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: c */
        public ShuffleOrder mo23919c(int i) {
            int[] iArr = new int[this.f18963b.length - 1];
            int i2 = 0;
            boolean z = false;
            while (true) {
                int[] iArr2 = this.f18963b;
                if (i2 >= iArr2.length) {
                    return new C2762a(iArr, new Random(this.f18962a.nextLong()));
                }
                if (iArr2[i2] == i) {
                    z = true;
                } else {
                    int i3 = z ? i2 - 1 : i2;
                    int[] iArr3 = this.f18963b;
                    iArr[i3] = iArr3[i2] > i ? iArr3[i2] - 1 : iArr3[i2];
                }
                i2++;
            }
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: d */
        public ShuffleOrder mo23918d() {
            return new C2762a(0, new Random(this.f18962a.nextLong()));
        }

        /* renamed from: a */
        private static int[] m23926a(int i, Random random) {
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
    public static final class C2763b implements ShuffleOrder {

        /* renamed from: a */
        private final int f18965a;

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: b */
        public int mo23921b(int i) {
            int i2 = i - 1;
            if (i2 >= 0) {
                return i2;
            }
            return -1;
        }

        public C2763b(int i) {
            this.f18965a = i;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: a */
        public int mo23925a() {
            return this.f18965a;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: a */
        public int mo23924a(int i) {
            int i2 = i + 1;
            if (i2 < this.f18965a) {
                return i2;
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: b */
        public int mo23922b() {
            int i = this.f18965a;
            if (i > 0) {
                return i - 1;
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: c */
        public int mo23920c() {
            return this.f18965a > 0 ? 0 : -1;
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: a */
        public ShuffleOrder mo23923a(int i, int i2) {
            return new C2763b(this.f18965a + i2);
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: c */
        public ShuffleOrder mo23919c(int i) {
            return new C2763b(this.f18965a - 1);
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        /* renamed from: d */
        public ShuffleOrder mo23918d() {
            return new C2763b(0);
        }
    }
}
