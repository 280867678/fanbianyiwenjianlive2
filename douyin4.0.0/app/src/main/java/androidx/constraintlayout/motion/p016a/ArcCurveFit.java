package androidx.constraintlayout.motion.p016a;

import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.constraintlayout.motion.a.a */
/* loaded from: classes.dex */
public class ArcCurveFit extends CurveFit {

    /* renamed from: a */
    public static final int f1939a = 1;

    /* renamed from: b */
    public static final int f1940b = 2;

    /* renamed from: c */
    public static final int f1941c = 3;

    /* renamed from: d */
    public static final int f1942d = 0;

    /* renamed from: i */
    private static final int f1943i = 1;

    /* renamed from: j */
    private static final int f1944j = 2;

    /* renamed from: k */
    private static final int f1945k = 3;

    /* renamed from: e */
    C0306a[] f1946e;

    /* renamed from: l */
    private final double[] f1947l;

    @Override // androidx.constraintlayout.motion.p016a.CurveFit
    /* renamed from: a */
    public void mo42049a(double d, double[] dArr) {
        if (d < this.f1946e[0].f1953c) {
            d = this.f1946e[0].f1953c;
        }
        C0306a[] aVarArr = this.f1946e;
        if (d > aVarArr[aVarArr.length - 1].f1954d) {
            C0306a[] aVarArr2 = this.f1946e;
            d = aVarArr2[aVarArr2.length - 1].f1954d;
        }
        int i = 0;
        while (true) {
            C0306a[] aVarArr3 = this.f1946e;
            if (i >= aVarArr3.length) {
                return;
            }
            if (d > aVarArr3[i].f1954d) {
                i++;
            } else if (this.f1946e[i].f1968r) {
                dArr[0] = this.f1946e[i].m42079b(d);
                dArr[1] = this.f1946e[i].m42077c(d);
                return;
            } else {
                this.f1946e[i].m42082a(d);
                dArr[0] = this.f1946e[i].m42083a();
                dArr[1] = this.f1946e[i].m42080b();
                return;
            }
        }
    }

    @Override // androidx.constraintlayout.motion.p016a.CurveFit
    /* renamed from: a */
    public void mo42048a(double d, float[] fArr) {
        if (d < this.f1946e[0].f1953c) {
            d = this.f1946e[0].f1953c;
        } else {
            C0306a[] aVarArr = this.f1946e;
            if (d > aVarArr[aVarArr.length - 1].f1954d) {
                C0306a[] aVarArr2 = this.f1946e;
                d = aVarArr2[aVarArr2.length - 1].f1954d;
            }
        }
        int i = 0;
        while (true) {
            C0306a[] aVarArr3 = this.f1946e;
            if (i >= aVarArr3.length) {
                return;
            }
            if (d > aVarArr3[i].f1954d) {
                i++;
            } else if (this.f1946e[i].f1968r) {
                fArr[0] = (float) this.f1946e[i].m42079b(d);
                fArr[1] = (float) this.f1946e[i].m42077c(d);
                return;
            } else {
                this.f1946e[i].m42082a(d);
                fArr[0] = (float) this.f1946e[i].m42083a();
                fArr[1] = (float) this.f1946e[i].m42080b();
                return;
            }
        }
    }

    @Override // androidx.constraintlayout.motion.p016a.CurveFit
    /* renamed from: b */
    public void mo42045b(double d, double[] dArr) {
        if (d < this.f1946e[0].f1953c) {
            d = this.f1946e[0].f1953c;
        } else {
            C0306a[] aVarArr = this.f1946e;
            if (d > aVarArr[aVarArr.length - 1].f1954d) {
                C0306a[] aVarArr2 = this.f1946e;
                d = aVarArr2[aVarArr2.length - 1].f1954d;
            }
        }
        int i = 0;
        while (true) {
            C0306a[] aVarArr3 = this.f1946e;
            if (i >= aVarArr3.length) {
                return;
            }
            if (d > aVarArr3[i].f1954d) {
                i++;
            } else if (this.f1946e[i].f1968r) {
                dArr[0] = this.f1946e[i].m42075d(d);
                dArr[1] = this.f1946e[i].m42074e(d);
                return;
            } else {
                this.f1946e[i].m42082a(d);
                dArr[0] = this.f1946e[i].m42078c();
                dArr[1] = this.f1946e[i].m42076d();
                return;
            }
        }
    }

