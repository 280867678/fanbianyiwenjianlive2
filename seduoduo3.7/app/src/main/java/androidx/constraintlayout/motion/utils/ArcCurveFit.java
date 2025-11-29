package androidx.constraintlayout.motion.utils;

import java.util.Arrays;

/* loaded from: classes.dex */
public class ArcCurveFit extends CurveFit {

    /* renamed from: a */
    public final double[] f1594a;

    /* renamed from: b */
    public Arc[] f1595b;

    /* loaded from: classes.dex */
    private static class Arc {

        /* renamed from: a */
        public static double[] f1596a = new double[91];

        /* renamed from: b */
        public double[] f1597b;

        /* renamed from: c */
        public double f1598c;

        /* renamed from: d */
        public double f1599d;

        /* renamed from: e */
        public double f1600e;

        /* renamed from: f */
        public double f1601f;

        /* renamed from: g */
        public double f1602g;

        /* renamed from: h */
        public double f1603h;

        /* renamed from: i */
        public double f1604i;

        /* renamed from: j */
        public double f1605j;

        /* renamed from: k */
        public double f1606k;

        /* renamed from: l */
        public double f1607l;

        /* renamed from: m */
        public double f1608m;

        /* renamed from: n */
        public double f1609n;

        /* renamed from: o */
        public double f1610o;

        /* renamed from: p */
        public double f1611p;

        /* renamed from: q */
        public double f1612q;

        /* renamed from: r */
        public boolean f1613r;

        /* renamed from: s */
        public boolean f1614s;

        public Arc(int i, double d, double d2, double d3, double d4, double d5, double d6) {
            boolean z = false;
            this.f1614s = false;
            this.f1613r = i == 1 ? true : z;
            this.f1599d = d;
            this.f1600e = d2;
            this.f1605j = 1.0d / (this.f1600e - this.f1599d);
            if (3 == i) {
                this.f1614s = true;
            }
            double d7 = d5 - d3;
            double d8 = d6 - d4;
            if (this.f1614s || Math.abs(d7) < 0.001d || Math.abs(d8) < 0.001d) {
                this.f1614s = true;
                this.f1601f = d3;
                this.f1602g = d5;
                this.f1603h = d4;
                this.f1604i = d6;
                this.f1598c = Math.hypot(d8, d7);
                this.f1610o = this.f1598c * this.f1605j;
                double d9 = this.f1600e;
                double d10 = this.f1599d;
                this.f1608m = d7 / (d9 - d10);
                this.f1609n = d8 / (d9 - d10);
                return;
            }
            this.f1597b = new double[101];
            this.f1606k = d7 * (this.f1613r ? -1 : 1);
            this.f1607l = d8 * (this.f1613r ? 1 : -1);
            this.f1608m = this.f1613r ? d5 : d3;
            this.f1609n = this.f1613r ? d4 : d6;
            m41405a(d3, d4, d5, d6);
            this.f1610o = this.f1598c * this.f1605j;
        }

        /* renamed from: a */
        public double m41407a() {
            double d = this.f1606k * this.f1612q;
            double hypot = this.f1610o / Math.hypot(d, (-this.f1607l) * this.f1611p);
            if (this.f1613r) {
                d = -d;
            }
            return d * hypot;
        }

        /* renamed from: b */
        public double m41404b() {
            double d = this.f1606k * this.f1612q;
            double d2 = (-this.f1607l) * this.f1611p;
            double hypot = this.f1610o / Math.hypot(d, d2);
            return this.f1613r ? (-d2) * hypot : d2 * hypot;
        }

        /* renamed from: c */
        public double m41402c() {
            return this.f1608m + (this.f1606k * this.f1611p);
        }

        /* renamed from: d */
        public double m41400d() {
            return this.f1609n + (this.f1607l * this.f1612q);
        }

        /* renamed from: e */
        public double m41398e(double d) {
            if (d <= 0.0d) {
                return 0.0d;
            }
            if (d >= 1.0d) {
                return 1.0d;
            }
            double[] dArr = this.f1597b;
            double length = d * (dArr.length - 1);
            int i = (int) length;
            return dArr[i] + ((length - i) * (dArr[i + 1] - dArr[i]));
        }

        /* renamed from: f */
        public void m41397f(double d) {
            double e = m41398e((this.f1613r ? this.f1600e - d : d - this.f1599d) * this.f1605j) * 1.5707963267948966d;
            this.f1611p = Math.sin(e);
            this.f1612q = Math.cos(e);
        }

