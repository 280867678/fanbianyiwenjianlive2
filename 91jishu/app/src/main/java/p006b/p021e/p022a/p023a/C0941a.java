package p006b.p021e.p022a.p023a;

import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.e.a.a.a */
/* loaded from: classes.dex */
public class C0941a extends AbstractC0943b {

    /* renamed from: a */
    private final double[] f4944a;

    /* renamed from: b */
    C0942a[] f4945b;

    /* renamed from: b.e.a.a.a$a */
    /* loaded from: classes.dex */
    private static class C0942a {

        /* renamed from: a */
        private static double[] f4946a = new double[91];

        /* renamed from: b */
        double[] f4947b;

        /* renamed from: c */
        double f4948c;

        /* renamed from: d */
        double f4949d;

        /* renamed from: e */
        double f4950e;

        /* renamed from: f */
        double f4951f;

        /* renamed from: g */
        double f4952g;

        /* renamed from: h */
        double f4953h;

        /* renamed from: i */
        double f4954i;

        /* renamed from: j */
        double f4955j;

        /* renamed from: k */
        double f4956k;

        /* renamed from: l */
        double f4957l;

        /* renamed from: m */
        double f4958m;

        /* renamed from: n */
        double f4959n;

        /* renamed from: o */
        double f4960o;

        /* renamed from: p */
        double f4961p;

        /* renamed from: q */
        double f4962q;

        /* renamed from: r */
        boolean f4963r;

        /* renamed from: s */
        boolean f4964s;

        C0942a(int i, double d, double d2, double d3, double d4, double d5, double d6) {
            boolean z = false;
            this.f4964s = false;
            int i2 = 1;
            this.f4963r = i == 1 ? true : z;
            this.f4949d = d;
            this.f4950e = d2;
            this.f4955j = 1.0d / (d2 - d);
            if (3 == i) {
                this.f4964s = true;
            }
            double d7 = d5 - d3;
            double d8 = d6 - d4;
            if (!this.f4964s && Math.abs(d7) >= 0.001d && Math.abs(d8) >= 0.001d) {
                this.f4947b = new double[101];
                boolean z2 = this.f4963r;
                this.f4956k = d7 * (z2 ? -1 : 1);
                this.f4957l = d8 * (!z2 ? -1 : i2);
                this.f4958m = z2 ? d5 : d3;
                this.f4959n = z2 ? d4 : d6;
                m22513a(d3, d4, d5, d6);
                this.f4960o = this.f4948c * this.f4955j;
                return;
            }
            this.f4964s = true;
            this.f4951f = d3;
            this.f4952g = d5;
            this.f4953h = d4;
            this.f4954i = d6;
            double hypot = Math.hypot(d8, d7);
            this.f4948c = hypot;
            this.f4960o = hypot * this.f4955j;
            double d9 = this.f4950e;
            double d10 = this.f4949d;
            this.f4958m = d7 / (d9 - d10);
            this.f4959n = d8 / (d9 - d10);
        }

        /* renamed from: a */
        private void m22513a(double d, double d2, double d3, double d4) {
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
                if (i >= f4946a.length) {
                    break;
                }
                double d11 = d8;
                double radians = Math.toRadians((i * 90.0d) / (dArr.length - 1));
                double sin = Math.sin(radians) * d6;
                double cos = Math.cos(radians) * d7;
                if (i > 0) {
                    d5 = Math.hypot(sin - d9, cos - d10) + d11;
                    f4946a[i] = d5;
                } else {
                    d5 = d11;
                }
                i++;
                d10 = cos;
                d8 = d5;
                d9 = sin;
            }
            double d12 = d8;
            this.f4948c = d12;
            int i2 = 0;
            while (true) {
                double[] dArr3 = f4946a;
                if (i2 >= dArr3.length) {
                    break;
                }
                dArr3[i2] = dArr3[i2] / d12;
                i2++;
            }
            int i3 = 0;
            while (true) {
                if (i3 < this.f4947b.length) {
                    double length = i3 / (dArr2.length - 1);
                    int binarySearch = Arrays.binarySearch(f4946a, length);
                    if (binarySearch >= 0) {
                        this.f4947b[i3] = binarySearch / (f4946a.length - 1);
                    } else if (binarySearch == -1) {
                        this.f4947b[i3] = 0.0d;
                    } else {
                        int i4 = -binarySearch;
                        int i5 = i4 - 2;
                        double[] dArr4 = f4946a;
                        this.f4947b[i3] = (i5 + ((length - dArr4[i5]) / (dArr4[i4 - 1] - dArr4[i5]))) / (dArr4.length - 1);
                    }
                    i3++;
                } else {
                    return;
                }
            }
        }

