package com.google.android.exoplayer2.source;

import java.util.Arrays;
import java.util.Random;

/* renamed from: com.google.android.exoplayer2.source.z */
/* loaded from: classes4.dex */
public interface AbstractC6591z {
    /* renamed from: a */
    int mo48765a();

    /* renamed from: a */
    int mo48764a(int i);

    /* renamed from: a */
    AbstractC6591z mo48763a(int i, int i2);

    /* renamed from: b */
    int mo48762b();

    /* renamed from: b */
    int mo48761b(int i);

    /* renamed from: c */
    int mo48760c();

    /* renamed from: c */
    AbstractC6591z mo48759c(int i);

    /* renamed from: d */
    AbstractC6591z mo48758d();

    /* renamed from: com.google.android.exoplayer2.source.z$a */
    /* loaded from: classes4.dex */
    public static class C6592a implements AbstractC6591z {

        /* renamed from: a */
        private final Random f21085a;

        /* renamed from: b */
        private final int[] f21086b;

        /* renamed from: c */
        private final int[] f21087c;

        public C6592a(int i) {
            this(i, new Random());
        }

        public C6592a(int i, long j) {
            this(i, new Random(j));
        }

        private C6592a(int i, Random random) {
            this(m48766a(i, random), random);
        }

        private C6592a(int[] iArr, Random random) {
            this.f21086b = iArr;
            this.f21085a = random;
            this.f21087c = new int[iArr.length];
            for (int i = 0; i < iArr.length; i++) {
                this.f21087c[iArr[i]] = i;
            }
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6591z
        /* renamed from: a */
        public int mo48765a() {
            return this.f21086b.length;
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6591z
        /* renamed from: a */
        public int mo48764a(int i) {
            int i2 = this.f21087c[i] + 1;
            int[] iArr = this.f21086b;
            if (i2 < iArr.length) {
                return iArr[i2];
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6591z
        /* renamed from: b */
        public int mo48761b(int i) {
            int i2 = this.f21087c[i] - 1;
            if (i2 >= 0) {
                return this.f21086b[i2];
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6591z
        /* renamed from: b */
        public int mo48762b() {
            int[] iArr = this.f21086b;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6591z
        /* renamed from: c */
        public int mo48760c() {
            int[] iArr = this.f21086b;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6591z
        /* renamed from: a */
        public AbstractC6591z mo48763a(int i, int i2) {
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int i3 = 0;
            while (i3 < i2) {
                iArr[i3] = this.f21085a.nextInt(this.f21086b.length + 1);
                int i4 = i3 + 1;
                int nextInt = this.f21085a.nextInt(i4);
                iArr2[i3] = iArr2[nextInt];
                iArr2[nextInt] = i3 + i;
                i3 = i4;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.f21086b.length + i2];
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < this.f21086b.length + i2; i7++) {
                if (i5 >= i2 || i6 != iArr[i5]) {
                    i6++;
                    iArr3[i7] = this.f21086b[i6];
                    if (iArr3[i7] >= i) {
                        iArr3[i7] = iArr3[i7] + i2;
                    }
                } else {
                    i5++;
                    iArr3[i7] = iArr2[i5];
                }
            }
            return new C6592a(iArr3, new Random(this.f21085a.nextLong()));
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6591z
        /* renamed from: c */
        public AbstractC6591z mo48759c(int i) {
            int[] iArr = new int[this.f21086b.length - 1];
            int i2 = 0;
            boolean z = false;
            while (true) {
                int[] iArr2 = this.f21086b;
                if (i2 >= iArr2.length) {
                    return new C6592a(iArr, new Random(this.f21085a.nextLong()));
                }
                if (iArr2[i2] == i) {
                    z = true;
                } else {
                    int i3 = z ? i2 - 1 : i2;
                    int[] iArr3 = this.f21086b;
                    iArr[i3] = iArr3[i2] > i ? iArr3[i2] - 1 : iArr3[i2];
                }
                i2++;
            }
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6591z
        /* renamed from: d */
        public AbstractC6591z mo48758d() {
            return new C6592a(0, new Random(this.f21085a.nextLong()));
        }

        /* renamed from: a */
        private static int[] m48766a(int i, Random random) {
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

    /* renamed from: com.google.android.exoplayer2.source.z$b */
    /* loaded from: classes4.dex */
    public static final class C6593b implements AbstractC6591z {

        /* renamed from: a */
        private final int f21088a;

        @Override // com.google.android.exoplayer2.source.AbstractC6591z
        /* renamed from: b */
        public int mo48761b(int i) {
            int i2 = i - 1;
            if (i2 >= 0) {
                return i2;
            }
            return -1;
        }

        public C6593b(int i) {
            this.f21088a = i;
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6591z
        /* renamed from: a */
        public int mo48765a() {
            return this.f21088a;
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6591z
        /* renamed from: a */
        public int mo48764a(int i) {
            int i2 = i + 1;
            if (i2 < this.f21088a) {
                return i2;
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6591z
        /* renamed from: b */
        public int mo48762b() {
            int i = this.f21088a;
            if (i > 0) {
                return i - 1;
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6591z
        /* renamed from: c */
        public int mo48760c() {
            return this.f21088a > 0 ? 0 : -1;
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6591z
        /* renamed from: a */
        public AbstractC6591z mo48763a(int i, int i2) {
            return new C6593b(this.f21088a + i2);
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6591z
        /* renamed from: c */
        public AbstractC6591z mo48759c(int i) {
            return new C6593b(this.f21088a - 1);
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6591z
        /* renamed from: d */
        public AbstractC6591z mo48758d() {
            return new C6593b(0);
        }
    }
}
