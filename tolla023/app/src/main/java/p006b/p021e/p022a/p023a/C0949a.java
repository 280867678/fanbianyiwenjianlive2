package p006b.p021e.p022a.p023a;

import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.e.a.a.a */
/* loaded from: classes.dex */
public class C0949a extends AbstractC0951b {

    /* renamed from: a */
    private final double[] f4929a;

    /* renamed from: b */
    C0950a[] f4930b;

    /* renamed from: b.e.a.a.a$a */
    /* loaded from: classes.dex */
    private static class C0950a {

        /* renamed from: a */
        private static double[] f4931a = new double[91];

        /* renamed from: b */
        double[] f4932b;

        /* renamed from: c */
        double f4933c;

        /* renamed from: d */
        double f4934d;

        /* renamed from: e */
        double f4935e;

        /* renamed from: f */
        double f4936f;

        /* renamed from: g */
        double f4937g;

        /* renamed from: h */
        double f4938h;

        /* renamed from: i */
        double f4939i;

        /* renamed from: j */
        double f4940j;

        /* renamed from: k */
        double f4941k;

        /* renamed from: l */
        double f4942l;

        /* renamed from: m */
        double f4943m;

        /* renamed from: n */
        double f4944n;

        /* renamed from: o */
        double f4945o;

        /* renamed from: p */
        double f4946p;

        /* renamed from: q */
        double f4947q;

        /* renamed from: r */
        boolean f4948r;

        /* renamed from: s */
        boolean f4949s;

        C0950a(int i, double d, double d2, double d3, double d4, double d5, double d6) {
            boolean z = false;
            this.f4949s = false;
            int i2 = 1;
            this.f4948r = i == 1 ? true : z;
            this.f4934d = d;
            this.f4935e = d2;
            this.f4940j = 1.0d / (d2 - d);
            if (3 == i) {
                this.f4949s = true;
            }
            double d7 = d5 - d3;
            double d8 = d6 - d4;
            if (!this.f4949s && Math.abs(d7) >= 0.001d && Math.abs(d8) >= 0.001d) {
                this.f4932b = new double[101];
                boolean z2 = this.f4948r;
                this.f4941k = d7 * (z2 ? -1 : 1);
                this.f4942l = d8 * (!z2 ? -1 : i2);
                this.f4943m = z2 ? d5 : d3;
                this.f4944n = z2 ? d4 : d6;
                m23558a(d3, d4, d5, d6);
                this.f4945o = this.f4933c * this.f4940j;
                return;
            }
            this.f4949s = true;
            this.f4936f = d3;
            this.f4937g = d5;
            this.f4938h = d4;
            this.f4939i = d6;
            double hypot = Math.hypot(d8, d7);
            this.f4933c = hypot;
            this.f4945o = hypot * this.f4940j;
            double d9 = this.f4935e;
            double d10 = this.f4934d;
            this.f4943m = d7 / (d9 - d10);
            this.f4944n = d8 / (d9 - d10);
        }

        /* renamed from: a */
        private void m23558a(double d, double d2, double d3, double d4) {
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
                if (i >= f4931a.length) {
                    break;
                }
                double d11 = d8;
                double radians = Math.toRadians((i * 90.0d) / (dArr.length - 1));
                double sin = Math.sin(radians) * d6;
                double cos = Math.cos(radians) * d7;
                if (i > 0) {
                    d5 = Math.hypot(sin - d9, cos - d10) + d11;
                    f4931a[i] = d5;
                } else {
                    d5 = d11;
                }
                i++;
                d10 = cos;
                d8 = d5;
                d9 = sin;
            }
            double d12 = d8;
            this.f4933c = d12;
            int i2 = 0;
            while (true) {
                double[] dArr3 = f4931a;
                if (i2 >= dArr3.length) {
                    break;
                }
                dArr3[i2] = dArr3[i2] / d12;
                i2++;
            }
            int i3 = 0;
            while (true) {
                if (i3 < this.f4932b.length) {
                    double length = i3 / (dArr2.length - 1);
                    int binarySearch = Arrays.binarySearch(f4931a, length);
                    if (binarySearch >= 0) {
                        this.f4932b[i3] = binarySearch / (f4931a.length - 1);
                    } else if (binarySearch == -1) {
                        this.f4932b[i3] = 0.0d;
                    } else {
                        int i4 = -binarySearch;
                        int i5 = i4 - 2;
                        double[] dArr4 = f4931a;
                        this.f4932b[i3] = (i5 + ((length - dArr4[i5]) / (dArr4[i4 - 1] - dArr4[i5]))) / (dArr4.length - 1);
                    }
                    i3++;
                } else {
                    return;
                }
            }
        }

