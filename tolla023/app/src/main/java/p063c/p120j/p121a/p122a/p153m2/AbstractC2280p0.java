package p063c.p120j.p121a.p122a.p153m2;

import java.util.Arrays;
import java.util.Random;

/* renamed from: c.j.a.a.m2.p0 */
/* loaded from: classes.dex */
public interface AbstractC2280p0 {

    /* renamed from: c.j.a.a.m2.p0$a */
    /* loaded from: classes.dex */
    public static class C2281a implements AbstractC2280p0 {

        /* renamed from: a */
        private final Random f9638a;

        /* renamed from: b */
        private final int[] f9639b;

        /* renamed from: c */
        private final int[] f9640c;

        public C2281a(int i) {
            this(i, new Random());
        }

        private C2281a(int i, Random random) {
            this(m19282i(i, random), random);
        }

        private C2281a(int[] iArr, Random random) {
            this.f9639b = iArr;
            this.f9638a = random;
            this.f9640c = new int[iArr.length];
            for (int i = 0; i < iArr.length; i++) {
                this.f9640c[iArr[i]] = i;
            }
        }

        /* renamed from: i */
        private static int[] m19282i(int i, Random random) {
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

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2280p0
        /* renamed from: a */
        public AbstractC2280p0 mo19281a(int i, int i2) {
            int i3 = i2 - i;
            int[] iArr = new int[this.f9639b.length - i3];
            int i4 = 0;
            int i5 = 0;
            while (true) {
                int[] iArr2 = this.f9639b;
                if (i4 < iArr2.length) {
                    if (iArr2[i4] < i || iArr2[i4] >= i2) {
                        iArr[i4 - i5] = iArr2[i4] >= i ? iArr2[i4] - i3 : iArr2[i4];
                    } else {
                        i5++;
                    }
                    i4++;
                } else {
                    return new C2281a(iArr, new Random(this.f9638a.nextLong()));
                }
            }
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2280p0
        /* renamed from: b */
        public int mo19280b() {
            return this.f9639b.length;
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2280p0
        /* renamed from: c */
        public int mo19279c() {
            int[] iArr = this.f9639b;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2280p0
        /* renamed from: d */
        public int mo19278d(int i) {
            int i2 = this.f9640c[i] - 1;
            if (i2 >= 0) {
                return this.f9639b[i2];
            }
            return -1;
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2280p0
        /* renamed from: e */
        public int mo19277e(int i) {
            int i2 = this.f9640c[i] + 1;
            int[] iArr = this.f9639b;
            if (i2 < iArr.length) {
                return iArr[i2];
            }
            return -1;
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2280p0
        /* renamed from: f */
        public AbstractC2280p0 mo19276f(int i, int i2) {
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int i3 = 0;
            int i4 = 0;
            while (i4 < i2) {
                iArr[i4] = this.f9638a.nextInt(this.f9639b.length + 1);
                int i5 = i4 + 1;
                int nextInt = this.f9638a.nextInt(i5);
                iArr2[i4] = iArr2[nextInt];
                iArr2[nextInt] = i4 + i;
                i4 = i5;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.f9639b.length + i2];
            int i6 = 0;
            int i7 = 0;
            while (true) {
                int[] iArr4 = this.f9639b;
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
                    return new C2281a(iArr3, new Random(this.f9638a.nextLong()));
                }
            }
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2280p0
        /* renamed from: g */
        public int mo19275g() {
            int[] iArr = this.f9639b;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2280p0
        /* renamed from: h */
        public AbstractC2280p0 mo19274h() {
            return new C2281a(0, new Random(this.f9638a.nextLong()));
        }
    }

    /* renamed from: c.j.a.a.m2.p0$b */
    /* loaded from: classes.dex */
    public static final class C2282b implements AbstractC2280p0 {

        /* renamed from: a */
        private final int f9641a;

        public C2282b(int i) {
            this.f9641a = i;
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2280p0
        /* renamed from: a */
        public AbstractC2280p0 mo19281a(int i, int i2) {
            return new C2282b((this.f9641a - i2) + i);
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2280p0
        /* renamed from: b */
        public int mo19280b() {
            return this.f9641a;
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2280p0
        /* renamed from: c */
        public int mo19279c() {
            return this.f9641a > 0 ? 0 : -1;
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2280p0
        /* renamed from: d */
        public int mo19278d(int i) {
            int i2 = i - 1;
            if (i2 >= 0) {
                return i2;
            }
            return -1;
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2280p0
        /* renamed from: e */
        public int mo19277e(int i) {
            int i2 = i + 1;
            if (i2 < this.f9641a) {
                return i2;
            }
            return -1;
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2280p0
        /* renamed from: f */
        public AbstractC2280p0 mo19276f(int i, int i2) {
            return new C2282b(this.f9641a + i2);
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2280p0
        /* renamed from: g */
        public int mo19275g() {
            int i = this.f9641a;
            if (i > 0) {
                return i - 1;
            }
            return -1;
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2280p0
        /* renamed from: h */
        public AbstractC2280p0 mo19274h() {
            return new C2282b(0);
        }
    }

    /* renamed from: a */
    AbstractC2280p0 mo19281a(int i, int i2);

    /* renamed from: b */
    int mo19280b();

    /* renamed from: c */
    int mo19279c();

    /* renamed from: d */
    int mo19278d(int i);

    /* renamed from: e */
    int mo19277e(int i);

    /* renamed from: f */
    AbstractC2280p0 mo19276f(int i, int i2);

    /* renamed from: g */
    int mo19275g();

    /* renamed from: h */
    AbstractC2280p0 mo19274h();
}
