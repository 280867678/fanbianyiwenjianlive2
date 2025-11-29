package tencent.p774y6;

import java.util.Arrays;
import tencent.p681v6.C5817h0;

/* renamed from: tencent.y6.y */
/* loaded from: classes.dex */
public final class NalUnitUtil {

    /* renamed from: a */
    public static final byte[] f26397a = {0, 0, 0, 1};

    /* renamed from: b */
    public static final float[] f26398b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* renamed from: c */
    public static final Object f26399c = new Object();

    /* renamed from: d */
    public static int[] f26400d = new int[10];

    /* compiled from: NalUnitUtil.java */
    /* renamed from: tencent.y6.y$a */
    /* loaded from: classes.dex */
    public static final class C6969a {

        /* renamed from: a */
        public final int f26401a;

        /* renamed from: b */
        public final int f26402b;

        /* renamed from: c */
        public final boolean f26403c;

        public C6969a(int i, int i2, boolean z) {
            this.f26401a = i;
            this.f26402b = i2;
            this.f26403c = z;
        }
    }

    /* compiled from: NalUnitUtil.java */
    /* renamed from: tencent.y6.y$b */
    /* loaded from: classes.dex */
    public static final class C6970b {

        /* renamed from: a */
        public final int f26404a;

        /* renamed from: b */
        public final int f26405b;

        /* renamed from: c */
        public final int f26406c;

        /* renamed from: d */
        public final int f26407d;

        /* renamed from: e */
        public final int f26408e;

        /* renamed from: f */
        public final int f26409f;

        /* renamed from: g */
        public final float f26410g;

        /* renamed from: h */
        public final boolean f26411h;

        /* renamed from: i */
        public final boolean f26412i;

        /* renamed from: j */
        public final int f26413j;

        /* renamed from: k */
        public final int f26414k;

        /* renamed from: l */
        public final int f26415l;

        /* renamed from: m */
        public final boolean f26416m;

        public C6970b(int i, int i2, int i3, int i4, int i5, int i6, float f, boolean z, boolean z2, int i7, int i8, int i9, boolean z3) {
            this.f26404a = i;
            this.f26405b = i2;
            this.f26406c = i3;
            this.f26407d = i4;
            this.f26408e = i5;
            this.f26409f = i6;
            this.f26410g = f;
            this.f26411h = z;
            this.f26412i = z2;
            this.f26413j = i7;
            this.f26414k = i8;
            this.f26415l = i9;
            this.f26416m = z3;
        }
    }

    /* renamed from: a */
    public static void m564a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    /* renamed from: b */
    public static int m563b(byte[] bArr, int i, int i2, boolean[] zArr) {
        int i3 = i2 - i;
        boolean z = false;
        C5817h0.m2426r(i3 >= 0);
        if (i3 == 0) {
            return i2;
        }
        if (zArr[0]) {
            zArr[0] = false;
            zArr[1] = false;
            zArr[2] = false;
            return i - 3;
        } else if (i3 > 1 && zArr[1] && bArr[i] == 1) {
            zArr[0] = false;
            zArr[1] = false;
            zArr[2] = false;
            return i - 2;
        } else if (i3 <= 2 || !zArr[2] || bArr[i] != 0 || bArr[i + 1] != 1) {
            int i4 = i2 - 1;
            int i5 = i + 2;
            while (i5 < i4) {
                if ((bArr[i5] & 254) == 0) {
                    int i6 = i5 - 2;
                    if (bArr[i6] == 0 && bArr[i5 - 1] == 0 && bArr[i5] == 1) {
                        zArr[0] = false;
                        zArr[1] = false;
                        zArr[2] = false;
                        return i6;
                    }
                    i5 -= 2;
                }
                i5 += 3;
            }
            zArr[0] = i3 <= 2 ? !(i3 != 2 ? !zArr[1] || bArr[i4] != 1 : !(zArr[2] && bArr[i2 + (-2)] == 0 && bArr[i4] == 1)) : bArr[i2 + (-3)] == 0 && bArr[i2 + (-2)] == 0 && bArr[i4] == 1;
            zArr[1] = i3 <= 1 ? !(!zArr[2] || bArr[i4] != 0) : bArr[i2 + (-2)] == 0 && bArr[i4] == 0;
            if (bArr[i4] == 0) {
                z = true;
            }
            zArr[2] = z;
            return i2;
        } else {
            zArr[0] = false;
            zArr[1] = false;
            zArr[2] = false;
            return i - 1;
        }
    }

    /* renamed from: c */
    public static C6969a m562c(byte[] bArr, int i, int i2) {
        ParsableNalUnitBitArray c0Var = new ParsableNalUnitBitArray(bArr, i, i2);
        c0Var.m694k(8);
        int f = c0Var.m699f();
        int f2 = c0Var.m699f();
        c0Var.m695j();
        return new C6969a(f, f2, c0Var.m701d());
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0159  */
    /* JADX WARN: Type inference failed for: r11v0, types: [boolean, int] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static tencent.p774y6.NalUnitUtil.C6970b m561d(byte[] r19, int r20, int r21) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p774y6.NalUnitUtil.m561d(byte[], int, int):tencent.y6.y$b");
    }

    /* renamed from: e */
    public static int m560e(byte[] bArr, int i) {
        int i2;
        synchronized (f26399c) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i) {
                while (true) {
                    if (i3 >= i - 2) {
                        i3 = i;
                        break;
                    }
                    if (bArr[i3] == 0 && bArr[i3 + 1] == 0 && bArr[i3 + 2] == 3) {
                        break;
                    }
                    i3++;
                }
                if (i3 < i) {
                    int[] iArr = f26400d;
                    if (iArr.length <= i4) {
                        f26400d = Arrays.copyOf(iArr, iArr.length * 2);
                    }
                    i4++;
                    f26400d[i4] = i3;
                    i3 += 3;
                }
            }
            i2 = i - i4;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < i4; i7++) {
                int i8 = f26400d[i7] - i6;
                System.arraycopy(bArr, i6, bArr, i5, i8);
                int i9 = i5 + i8;
                int i10 = i9 + 1;
                bArr[i9] = 0;
                i5 = i10 + 1;
                bArr[i10] = 0;
                i6 += i8 + 3;
            }
            System.arraycopy(bArr, i6, bArr, i5, i2 - i5);
        }
        return i2;
    }
}
