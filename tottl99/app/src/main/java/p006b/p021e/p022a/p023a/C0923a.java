package p006b.p021e.p022a.p023a;

import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.e.a.a.a */
/* loaded from: classes.dex */
public class C0923a extends AbstractC0925b {

    /* renamed from: a */
    private final double[] f4938a;

    /* renamed from: b */
    C0924a[] f4939b;

    /* renamed from: b.e.a.a.a$a */
    /* loaded from: classes.dex */
    private static class C0924a {

        /* renamed from: a */
        private static double[] f4940a = new double[91];

        /* renamed from: b */
        double[] f4941b;

        /* renamed from: c */
        double f4942c;

        /* renamed from: d */
        double f4943d;

        /* renamed from: e */
        double f4944e;

        /* renamed from: f */
        double f4945f;

        /* renamed from: g */
        double f4946g;

        /* renamed from: h */
        double f4947h;

        /* renamed from: i */
        double f4948i;

        /* renamed from: j */
        double f4949j;

        /* renamed from: k */
        double f4950k;

        /* renamed from: l */
        double f4951l;

        /* renamed from: m */
        double f4952m;

        /* renamed from: n */
        double f4953n;

        /* renamed from: o */
        double f4954o;

        /* renamed from: p */
        double f4955p;

        /* renamed from: q */
        double f4956q;

        /* renamed from: r */
        boolean f4957r;

        /* renamed from: s */
        boolean f4958s;

        C0924a(int i, double d, double d2, double d3, double d4, double d5, double d6) {
            boolean z = false;
            this.f4958s = false;
            int i2 = 1;
            this.f4957r = i == 1 ? true : z;
            this.f4943d = d;
            this.f4944e = d2;
            this.f4949j = 1.0d / (d2 - d);
            if (3 == i) {
                this.f4958s = true;
            }
            double d7 = d5 - d3;
            double d8 = d6 - d4;
            if (!this.f4958s && Math.abs(d7) >= 0.001d && Math.abs(d8) >= 0.001d) {
                this.f4941b = new double[101];
                boolean z2 = this.f4957r;
                this.f4950k = d7 * (z2 ? -1 : 1);
                this.f4951l = d8 * (!z2 ? -1 : i2);
                this.f4952m = z2 ? d5 : d3;
                this.f4953n = z2 ? d4 : d6;
                m5167a(d3, d4, d5, d6);
                this.f4954o = this.f4942c * this.f4949j;
                return;
            }
            this.f4958s = true;
            this.f4945f = d3;
            this.f4946g = d5;
            this.f4947h = d4;
            this.f4948i = d6;
            double hypot = Math.hypot(d8, d7);
            this.f4942c = hypot;
            this.f4954o = hypot * this.f4949j;
            double d9 = this.f4944e;
            double d10 = this.f4943d;
            this.f4952m = d7 / (d9 - d10);
            this.f4953n = d8 / (d9 - d10);
        }

        /* renamed from: a */
        private void m5167a(double d, double d2, double d3, double d4) {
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
                if (i >= f4940a.length) {
                    break;
                }
                double d11 = d8;
                double radians = Math.toRadians((i * 90.0d) / (dArr.length - 1));
                double sin = Math.sin(radians) * d6;
                double cos = Math.cos(radians) * d7;
                if (i > 0) {
                    d5 = Math.hypot(sin - d9, cos - d10) + d11;
                    f4940a[i] = d5;
                } else {
                    d5 = d11;
                }
                i++;
                d10 = cos;
                d8 = d5;
                d9 = sin;
            }
            double d12 = d8;
            this.f4942c = d12;
            int i2 = 0;
            while (true) {
                double[] dArr3 = f4940a;
                if (i2 >= dArr3.length) {
                    break;
                }
                dArr3[i2] = dArr3[i2] / d12;
                i2++;
            }
            int i3 = 0;
            while (true) {
                if (i3 < this.f4941b.length) {
                    double length = i3 / (dArr2.length - 1);
                    int binarySearch = Arrays.binarySearch(f4940a, length);
                    if (binarySearch >= 0) {
                        this.f4941b[i3] = binarySearch / (f4940a.length - 1);
                    } else if (binarySearch == -1) {
                        this.f4941b[i3] = 0.0d;
                    } else {
                        int i4 = -binarySearch;
                        int i5 = i4 - 2;
                        double[] dArr4 = f4940a;
                        this.f4941b[i3] = (i5 + ((length - dArr4[i5]) / (dArr4[i4 - 1] - dArr4[i5]))) / (dArr4.length - 1);
                    }
                    i3++;
                } else {
                    return;
                }
            }
        }