        /* renamed from: b */
        double m22512b() {
            double d = this.f4956k * this.f4962q;
            double hypot = this.f4960o / Math.hypot(d, (-this.f4957l) * this.f4961p);
            if (this.f4963r) {
                d = -d;
            }
            return d * hypot;
        }

        /* renamed from: c */
        double m22511c() {
            double d = this.f4956k * this.f4962q;
            double d2 = (-this.f4957l) * this.f4961p;
            double hypot = this.f4960o / Math.hypot(d, d2);
            return this.f4963r ? (-d2) * hypot : d2 * hypot;
        }

        /* renamed from: d */
        public double m22510d(double d) {
            return this.f4958m;
        }

        /* renamed from: e */
        public double m22509e(double d) {
            return this.f4959n;
        }

        /* renamed from: f */
        public double m22508f(double d) {
            double d2 = (d - this.f4949d) * this.f4955j;
            double d3 = this.f4951f;
            return d3 + (d2 * (this.f4952g - d3));
        }

        /* renamed from: g */
        public double m22507g(double d) {
            double d2 = (d - this.f4949d) * this.f4955j;
            double d3 = this.f4953h;
            return d3 + (d2 * (this.f4954i - d3));
        }

        /* renamed from: h */
        double m22506h() {
            return this.f4958m + (this.f4956k * this.f4961p);
        }

        /* renamed from: i */
        double m22505i() {
            return this.f4959n + (this.f4957l * this.f4962q);
        }

        /* renamed from: j */
        double m22504j(double d) {
            if (d <= 0.0d) {
                return 0.0d;
            }
            if (d >= 1.0d) {
                return 1.0d;
            }
            double[] dArr = this.f4947b;
            double length = d * (dArr.length - 1);
            int i = (int) length;
            return dArr[i] + ((length - i) * (dArr[i + 1] - dArr[i]));
        }