    @Override // androidx.constraintlayout.motion.p016a.CurveFit
    /* renamed from: a */
    public double mo42050a(double d, int i) {
        int i2 = 0;
        if (d < this.f1946e[0].f1953c) {
            d = this.f1946e[0].f1953c;
        } else {
            C0306a[] aVarArr = this.f1946e;
            if (d > aVarArr[aVarArr.length - 1].f1954d) {
                C0306a[] aVarArr2 = this.f1946e;
                d = aVarArr2[aVarArr2.length - 1].f1954d;
            }
        }
        while (true) {
            C0306a[] aVarArr3 = this.f1946e;
            if (i2 >= aVarArr3.length) {
                return Double.NaN;
            }
            if (d > aVarArr3[i2].f1954d) {
                i2++;
            } else if (!this.f1946e[i2].f1968r) {
                this.f1946e[i2].m42082a(d);
                if (i == 0) {
                    return this.f1946e[i2].m42083a();
                }
                return this.f1946e[i2].m42080b();
            } else if (i == 0) {
                return this.f1946e[i2].m42079b(d);
            } else {
                return this.f1946e[i2].m42077c(d);
            }
        }
    }

    @Override // androidx.constraintlayout.motion.p016a.CurveFit
    /* renamed from: b */
    public double mo42046b(double d, int i) {
        int i2 = 0;
        if (d < this.f1946e[0].f1953c) {
            d = this.f1946e[0].f1953c;
        }
        C0306a[] aVarArr = this.f1946e;
        if (d > aVarArr[aVarArr.length - 1].f1954d) {
            C0306a[] aVarArr2 = this.f1946e;
            d = aVarArr2[aVarArr2.length - 1].f1954d;
        }
        while (true) {
            C0306a[] aVarArr3 = this.f1946e;
            if (i2 >= aVarArr3.length) {
                return Double.NaN;
            }
            if (d > aVarArr3[i2].f1954d) {
                i2++;
            } else if (!this.f1946e[i2].f1968r) {
                this.f1946e[i2].m42082a(d);
                if (i == 0) {
                    return this.f1946e[i2].m42078c();
                }
                return this.f1946e[i2].m42076d();
            } else if (i == 0) {
                return this.f1946e[i2].m42075d(d);
            } else {
                return this.f1946e[i2].m42074e(d);
            }
        }
    }

    @Override // androidx.constraintlayout.motion.p016a.CurveFit
    /* renamed from: a */
    public double[] mo42052a() {
        return this.f1947l;
    }

    public ArcCurveFit(int[] iArr, double[] dArr, double[][] dArr2) {
        this.f1947l = dArr;
        this.f1946e = new C0306a[dArr.length - 1];
        int i = 0;
        int i2 = 1;
        int i3 = 1;
        while (i < this.f1946e.length) {
            i2 = 2;
            switch (iArr[i]) {
                case 0:
                    i3 = 3;
                    break;
                case 1:
                    i2 = 1;
                    i3 = 1;
                    break;
                case 2:
                    i2 = 2;
                    i3 = 2;
                    break;
                case 3:
                    i2 = i2 != 1 ? 1 : i2;
                    i3 = i2;
                    break;
            }
            int i4 = i + 1;
            this.f1946e[i] = new C0306a(i3, dArr[i], dArr[i4], dArr2[i][0], dArr2[i][1], dArr2[i4][0], dArr2[i4][1]);
            i = i4;
        }
    }

    /* compiled from: ArcCurveFit.java */
    /* renamed from: androidx.constraintlayout.motion.a.a$a */
    /* loaded from: classes.dex */
    private static class C0306a {

        /* renamed from: s */
        private static final String f1948s = "Arc";

        /* renamed from: t */
        private static double[] f1949t = new double[91];

        /* renamed from: u */
        private static final double f1950u = 0.001d;

        /* renamed from: a */
        double[] f1951a;

        /* renamed from: b */
        double f1952b;

        /* renamed from: c */
        double f1953c;

        /* renamed from: d */
        double f1954d;

        /* renamed from: e */
        double f1955e;

        /* renamed from: f */
        double f1956f;

        /* renamed from: g */
        double f1957g;

        /* renamed from: h */
        double f1958h;

        /* renamed from: i */
        double f1959i;

        /* renamed from: j */
        double f1960j;

        /* renamed from: k */
        double f1961k;

        /* renamed from: l */
        double f1962l;

        /* renamed from: m */
        double f1963m;

        /* renamed from: n */
        double f1964n;

        /* renamed from: o */
        double f1965o;

        /* renamed from: p */
        double f1966p;

        /* renamed from: q */
        boolean f1967q;

        /* renamed from: r */
        boolean f1968r;