        /* renamed from: b */
        double m23557b() {
            double d = this.f4941k * this.f4947q;
            double hypot = this.f4945o / Math.hypot(d, (-this.f4942l) * this.f4946p);
            if (this.f4948r) {
                d = -d;
            }
            return d * hypot;
        }

        /* renamed from: c */
        double m23556c() {
            double d = this.f4941k * this.f4947q;
            double d2 = (-this.f4942l) * this.f4946p;
            double hypot = this.f4945o / Math.hypot(d, d2);
            return this.f4948r ? (-d2) * hypot : d2 * hypot;
        }

        /* renamed from: d */
        public double m23555d(double d) {
            return this.f4943m;
        }

        /* renamed from: e */
        public double m23554e(double d) {
            return this.f4944n;
        }

        /* renamed from: f */
        public double m23553f(double d) {
            double d2 = (d - this.f4934d) * this.f4940j;
            double d3 = this.f4936f;
            return d3 + (d2 * (this.f4937g - d3));
        }

        /* renamed from: g */
        public double m23552g(double d) {
            double d2 = (d - this.f4934d) * this.f4940j;
            double d3 = this.f4938h;
            return d3 + (d2 * (this.f4939i - d3));
        }

        /* renamed from: h */
        double m23551h() {
            return this.f4943m + (this.f4941k * this.f4946p);
        }

        /* renamed from: i */
        double m23550i() {
            return this.f4944n + (this.f4942l * this.f4947q);
        }

        /* renamed from: j */
        double m23549j(double d) {
            if (d <= 0.0d) {
                return 0.0d;
            }
            if (d >= 1.0d) {
                return 1.0d;
            }
            double[] dArr = this.f4932b;
            double length = d * (dArr.length - 1);
            int i = (int) length;
            return dArr[i] + ((length - i) * (dArr[i + 1] - dArr[i]));
        }