        /* renamed from: b */
        double mo5418b() {
            double d = this.f4950k * this.f4956q;
            double hypot = this.f4954o / Math.hypot(d, (-this.f4951l) * this.f4955p);
            if (this.f4957r) {
                d = -d;
            }
            return d * hypot;
        }

        /* renamed from: c */
        double mo5419c() {
            double d = this.f4950k * this.f4956q;
            double d2 = (-this.f4951l) * this.f4955p;
            double hypot = this.f4954o / Math.hypot(d, d2);
            return this.f4957r ? (-d2) * hypot : d2 * hypot;
        }

        /* renamed from: d */
        public double mo5420d(double d) {
            return this.f4952m;
        }

        /* renamed from: e */
        public double mo5421e(double d) {
            return this.f4953n;
        }

        /* renamed from: f */
        public double mo5422f(double d) {
            double d2 = (d - this.f4943d) * this.f4949j;
            double d3 = this.f4945f;
            return d3 + (d2 * (this.f4946g - d3));
        }

        /* renamed from: g */
        public double mo5423g(double d) {
            double d2 = (d - this.f4943d) * this.f4949j;
            double d3 = this.f4947h;
            return d3 + (d2 * (this.f4948i - d3));
        }

        /* renamed from: h */
        double mo5424h() {
            return this.f4952m + (this.f4950k * this.f4955p);
        }

        /* renamed from: i */
        double mo5425i() {
            return this.f4953n + (this.f4951l * this.f4956q);
        }

        /* renamed from: j */
        double mo5426j(double d) {
            if (d <= 0.0d) {
                return 0.0d;
            }
            if (d >= 1.0d) {
                return 1.0d;
            }
            double[] dArr = this.f4941b;
            double length = d * (dArr.length - 1);
            int i = (int) length;
            return dArr[i] + ((length - i) * (dArr[i + 1] - dArr[i]));
        }