        /* renamed from: c */
        public double m41401c(double d) {
            double d2 = (d - this.f1599d) * this.f1605j;
            double d3 = this.f1601f;
            return d3 + (d2 * (this.f1602g - d3));
        }

        /* renamed from: d */
        public double m41399d(double d) {
            double d2 = (d - this.f1599d) * this.f1605j;
            double d3 = this.f1603h;
            return d3 + (d2 * (this.f1604i - d3));
        }

        /* renamed from: a */
        public double m41406a(double d) {
            return this.f1608m;
        }

        /* renamed from: b */
        public double m41403b(double d) {
            return this.f1609n;
        }

        /* renamed from: a */
        public final void m41405a(double d, double d2, double d3, double d4) {
            double[] dArr;
            double[] dArr2;
            double d5;
            double d6 = d3 - d;
            double d7 = d2 - d4;
            int i = 0;
            double d8 = 0.0d;
            double d9 = 0.0d;
            double d10 = 0.0d;
            while (true) {
                if (i >= f1596a.length) {
                    break;
                }
                double d11 = d8;
                double radians = Math.toRadians((i * 90.0d) / (dArr.length - 1));
                double sin = Math.sin(radians) * d6;
                double cos = Math.cos(radians) * d7;
                if (i > 0) {
                    d5 = d11 + Math.hypot(sin - d9, cos - d10);
                    f1596a[i] = d5;
                } else {
                    d5 = d11;
                }
                i++;
                d10 = cos;
                d8 = d5;
                d9 = sin;
            }
            double d12 = d8;
            this.f1598c = d12;
            int i2 = 0;
            while (true) {
                double[] dArr3 = f1596a;
                if (i2 >= dArr3.length) {
                    break;
                }
                dArr3[i2] = dArr3[i2] / d12;
                i2++;
            }
            int i3 = 0;
            while (true) {
                if (i3 < this.f1597b.length) {
                    double length = i3 / (dArr2.length - 1);
                    int binarySearch = Arrays.binarySearch(f1596a, length);
                    if (binarySearch >= 0) {
                        this.f1597b[i3] = binarySearch / (f1596a.length - 1);
                    } else if (binarySearch == -1) {
                        this.f1597b[i3] = 0.0d;
                    } else {
                        int i4 = -binarySearch;
                        int i5 = i4 - 2;
                        double[] dArr4 = f1596a;
                        this.f1597b[i3] = (i5 + ((length - dArr4[i5]) / (dArr4[i4 - 1] - dArr4[i5]))) / (dArr4.length - 1);
                    }
                    i3++;
                } else {
                    return;
                }
            }
        }
    }

