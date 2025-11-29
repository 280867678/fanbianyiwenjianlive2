package tencent.p804z5;

import java.util.Arrays;
import java.util.Random;

/* renamed from: tencent.z5.n0 */
/* loaded from: classes.dex */
public interface ShuffleOrder {
    /* renamed from: a */
    ShuffleOrder mo263a(int i, int i2);

    /* renamed from: b */
    int mo262b();

    /* renamed from: c */
    int mo261c(int i);

    /* renamed from: d */
    ShuffleOrder mo260d(int i, int i2);

    /* renamed from: e */
    int mo259e();

    /* renamed from: f */
    int mo258f(int i);

    /* renamed from: g */
    int mo257g();

    /* renamed from: h */
    ShuffleOrder mo256h();

    /* compiled from: ShuffleOrder.java */
    /* renamed from: tencent.z5.n0$a */
    /* loaded from: classes.dex */
    public static class C7161a implements ShuffleOrder {

        /* renamed from: a */
        public final Random f27166a;

        /* renamed from: b */
        public final int[] f27167b;

        /* renamed from: c */
        public final int[] f27168c;

        public C7161a(int[] iArr, Random random) {
            this.f27167b = iArr;
            this.f27166a = random;
            this.f27168c = new int[iArr.length];
            for (int i = 0; i < iArr.length; i++) {
                this.f27168c[iArr[i]] = i;
            }
        }

        @Override // tencent.p804z5.ShuffleOrder
        /* renamed from: a */
        public ShuffleOrder mo263a(int i, int i2) {
            int i3 = i2 - i;
            int[] iArr = new int[this.f27167b.length - i3];
            int i4 = 0;
            int i5 = 0;
            while (true) {
                int[] iArr2 = this.f27167b;
                if (i4 >= iArr2.length) {
                    return new C7161a(iArr, new Random(this.f27166a.nextLong()));
                }
                if (iArr2[i4] < i || iArr2[i4] >= i2) {
                    iArr[i4 - i5] = iArr2[i4] >= i ? iArr2[i4] - i3 : iArr2[i4];
                } else {
                    i5++;
                }
                i4++;
            }
        }

        @Override // tencent.p804z5.ShuffleOrder
        /* renamed from: b */
        public int mo262b() {
            return this.f27167b.length;
        }

        @Override // tencent.p804z5.ShuffleOrder
        /* renamed from: c */
        public int mo261c(int i) {
            int i2 = this.f27168c[i] + 1;
            int[] iArr = this.f27167b;
            if (i2 < iArr.length) {
                return iArr[i2];
            }
            return -1;
        }

        @Override // tencent.p804z5.ShuffleOrder
        /* renamed from: d */
        public ShuffleOrder mo260d(int i, int i2) {
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int i3 = 0;
            int i4 = 0;
            while (i4 < i2) {
                iArr[i4] = this.f27166a.nextInt(this.f27167b.length + 1);
                int i5 = i4 + 1;
                int nextInt = this.f27166a.nextInt(i5);
                iArr2[i4] = iArr2[nextInt];
                iArr2[nextInt] = i4 + i;
                i4 = i5;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.f27167b.length + i2];
            int i6 = 0;
            int i7 = 0;
            while (true) {
                int[] iArr4 = this.f27167b;
                if (i3 >= iArr4.length + i2) {
                    return new C7161a(iArr3, new Random(this.f27166a.nextLong()));
                }
                if (i6 >= i2 || i7 != iArr[i6]) {
                    i7++;
                    iArr3[i3] = iArr4[i7];
                    if (iArr3[i3] >= i) {
                        iArr3[i3] = iArr3[i3] + i2;
                    }
                } else {
                    i6++;
                    iArr3[i3] = iArr2[i6];
                }
                i3++;
            }
        }

        @Override // tencent.p804z5.ShuffleOrder
        /* renamed from: e */
        public int mo259e() {
            int[] iArr = this.f27167b;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // tencent.p804z5.ShuffleOrder
        /* renamed from: f */
        public int mo258f(int i) {
            int i2 = this.f27168c[i] - 1;
            if (i2 >= 0) {
                return this.f27167b[i2];
            }
            return -1;
        }

        @Override // tencent.p804z5.ShuffleOrder
        /* renamed from: g */
        public int mo257g() {
            int[] iArr = this.f27167b;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        @Override // tencent.p804z5.ShuffleOrder
        /* renamed from: h */
        public ShuffleOrder mo256h() {
            return new C7161a(0, new Random(this.f27166a.nextLong()));
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public C7161a(int r6, java.util.Random r7) {
            /*
                r5 = this;
                int[] r0 = new int[r6]
                r1 = 0
            L3:
                if (r1 >= r6) goto L13
                int r2 = r1 + 1
                int r3 = r7.nextInt(r2)
                r4 = r0[r3]
                r0[r1] = r4
                r0[r3] = r1
                r1 = r2
                goto L3
            L13:
                r5.<init>(r0, r7)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p804z5.ShuffleOrder.C7161a.<init>(int, java.util.Random):void");
        }
    }
}
