package androidx.constraintlayout.motion.widget;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.AbstractC0313g;
import androidx.constraintlayout.motion.widget.AbstractC0346r;
import androidx.constraintlayout.motion.widget.AbstractC0363s;
import androidx.constraintlayout.widget.C0391a;
import androidx.constraintlayout.widget.C0397c;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import p006b.p021e.p022a.p023a.AbstractC0925b;
import p006b.p021e.p022a.p023a.C0927c;
import p006b.p021e.p022a.p023a.C0933h;
import p006b.p021e.p024b.p025k.C0956e;

/* renamed from: androidx.constraintlayout.motion.widget.n */
/* loaded from: classes.dex */
public class C0339n {

    /* renamed from: A */
    private C0336l[] f1681A;

    /* renamed from: a */
    View f1683a;

    /* renamed from: b */
    int f1684b;

    /* renamed from: c */
    String f1685c;

    /* renamed from: i */
    private AbstractC0925b[] f1691i;

    /* renamed from: j */
    private AbstractC0925b f1692j;

    /* renamed from: n */
    private int[] f1696n;

    /* renamed from: o */
    private double[] f1697o;

    /* renamed from: p */
    private double[] f1698p;

    /* renamed from: q */
    private String[] f1699q;

    /* renamed from: r */
    private int[] f1700r;

    /* renamed from: x */
    private HashMap<String, AbstractC0363s> f1706x;

    /* renamed from: y */
    private HashMap<String, AbstractC0346r> f1707y;

    /* renamed from: z */
    private HashMap<String, AbstractC0313g> f1708z;

    /* renamed from: d */
    private int f1686d = -1;

    /* renamed from: e */
    private C0341p f1687e = new C0341p();

    /* renamed from: f */
    private C0341p f1688f = new C0341p();

    /* renamed from: g */
    private C0338m f1689g = new C0338m();

    /* renamed from: h */
    private C0338m f1690h = new C0338m();

    /* renamed from: k */
    float f1693k = Float.NaN;

    /* renamed from: l */
    float f1694l = 0.0f;

    /* renamed from: m */
    float f1695m = 1.0f;

    /* renamed from: s */
    private int f1701s = 4;

    /* renamed from: t */
    private float[] f1702t = new float[4];

    /* renamed from: u */
    private ArrayList<C0341p> f1703u = new ArrayList<>();

    /* renamed from: v */
    private float[] f1704v = new float[1];

    /* renamed from: w */
    private ArrayList<AbstractC0307c> f1705w = new ArrayList<>();

    /* renamed from: B */
    private int f1682B = AbstractC0307c.f1526a;

    public C0339n(View view) {
        mo2218u(view);
    }