        /* renamed from: k */
        void m23548k(double d) {
            double m23549j = m23549j((this.f4948r ? this.f4935e - d : d - this.f4934d) * this.f4940j) * 1.5707963267948966d;
            this.f4946p = Math.sin(m23549j);
            this.f4947q = Math.cos(m23549j);
        }
    }

    public C0949a(int[] iArr, double[] dArr, double[][] dArr2) {
        this.f4929a = dArr;
        this.f4930b = new C0950a[dArr.length - 1];
        int i = 0;
        int i2 = 1;
        int i3 = 1;
        while (true) {
            C0950a[] c0950aArr = this.f4930b;
            if (i < c0950aArr.length) {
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
                c0950aArr[i] = new C0950a(i3, dArr[i], dArr[i5], dArr2[i][0], dArr2[i][1], dArr2[i5][0], dArr2[i5][1]);
                i = i5;
            } else {
                return;
            }
        }
    }

    @Override // p006b.p021e.p022a.p023a.AbstractC0951b
    /* renamed from: c */
    public double mo23540c(double d, int i) {
        C0950a[] c0950aArr = this.f4930b;
        int i2 = 0;
        if (d < c0950aArr[0].f4934d) {
            d = c0950aArr[0].f4934d;
        } else if (d > c0950aArr[c0950aArr.length - 1].f4935e) {
            d = c0950aArr[c0950aArr.length - 1].f4935e;
        }
        while (true) {
            C0950a[] c0950aArr2 = this.f4930b;
            if (i2 < c0950aArr2.length) {
                if (d <= c0950aArr2[i2].f4935e) {
                    if (c0950aArr2[i2].f4949s) {
                        return i == 0 ? c0950aArr2[i2].m23553f(d) : c0950aArr2[i2].m23552g(d);
                    }
                    c0950aArr2[i2].m23548k(d);
                    C0950a[] c0950aArr3 = this.f4930b;
                    return i == 0 ? c0950aArr3[i2].m23551h() : c0950aArr3[i2].m23550i();
                }
                i2++;
            } else {
                return Double.NaN;
            }
        }
    }

    @Override // p006b.p021e.p022a.p023a.AbstractC0951b
    /* renamed from: d */
    public void mo23539d(double d, double[] dArr) {
        C0950a[] c0950aArr = this.f4930b;
        if (d < c0950aArr[0].f4934d) {
            d = c0950aArr[0].f4934d;
        }
        if (d > c0950aArr[c0950aArr.length - 1].f4935e) {
            d = c0950aArr[c0950aArr.length - 1].f4935e;
        }
        int i = 0;
        while (true) {
            C0950a[] c0950aArr2 = this.f4930b;
            if (i < c0950aArr2.length) {
                if (d <= c0950aArr2[i].f4935e) {
                    if (c0950aArr2[i].f4949s) {
                        dArr[0] = c0950aArr2[i].m23553f(d);
                        dArr[1] = this.f4930b[i].m23552g(d);
                        return;
                    }
                    c0950aArr2[i].m23548k(d);
                    dArr[0] = this.f4930b[i].m23551h();
                    dArr[1] = this.f4930b[i].m23550i();
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override // p006b.p021e.p022a.p023a.AbstractC0951b
    /* renamed from: e */
    public void mo23538e(double d, float[] fArr) {
        C0950a[] c0950aArr = this.f4930b;
        if (d < c0950aArr[0].f4934d) {
            d = c0950aArr[0].f4934d;
        } else if (d > c0950aArr[c0950aArr.length - 1].f4935e) {
            d = c0950aArr[c0950aArr.length - 1].f4935e;
        }
        int i = 0;
        while (true) {
            C0950a[] c0950aArr2 = this.f4930b;
            if (i < c0950aArr2.length) {
                if (d <= c0950aArr2[i].f4935e) {
                    if (c0950aArr2[i].f4949s) {
                        fArr[0] = (float) c0950aArr2[i].m23553f(d);
                        fArr[1] = (float) this.f4930b[i].m23552g(d);
                        return;
                    }
                    c0950aArr2[i].m23548k(d);
                    fArr[0] = (float) this.f4930b[i].m23551h();
                    fArr[1] = (float) this.f4930b[i].m23550i();
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override // p006b.p021e.p022a.p023a.AbstractC0951b
    /* renamed from: f */
    public double mo23537f(double d, int i) {
        C0950a[] c0950aArr = this.f4930b;
        int i2 = 0;
        if (d < c0950aArr[0].f4934d) {
            d = c0950aArr[0].f4934d;
        }
        if (d > c0950aArr[c0950aArr.length - 1].f4935e) {
            d = c0950aArr[c0950aArr.length - 1].f4935e;
        }
        while (true) {
            C0950a[] c0950aArr2 = this.f4930b;
            if (i2 < c0950aArr2.length) {
                if (d <= c0950aArr2[i2].f4935e) {
                    if (c0950aArr2[i2].f4949s) {
                        return i == 0 ? c0950aArr2[i2].m23555d(d) : c0950aArr2[i2].m23554e(d);
                    }
                    c0950aArr2[i2].m23548k(d);
                    C0950a[] c0950aArr3 = this.f4930b;
                    return i == 0 ? c0950aArr3[i2].m23557b() : c0950aArr3[i2].m23556c();
                }
                i2++;
            } else {
                return Double.NaN;
            }
        }
    }

    @Override // p006b.p021e.p022a.p023a.AbstractC0951b
    /* renamed from: g */
    public void mo23536g(double d, double[] dArr) {
        C0950a[] c0950aArr = this.f4930b;
        if (d < c0950aArr[0].f4934d) {
            d = c0950aArr[0].f4934d;
        } else if (d > c0950aArr[c0950aArr.length - 1].f4935e) {
            d = c0950aArr[c0950aArr.length - 1].f4935e;
        }
        int i = 0;
        while (true) {
            C0950a[] c0950aArr2 = this.f4930b;
            if (i < c0950aArr2.length) {
                if (d <= c0950aArr2[i].f4935e) {
                    if (c0950aArr2[i].f4949s) {
                        dArr[0] = c0950aArr2[i].m23555d(d);
                        dArr[1] = this.f4930b[i].m23554e(d);
                        return;
                    }
                    c0950aArr2[i].m23548k(d);
                    dArr[0] = this.f4930b[i].m23557b();
                    dArr[1] = this.f4930b[i].m23556c();
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override // p006b.p021e.p022a.p023a.AbstractC0951b
    /* renamed from: h */
    public double[] mo23535h() {
        return this.f4929a;
    }
}
