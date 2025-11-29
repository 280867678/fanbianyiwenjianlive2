package tencent.p674v;

import com.umeng.commonsdk.statistics.UMErrorCode;
import java.util.Arrays;

/* renamed from: tencent.v.a */
/* loaded from: classes.dex */
public class ArcCurveFit extends CurveFit {

    /* renamed from: a */
    public final double[] f21584a;

    /* renamed from: b */
    public C5689a[] f21585b;

    /* compiled from: ArcCurveFit.java */
    /* renamed from: tencent.v.a$a */
    /* loaded from: classes.dex */
    public static class C5689a {

        /* renamed from: s */
        public static double[] f21586s = new double[91];

        /* renamed from: a */
        public double[] f21587a;

        /* renamed from: b */
        public double f21588b;

        /* renamed from: c */
        public double f21589c;

        /* renamed from: d */
        public double f21590d;

        /* renamed from: e */
        public double f21591e;

        /* renamed from: f */
        public double f21592f;

        /* renamed from: g */
        public double f21593g;

        /* renamed from: h */
        public double f21594h;

        /* renamed from: i */
        public double f21595i;

        /* renamed from: j */
        public double f21596j;

        /* renamed from: k */
        public double f21597k;

        /* renamed from: l */
        public double f21598l;

        /* renamed from: m */
        public double f21599m;

        /* renamed from: n */
        public double f21600n;

        /* renamed from: o */
        public double f21601o;

        /* renamed from: p */
        public double f21602p;

        /* renamed from: q */
        public boolean f21603q;

        /* renamed from: r */
        public boolean f21604r;

        public C5689a(int i, double d, double d2, double d3, double d4, double d5, double d6) {
            double[] dArr;
            double[] dArr2;
            double d7 = d3;
            boolean z = false;
            this.f21604r = false;
            int i2 = 1;
            this.f21603q = i == 1 ? true : z;
            this.f21589c = d;
            this.f21590d = d2;
            this.f21595i = 1.0d / (d2 - d);
            if (3 == i) {
                this.f21604r = true;
            }
            double d8 = d5 - d7;
            double d9 = d6 - d4;
            if (this.f21604r || Math.abs(d8) < 0.001d || Math.abs(d9) < 0.001d) {
                this.f21604r = true;
                this.f21591e = d7;
                this.f21592f = d5;
                this.f21593g = d4;
                this.f21594h = d6;
                double hypot = Math.hypot(d9, d8);
                this.f21588b = hypot;
                this.f21600n = hypot * this.f21595i;
                double d10 = this.f21590d;
                double d11 = this.f21589c;
                this.f21598l = d8 / (d10 - d11);
                this.f21599m = d9 / (d10 - d11);
                return;
            }
            this.f21587a = new double[UMErrorCode.E_UM_BE_SAVE_FAILED];
            boolean z2 = this.f21603q;
            this.f21596j = (z2 ? -1 : i2) * d8;
            this.f21597k = d9 * (z2 ? 1 : -1);
            this.f21598l = z2 ? d5 : d7;
            this.f21599m = z2 ? d4 : d6;
            double d12 = d4 - d6;
            int i3 = 0;
            double d13 = 0.0d;
            double d14 = 0.0d;
            double d15 = 0.0d;
            while (true) {
                if (i3 >= f21586s.length) {
                    break;
                }
                double radians = Math.toRadians((i3 * 90.0d) / (dArr.length - 1));
                double sin = Math.sin(radians) * d8;
                double cos = Math.cos(radians) * d12;
                if (i3 > 0) {
                    d13 += Math.hypot(sin - d14, cos - d15);
                    f21586s[i3] = d13;
                }
                i3++;
                d15 = cos;
                d14 = sin;
            }
            this.f21588b = d13;
            int i4 = 0;
            while (true) {
                double[] dArr3 = f21586s;
                if (i4 >= dArr3.length) {
                    break;
                }
                dArr3[i4] = dArr3[i4] / d13;
                i4++;
            }
            int i5 = 0;
            while (true) {
                if (i5 < this.f21587a.length) {
                    double length = i5 / (dArr2.length - 1);
                    int binarySearch = Arrays.binarySearch(f21586s, length);
                    if (binarySearch >= 0) {
                        this.f21587a[i5] = binarySearch / (f21586s.length - 1);
                    } else if (binarySearch == -1) {
                        this.f21587a[i5] = 0.0d;
                    } else {
                        int i6 = -binarySearch;
                        int i7 = i6 - 2;
                        double[] dArr4 = f21586s;
                        this.f21587a[i5] = (((length - dArr4[i7]) / (dArr4[i6 - 1] - dArr4[i7])) + i7) / (dArr4.length - 1);
                    }
                    i5++;
                } else {
                    this.f21600n = this.f21588b * this.f21595i;
                    return;
                }
            }
        }