        /* renamed from: k */
        void mo5427k(double d) {
            double mo5426j = mo5426j((this.f4957r ? this.f4944e - d : d - this.f4943d) * this.f4949j) * 1.5707963267948966d;
            this.f4955p = Math.sin(mo5426j);
            this.f4956q = Math.cos(mo5426j);
        }
    }

    public C0923a(int[] iArr, double[] dArr, double[][] dArr2) {
        this.f4938a = dArr;
        this.f4939b = new C0924a[dArr.length - 1];
        int i = 0;
        int i2 = 1;
        int i3 = 1;
        while (true) {
            C0924a[] c0924aArr = this.f4939b;
            if (i < c0924aArr.length) {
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
                c0924aArr[i] = new C0924a(i3, dArr[i], dArr[i5], dArr2[i][0], dArr2[i][1], dArr2[i5][0], dArr2[i5][1]);
                i = i5;
            } else {
                return;
            }
        }
    }

    @Override // p006b.p021e.p022a.p023a.AbstractC0925b
    /* renamed from: c */
    public double mo5412c(double d, int i) {
        C0924a[] c0924aArr = this.f4939b;
        int i2 = 0;
        if (d < c0924aArr[0].f4943d) {
            d = c0924aArr[0].f4943d;
        } else if (d > c0924aArr[c0924aArr.length - 1].f4944e) {
            d = c0924aArr[c0924aArr.length - 1].f4944e;
        }
        while (true) {
            C0924a[] c0924aArr2 = this.f4939b;
            if (i2 < c0924aArr2.length) {
                if (d <= c0924aArr2[i2].f4944e) {
                    if (c0924aArr2[i2].f4958s) {
                        return i == 0 ? c0924aArr2[i2].mo5422f(d) : c0924aArr2[i2].mo5423g(d);
                    }
                    c0924aArr2[i2].mo5427k(d);
                    C0924a[] c0924aArr3 = this.f4939b;
                    return i == 0 ? c0924aArr3[i2].mo5424h() : c0924aArr3[i2].mo5425i();
                }
                i2++;
            } else {
                return Double.NaN;
            }
        }
    }

    @Override // p006b.p021e.p022a.p023a.AbstractC0925b
    /* renamed from: d */
    public void mo5413d(double d, double[] dArr) {
        C0924a[] c0924aArr = this.f4939b;
        if (d < c0924aArr[0].f4943d) {
            d = c0924aArr[0].f4943d;
        }
        if (d > c0924aArr[c0924aArr.length - 1].f4944e) {
            d = c0924aArr[c0924aArr.length - 1].f4944e;
        }
        int i = 0;
        while (true) {
            C0924a[] c0924aArr2 = this.f4939b;
            if (i < c0924aArr2.length) {
                if (d <= c0924aArr2[i].f4944e) {
                    if (c0924aArr2[i].f4958s) {
                        dArr[0] = c0924aArr2[i].mo5422f(d);
                        dArr[1] = this.f4939b[i].mo5423g(d);
                        return;
                    }
                    c0924aArr2[i].mo5427k(d);
                    dArr[0] = this.f4939b[i].mo5424h();
                    dArr[1] = this.f4939b[i].mo5425i();
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override // p006b.p021e.p022a.p023a.AbstractC0925b
    /* renamed from: e */
    public void mo5414e(double d, float[] fArr) {
        C0924a[] c0924aArr = this.f4939b;
        if (d < c0924aArr[0].f4943d) {
            d = c0924aArr[0].f4943d;
        } else if (d > c0924aArr[c0924aArr.length - 1].f4944e) {
            d = c0924aArr[c0924aArr.length - 1].f4944e;
        }
        int i = 0;
        while (true) {
            C0924a[] c0924aArr2 = this.f4939b;
            if (i < c0924aArr2.length) {
                if (d <= c0924aArr2[i].f4944e) {
                    if (c0924aArr2[i].f4958s) {
                        fArr[0] = (float) c0924aArr2[i].mo5422f(d);
                        fArr[1] = (float) this.f4939b[i].mo5423g(d);
                        return;
                    }
                    c0924aArr2[i].mo5427k(d);
                    fArr[0] = (float) this.f4939b[i].mo5424h();
                    fArr[1] = (float) this.f4939b[i].mo5425i();
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override // p006b.p021e.p022a.p023a.AbstractC0925b
    /* renamed from: f */
    public double mo5415f(double d, int i) {
        C0924a[] c0924aArr = this.f4939b;
        int i2 = 0;
        if (d < c0924aArr[0].f4943d) {
            d = c0924aArr[0].f4943d;
        }
        if (d > c0924aArr[c0924aArr.length - 1].f4944e) {
            d = c0924aArr[c0924aArr.length - 1].f4944e;
        }
        while (true) {
            C0924a[] c0924aArr2 = this.f4939b;
            if (i2 < c0924aArr2.length) {
                if (d <= c0924aArr2[i2].f4944e) {
                    if (c0924aArr2[i2].f4958s) {
                        return i == 0 ? c0924aArr2[i2].mo5420d(d) : c0924aArr2[i2].mo5421e(d);
                    }
                    c0924aArr2[i2].mo5427k(d);
                    C0924a[] c0924aArr3 = this.f4939b;
                    return i == 0 ? c0924aArr3[i2].mo5418b() : c0924aArr3[i2].mo5419c();
                }
                i2++;
            } else {
                return Double.NaN;
            }
        }
    }

    @Override // p006b.p021e.p022a.p023a.AbstractC0925b
    /* renamed from: g */
    public void mo5416g(double d, double[] dArr) {
        C0924a[] c0924aArr = this.f4939b;
        if (d < c0924aArr[0].f4943d) {
            d = c0924aArr[0].f4943d;
        } else if (d > c0924aArr[c0924aArr.length - 1].f4944e) {
            d = c0924aArr[c0924aArr.length - 1].f4944e;
        }
        int i = 0;
        while (true) {
            C0924a[] c0924aArr2 = this.f4939b;
            if (i < c0924aArr2.length) {
                if (d <= c0924aArr2[i].f4944e) {
                    if (c0924aArr2[i].f4958s) {
                        dArr[0] = c0924aArr2[i].mo5420d(d);
                        dArr[1] = this.f4939b[i].mo5421e(d);
                        return;
                    }
                    c0924aArr2[i].mo5427k(d);
                    dArr[0] = this.f4939b[i].mo5418b();
                    dArr[1] = this.f4939b[i].mo5419c();
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override // p006b.p021e.p022a.p023a.AbstractC0925b
    /* renamed from: h */
    public double[] mo5417h() {
        return this.f4938a;
    }
}