    public ArcCurveFit(int[] iArr, double[] dArr, double[][] dArr2) {
        this.f1594a = dArr;
        this.f1595b = new Arc[dArr.length - 1];
        int i = 0;
        int i2 = 1;
        int i3 = 1;
        while (i < this.f1595b.length) {
            int i4 = iArr[i];
            int i5 = 2;
            if (i4 == 0) {
                i5 = 3;
            } else if (i4 == 1) {
                i2 = 1;
                i5 = 1;
            } else if (i4 == 2) {
                i2 = 2;
            } else if (i4 != 3) {
                i5 = i3;
            } else {
                i5 = i2 != 1 ? 1 : i5;
                i2 = i5;
            }
            int i6 = i + 1;
            this.f1595b[i] = new Arc(i5, dArr[i], dArr[i6], dArr2[i][0], dArr2[i][1], dArr2[i6][0], dArr2[i6][1]);
            i = i6;
            i3 = i5;
        }
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    /* renamed from: a */
    public void mo41386a(double d, double[] dArr) {
        Arc[] arcArr = this.f1595b;
        if (d < arcArr[0].f1599d) {
            d = arcArr[0].f1599d;
        }
        Arc[] arcArr2 = this.f1595b;
        if (d > arcArr2[arcArr2.length - 1].f1600e) {
            d = arcArr2[arcArr2.length - 1].f1600e;
        }
        int i = 0;
        while (true) {
            Arc[] arcArr3 = this.f1595b;
            if (i >= arcArr3.length) {
                return;
            }
            if (d > arcArr3[i].f1600e) {
                i++;
            } else if (arcArr3[i].f1614s) {
                dArr[0] = arcArr3[i].m41401c(d);
                dArr[1] = this.f1595b[i].m41399d(d);
                return;
            } else {
                arcArr3[i].m41397f(d);
                dArr[0] = this.f1595b[i].m41402c();
                dArr[1] = this.f1595b[i].m41400d();
                return;
            }
        }
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    /* renamed from: b */
    public void mo41382b(double d, double[] dArr) {
        Arc[] arcArr = this.f1595b;
        if (d < arcArr[0].f1599d) {
            d = arcArr[0].f1599d;
        } else if (d > arcArr[arcArr.length - 1].f1600e) {
            d = arcArr[arcArr.length - 1].f1600e;
        }
        int i = 0;
        while (true) {
            Arc[] arcArr2 = this.f1595b;
            if (i >= arcArr2.length) {
                return;
            }
            if (d > arcArr2[i].f1600e) {
                i++;
            } else if (arcArr2[i].f1614s) {
                dArr[0] = arcArr2[i].m41406a(d);
                dArr[1] = this.f1595b[i].m41403b(d);
                return;
            } else {
                arcArr2[i].m41397f(d);
                dArr[0] = this.f1595b[i].m41407a();
                dArr[1] = this.f1595b[i].m41404b();
                return;
            }
        }
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    /* renamed from: a */
    public void mo41385a(double d, float[] fArr) {
        Arc[] arcArr = this.f1595b;
        if (d < arcArr[0].f1599d) {
            d = arcArr[0].f1599d;
        } else if (d > arcArr[arcArr.length - 1].f1600e) {
            d = arcArr[arcArr.length - 1].f1600e;
        }
        int i = 0;
        while (true) {
            Arc[] arcArr2 = this.f1595b;
            if (i >= arcArr2.length) {
                return;
            }
            if (d > arcArr2[i].f1600e) {
                i++;
            } else if (arcArr2[i].f1614s) {
                fArr[0] = (float) arcArr2[i].m41401c(d);
                fArr[1] = (float) this.f1595b[i].m41399d(d);
                return;
            } else {
                arcArr2[i].m41397f(d);
                fArr[0] = (float) this.f1595b[i].m41402c();
                fArr[1] = (float) this.f1595b[i].m41400d();
                return;
            }
        }
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    /* renamed from: b */
    public double mo41383b(double d, int i) {
        Arc[] arcArr = this.f1595b;
        int i2 = 0;
        if (d < arcArr[0].f1599d) {
            d = arcArr[0].f1599d;
        }
        Arc[] arcArr2 = this.f1595b;
        if (d > arcArr2[arcArr2.length - 1].f1600e) {
            d = arcArr2[arcArr2.length - 1].f1600e;
        }
        while (true) {
            Arc[] arcArr3 = this.f1595b;
            if (i2 >= arcArr3.length) {
                return Double.NaN;
            }
            if (d > arcArr3[i2].f1600e) {
                i2++;
            } else if (!arcArr3[i2].f1614s) {
                arcArr3[i2].m41397f(d);
                if (i == 0) {
                    return this.f1595b[i2].m41407a();
                }
                return this.f1595b[i2].m41404b();
            } else if (i == 0) {
                return arcArr3[i2].m41406a(d);
            } else {
                return arcArr3[i2].m41403b(d);
            }
        }
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    /* renamed from: a */
    public double mo41387a(double d, int i) {
        Arc[] arcArr = this.f1595b;
        int i2 = 0;
        if (d < arcArr[0].f1599d) {
            d = arcArr[0].f1599d;
        } else if (d > arcArr[arcArr.length - 1].f1600e) {
            d = arcArr[arcArr.length - 1].f1600e;
        }
        while (true) {
            Arc[] arcArr2 = this.f1595b;
            if (i2 >= arcArr2.length) {
                return Double.NaN;
            }
            if (d > arcArr2[i2].f1600e) {
                i2++;
            } else if (!arcArr2[i2].f1614s) {
                arcArr2[i2].m41397f(d);
                if (i == 0) {
                    return this.f1595b[i2].m41402c();
                }
                return this.f1595b[i2].m41400d();
            } else if (i == 0) {
                return arcArr2[i2].m41401c(d);
            } else {
                return arcArr2[i2].m41399d(d);
            }
        }
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    /* renamed from: a */
    public double[] mo41389a() {
        return this.f1594a;
    }
}