    /* renamed from: f */
    private float m1920f(float f, float[] fArr) {
        float f2 = 0.0f;
        float f3 = 1.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f4 = this.f1695m;
            if (f4 != 1.0d) {
                float f5 = this.f1694l;
                if (f < f5) {
                    f = 0.0f;
                }
                if (f > f5 && f < 1.0d) {
                    f = (f - f5) * f4;
                }
            }
        }
        C0927c c0927c = this.f1687e.f1710b;
        float f6 = Float.NaN;
        Iterator<C0341p> it = this.f1703u.iterator();
        while (it.hasNext()) {
            C0341p next = it.next();
            C0927c c0927c2 = next.f1710b;
            if (c0927c2 != null) {
                float f7 = next.f1712d;
                if (f7 < f) {
                    c0927c = c0927c2;
                    f2 = f7;
                } else if (Float.isNaN(f6)) {
                    f6 = next.f1712d;
                }
            }
        }
        if (c0927c != null) {
            if (!Float.isNaN(f6)) {
                f3 = f6;
            }
            float f8 = f3 - f2;
            double d = (f - f2) / f8;
            f = (((float) c0927c.mo5428a(d)) * f8) + f2;
            if (fArr != null) {
                fArr[0] = (float) c0927c.mo5429b(d);
            }
        }
        return f;
    }

    /* renamed from: m */
    private float m1921m() {
        float f;
        float[] fArr = new float[2];
        float f2 = 1.0f / 99;
        double d = 0.0d;
        double d2 = 0.0d;
        int i = 0;
        float f3 = 0.0f;
        while (i < 100) {
            float f4 = i * f2;
            double d3 = f4;
            C0927c c0927c = this.f1687e.f1710b;
            float f5 = Float.NaN;
            Iterator<C0341p> it = this.f1703u.iterator();
            float f6 = 0.0f;
            while (it.hasNext()) {
                C0341p next = it.next();
                C0927c c0927c2 = next.f1710b;
                float f7 = f2;
                if (c0927c2 != null) {
                    float f8 = next.f1712d;
                    if (f8 < f4) {
                        f6 = f8;
                        c0927c = c0927c2;
                    } else if (Float.isNaN(f5)) {
                        f5 = next.f1712d;
                    }
                }
                f2 = f7;
            }
            float f9 = f2;
            if (c0927c != null) {
                if (Float.isNaN(f5)) {
                    f5 = 1.0f;
                }
                d3 = (((float) c0927c.mo5428a((f4 - f6) / f)) * (f5 - f6)) + f6;
            }
            this.f1691i[0].mo5413d(d3, this.f1697o);
            this.f1687e.mo2225f(this.f1696n, this.f1697o, fArr, 0);
            if (i > 0) {
                f3 = (float) (f3 + Math.hypot(d2 - fArr[1], d - fArr[0]));
            }
            d = fArr[0];
            d2 = fArr[1];
            i++;
            f2 = f9;
        }
        return f3;
    }

    /* renamed from: n */
    private void m1922n(C0341p c0341p) {
        int binarySearch = Collections.binarySearch(this.f1703u, c0341p);
        if (binarySearch == 0) {
            Log.e("MotionController", " KeyPath positon \"" + c0341p.f1713e + "\" outside of range");
        }
        this.f1703u.add((-binarySearch) - 1, c0341p);
    }

    /* renamed from: p */
    private void m1923p(C0341p c0341p) {
        c0341p.mo2233n((int) this.f1683a.getX(), (int) this.f1683a.getY(), this.f1683a.getWidth(), this.f1683a.getHeight());
    }

    /* renamed from: a */
    public void mo2201a(AbstractC0307c abstractC0307c) {
        this.f1705w.add(abstractC0307c);
    }

    /* renamed from: b */
    public void mo2202b(ArrayList<AbstractC0307c> arrayList) {
        this.f1705w.addAll(arrayList);
    }

    /* renamed from: c */
    public int mo2203c(float[] fArr, int[] iArr) {
        if (fArr != null) {
            double[] mo5417h = this.f1691i[0].mo5417h();
            if (iArr != null) {
                Iterator<C0341p> it = this.f1703u.iterator();
                int i = 0;
                while (it.hasNext()) {
                    iArr[i] = it.next().f1722n;
                    i++;
                }
            }
            int i2 = 0;
            for (double d : mo5417h) {
                this.f1691i[0].mo5413d(d, this.f1697o);
                this.f1687e.mo2225f(this.f1696n, this.f1697o, fArr, i2);
                i2 += 2;
            }
            return i2 / 2;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e5  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo2204d(float[] fArr, int i) {
        AbstractC0346r abstractC0346r;
        C0927c c0927c;
        Iterator<C0341p> it;
        AbstractC0925b abstractC0925b;
        float f;
        int i2 = i;
        float f2 = 1.0f;
        float f3 = 1.0f / (i2 - 1);
        HashMap<String, AbstractC0346r> hashMap = this.f1707y;
        AbstractC0313g abstractC0313g = null;
        AbstractC0346r abstractC0346r2 = hashMap == null ? null : hashMap.get("translationX");
        HashMap<String, AbstractC0346r> hashMap2 = this.f1707y;
        AbstractC0346r abstractC0346r3 = hashMap2 == null ? null : hashMap2.get("translationY");
        HashMap<String, AbstractC0313g> hashMap3 = this.f1708z;
        AbstractC0313g abstractC0313g2 = hashMap3 == null ? null : hashMap3.get("translationX");
        HashMap<String, AbstractC0313g> hashMap4 = this.f1708z;
        if (hashMap4 != null) {
            abstractC0313g = hashMap4.get("translationY");
        }
        int i3 = 0;
        while (i3 < i2) {
            float f4 = i3 * f3;
            float f5 = this.f1695m;
            if (f5 != f2) {
                float f6 = this.f1694l;
                if (f4 < f6) {
                    f4 = 0.0f;
                }
                if (f4 > f6) {
                    abstractC0346r = abstractC0346r2;
                    if (f4 < 1.0d) {
                        f4 = (f4 - f6) * f5;
                    }
                    double d = f4;
                    c0927c = this.f1687e.f1710b;
                    float f7 = Float.NaN;
                    it = this.f1703u.iterator();
                    float f8 = 0.0f;
                    while (it.hasNext()) {
                        C0341p next = it.next();
                        C0927c c0927c2 = next.f1710b;
                        if (c0927c2 != null) {
                            float f9 = next.f1712d;
                            if (f9 < f4) {
                                f8 = f9;
                                c0927c = c0927c2;
                            } else if (Float.isNaN(f7)) {
                                f7 = next.f1712d;
                            }
                        }
                    }
                    if (c0927c != null) {
                        if (Float.isNaN(f7)) {
                            f7 = 1.0f;
                        }
                        d = (((float) c0927c.mo5428a((f4 - f8) / f)) * (f7 - f8)) + f8;
                    }
                    this.f1691i[0].mo5413d(d, this.f1697o);
                    abstractC0925b = this.f1692j;
                    if (abstractC0925b != null) {
                        double[] dArr = this.f1697o;
                        if (dArr.length > 0) {
                            abstractC0925b.mo5413d(d, dArr);
                        }
                    }
                    int i4 = i3 * 2;
                    this.f1687e.mo2225f(this.f1696n, this.f1697o, fArr, i4);
                    if (abstractC0313g2 == null) {
                        fArr[i4] = fArr[i4] + abstractC0313g2.mo2173a(f4);
                    } else if (abstractC0346r != null) {
                        abstractC0346r2 = abstractC0346r;
                        fArr[i4] = fArr[i4] + abstractC0346r2.mo2282a(f4);
                        if (abstractC0313g != null) {
                            int i5 = i4 + 1;
                            fArr[i5] = fArr[i5] + abstractC0313g.mo2173a(f4);
                        } else if (abstractC0346r3 != null) {
                            int i6 = i4 + 1;
                            fArr[i6] = fArr[i6] + abstractC0346r3.mo2282a(f4);
                        }
                        i3++;
                        i2 = i;
                        f2 = 1.0f;
                    }
                    abstractC0346r2 = abstractC0346r;
                    if (abstractC0313g != null) {
                    }
                    i3++;
                    i2 = i;
                    f2 = 1.0f;
                }
            }
            abstractC0346r = abstractC0346r2;
            double d2 = f4;
            c0927c = this.f1687e.f1710b;
            float f72 = Float.NaN;
            it = this.f1703u.iterator();
            float f82 = 0.0f;
            while (it.hasNext()) {
            }
            if (c0927c != null) {
            }
            this.f1691i[0].mo5413d(d2, this.f1697o);
            abstractC0925b = this.f1692j;
            if (abstractC0925b != null) {
            }
            int i42 = i3 * 2;
            this.f1687e.mo2225f(this.f1696n, this.f1697o, fArr, i42);
            if (abstractC0313g2 == null) {
            }
            abstractC0346r2 = abstractC0346r;
            if (abstractC0313g != null) {
            }
            i3++;
            i2 = i;
            f2 = 1.0f;
        }
    }

    /* renamed from: e */
    public void mo2205e(float f, float[] fArr, int i) {
        this.f1691i[0].mo5413d(m1920f(f, null), this.f1697o);
        this.f1687e.mo2228i(this.f1696n, this.f1697o, fArr, i);
    }

    /* renamed from: g */
    public void mo2206g(float f, float f2, float f3, float[] fArr) {
        double[] dArr;
        float m1920f = m1920f(f, this.f1704v);
        AbstractC0925b[] abstractC0925bArr = this.f1691i;
        int i = 0;
        if (abstractC0925bArr == null) {
            C0341p c0341p = this.f1688f;
            float f4 = c0341p.f1714f;
            C0341p c0341p2 = this.f1687e;
            float f5 = f4 - c0341p2.f1714f;
            float f6 = c0341p.f1715g - c0341p2.f1715g;
            float f7 = (c0341p.f1716h - c0341p2.f1716h) + f5;
            float f8 = (c0341p.f1717i - c0341p2.f1717i) + f6;
            fArr[0] = (f5 * (1.0f - f2)) + (f7 * f2);
            fArr[1] = (f6 * (1.0f - f3)) + (f8 * f3);
            return;
        }
        double d = m1920f;
        abstractC0925bArr[0].mo5416g(d, this.f1698p);
        this.f1691i[0].mo5413d(d, this.f1697o);
        float f9 = this.f1704v[0];
        while (true) {
            dArr = this.f1698p;
            if (i >= dArr.length) {
                break;
            }
            dArr[i] = dArr[i] * f9;
            i++;
        }
        AbstractC0925b abstractC0925b = this.f1692j;
        if (abstractC0925b == null) {
            this.f1687e.mo2234o(f2, f3, fArr, this.f1696n, dArr, this.f1697o);
            return;
        }
        double[] dArr2 = this.f1697o;
        if (dArr2.length <= 0) {
            return;
        }
        abstractC0925b.mo5413d(d, dArr2);
        this.f1692j.mo5416g(d, this.f1698p);
        this.f1687e.mo2234o(f2, f3, fArr, this.f1696n, this.f1698p, this.f1697o);
    }

    /* renamed from: h */
    public int mo2207h() {
        int i = this.f1687e.f1711c;
        Iterator<C0341p> it = this.f1703u.iterator();
        while (it.hasNext()) {
            i = Math.max(i, it.next().f1711c);
        }
        return Math.max(i, this.f1688f.f1711c);
    }

    /* renamed from: i */
    public float mo2208i() {
        return this.f1688f.f1714f;
    }

    /* renamed from: j */
    public float mo2209j() {
        return this.f1688f.f1715g;
    }

    /* renamed from: k */
    public C0341p mo2210k(int i) {
        return this.f1703u.get(i);
    }

    /* renamed from: l */
    public void mo2211l(float f, int i, int i2, float f2, float f3, float[] fArr) {
        float m1920f = m1920f(f, this.f1704v);
        HashMap<String, AbstractC0346r> hashMap = this.f1707y;
        AbstractC0313g abstractC0313g = null;
        AbstractC0346r abstractC0346r = hashMap == null ? null : hashMap.get("translationX");
        HashMap<String, AbstractC0346r> hashMap2 = this.f1707y;
        AbstractC0346r abstractC0346r2 = hashMap2 == null ? null : hashMap2.get("translationY");
        HashMap<String, AbstractC0346r> hashMap3 = this.f1707y;
        AbstractC0346r abstractC0346r3 = hashMap3 == null ? null : hashMap3.get("rotation");
        HashMap<String, AbstractC0346r> hashMap4 = this.f1707y;
        AbstractC0346r abstractC0346r4 = hashMap4 == null ? null : hashMap4.get("scaleX");
        HashMap<String, AbstractC0346r> hashMap5 = this.f1707y;
        AbstractC0346r abstractC0346r5 = hashMap5 == null ? null : hashMap5.get("scaleY");
        HashMap<String, AbstractC0313g> hashMap6 = this.f1708z;
        AbstractC0313g abstractC0313g2 = hashMap6 == null ? null : hashMap6.get("translationX");
        HashMap<String, AbstractC0313g> hashMap7 = this.f1708z;
        AbstractC0313g abstractC0313g3 = hashMap7 == null ? null : hashMap7.get("translationY");
        HashMap<String, AbstractC0313g> hashMap8 = this.f1708z;
        AbstractC0313g abstractC0313g4 = hashMap8 == null ? null : hashMap8.get("rotation");
        HashMap<String, AbstractC0313g> hashMap9 = this.f1708z;
        AbstractC0313g abstractC0313g5 = hashMap9 == null ? null : hashMap9.get("scaleX");
        HashMap<String, AbstractC0313g> hashMap10 = this.f1708z;
        if (hashMap10 != null) {
            abstractC0313g = hashMap10.get("scaleY");
        }
        C0933h c0933h = new C0933h();
        c0933h.mo5443b();
        c0933h.mo5445d(abstractC0346r3, m1920f);
        c0933h.mo5449h(abstractC0346r, abstractC0346r2, m1920f);
        c0933h.mo5447f(abstractC0346r4, abstractC0346r5, m1920f);
        c0933h.mo5444c(abstractC0313g4, m1920f);
        c0933h.mo5448g(abstractC0313g2, abstractC0313g3, m1920f);
        c0933h.mo5446e(abstractC0313g5, abstractC0313g, m1920f);
        AbstractC0925b abstractC0925b = this.f1692j;
        if (abstractC0925b != null) {
            double[] dArr = this.f1697o;
            if (dArr.length > 0) {
                double d = m1920f;
                abstractC0925b.mo5413d(d, dArr);
                this.f1692j.mo5416g(d, this.f1698p);
                this.f1687e.mo2234o(f2, f3, fArr, this.f1696n, this.f1698p, this.f1697o);
            }
            c0933h.mo5442a(f2, f3, i, i2, fArr);
            return;
        }
        int i3 = 0;
        if (this.f1691i == null) {
            C0341p c0341p = this.f1688f;
            float f4 = c0341p.f1714f;
            C0341p c0341p2 = this.f1687e;
            float f5 = f4 - c0341p2.f1714f;
            float f6 = c0341p.f1715g - c0341p2.f1715g;
            AbstractC0313g abstractC0313g6 = abstractC0313g5;
            float f7 = (c0341p.f1717i - c0341p2.f1717i) + f6;
            fArr[0] = (f5 * (1.0f - f2)) + (((c0341p.f1716h - c0341p2.f1716h) + f5) * f2);
            fArr[1] = (f6 * (1.0f - f3)) + (f7 * f3);
            c0933h.mo5443b();
            c0933h.mo5445d(abstractC0346r3, m1920f);
            c0933h.mo5449h(abstractC0346r, abstractC0346r2, m1920f);
            c0933h.mo5447f(abstractC0346r4, abstractC0346r5, m1920f);
            c0933h.mo5444c(abstractC0313g4, m1920f);
            c0933h.mo5448g(abstractC0313g2, abstractC0313g3, m1920f);
            c0933h.mo5446e(abstractC0313g6, abstractC0313g, m1920f);
            c0933h.mo5442a(f2, f3, i, i2, fArr);
            return;
        }
        double m1920f2 = m1920f(m1920f, this.f1704v);
        this.f1691i[0].mo5416g(m1920f2, this.f1698p);
        this.f1691i[0].mo5413d(m1920f2, this.f1697o);
        float f8 = this.f1704v[0];
        while (true) {
            double[] dArr2 = this.f1698p;
            if (i3 >= dArr2.length) {
                this.f1687e.mo2234o(f2, f3, fArr, this.f1696n, dArr2, this.f1697o);
                c0933h.mo5442a(f2, f3, i, i2, fArr);
                return;
            }
            dArr2[i3] = dArr2[i3] * f8;
            i3++;
        }
    }

    /* renamed from: o */
    public boolean mo2212o(View view, float f, long j, C0310e c0310e) {
        AbstractC0363s.C0367d c0367d;
        boolean z;
        double d;
        float m1920f = m1920f(f, null);
        HashMap<String, AbstractC0346r> hashMap = this.f1707y;
        if (hashMap != null) {
            for (AbstractC0346r abstractC0346r : hashMap.values()) {
                abstractC0346r.mo2285f(view, m1920f);
            }
        }
        HashMap<String, AbstractC0363s> hashMap2 = this.f1706x;
        if (hashMap2 != null) {
            c0367d = null;
            boolean z2 = false;
            for (AbstractC0363s abstractC0363s : hashMap2.values()) {
                if (abstractC0363s instanceof AbstractC0363s.C0367d) {
                    c0367d = (AbstractC0363s.C0367d) abstractC0363s;
                } else {
                    z2 |= abstractC0363s.mo2294f(view, m1920f, j, c0310e);
                }
            }
            z = z2;
        } else {
            c0367d = null;
            z = false;
        }
        AbstractC0925b[] abstractC0925bArr = this.f1691i;
        if (abstractC0925bArr != null) {
            double d2 = m1920f;
            abstractC0925bArr[0].mo5413d(d2, this.f1697o);
            this.f1691i[0].mo5416g(d2, this.f1698p);
            AbstractC0925b abstractC0925b = this.f1692j;
            if (abstractC0925b != null) {
                double[] dArr = this.f1697o;
                if (dArr.length > 0) {
                    abstractC0925b.mo5413d(d2, dArr);
                    this.f1692j.mo5416g(d2, this.f1698p);
                }
            }
            this.f1687e.mo2235p(view, this.f1696n, this.f1697o, this.f1698p, null);
            HashMap<String, AbstractC0346r> hashMap3 = this.f1707y;
            if (hashMap3 != null) {
                for (AbstractC0346r abstractC0346r2 : hashMap3.values()) {
                    if (abstractC0346r2 instanceof AbstractC0346r.C0350d) {
                        double[] dArr2 = this.f1698p;
                        ((AbstractC0346r.C0350d) abstractC0346r2).mo2290i(view, m1920f, dArr2[0], dArr2[1]);
                    }
                }
            }
            if (c0367d != null) {
                double[] dArr3 = this.f1698p;
                d = d2;
                z = c0367d.mo2300j(view, c0310e, m1920f, j, dArr3[0], dArr3[1]) | z;
            } else {
                d = d2;
            }
            int i = 1;
            while (true) {
                AbstractC0925b[] abstractC0925bArr2 = this.f1691i;
                if (i >= abstractC0925bArr2.length) {
                    break;
                }
                abstractC0925bArr2[i].mo5414e(d, this.f1702t);
                this.f1687e.f1721m.get(this.f1699q[i - 1]).mo2444i(view, this.f1702t);
                i++;
            }
            C0338m c0338m = this.f1689g;
            if (c0338m.f1657c == 0) {
                if (m1920f > 0.0f) {
                    if (m1920f >= 1.0f) {
                        c0338m = this.f1690h;
                    } else if (this.f1690h.f1658d != c0338m.f1658d) {
                        view.setVisibility(0);
                    }
                }
                view.setVisibility(c0338m.f1658d);
            }
            if (this.f1681A != null) {
                int i2 = 0;
                while (true) {
                    C0336l[] c0336lArr = this.f1681A;
                    if (i2 >= c0336lArr.length) {
                        break;
                    }
                    c0336lArr[i2].mo2191r(m1920f, view);
                    i2++;
                }
            }
        } else {
            C0341p c0341p = this.f1687e;
            float f2 = c0341p.f1714f;
            C0341p c0341p2 = this.f1688f;
            float f3 = f2 + ((c0341p2.f1714f - f2) * m1920f);
            float f4 = c0341p.f1715g;
            float f5 = f4 + ((c0341p2.f1715g - f4) * m1920f);
            float f6 = c0341p.f1716h;
            float f7 = c0341p2.f1716h;
            float f8 = c0341p.f1717i;
            float f9 = c0341p2.f1717i;
            float f10 = f3 + 0.5f;
            int i3 = (int) f10;
            float f11 = f5 + 0.5f;
            int i4 = (int) f11;
            int i5 = (int) (f10 + ((f7 - f6) * m1920f) + f6);
            int i6 = (int) (f11 + ((f9 - f8) * m1920f) + f8);
            int i7 = i5 - i3;
            int i8 = i6 - i4;
            if (f7 != f6 || f9 != f8) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(i8, 1073741824));
            }
            view.layout(i3, i4, i5, i6);
        }
        HashMap<String, AbstractC0313g> hashMap4 = this.f1708z;
        if (hashMap4 != null) {
            for (AbstractC0313g abstractC0313g : hashMap4.values()) {
                if (abstractC0313g instanceof AbstractC0313g.C0319f) {
                    double[] dArr4 = this.f1698p;
                    ((AbstractC0313g.C0319f) abstractC0313g).mo2188j(view, m1920f, dArr4[0], dArr4[1]);
                } else {
                    abstractC0313g.mo2177f(view, m1920f);
                }
            }
        }
        return z;
    }

    /* renamed from: q */
    public void mo2213q(C0956e c0956e, C0397c c0397c) {
        C0341p c0341p = this.f1688f;
        c0341p.f1712d = 1.0f;
        c0341p.f1713e = 1.0f;
        m1923p(c0341p);
        this.f1688f.mo2233n(c0956e.mo5617V(), c0956e.mo5619W(), c0956e.mo5615U(), c0956e.mo5668y());
        this.f1688f.mo2220a(c0397c.mo2468s(this.f1684b));
        this.f1690h.mo2200i(c0956e, c0397c, this.f1684b);
    }

    /* renamed from: r */
    public void mo2214r(int i) {
        this.f1682B = i;
    }

    /* renamed from: s */
    public void mo2215s(View view) {
        C0341p c0341p = this.f1687e;
        c0341p.f1712d = 0.0f;
        c0341p.f1713e = 0.0f;
        c0341p.mo2233n(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f1689g.mo2199h(view);
    }

    /* renamed from: t */
    public void mo2216t(C0956e c0956e, C0397c c0397c) {
        C0341p c0341p = this.f1687e;
        c0341p.f1712d = 0.0f;
        c0341p.f1713e = 0.0f;
        m1923p(c0341p);
        this.f1687e.mo2233n(c0956e.mo5617V(), c0956e.mo5619W(), c0956e.mo5615U(), c0956e.mo5668y());
        C0397c.C0398a mo2468s = c0397c.mo2468s(this.f1684b);
        this.f1687e.mo2220a(mo2468s);
        this.f1693k = mo2468s.f2032c.f2105g;
        this.f1689g.mo2200i(c0956e, c0397c, this.f1684b);
    }

    public String toString() {
        return " start: x: " + this.f1687e.f1714f + " y: " + this.f1687e.f1715g + " end: x: " + this.f1688f.f1714f + " y: " + this.f1688f.f1715g;
    }

    /* renamed from: u */
    public void mo2218u(View view) {
        this.f1683a = view;
        this.f1684b = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.C0387b) {
            this.f1685c = ((ConstraintLayout.C0387b) layoutParams).mo2409a();
        }
    }

    /* renamed from: v */
    public void mo2219v(int i, int i2, float f, long j) {
        ArrayList arrayList;
        String[] strArr;
        AbstractC0363s m2068d;
        C0391a c0391a;
        AbstractC0346r m2038d;
        C0391a c0391a2;
        new HashSet();
        HashSet<String> hashSet = new HashSet<>();
        HashSet<String> hashSet2 = new HashSet<>();
        HashSet<String> hashSet3 = new HashSet<>();
        HashMap<String, Integer> hashMap = new HashMap<>();
        int i3 = this.f1682B;
        if (i3 != AbstractC0307c.f1526a) {
            this.f1687e.f1720l = i3;
        }
        this.f1689g.mo2197f(this.f1690h, hashSet2);
        ArrayList<AbstractC0307c> arrayList2 = this.f1705w;
        if (arrayList2 != null) {
            Iterator<AbstractC0307c> it = arrayList2.iterator();
            arrayList = null;
            while (it.hasNext()) {
                AbstractC0307c next = it.next();
                if (next instanceof C0331i) {
                    C0331i c0331i = (C0331i) next;
                    m1922n(new C0341p(i, i2, c0331i, this.f1687e, this.f1688f));
                    int i4 = c0331i.f1612g;
                    if (i4 != AbstractC0307c.f1526a) {
                        this.f1686d = i4;
                    }
                } else if (next instanceof C0311f) {
                    next.mo2165b(hashSet3);
                } else if (next instanceof C0334k) {
                    next.mo2165b(hashSet);
                } else if (next instanceof C0336l) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((C0336l) next);
                } else {
                    next.mo2168e(hashMap);
                    next.mo2165b(hashSet2);
                }
            }
        } else {
            arrayList = null;
        }
        char c = 0;
        if (arrayList != null) {
            this.f1681A = (C0336l[]) arrayList.toArray(new C0336l[0]);
        }
        char c2 = 1;
        if (!hashSet2.isEmpty()) {
            this.f1707y = new HashMap<>();
            Iterator<String> it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                String next2 = it2.next();
                if (next2.startsWith("CUSTOM,")) {
                    SparseArray sparseArray = new SparseArray();
                    String str = next2.split(",")[c2];
                    Iterator<AbstractC0307c> it3 = this.f1705w.iterator();
                    while (it3.hasNext()) {
                        AbstractC0307c next3 = it3.next();
                        HashMap<String, C0391a> hashMap2 = next3.f1531f;
                        if (hashMap2 != null && (c0391a2 = hashMap2.get(str)) != null) {
                            sparseArray.append(next3.f1527b, c0391a2);
                        }
                    }
                    m2038d = AbstractC0346r.m2037c(next2, sparseArray);
                } else {
                    m2038d = AbstractC0346r.m2038d(next2);
                }
                if (m2038d != null) {
                    m2038d.mo2286g(next2);
                    this.f1707y.put(next2, m2038d);
                }
                c2 = 1;
            }
            ArrayList<AbstractC0307c> arrayList3 = this.f1705w;
            if (arrayList3 != null) {
                Iterator<AbstractC0307c> it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    AbstractC0307c next4 = it4.next();
                    if (next4 instanceof C0308d) {
                        next4.mo2164a(this.f1707y);
                    }
                }
            }
            this.f1689g.mo2192a(this.f1707y, 0);
            this.f1690h.mo2192a(this.f1707y, 100);
            for (String str2 : this.f1707y.keySet()) {
                this.f1707y.get(str2).mo2287h(hashMap.containsKey(str2) ? hashMap.get(str2).intValue() : 0);
            }
        }
        if (!hashSet.isEmpty()) {
            if (this.f1706x == null) {
                this.f1706x = new HashMap<>();
            }
            Iterator<String> it5 = hashSet.iterator();
            while (it5.hasNext()) {
                String next5 = it5.next();
                if (!this.f1706x.containsKey(next5)) {
                    if (next5.startsWith("CUSTOM,")) {
                        SparseArray sparseArray2 = new SparseArray();
                        String str3 = next5.split(",")[1];
                        Iterator<AbstractC0307c> it6 = this.f1705w.iterator();
                        while (it6.hasNext()) {
                            AbstractC0307c next6 = it6.next();
                            HashMap<String, C0391a> hashMap3 = next6.f1531f;
                            if (hashMap3 != null && (c0391a = hashMap3.get(str3)) != null) {
                                sparseArray2.append(next6.f1527b, c0391a);
                            }
                        }
                        m2068d = AbstractC0363s.m2067c(next5, sparseArray2);
                    } else {
                        m2068d = AbstractC0363s.m2068d(next5, j);
                    }
                    if (m2068d != null) {
                        m2068d.mo2296h(next5);
                        this.f1706x.put(next5, m2068d);
                    }
                }
            }
            ArrayList<AbstractC0307c> arrayList4 = this.f1705w;
            if (arrayList4 != null) {
                Iterator<AbstractC0307c> it7 = arrayList4.iterator();
                while (it7.hasNext()) {
                    AbstractC0307c next7 = it7.next();
                    if (next7 instanceof C0334k) {
                        ((C0334k) next7).mo2190M(this.f1706x);
                    }
                }
            }
            for (String str4 : this.f1706x.keySet()) {
                this.f1706x.get(str4).mo2297i(hashMap.containsKey(str4) ? hashMap.get(str4).intValue() : 0);
            }
        }
        int i5 = 2;
        int size = this.f1703u.size() + 2;
        C0341p[] c0341pArr = new C0341p[size];
        c0341pArr[0] = this.f1687e;
        c0341pArr[size - 1] = this.f1688f;
        if (this.f1703u.size() > 0 && this.f1686d == -1) {
            this.f1686d = 0;
        }
        Iterator<C0341p> it8 = this.f1703u.iterator();
        int i6 = 1;
        while (it8.hasNext()) {
            c0341pArr[i6] = it8.next();
            i6++;
        }
        HashSet hashSet4 = new HashSet();
        for (String str5 : this.f1688f.f1721m.keySet()) {
            if (this.f1687e.f1721m.containsKey(str5)) {
                if (!hashSet2.contains("CUSTOM," + str5)) {
                    hashSet4.add(str5);
                }
            }
        }
        String[] strArr2 = (String[]) hashSet4.toArray(new String[0]);
        this.f1699q = strArr2;
        this.f1700r = new int[strArr2.length];
        int i7 = 0;
        while (true) {
            strArr = this.f1699q;
            if (i7 >= strArr.length) {
                break;
            }
            String str6 = strArr[i7];
            this.f1700r[i7] = 0;
            int i8 = 0;
            while (true) {
                if (i8 >= size) {
                    break;
                } else if (c0341pArr[i8].f1721m.containsKey(str6)) {
                    int[] iArr = this.f1700r;
                    iArr[i7] = iArr[i7] + c0341pArr[i8].f1721m.get(str6).mo2443f();
                    break;
                } else {
                    i8++;
                }
            }
            i7++;
        }
        boolean z = c0341pArr[0].f1720l != AbstractC0307c.f1526a;
        int length = 18 + strArr.length;
        boolean[] zArr = new boolean[length];
        for (int i9 = 1; i9 < size; i9++) {
            c0341pArr[i9].mo2223d(c0341pArr[i9 - 1], zArr, this.f1699q, z);
        }
        int i10 = 0;
        for (int i11 = 1; i11 < length; i11++) {
            if (zArr[i11]) {
                i10++;
            }
        }
        int[] iArr2 = new int[i10];
        this.f1696n = iArr2;
        this.f1697o = new double[iArr2.length];
        this.f1698p = new double[iArr2.length];
        int i12 = 0;
        for (int i13 = 1; i13 < length; i13++) {
            if (zArr[i13]) {
                this.f1696n[i12] = i13;
                i12++;
            }
        }
        double[][] dArr = (double[][]) Array.newInstance(double.class, size, this.f1696n.length);
        double[] dArr2 = new double[size];
        for (int i14 = 0; i14 < size; i14++) {
            c0341pArr[i14].mo2224e(dArr[i14], this.f1696n);
            dArr2[i14] = c0341pArr[i14].f1712d;
        }
        int i15 = 0;
        while (true) {
            int[] iArr3 = this.f1696n;
            if (i15 >= iArr3.length) {
                break;
            }
            if (iArr3[i15] < C0341p.f1709a.length) {
                String str7 = C0341p.f1709a[this.f1696n[i15]] + " [";
                for (int i16 = 0; i16 < size; i16++) {
                    str7 = str7 + dArr[i16][i15];
                }
            }
            i15++;
        }
        this.f1691i = new AbstractC0925b[this.f1699q.length + 1];
        int i17 = 0;
        while (true) {
            String[] strArr3 = this.f1699q;
            if (i17 >= strArr3.length) {
                break;
            }
            String str8 = strArr3[i17];
            int i18 = 0;
            double[] dArr3 = null;
            int i19 = 0;
            double[][] dArr4 = null;
            while (i18 < size) {
                if (c0341pArr[i18].mo2229j(str8)) {
                    if (dArr4 == null) {
                        dArr3 = new double[size];
                        int[] iArr4 = new int[i5];
                        iArr4[1] = c0341pArr[i18].mo2227h(str8);
                        iArr4[c] = size;
                        dArr4 = (double[][]) Array.newInstance(double.class, iArr4);
                    }
                    dArr3[i19] = c0341pArr[i18].f1712d;
                    c0341pArr[i18].mo2226g(str8, dArr4[i19], 0);
                    i19++;
                }
                i18++;
                i5 = 2;
                c = 0;
            }
            i17++;
            this.f1691i[i17] = AbstractC0925b.m5178a(this.f1686d, Arrays.copyOf(dArr3, i19), (double[][]) Arrays.copyOf(dArr4, i19));
            i5 = 2;
            c = 0;
        }
        this.f1691i[0] = AbstractC0925b.m5178a(this.f1686d, dArr2, dArr);
        if (c0341pArr[0].f1720l != AbstractC0307c.f1526a) {
            int[] iArr5 = new int[size];
            double[] dArr5 = new double[size];
            double[][] dArr6 = (double[][]) Array.newInstance(double.class, size, 2);
            for (int i20 = 0; i20 < size; i20++) {
                iArr5[i20] = c0341pArr[i20].f1720l;
                dArr5[i20] = c0341pArr[i20].f1712d;
                dArr6[i20][0] = c0341pArr[i20].f1714f;
                dArr6[i20][1] = c0341pArr[i20].f1715g;
            }
            this.f1692j = AbstractC0925b.m5179b(iArr5, dArr5, dArr6);
        }
        float f2 = Float.NaN;
        this.f1708z = new HashMap<>();
        if (this.f1705w != null) {
            Iterator<String> it9 = hashSet3.iterator();
            while (it9.hasNext()) {
                String next8 = it9.next();
                AbstractC0313g m1819c = AbstractC0313g.m1819c(next8);
                if (m1819c != null) {
                    if (m1819c.mo2180i() && Float.isNaN(f2)) {
                        f2 = m1921m();
                    }
                    m1819c.mo2178g(next8);
                    this.f1708z.put(next8, m1819c);
                }
            }
            Iterator<AbstractC0307c> it10 = this.f1705w.iterator();
            while (it10.hasNext()) {
                AbstractC0307c next9 = it10.next();
                if (next9 instanceof C0311f) {
                    ((C0311f) next9).mo2171O(this.f1708z);
                }
            }
            for (AbstractC0313g abstractC0313g : this.f1708z.values()) {
                abstractC0313g.mo2179h(f2);
            }
        }
    }
}
