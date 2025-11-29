package b.c.a.a;

import java.util.Arrays;

/* compiled from: ArcCurveFit.java */
/* loaded from: classes.dex */
class a extends b {
    public static final int f = 1;
    public static final int g = 2;
    public static final int h = 3;
    public static final int i = 0;
    private static final int j = 1;
    private static final int k = 2;
    private static final int l = 3;

    /* renamed from: d  reason: collision with root package name */
    private final double[] f2451d;
    C0079a[] e;

    /* compiled from: ArcCurveFit.java */
    /* renamed from: b.c.a.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0079a {
        private static final String s = "Arc";
        private static double[] t = new double[91];
        private static final double u = 0.001d;

        /* renamed from: a  reason: collision with root package name */
        double[] f2452a;

        /* renamed from: b  reason: collision with root package name */
        double f2453b;

        /* renamed from: c  reason: collision with root package name */
        double f2454c;

        /* renamed from: d  reason: collision with root package name */
        double f2455d;
        double e;
        double f;
        double g;
        double h;
        double i;
        double j;
        double k;
        double l;
        double m;
        double n;
        double o;
        double p;
        boolean q;
        boolean r;

        C0079a(int i, double d2, double d3, double d4, double d5, double d6, double d7) {
            boolean z = false;
            this.r = false;
            this.q = i == 1 ? true : z;
            this.f2454c = d2;
            this.f2455d = d3;
            this.i = 1.0d / (this.f2455d - this.f2454c);
            if (3 == i) {
                this.r = true;
            }
            double d8 = d6 - d4;
            double d9 = d7 - d5;
            if (this.r || Math.abs(d8) < u || Math.abs(d9) < u) {
                this.r = true;
                this.e = d4;
                this.f = d6;
                this.g = d5;
                this.h = d7;
                this.f2453b = Math.hypot(d9, d8);
                this.n = this.f2453b * this.i;
                double d10 = this.f2455d;
                double d11 = this.f2454c;
                this.l = d8 / (d10 - d11);
                this.m = d9 / (d10 - d11);
                return;
            }
            this.f2452a = new double[101];
            this.j = d8 * (this.q ? -1 : 1);
            this.k = d9 * (this.q ? 1 : -1);
            this.l = this.q ? d6 : d4;
            this.m = this.q ? d5 : d7;
            a(d4, d5, d6, d7);
            this.n = this.f2453b * this.i;
        }

        double a() {
            double d2 = this.j * this.p;
            double hypot = this.n / Math.hypot(d2, (-this.k) * this.o);
            if (this.q) {
                d2 = -d2;
            }
            return d2 * hypot;
        }

        double b() {
            double d2 = this.j * this.p;
            double d3 = (-this.k) * this.o;
            double hypot = this.n / Math.hypot(d2, d3);
            return this.q ? (-d3) * hypot : d3 * hypot;
        }

        double c() {
            return this.l + (this.j * this.o);
        }

        double d() {
            return this.m + (this.k * this.p);
        }

        double e(double d2) {
            if (d2 <= 0.0d) {
                return 0.0d;
            }
            if (d2 >= 1.0d) {
                return 1.0d;
            }
            double[] dArr = this.f2452a;
            double length = d2 * (dArr.length - 1);
            int i = (int) length;
            return dArr[i] + ((length - i) * (dArr[i + 1] - dArr[i]));
        }

        void f(double d2) {
            double e = e((this.q ? this.f2455d - d2 : d2 - this.f2454c) * this.i) * 1.5707963267948966d;
            this.o = Math.sin(e);
            this.p = Math.cos(e);
        }

        public double c(double d2) {
            double d3 = (d2 - this.f2454c) * this.i;
            double d4 = this.e;
            return d4 + (d3 * (this.f - d4));
        }

        public double d(double d2) {
            double d3 = (d2 - this.f2454c) * this.i;
            double d4 = this.g;
            return d4 + (d3 * (this.h - d4));
        }

        public double a(double d2) {
            return this.l;
        }