        C0306a(int i, double d, double d2, double d3, double d4, double d5, double d6) {
            boolean z = false;
            this.f1968r = false;
            this.f1967q = i == 1 ? true : z;
            this.f1953c = d;
            this.f1954d = d2;
            this.f1959i = 1.0d / (this.f1954d - this.f1953c);
            if (3 == i) {
                this.f1968r = true;
            }
            double d7 = d5 - d3;
            double d8 = d6 - d4;
            if (this.f1968r || Math.abs(d7) < f1950u || Math.abs(d8) < f1950u) {
                this.f1968r = true;
                this.f1955e = d3;
                this.f1956f = d5;
                this.f1957g = d4;
                this.f1958h = d6;
                this.f1952b = Math.hypot(d8, d7);
                this.f1964n = this.f1952b * this.f1959i;
                double d9 = this.f1954d;
                double d10 = this.f1953c;
                this.f1962l = d7 / (d9 - d10);
                this.f1963m = d8 / (d9 - d10);
                return;
            }
            this.f1951a = new double[101];
            this.f1960j = d7 * (this.f1967q ? -1 : 1);
            this.f1961k = d8 * (this.f1967q ? 1 : -1);
            this.f1962l = this.f1967q ? d5 : d3;
            this.f1963m = this.f1967q ? d4 : d6;
            m42081a(d3, d4, d5, d6);
            this.f1964n = this.f1952b * this.f1959i;
        }

        /* renamed from: a */
        void m42082a(double d) {
            double f = m42073f((this.f1967q ? this.f1954d - d : d - this.f1953c) * this.f1959i) * 1.5707963267948966d;
            this.f1965o = Math.sin(f);
            this.f1966p = Math.cos(f);
        }

        /* renamed from: a */
        double m42083a() {
            return this.f1962l + (this.f1960j * this.f1965o);
        }

        /* renamed from: b */
        double m42080b() {
            return this.f1963m + (this.f1961k * this.f1966p);
        }

        /* renamed from: c */
        double m42078c() {
            double d = this.f1960j * this.f1966p;
            double hypot = this.f1964n / Math.hypot(d, (-this.f1961k) * this.f1965o);
            if (this.f1967q) {
                d = -d;
            }
            return d * hypot;
        }

        /* renamed from: d */
        double m42076d() {
            double d = this.f1960j * this.f1966p;
            double d2 = (-this.f1961k) * this.f1965o;
            double hypot = this.f1964n / Math.hypot(d, d2);
            return this.f1967q ? (-d2) * hypot : d2 * hypot;
        }

        /* renamed from: b */
        public double m42079b(double d) {
            double d2 = (d - this.f1953c) * this.f1959i;
            double d3 = this.f1955e;
            return d3 + (d2 * (this.f1956f - d3));
        }

        /* renamed from: c */
        public double m42077c(double d) {
            double d2 = (d - this.f1953c) * this.f1959i;
            double d3 = this.f1957g;
            return d3 + (d2 * (this.f1958h - d3));
        }

        /* renamed from: d */
        public double m42075d(double d) {
            return this.f1962l;
        }

        /* renamed from: e */
        public double m42074e(double d) {
            return this.f1963m;
        }

        /* renamed from: f */
        double m42073f(double d) {
            if (d <= 0.0d) {
                return 0.0d;
            }
            if (d >= 1.0d) {
                return 1.0d;
            }
            double[] dArr = this.f1951a;
            double length = d * (dArr.length - 1);
            int i = (int) length;
            return dArr[i] + ((length - i) * (dArr[i + 1] - dArr[i]));
        }

        /* renamed from: a */
        private void m42081a(double d, double d2, double d3, double d4) {
            double[] dArr;
            double[] dArr2;
            double d5 = d3 - d;
            double d6 = d2 - d4;
            int i = 0;
            double d7 = 0.0d;
            double d8 = 0.0d;
            double d9 = 0.0d;
            while (true) {
                if (i >= f1949t.length) {
                    break;
                }
                double radians = Math.toRadians((i * 90.0d) / (dArr.length - 1));
                double sin = Math.sin(radians) * d5;
                double cos = Math.cos(radians) * d6;
                if (i > 0) {
                    d7 += Math.hypot(sin - d8, cos - d9);
                    f1949t[i] = d7;
                } else {
                    d7 = d7;
                }
                i++;
                d9 = cos;
                d8 = sin;
            }
            this.f1952b = d7;
            int i2 = 0;
            while (true) {
                double[] dArr3 = f1949t;
                if (i2 >= dArr3.length) {
                    break;
                }
                dArr3[i2] = dArr3[i2] / d7;
                i2++;
            }
            int i3 = 0;
            while (true) {
                if (i3 < this.f1951a.length) {
                    double length = i3 / (dArr2.length - 1);
                    int binarySearch = Arrays.binarySearch(f1949t, length);
                    if (binarySearch >= 0) {
                        this.f1951a[i3] = binarySearch / (f1949t.length - 1);
                    } else if (binarySearch == -1) {
                        this.f1951a[i3] = 0.0d;
                    } else {
                        int i4 = -binarySearch;
                        int i5 = i4 - 2;
                        double[] dArr4 = f1949t;
                        this.f1951a[i3] = (i5 + ((length - dArr4[i5]) / (dArr4[i4 - 1] - dArr4[i5]))) / (dArr4.length - 1);
                    }
                    i3++;
                } else {
                    return;
                }
            }
        }
    }
}