        /* renamed from: a */
        public double m2984a() {
            double d = this.f21596j * this.f21602p;
            double hypot = this.f21600n / Math.hypot(d, (-this.f21597k) * this.f21601o);
            if (this.f21603q) {
                d = -d;
            }
            return d * hypot;
        }

        /* renamed from: b */
        public double m2983b() {
            double d = this.f21596j * this.f21602p;
            double d2 = (-this.f21597k) * this.f21601o;
            double hypot = this.f21600n / Math.hypot(d, d2);
            return this.f21603q ? (-d2) * hypot : d2 * hypot;
        }

        /* renamed from: c */
        public double m2982c(double d) {
            double d2 = (d - this.f21589c) * this.f21595i;
            double d3 = this.f21591e;
            return ((this.f21592f - d3) * d2) + d3;
        }

        /* renamed from: d */
        public double m2981d(double d) {
            double d2 = (d - this.f21589c) * this.f21595i;
            double d3 = this.f21593g;
            return ((this.f21594h - d3) * d2) + d3;
        }

        /* renamed from: e */
        public double m2980e() {
            return (this.f21596j * this.f21601o) + this.f21598l;
        }

        /* renamed from: f */
        public double m2979f() {
            return (this.f21597k * this.f21602p) + this.f21599m;
        }

