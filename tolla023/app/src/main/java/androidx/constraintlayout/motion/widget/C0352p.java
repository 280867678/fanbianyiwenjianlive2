package androidx.constraintlayout.motion.widget;

import android.view.View;
import androidx.constraintlayout.widget.C0402a;
import androidx.constraintlayout.widget.C0408c;
import java.util.Arrays;
import java.util.LinkedHashMap;
import p006b.p021e.p022a.p023a.C0953c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.constraintlayout.motion.widget.p */
/* loaded from: classes.dex */
public class C0352p implements Comparable<C0352p> {

    /* renamed from: a */
    static String[] f1709a = {"position", "x", "y", "width", "height", "pathRotate"};

    /* renamed from: b */
    C0953c f1710b;

    /* renamed from: c */
    int f1711c;

    /* renamed from: d */
    float f1712d;

    /* renamed from: e */
    float f1713e;

    /* renamed from: f */
    float f1714f;

    /* renamed from: g */
    float f1715g;

    /* renamed from: h */
    float f1716h;

    /* renamed from: i */
    float f1717i;

    /* renamed from: j */
    float f1718j;

    /* renamed from: k */
    float f1719k;

    /* renamed from: l */
    int f1720l;

    /* renamed from: m */
    LinkedHashMap<String, C0402a> f1721m;

    /* renamed from: n */
    int f1722n;

    /* renamed from: o */
    double[] f1723o;

    /* renamed from: p */
    double[] f1724p;

    public C0352p() {
        this.f1711c = 0;
        this.f1718j = Float.NaN;
        this.f1719k = Float.NaN;
        this.f1720l = AbstractC0318c.f1526a;
        this.f1721m = new LinkedHashMap<>();
        this.f1722n = 0;
        this.f1723o = new double[18];
        this.f1724p = new double[18];
    }

    public C0352p(int i, int i2, C0342i c0342i, C0352p c0352p, C0352p c0352p2) {
        this.f1711c = 0;
        this.f1718j = Float.NaN;
        this.f1719k = Float.NaN;
        this.f1720l = AbstractC0318c.f1526a;
        this.f1721m = new LinkedHashMap<>();
        this.f1722n = 0;
        this.f1723o = new double[18];
        this.f1724p = new double[18];
        int i3 = c0342i.f1608q;
        if (i3 == 1) {
            m26124l(c0342i, c0352p, c0352p2);
        } else if (i3 != 2) {
            m26125k(c0342i, c0352p, c0352p2);
        } else {
            m26123m(i, i2, c0342i, c0352p, c0352p2);
        }
    }

    /* renamed from: c */
    private boolean m26133c(float f, float f2) {
        return (Float.isNaN(f) || Float.isNaN(f2)) ? Float.isNaN(f) != Float.isNaN(f2) : Math.abs(f - f2) > 1.0E-6f;
    }

