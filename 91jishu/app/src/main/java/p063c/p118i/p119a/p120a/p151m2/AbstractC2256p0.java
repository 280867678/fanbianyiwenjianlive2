package p063c.p118i.p119a.p120a.p151m2;

import java.util.Arrays;
import java.util.Random;

/* renamed from: c.i.a.a.m2.p0 */
/* loaded from: classes.dex */
public interface AbstractC2256p0 {

    /* renamed from: c.i.a.a.m2.p0$a */
    /* loaded from: classes.dex */
    public static class C2257a implements AbstractC2256p0 {

        /* renamed from: a */
        private final Random f9610a;

        /* renamed from: b */
        private final int[] f9611b;

        /* renamed from: c */
        private final int[] f9612c;

        public C2257a(int i) {
            this(i, new Random());
        }

        private C2257a(int i, Random random) {
            this(m18275i(i, random), random);
        }

        private C2257a(int[] iArr, Random random) {
            this.f9611b = iArr;
            this.f9610a = random;
            this.f9612c = new int[iArr.length];
            for (int i = 0; i < iArr.length; i++) {
                this.f9612c[iArr[i]] = i;
            }
        }

        /* renamed from: i */
        private static int[] m18275i(int i, Random random) {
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

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2256p0
        /* renamed from: a */
        public AbstractC2256p0 mo18274a(int i, int i2) {
            int i3 = i2 - i;
            int[] iArr = new int[this.f9611b.length - i3];
            int i4 = 0;
            int i5 = 0;
            while (true) {
                int[] iArr2 = this.f9611b;
                if (i4 < iArr2.length) {
                    if (iArr2[i4] < i || iArr2[i4] >= i2) {
                        iArr[i4 - i5] = iArr2[i4] >= i ? iArr2[i4] - i3 : iArr2[i4];
                    } else {
                        i5++;
                    }
                    i4++;
                } else {
                    return new C2257a(iArr, new Random(this.f9610a.nextLong()));
                }
            }
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2256p0
        /* renamed from: b */
        public int mo18273b() {
            return this.f9611b.length;
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2256p0
        /* renamed from: c */
        public int mo18272c() {
            int[] iArr = this.f9611b;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2256p0
        /* renamed from: d */
        public int mo18271d(int i) {
            int i2 = this.f9612c[i] - 1;
            if (i2 >= 0) {
                return this.f9611b[i2];
            }
            return -1;
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2256p0
        /* renamed from: e */
        public int mo18270e(int i) {
            int i2 = this.f9612c[i] + 1;
            int[] iArr = this.f9611b;
            if (i2 < iArr.length) {
                return iArr[i2];
            }
            return -1;
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2256p0
        /* renamed from: f */
        public AbstractC2256p0 mo18269f(int i, int i2) {
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int i3 = 0;
            int i4 = 0;
            while (i4 < i2) {
                iArr[i4] = this.f9610a.nextInt(this.f9611b.length + 1);
                int i5 = i4 + 1;
                int nextInt = this.f9610a.nextInt(i5);
                iArr2[i4] = iArr2[nextInt];
                iArr2[nextInt] = i4 + i;
                i4 = i5;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.f9611b.length + i2];
            int i6 = 0;
            int i7 = 0;
            while (true) {
                int[] iArr4 = this.f9611b;
                if (i3 < iArr4.length + i2) {
                    if (i6 >= i2 || i7 != iArr[i6]) {
                        int i8 = i7 + 1;
                        iArr3[i3] = iArr4[i7];
                        if (iArr3[i3] >= i) {
                            iArr3[i3] = iArr3[i3] + i2;
                        }
                        i7 = i8;
                    } else {
                        iArr3[i3] = iArr2[i6];
                        i6++;
                    }
                    i3++;
                } else {
                    return new C2257a(iArr3, new Random(this.f9610a.nextLong()));
                }
            }
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2256p0
        /* renamed from: g */
        public int mo18268g() {
            int[] iArr = this.f9611b;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2256p0
        /* renamed from: h */
        public AbstractC2256p0 mo18267h() {
            return new C2257a(0, new Random(this.f9610a.nextLong()));
        }
    }

    /* renamed from: c.i.a.a.m2.p0$b */
    /* loaded from: classes.dex */
    public static final class C2258b implements AbstractC2256p0 {

        /* renamed from: a */
        private final int f9613a;

        public C2258b(int i) {
            this.f9613a = i;
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2256p0
        /* renamed from: a */
        public AbstractC2256p0 mo18274a(int i, int i2) {
            return new C2258b((this.f9613a - i2) + i);
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2256p0
        /* renamed from: b */
        public int mo18273b() {
            return this.f9613a;
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2256p0
        /* renamed from: c */
        public int mo18272c() {
            return this.f9613a > 0 ? 0 : -1;
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2256p0
        /* renamed from: d */
        public int mo18271d(int i) {
            int i2 = i - 1;
            if (i2 >= 0) {
                return i2;
            }
            return -1;
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2256p0
        /* renamed from: e */
        public int mo18270e(int i) {
            int i2 = i + 1;
            if (i2 < this.f9613a) {
                return i2;
            }
            return -1;
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2256p0
        /* renamed from: f */
        public AbstractC2256p0 mo18269f(int i, int i2) {
            return new C2258b(this.f9613a + i2);
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2256p0
        /* renamed from: g */
        public int mo18268g() {
            int i = this.f9613a;
            if (i > 0) {
                return i - 1;
            }
            return -1;
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2256p0
        /* renamed from: h */
        public AbstractC2256p0 mo18267h() {
            return new C2258b(0);
        }
    }

    /* renamed from: a */
    AbstractC2256p0 mo18274a(int i, int i2);

    /* renamed from: b */
    int mo18273b();

    /* renamed from: c */
    int mo18272c();

    /* renamed from: d */
    int mo18271d(int i);

    /* renamed from: e */
    int mo18270e(int i);

    /* renamed from: f */
    AbstractC2256p0 mo18269f(int i, int i2);

    /* renamed from: g */
    int mo18268g();

    /* renamed from: h */
    AbstractC2256p0 mo18267h();
}