        public double b(double d2) {
            return this.m;
        }

        private void a(double d2, double d3, double d4, double d5) {
            double[] dArr;
            double[] dArr2;
            double d6 = d4 - d2;
            double d7 = d3 - d5;
            int i = 0;
            double d8 = 0.0d;
            double d9 = 0.0d;
            double d10 = 0.0d;
            while (true) {
                if (i >= t.length) {
                    break;
                }
                double radians = Math.toRadians((i * 90.0d) / (dArr.length - 1));
                double sin = Math.sin(radians) * d6;
                double cos = Math.cos(radians) * d7;
                if (i > 0) {
                    d8 += Math.hypot(sin - d9, cos - d10);
                    t[i] = d8;
                } else {
                    d8 = d8;
                }
                i++;
                d10 = cos;
                d9 = sin;
            }
            this.f2453b = d8;
            int i2 = 0;
            while (true) {
                double[] dArr3 = t;
                if (i2 >= dArr3.length) {
                    break;
                }
                dArr3[i2] = dArr3[i2] / d8;
                i2++;
            }
            int i3 = 0;
            while (true) {
                if (i3 < this.f2452a.length) {
                    double length = i3 / (dArr2.length - 1);
                    int binarySearch = Arrays.binarySearch(t, length);
                    if (binarySearch >= 0) {
                        this.f2452a[i3] = binarySearch / (t.length - 1);
                    } else if (binarySearch == -1) {
                        this.f2452a[i3] = 0.0d;
                    } else {
                        int i4 = -binarySearch;
                        int i5 = i4 - 2;
                        double[] dArr4 = t;
                        this.f2452a[i3] = (i5 + ((length - dArr4[i5]) / (dArr4[i4 - 1] - dArr4[i5]))) / (dArr4.length - 1);
                    }
                    i3++;
                } else {
                    return;
                }
            }
        }
    }

    public a(int[] iArr, double[] dArr, double[][] dArr2) {
        this.f2451d = dArr;
        this.e = new C0079a[dArr.length - 1];
        int i2 = 0;
        int i3 = 1;
        int i4 = 1;
        while (i2 < this.e.length) {
            int i5 = iArr[i2];
            i4 = 2;
            if (i5 == 0) {
                i4 = 3;
            } else if (i5 == 1) {
                i3 = 1;
                i4 = 1;
            } else if (i5 == 2) {
                i3 = 2;
            } else if (i5 == 3) {
                i4 = i3 != 1 ? 1 : i4;
                i3 = i4;
            }
            int i6 = i2 + 1;
            this.e[i2] = new C0079a(i4, dArr[i2], dArr[i6], dArr2[i2][0], dArr2[i2][1], dArr2[i6][0], dArr2[i6][1]);
            i2 = i6;
            i4 = i4;
        }
    }

    @Override // b.c.a.a.b
    public void a(double d2, double[] dArr) {
        C0079a[] aVarArr = this.e;
        if (d2 < aVarArr[0].f2454c) {
            d2 = aVarArr[0].f2454c;
        }
        C0079a[] aVarArr2 = this.e;
        if (d2 > aVarArr2[aVarArr2.length - 1].f2455d) {
            d2 = aVarArr2[aVarArr2.length - 1].f2455d;
        }
        int i2 = 0;
        while (true) {
            C0079a[] aVarArr3 = this.e;
            if (i2 >= aVarArr3.length) {
                return;
            }
            if (d2 > aVarArr3[i2].f2455d) {
                i2++;
            } else if (aVarArr3[i2].r) {
                dArr[0] = aVarArr3[i2].c(d2);
                dArr[1] = this.e[i2].d(d2);
                return;
            } else {
                aVarArr3[i2].f(d2);
                dArr[0] = this.e[i2].c();
                dArr[1] = this.e[i2].d();
                return;
            }
        }
    }

    @Override // b.c.a.a.b
    public void b(double d2, double[] dArr) {
        C0079a[] aVarArr = this.e;
        if (d2 < aVarArr[0].f2454c) {
            d2 = aVarArr[0].f2454c;
        } else if (d2 > aVarArr[aVarArr.length - 1].f2455d) {
            d2 = aVarArr[aVarArr.length - 1].f2455d;
        }
        int i2 = 0;
        while (true) {
            C0079a[] aVarArr2 = this.e;
            if (i2 >= aVarArr2.length) {
                return;
            }
            if (d2 > aVarArr2[i2].f2455d) {
                i2++;
            } else if (aVarArr2[i2].r) {
                dArr[0] = aVarArr2[i2].a(d2);
                dArr[1] = this.e[i2].b(d2);
                return;
            } else {
                aVarArr2[i2].f(d2);
                dArr[0] = this.e[i2].a();
                dArr[1] = this.e[i2].b();
                return;
            }
        }
    }

    @Override // b.c.a.a.b
    public void a(double d2, float[] fArr) {
        C0079a[] aVarArr = this.e;
        if (d2 < aVarArr[0].f2454c) {
            d2 = aVarArr[0].f2454c;
        } else if (d2 > aVarArr[aVarArr.length - 1].f2455d) {
            d2 = aVarArr[aVarArr.length - 1].f2455d;
        }
        int i2 = 0;
        while (true) {
            C0079a[] aVarArr2 = this.e;
            if (i2 >= aVarArr2.length) {
                return;
            }
            if (d2 > aVarArr2[i2].f2455d) {
                i2++;
            } else if (aVarArr2[i2].r) {
                fArr[0] = (float) aVarArr2[i2].c(d2);
                fArr[1] = (float) this.e[i2].d(d2);
                return;
            } else {
                aVarArr2[i2].f(d2);
                fArr[0] = (float) this.e[i2].c();
                fArr[1] = (float) this.e[i2].d();
                return;
            }
        }
    }

    @Override // b.c.a.a.b
    public double b(double d2, int i2) {
        C0079a[] aVarArr = this.e;
        int i3 = 0;
        if (d2 < aVarArr[0].f2454c) {
            d2 = aVarArr[0].f2454c;
        }
        C0079a[] aVarArr2 = this.e;
        if (d2 > aVarArr2[aVarArr2.length - 1].f2455d) {
            d2 = aVarArr2[aVarArr2.length - 1].f2455d;
        }
        while (true) {
            C0079a[] aVarArr3 = this.e;
            if (i3 >= aVarArr3.length) {
                return Double.NaN;
            }
            if (d2 > aVarArr3[i3].f2455d) {
                i3++;
            } else if (!aVarArr3[i3].r) {
                aVarArr3[i3].f(d2);
                if (i2 == 0) {
                    return this.e[i3].a();
                }
                return this.e[i3].b();
            } else if (i2 == 0) {
                return aVarArr3[i3].a(d2);
            } else {
                return aVarArr3[i3].b(d2);
            }
        }
    }

    @Override // b.c.a.a.b
    public double a(double d2, int i2) {
        C0079a[] aVarArr = this.e;
        int i3 = 0;
        if (d2 < aVarArr[0].f2454c) {
            d2 = aVarArr[0].f2454c;
        } else if (d2 > aVarArr[aVarArr.length - 1].f2455d) {
            d2 = aVarArr[aVarArr.length - 1].f2455d;
        }
        while (true) {
            C0079a[] aVarArr2 = this.e;
            if (i3 >= aVarArr2.length) {
                return Double.NaN;
            }
            if (d2 > aVarArr2[i3].f2455d) {
                i3++;
            } else if (!aVarArr2[i3].r) {
                aVarArr2[i3].f(d2);
                if (i2 == 0) {
                    return this.e[i3].c();
                }
                return this.e[i3].d();
            } else if (i2 == 0) {
                return aVarArr2[i3].c(d2);
            } else {
                return aVarArr2[i3].d(d2);
            }
        }
    }

    @Override // b.c.a.a.b
    public double[] a() {
        return this.f2451d;
    }
}