    /* renamed from: a */
    public void m26135a(C0408c.C0409a c0409a) {
        this.f1710b = C0953c.m23545c(c0409a.f2032c.f2102d);
        C0408c.C0411c c0411c = c0409a.f2032c;
        this.f1720l = c0411c.f2103e;
        this.f1718j = c0411c.f2106h;
        this.f1711c = c0411c.f2104f;
        this.f1719k = c0409a.f2031b.f2111e;
        for (String str : c0409a.f2035f.keySet()) {
            C0402a c0402a = c0409a.f2035f.get(str);
            if (c0402a.m25931c() != C0402a.EnumC0404b.STRING_TYPE) {
                this.f1721m.put(str, c0402a);
            }
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: b */
    public int compareTo(C0352p c0352p) {
        return Float.compare(this.f1713e, c0352p.f1713e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m26132d(C0352p c0352p, boolean[] zArr, String[] strArr, boolean z) {
        zArr[0] = zArr[0] | m26133c(this.f1713e, c0352p.f1713e);
        zArr[1] = zArr[1] | m26133c(this.f1714f, c0352p.f1714f) | z;
        zArr[2] = z | m26133c(this.f1715g, c0352p.f1715g) | zArr[2];
        zArr[3] = zArr[3] | m26133c(this.f1716h, c0352p.f1716h);
        zArr[4] = m26133c(this.f1717i, c0352p.f1717i) | zArr[4];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m26131e(double[] dArr, int[] iArr) {
        float[] fArr = {this.f1713e, this.f1714f, this.f1715g, this.f1716h, this.f1717i, this.f1718j};
        int i = 0;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            if (iArr[i2] < 6) {
                dArr[i] = fArr[iArr[i2]];
                i++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m26130f(int[] iArr, double[] dArr, float[] fArr, int i) {
        float f = this.f1714f;
        float f2 = this.f1715g;
        float f3 = this.f1716h;
        float f4 = this.f1717i;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f5 = (float) dArr[i2];
            int i3 = iArr[i2];
            if (i3 == 1) {
                f = f5;
            } else if (i3 == 2) {
                f2 = f5;
            } else if (i3 == 3) {
                f3 = f5;
            } else if (i3 == 4) {
                f4 = f5;
            }
        }
        fArr[i] = f + (f3 / 2.0f) + 0.0f;
        fArr[i + 1] = f2 + (f4 / 2.0f) + 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public int m26129g(String str, double[] dArr, int i) {
        C0402a c0402a = this.f1721m.get(str);
        if (c0402a.m25928f() == 1) {
            dArr[i] = c0402a.m25930d();
            return 1;
        }
        int m25928f = c0402a.m25928f();
        float[] fArr = new float[m25928f];
        c0402a.m25929e(fArr);
        int i2 = 0;
        while (i2 < m25928f) {
            dArr[i] = fArr[i2];
            i2++;
            i++;
        }
        return m25928f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int m26128h(String str) {
        return this.f1721m.get(str).m25928f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public void m26127i(int[] iArr, double[] dArr, float[] fArr, int i) {
        float f = this.f1714f;
        float f2 = this.f1715g;
        float f3 = this.f1716h;
        float f4 = this.f1717i;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f5 = (float) dArr[i2];
            int i3 = iArr[i2];
            if (i3 == 1) {
                f = f5;
            } else if (i3 == 2) {
                f2 = f5;
            } else if (i3 == 3) {
                f3 = f5;
            } else if (i3 == 4) {
                f4 = f5;
            }
        }
        float f6 = f3 + f;
        float f7 = f4 + f2;
        Float.isNaN(Float.NaN);
        Float.isNaN(Float.NaN);
        int i4 = i + 1;
        fArr[i] = f + 0.0f;
        int i5 = i4 + 1;
        fArr[i4] = f2 + 0.0f;
        int i6 = i5 + 1;
        fArr[i5] = f6 + 0.0f;
        int i7 = i6 + 1;
        fArr[i6] = f2 + 0.0f;
        int i8 = i7 + 1;
        fArr[i7] = f6 + 0.0f;
        int i9 = i8 + 1;
        fArr[i8] = f7 + 0.0f;
        fArr[i9] = f + 0.0f;
        fArr[i9 + 1] = f7 + 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public boolean m26126j(String str) {
        return this.f1721m.containsKey(str);
    }

    /* renamed from: k */
    void m26125k(C0342i c0342i, C0352p c0352p, C0352p c0352p2) {
        float f = c0342i.f1527b / 100.0f;
        this.f1712d = f;
        this.f1711c = c0342i.f1601j;
        float f2 = Float.isNaN(c0342i.f1602k) ? f : c0342i.f1602k;
        float f3 = Float.isNaN(c0342i.f1603l) ? f : c0342i.f1603l;
        float f4 = c0352p2.f1716h;
        float f5 = c0352p.f1716h;
        float f6 = c0352p2.f1717i;
        float f7 = c0352p.f1717i;
        this.f1713e = this.f1712d;
        float f8 = c0352p.f1714f;
        float f9 = c0352p.f1715g;
        float f10 = (c0352p2.f1714f + (f4 / 2.0f)) - ((f5 / 2.0f) + f8);
        float f11 = (c0352p2.f1715g + (f6 / 2.0f)) - (f9 + (f7 / 2.0f));
        float f12 = (f4 - f5) * f2;
        float f13 = f12 / 2.0f;
        this.f1714f = (int) ((f8 + (f10 * f)) - f13);
        float f14 = (f6 - f7) * f3;
        float f15 = f14 / 2.0f;
        this.f1715g = (int) ((f9 + (f11 * f)) - f15);
        this.f1716h = (int) (f5 + f12);
        this.f1717i = (int) (f7 + f14);
        float f16 = Float.isNaN(c0342i.f1604m) ? f : c0342i.f1604m;
        float f17 = 0.0f;
        float f18 = Float.isNaN(c0342i.f1607p) ? 0.0f : c0342i.f1607p;
        if (!Float.isNaN(c0342i.f1605n)) {
            f = c0342i.f1605n;
        }
        if (!Float.isNaN(c0342i.f1606o)) {
            f17 = c0342i.f1606o;
        }
        this.f1722n = 2;
        this.f1714f = (int) (((c0352p.f1714f + (f16 * f10)) + (f17 * f11)) - f13);
        this.f1715g = (int) (((c0352p.f1715g + (f10 * f18)) + (f11 * f)) - f15);
        this.f1710b = C0953c.m23545c(c0342i.f1599h);
        this.f1720l = c0342i.f1600i;
    }

    /* renamed from: l */
    void m26124l(C0342i c0342i, C0352p c0352p, C0352p c0352p2) {
        float f;
        float f2;
        float f3 = c0342i.f1527b / 100.0f;
        this.f1712d = f3;
        this.f1711c = c0342i.f1601j;
        float f4 = Float.isNaN(c0342i.f1602k) ? f3 : c0342i.f1602k;
        float f5 = Float.isNaN(c0342i.f1603l) ? f3 : c0342i.f1603l;
        float f6 = c0352p2.f1716h - c0352p.f1716h;
        float f7 = c0352p2.f1717i - c0352p.f1717i;
        this.f1713e = this.f1712d;
        if (!Float.isNaN(c0342i.f1604m)) {
            f3 = c0342i.f1604m;
        }
        float f8 = c0352p.f1714f;
        float f9 = c0352p.f1716h;
        float f10 = c0352p.f1715g;
        float f11 = c0352p.f1717i;
        float f12 = (c0352p2.f1714f + (c0352p2.f1716h / 2.0f)) - ((f9 / 2.0f) + f8);
        float f13 = (c0352p2.f1715g + (c0352p2.f1717i / 2.0f)) - ((f11 / 2.0f) + f10);
        float f14 = f12 * f3;
        float f15 = (f6 * f4) / 2.0f;
        this.f1714f = (int) ((f8 + f14) - f15);
        float f16 = f3 * f13;
        float f17 = (f7 * f5) / 2.0f;
        this.f1715g = (int) ((f10 + f16) - f17);
        this.f1716h = (int) (f9 + f);
        this.f1717i = (int) (f11 + f2);
        float f18 = Float.isNaN(c0342i.f1605n) ? 0.0f : c0342i.f1605n;
        this.f1722n = 1;
        float f19 = (int) ((c0352p.f1714f + f14) - f15);
        this.f1714f = f19;
        float f20 = (int) ((c0352p.f1715g + f16) - f17);
        this.f1715g = f20;
        this.f1714f = f19 + ((-f13) * f18);
        this.f1715g = f20 + (f12 * f18);
        this.f1710b = C0953c.m23545c(c0342i.f1599h);
        this.f1720l = c0342i.f1600i;
    }

    /* renamed from: m */
    void m26123m(int i, int i2, C0342i c0342i, C0352p c0352p, C0352p c0352p2) {
        float f = c0342i.f1527b / 100.0f;
        this.f1712d = f;
        this.f1711c = c0342i.f1601j;
        float f2 = Float.isNaN(c0342i.f1602k) ? f : c0342i.f1602k;
        float f3 = Float.isNaN(c0342i.f1603l) ? f : c0342i.f1603l;
        float f4 = c0352p2.f1716h;
        float f5 = c0352p.f1716h;
        float f6 = c0352p2.f1717i;
        float f7 = c0352p.f1717i;
        this.f1713e = this.f1712d;
        float f8 = c0352p.f1714f;
        float f9 = c0352p.f1715g;
        float f10 = c0352p2.f1714f + (f4 / 2.0f);
        float f11 = c0352p2.f1715g + (f6 / 2.0f);
        float f12 = (f4 - f5) * f2;
        this.f1714f = (int) ((f8 + ((f10 - ((f5 / 2.0f) + f8)) * f)) - (f12 / 2.0f));
        float f13 = (f6 - f7) * f3;
        this.f1715g = (int) ((f9 + ((f11 - (f9 + (f7 / 2.0f))) * f)) - (f13 / 2.0f));
        this.f1716h = (int) (f5 + f12);
        this.f1717i = (int) (f7 + f13);
        this.f1722n = 3;
        if (!Float.isNaN(c0342i.f1604m)) {
            this.f1714f = (int) (c0342i.f1604m * ((int) (i - this.f1716h)));
        }
        if (!Float.isNaN(c0342i.f1605n)) {
            this.f1715g = (int) (c0342i.f1605n * ((int) (i2 - this.f1717i)));
        }
        this.f1710b = C0953c.m23545c(c0342i.f1599h);
        this.f1720l = c0342i.f1600i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public void m26122n(float f, float f2, float f3, float f4) {
        this.f1714f = f;
        this.f1715g = f2;
        this.f1716h = f3;
        this.f1717i = f4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public void m26121o(float f, float f2, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i = 0; i < iArr.length; i++) {
            float f7 = (float) dArr[i];
            double d = dArr2[i];
            int i2 = iArr[i];
            if (i2 == 1) {
                f3 = f7;
            } else if (i2 == 2) {
                f5 = f7;
            } else if (i2 == 3) {
                f4 = f7;
            } else if (i2 == 4) {
                f6 = f7;
            }
        }
        float f8 = f3 - ((0.0f * f4) / 2.0f);
        float f9 = f5 - ((0.0f * f6) / 2.0f);
        fArr[0] = (f8 * (1.0f - f)) + (((f4 * 1.0f) + f8) * f) + 0.0f;
        fArr[1] = (f9 * (1.0f - f2)) + (((f6 * 1.0f) + f9) * f2) + 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00bb, code lost:
        if (java.lang.Float.isNaN(Float.NaN) == false) goto L50;
     */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m26120p(View view, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3) {
        float degrees;
        float f;
        float f2 = this.f1714f;
        float f3 = this.f1715g;
        float f4 = this.f1716h;
        float f5 = this.f1717i;
        if (iArr.length != 0 && this.f1723o.length <= iArr[iArr.length - 1]) {
            int i = iArr[iArr.length - 1] + 1;
            this.f1723o = new double[i];
            this.f1724p = new double[i];
        }
        Arrays.fill(this.f1723o, Double.NaN);
        for (int i2 = 0; i2 < iArr.length; i2++) {
            this.f1723o[iArr[i2]] = dArr[i2];
            this.f1724p[iArr[i2]] = dArr2[i2];
        }
        int i3 = 0;
        float f6 = Float.NaN;
        float f7 = 0.0f;
        float f8 = 0.0f;
        float f9 = 0.0f;
        float f10 = 0.0f;
        while (true) {
            double[] dArr4 = this.f1723o;
            if (i3 >= dArr4.length) {
                break;
            }
            double d = 0.0d;
            if (!Double.isNaN(dArr4[i3]) || !(dArr3 == null || dArr3[i3] == 0.0d)) {
                if (dArr3 != null) {
                    d = dArr3[i3];
                }
                if (!Double.isNaN(this.f1723o[i3])) {
                    d = this.f1723o[i3] + d;
                }
                f = f2;
                float f11 = (float) d;
                float f12 = (float) this.f1724p[i3];
                if (i3 == 1) {
                    f7 = f12;
                    f2 = f11;
                } else if (i3 == 2) {
                    f3 = f11;
                    f9 = f12;
                } else if (i3 == 3) {
                    f4 = f11;
                    f8 = f12;
                } else if (i3 == 4) {
                    f5 = f11;
                    f10 = f12;
                } else if (i3 == 5) {
                    f2 = f;
                    f6 = f11;
                }
                i3++;
            } else {
                f = f2;
            }
            f2 = f;
            i3++;
        }
        float f13 = f2;
        if (Float.isNaN(f6)) {
            degrees = Float.NaN;
        } else {
            float f14 = Float.NaN;
            if (Float.isNaN(Float.NaN)) {
                f14 = 0.0f;
            }
            degrees = (float) (f14 + f6 + Math.toDegrees(Math.atan2(f9 + (f10 / 2.0f), f7 + (f8 / 2.0f))));
        }
        view.setRotation(degrees);
        float f15 = f13 + 0.5f;
        int i4 = (int) f15;
        float f16 = f3 + 0.5f;
        int i5 = (int) f16;
        int i6 = (int) (f15 + f4);
        int i7 = (int) (f16 + f5);
        int i8 = i6 - i4;
        int i9 = i7 - i5;
        if ((i8 == view.getMeasuredWidth() && i9 == view.getMeasuredHeight()) ? false : true) {
            view.measure(View.MeasureSpec.makeMeasureSpec(i8, 1073741824), View.MeasureSpec.makeMeasureSpec(i9, 1073741824));
        }
        view.layout(i4, i5, i6, i7);
    }
}