        /* renamed from: g */
        public void m2978g(double d) {
            double d2 = (this.f21603q ? this.f21590d - d : d - this.f21589c) * this.f21595i;
            double d3 = 0.0d;
            if (d2 > 0.0d) {
                d3 = 1.0d;
                if (d2 < 1.0d) {
                    double[] dArr = this.f21587a;
                    double length = d2 * (dArr.length - 1);
                    int i = (int) length;
                    d3 = ((dArr[i + 1] - dArr[i]) * (length - i)) + dArr[i];
                }
            }
            double d4 = d3 * 1.5707963267948966d;
            this.f21601o = Math.sin(d4);
            this.f21602p = Math.cos(d4);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0026, code lost:
        if (r5 == 1) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ArcCurveFit(int[] r25, double[] r26, double[][] r27) {
        /*
            r24 = this;
            r0 = r24
            r1 = r26
            r24.<init>()
            r0.f21584a = r1
            int r2 = r1.length
            r3 = 1
            int r2 = r2 - r3
            tencent.v.a$a[] r2 = new tencent.p674v.ArcCurveFit.C5689a[r2]
            r0.f21585b = r2
            r2 = 0
            r4 = r2
            r5 = r3
            r6 = r5
        L14:
            tencent.v.a$a[] r7 = r0.f21585b
            int r8 = r7.length
            if (r4 >= r8) goto L51
            r8 = r25[r4]
            r9 = 3
            r10 = 2
            if (r8 == 0) goto L2d
            if (r8 == r3) goto L2a
            if (r8 == r10) goto L28
            if (r8 == r9) goto L26
            goto L2e
        L26:
            if (r5 != r3) goto L2a
        L28:
            r5 = r10
            goto L2b
        L2a:
            r5 = r3
        L2b:
            r6 = r5
            goto L2e
        L2d:
            r6 = r9
        L2e:
            tencent.v.a$a r22 = new tencent.v.a$a
            r10 = r1[r4]
            int r23 = r4 + 1
            r12 = r1[r23]
            r8 = r27[r4]
            r14 = r8[r2]
            r8 = r27[r4]
            r16 = r8[r3]
            r8 = r27[r23]
            r18 = r8[r2]
            r8 = r27[r23]
            r20 = r8[r3]
            r8 = r22
            r9 = r6
            r8.<init>(r9, r10, r12, r14, r16, r18, r20)
            r7[r4] = r22
            r4 = r23
            goto L14
        L51:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p674v.ArcCurveFit.<init>(int[], double[], double[][]):void");
    }

    @Override // tencent.p674v.CurveFit
    /* renamed from: b */
    public double mo2971b(double d, int i) {
        C5689a[] aVarArr = this.f21585b;
        int i2 = 0;
        if (d < aVarArr[0].f21589c) {
            d = aVarArr[0].f21589c;
        } else if (d > aVarArr[aVarArr.length - 1].f21590d) {
            d = aVarArr[aVarArr.length - 1].f21590d;
        }
        while (true) {
            C5689a[] aVarArr2 = this.f21585b;
            if (i2 >= aVarArr2.length) {
                return Double.NaN;
            }
            if (d > aVarArr2[i2].f21590d) {
                i2++;
            } else if (!aVarArr2[i2].f21604r) {
                aVarArr2[i2].m2978g(d);
                if (i == 0) {
                    return this.f21585b[i2].m2980e();
                }
                return this.f21585b[i2].m2979f();
            } else if (i == 0) {
                return aVarArr2[i2].m2982c(d);
            } else {
                return aVarArr2[i2].m2981d(d);
            }
        }
    }

    @Override // tencent.p674v.CurveFit
    /* renamed from: c */
    public void mo2970c(double d, double[] dArr) {
        C5689a[] aVarArr = this.f21585b;
        if (d < aVarArr[0].f21589c) {
            d = aVarArr[0].f21589c;
        }
        if (d > aVarArr[aVarArr.length - 1].f21590d) {
            d = aVarArr[aVarArr.length - 1].f21590d;
        }
        int i = 0;
        while (true) {
            C5689a[] aVarArr2 = this.f21585b;
            if (i >= aVarArr2.length) {
                return;
            }
            if (d > aVarArr2[i].f21590d) {
                i++;
            } else if (aVarArr2[i].f21604r) {
                dArr[0] = aVarArr2[i].m2982c(d);
                dArr[1] = this.f21585b[i].m2981d(d);
                return;
            } else {
                aVarArr2[i].m2978g(d);
                dArr[0] = this.f21585b[i].m2980e();
                dArr[1] = this.f21585b[i].m2979f();
                return;
            }
        }
    }

    @Override // tencent.p674v.CurveFit
    /* renamed from: d */
    public void mo2969d(double d, float[] fArr) {
        C5689a[] aVarArr = this.f21585b;
        if (d < aVarArr[0].f21589c) {
            d = aVarArr[0].f21589c;
        } else if (d > aVarArr[aVarArr.length - 1].f21590d) {
            d = aVarArr[aVarArr.length - 1].f21590d;
        }
        int i = 0;
        while (true) {
            C5689a[] aVarArr2 = this.f21585b;
            if (i >= aVarArr2.length) {
                return;
            }
            if (d > aVarArr2[i].f21590d) {
                i++;
            } else if (aVarArr2[i].f21604r) {
                fArr[0] = (float) aVarArr2[i].m2982c(d);
                fArr[1] = (float) this.f21585b[i].m2981d(d);
                return;
            } else {
                aVarArr2[i].m2978g(d);
                fArr[0] = (float) this.f21585b[i].m2980e();
                fArr[1] = (float) this.f21585b[i].m2979f();
                return;
            }
        }
    }

    @Override // tencent.p674v.CurveFit
    /* renamed from: e */
    public double mo2968e(double d, int i) {
        C5689a[] aVarArr = this.f21585b;
        int i2 = 0;
        if (d < aVarArr[0].f21589c) {
            d = aVarArr[0].f21589c;
        }
        if (d > aVarArr[aVarArr.length - 1].f21590d) {
            d = aVarArr[aVarArr.length - 1].f21590d;
        }
        while (true) {
            C5689a[] aVarArr2 = this.f21585b;
            if (i2 >= aVarArr2.length) {
                return Double.NaN;
            }
            if (d > aVarArr2[i2].f21590d) {
                i2++;
            } else if (!aVarArr2[i2].f21604r) {
                aVarArr2[i2].m2978g(d);
                if (i == 0) {
                    return this.f21585b[i2].m2984a();
                }
                return this.f21585b[i2].m2983b();
            } else if (i == 0) {
                return aVarArr2[i2].f21598l;
            } else {
                return aVarArr2[i2].f21599m;
            }
        }
    }

    @Override // tencent.p674v.CurveFit
    /* renamed from: f */
    public void mo2967f(double d, double[] dArr) {
        C5689a[] aVarArr = this.f21585b;
        if (d < aVarArr[0].f21589c) {
            d = aVarArr[0].f21589c;
        } else if (d > aVarArr[aVarArr.length - 1].f21590d) {
            d = aVarArr[aVarArr.length - 1].f21590d;
        }
        int i = 0;
        while (true) {
            C5689a[] aVarArr2 = this.f21585b;
            if (i >= aVarArr2.length) {
                return;
            }
            if (d > aVarArr2[i].f21590d) {
                i++;
            } else if (aVarArr2[i].f21604r) {
                dArr[0] = aVarArr2[i].f21598l;
                dArr[1] = aVarArr2[i].f21599m;
                return;
            } else {
                aVarArr2[i].m2978g(d);
                dArr[0] = this.f21585b[i].m2984a();
                dArr[1] = this.f21585b[i].m2983b();
                return;
            }
        }
    }

    @Override // tencent.p674v.CurveFit
    /* renamed from: g */
    public double[] mo2966g() {
        return this.f21584a;
    }
}