        /* renamed from: k */
        void m22503k(double d) {
            double m22504j = m22504j((this.f4963r ? this.f4950e - d : d - this.f4949d) * this.f4955j) * 1.5707963267948966d;
            this.f4961p = Math.sin(m22504j);
            this.f4962q = Math.cos(m22504j);
        }
    }

    public C0941a(int[] iArr, double[] dArr, double[][] dArr2) {
        this.f4944a = dArr;
        this.f4945b = new C0942a[dArr.length - 1];
        int i = 0;
        int i2 = 1;
        int i3 = 1;
        while (true) {
            C0942a[] c0942aArr = this.f4945b;
            if (i < c0942aArr.length) {
                int i4 = iArr[i];
                if (i4 == 0) {
                    i3 = 3;
                } else if (i4 == 1) {
                    i2 = 1;
                    i3 = 1;
                } else if (i4 == 2) {
                    i2 = 2;
                    i3 = 2;
                } else if (i4 == 3) {
                    i2 = i2 == 1 ? 2 : 1;
                    i3 = i2;
                }
                int i5 = i + 1;
                c0942aArr[i] = new C0942a(i3, dArr[i], dArr[i5], dArr2[i][0], dArr2[i][1], dArr2[i5][0], dArr2[i5][1]);
                i = i5;
            } else {
                return;
            }
        }
    }

    @Override // p006b.p021e.p022a.p023a.AbstractC0943b
    /* renamed from: c */
    public double mo22495c(double d, int i) {
        C0942a[] c0942aArr = this.f4945b;
        int i2 = 0;
        if (d < c0942aArr[0].f4949d) {
            d = c0942aArr[0].f4949d;
        } else if (d > c0942aArr[c0942aArr.length - 1].f4950e) {
            d = c0942aArr[c0942aArr.length - 1].f4950e;
        }
        while (true) {
            C0942a[] c0942aArr2 = this.f4945b;
            if (i2 < c0942aArr2.length) {
                if (d <= c0942aArr2[i2].f4950e) {
                    if (c0942aArr2[i2].f4964s) {
                        return i == 0 ? c0942aArr2[i2].m22508f(d) : c0942aArr2[i2].m22507g(d);
                    }
                    c0942aArr2[i2].m22503k(d);
                    C0942a[] c0942aArr3 = this.f4945b;
                    return i == 0 ? c0942aArr3[i2].m22506h() : c0942aArr3[i2].m22505i();
                }
                i2++;
            } else {
                return Double.NaN;
            }
        }
    }

    @Override // p006b.p021e.p022a.p023a.AbstractC0943b
    /* renamed from: d */
    public void mo22494d(double d, double[] dArr) {
        C0942a[] c0942aArr = this.f4945b;
        if (d < c0942aArr[0].f4949d) {
            d = c0942aArr[0].f4949d;
        }
        if (d > c0942aArr[c0942aArr.length - 1].f4950e) {
            d = c0942aArr[c0942aArr.length - 1].f4950e;
        }
        int i = 0;
        while (true) {
            C0942a[] c0942aArr2 = this.f4945b;
            if (i < c0942aArr2.length) {
                if (d <= c0942aArr2[i].f4950e) {
                    if (c0942aArr2[i].f4964s) {
                        dArr[0] = c0942aArr2[i].m22508f(d);
                        dArr[1] = this.f4945b[i].m22507g(d);
                        return;
                    }
                    c0942aArr2[i].m22503k(d);
                    dArr[0] = this.f4945b[i].m22506h();
                    dArr[1] = this.f4945b[i].m22505i();
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override // p006b.p021e.p022a.p023a.AbstractC0943b
    /* renamed from: e */
    public void mo22493e(double d, float[] fArr) {
        C0942a[] c0942aArr = this.f4945b;
        if (d < c0942aArr[0].f4949d) {
            d = c0942aArr[0].f4949d;
        } else if (d > c0942aArr[c0942aArr.length - 1].f4950e) {
            d = c0942aArr[c0942aArr.length - 1].f4950e;
        }
        int i = 0;
        while (true) {
            C0942a[] c0942aArr2 = this.f4945b;
            if (i < c0942aArr2.length) {
                if (d <= c0942aArr2[i].f4950e) {
                    if (c0942aArr2[i].f4964s) {
                        fArr[0] = (float) c0942aArr2[i].m22508f(d);
                        fArr[1] = (float) this.f4945b[i].m22507g(d);
                        return;
                    }
                    c0942aArr2[i].m22503k(d);
                    fArr[0] = (float) this.f4945b[i].m22506h();
                    fArr[1] = (float) this.f4945b[i].m22505i();
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override // p006b.p021e.p022a.p023a.AbstractC0943b
    /* renamed from: f */
    public double mo22492f(double d, int i) {
        C0942a[] c0942aArr = this.f4945b;
        int i2 = 0;
        if (d < c0942aArr[0].f4949d) {
            d = c0942aArr[0].f4949d;
        }
        if (d > c0942aArr[c0942aArr.length - 1].f4950e) {
            d = c0942aArr[c0942aArr.length - 1].f4950e;
        }
        while (true) {
            C0942a[] c0942aArr2 = this.f4945b;
            if (i2 < c0942aArr2.length) {
                if (d <= c0942aArr2[i2].f4950e) {
                    if (c0942aArr2[i2].f4964s) {
                        return i == 0 ? c0942aArr2[i2].m22510d(d) : c0942aArr2[i2].m22509e(d);
                    }
                    c0942aArr2[i2].m22503k(d);
                    C0942a[] c0942aArr3 = this.f4945b;
                    return i == 0 ? c0942aArr3[i2].m22512b() : c0942aArr3[i2].m22511c();
                }
                i2++;
            } else {
                return Double.NaN;
            }
        }
    }

    @Override // p006b.p021e.p022a.p023a.AbstractC0943b
    /* renamed from: g */
    public void mo22491g(double d, double[] dArr) {
        C0942a[] c0942aArr = this.f4945b;
        if (d < c0942aArr[0].f4949d) {
            d = c0942aArr[0].f4949d;
        } else if (d > c0942aArr[c0942aArr.length - 1].f4950e) {
            d = c0942aArr[c0942aArr.length - 1].f4950e;
        }
        int i = 0;
        while (true) {
            C0942a[] c0942aArr2 = this.f4945b;
            if (i < c0942aArr2.length) {
                if (d <= c0942aArr2[i].f4950e) {
                    if (c0942aArr2[i].f4964s) {
                        dArr[0] = c0942aArr2[i].m22510d(d);
                        dArr[1] = this.f4945b[i].m22509e(d);
                        return;
                    }
                    c0942aArr2[i].m22503k(d);
                    dArr[0] = this.f4945b[i].m22512b();
                    dArr[1] = this.f4945b[i].m22511c();
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override // p006b.p021e.p022a.p023a.AbstractC0943b
    /* renamed from: h */
    public double[] mo22490h() {
        return this.f4944a;
    }
}
