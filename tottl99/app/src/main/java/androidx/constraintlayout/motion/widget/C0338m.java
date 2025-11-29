package androidx.constraintlayout.motion.widget;

import android.os.Build;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.widget.AbstractC0346r;
import androidx.constraintlayout.widget.C0391a;
import androidx.constraintlayout.widget.C0397c;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import p006b.p021e.p022a.p023a.C0927c;
import p006b.p021e.p024b.p025k.C0956e;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.constraintlayout.motion.widget.m */
/* loaded from: classes.dex */
public class C0338m implements Comparable<C0338m> {

    /* renamed from: a */
    static String[] f1652a = {"position", "x", "y", "width", "height", "pathRotate"};

    /* renamed from: d */
    int f1658d;

    /* renamed from: q */
    private C0927c f1671q;

    /* renamed from: s */
    private float f1673s;

    /* renamed from: t */
    private float f1674t;

    /* renamed from: u */
    private float f1675u;

    /* renamed from: v */
    private float f1676v;

    /* renamed from: w */
    private float f1677w;

    /* renamed from: b */
    private float f1656b = 1.0f;

    /* renamed from: c */
    int f1657c = 0;

    /* renamed from: e */
    private boolean f1659e = false;

    /* renamed from: f */
    private float f1660f = 0.0f;

    /* renamed from: g */
    private float f1661g = 0.0f;

    /* renamed from: h */
    private float f1662h = 0.0f;

    /* renamed from: i */
    public float f1663i = 0.0f;

    /* renamed from: j */
    private float f1664j = 1.0f;

    /* renamed from: k */
    private float f1665k = 1.0f;

    /* renamed from: l */
    private float f1666l = Float.NaN;

    /* renamed from: m */
    private float f1667m = Float.NaN;

    /* renamed from: n */
    private float f1668n = 0.0f;

    /* renamed from: o */
    private float f1669o = 0.0f;

    /* renamed from: p */
    private float f1670p = 0.0f;

    /* renamed from: r */
    private int f1672r = 0;

    /* renamed from: x */
    private float f1678x = Float.NaN;

    /* renamed from: y */
    private float f1679y = Float.NaN;

    /* renamed from: z */
    LinkedHashMap<String, C0391a> f1680z = new LinkedHashMap<>();

    /* renamed from: A */
    int f1653A = 0;

    /* renamed from: B */
    double[] f1654B = new double[18];

    /* renamed from: C */
    double[] f1655C = new double[18];

    /* renamed from: e */
    private boolean m1911e(float f, float f2) {
        return (Float.isNaN(f) || Float.isNaN(f2)) ? Float.isNaN(f) != Float.isNaN(f2) : Math.abs(f - f2) > 1.0E-6f;
    }

    /* renamed from: a */
    public void mo2192a(HashMap<String, AbstractC0346r> hashMap, int i) {
        String str;
        for (String str2 : hashMap.keySet()) {
            AbstractC0346r abstractC0346r = hashMap.get(str2);
            str2.hashCode();
            char c = 65535;
            switch (str2.hashCode()) {
                case -1249320806:
                    if (str2.equals("rotationX")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1249320805:
                    if (str2.equals("rotationY")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1225497657:
                    if (str2.equals("translationX")) {
                        c = 2;
                        break;
                    }
                    break;
                case -1225497656:
                    if (str2.equals("translationY")) {
                        c = 3;
                        break;
                    }
                    break;
                case -1225497655:
                    if (str2.equals("translationZ")) {
                        c = 4;
                        break;
                    }
                    break;
                case -1001078227:
                    if (str2.equals("progress")) {
                        c = 5;
                        break;
                    }
                    break;
                case -908189618:
                    if (str2.equals("scaleX")) {
                        c = 6;
                        break;
                    }
                    break;
                case -908189617:
                    if (str2.equals("scaleY")) {
                        c = 7;
                        break;
                    }
                    break;
                case -760884510:
                    if (str2.equals("transformPivotX")) {
                        c = '\b';
                        break;
                    }
                    break;
                case -760884509:
                    if (str2.equals("transformPivotY")) {
                        c = '\t';
                        break;
                    }
                    break;
                case -40300674:
                    if (str2.equals("rotation")) {
                        c = '\n';
                        break;
                    }
                    break;
                case -4379043:
                    if (str2.equals("elevation")) {
                        c = 11;
                        break;
                    }
                    break;
                case 37232917:
                    if (str2.equals("transitionPathRotate")) {
                        c = '\f';
                        break;
                    }
                    break;
                case 92909918:
                    if (str2.equals("alpha")) {
                        c = '\r';
                        break;
                    }
                    break;
            }
            float f = 1.0f;
            float f2 = 0.0f;
            switch (c) {
                case 0:
                    if (!Float.isNaN(this.f1662h)) {
                        f2 = this.f1662h;
                    }
                    abstractC0346r.mo2284e(i, f2);
                    break;
                case 1:
                    if (!Float.isNaN(this.f1663i)) {
                        f2 = this.f1663i;
                    }
                    abstractC0346r.mo2284e(i, f2);
                    break;
                case 2:
                    if (!Float.isNaN(this.f1668n)) {
                        f2 = this.f1668n;
                    }
                    abstractC0346r.mo2284e(i, f2);
                    break;
                case 3:
                    if (!Float.isNaN(this.f1669o)) {
                        f2 = this.f1669o;
                    }
                    abstractC0346r.mo2284e(i, f2);
                    break;
                case 4:
                    if (!Float.isNaN(this.f1670p)) {
                        f2 = this.f1670p;
                    }
                    abstractC0346r.mo2284e(i, f2);
                    break;
                case 5:
                    if (!Float.isNaN(this.f1679y)) {
                        f2 = this.f1679y;
                    }
                    abstractC0346r.mo2284e(i, f2);
                    break;
                case 6:
                    if (!Float.isNaN(this.f1664j)) {
                        f = this.f1664j;
                    }
                    abstractC0346r.mo2284e(i, f);
                    break;
                case 7:
                    if (!Float.isNaN(this.f1665k)) {
                        f = this.f1665k;
                    }
                    abstractC0346r.mo2284e(i, f);
                    break;
                case '\b':
                    if (!Float.isNaN(this.f1666l)) {
                        f2 = this.f1666l;
                    }
                    abstractC0346r.mo2284e(i, f2);
                    break;
                case '\t':
                    if (!Float.isNaN(this.f1667m)) {
                        f2 = this.f1667m;
                    }
                    abstractC0346r.mo2284e(i, f2);
                    break;
                case '\n':
                    if (!Float.isNaN(this.f1661g)) {
                        f2 = this.f1661g;
                    }
                    abstractC0346r.mo2284e(i, f2);
                    break;
                case 11:
                    if (!Float.isNaN(this.f1660f)) {
                        f2 = this.f1660f;
                    }
                    abstractC0346r.mo2284e(i, f2);
                    break;
                case '\f':
                    if (!Float.isNaN(this.f1678x)) {
                        f2 = this.f1678x;
                    }
                    abstractC0346r.mo2284e(i, f2);
                    break;
                case '\r':
                    if (!Float.isNaN(this.f1656b)) {
                        f = this.f1656b;
                    }
                    abstractC0346r.mo2284e(i, f);
                    break;
                default:
                    if (str2.startsWith("CUSTOM")) {
                        String str3 = str2.split(",")[1];
                        if (this.f1680z.containsKey(str3)) {
                            C0391a c0391a = this.f1680z.get(str3);
                            if (abstractC0346r instanceof AbstractC0346r.C0348b) {
                                ((AbstractC0346r.C0348b) abstractC0346r).mo2289i(i, c0391a);
                                break;
                            } else {
                                str = str2 + " splineSet not a CustomSet frame = " + i + ", value" + c0391a.mo2441d() + abstractC0346r;
                            }
                        } else {
                            str = "UNKNOWN customName " + str3;
                        }
                    } else {
                        str = "UNKNOWN spline " + str2;
                    }
                    Log.e("MotionPaths", str);
                    break;
            }
        }
    }

    /* renamed from: b */
    public void mo2193b(View view) {
        this.f1658d = view.getVisibility();
        this.f1656b = view.getVisibility() != 0 ? 0.0f : view.getAlpha();
        this.f1659e = false;
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            this.f1660f = view.getElevation();
        }
        this.f1661g = view.getRotation();
        this.f1662h = view.getRotationX();
        this.f1663i = view.getRotationY();
        this.f1664j = view.getScaleX();
        this.f1665k = view.getScaleY();
        this.f1666l = view.getPivotX();
        this.f1667m = view.getPivotY();
        this.f1668n = view.getTranslationX();
        this.f1669o = view.getTranslationY();
        if (i >= 21) {
            this.f1670p = view.getTranslationZ();
        }
    }

    /* renamed from: c */
    public void mo2194c(C0397c.C0398a c0398a) {
        C0397c.C0401d c0401d = c0398a.f2031b;
        int i = c0401d.f2109c;
        this.f1657c = i;
        int i2 = c0401d.f2108b;
        this.f1658d = i2;
        this.f1656b = (i2 == 0 || i != 0) ? c0401d.f2110d : 0.0f;
        C0397c.C0402e c0402e = c0398a.f2034e;
        this.f1659e = c0402e.f2124m;
        this.f1660f = c0402e.f2125n;
        this.f1661g = c0402e.f2114c;
        this.f1662h = c0402e.f2115d;
        this.f1663i = c0402e.f2116e;
        this.f1664j = c0402e.f2117f;
        this.f1665k = c0402e.f2118g;
        this.f1666l = c0402e.f2119h;
        this.f1667m = c0402e.f2120i;
        this.f1668n = c0402e.f2121j;
        this.f1669o = c0402e.f2122k;
        this.f1670p = c0402e.f2123l;
        this.f1671q = C0927c.m5192c(c0398a.f2032c.f2102d);
        C0397c.C0400c c0400c = c0398a.f2032c;
        this.f1678x = c0400c.f2106h;
        this.f1672r = c0400c.f2104f;
        this.f1679y = c0398a.f2031b.f2111e;
        for (String str : c0398a.f2035f.keySet()) {
            C0391a c0391a = c0398a.f2035f.get(str);
            if (c0391a.mo2440c() != C0391a.EnumC0393b.STRING_TYPE) {
                this.f1680z.put(str, c0391a);
            }
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: d */
    public int compareTo(C0338m c0338m) {
        return Float.compare(this.f1673s, c0338m.f1673s);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void mo2197f(C0338m c0338m, HashSet<String> hashSet) {
        if (m1911e(this.f1656b, c0338m.f1656b)) {
            hashSet.add("alpha");
        }
        if (m1911e(this.f1660f, c0338m.f1660f)) {
            hashSet.add("elevation");
        }
        int i = this.f1658d;
        int i2 = c0338m.f1658d;
        if (i != i2 && this.f1657c == 0 && (i == 0 || i2 == 0)) {
            hashSet.add("alpha");
        }
        if (m1911e(this.f1661g, c0338m.f1661g)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f1678x) || !Float.isNaN(c0338m.f1678x)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f1679y) || !Float.isNaN(c0338m.f1679y)) {
            hashSet.add("progress");
        }
        if (m1911e(this.f1662h, c0338m.f1662h)) {
            hashSet.add("rotationX");
        }
        if (m1911e(this.f1663i, c0338m.f1663i)) {
            hashSet.add("rotationY");
        }
        if (m1911e(this.f1666l, c0338m.f1666l)) {
            hashSet.add("transformPivotX");
        }
        if (m1911e(this.f1667m, c0338m.f1667m)) {
            hashSet.add("transformPivotY");
        }
        if (m1911e(this.f1664j, c0338m.f1664j)) {
            hashSet.add("scaleX");
        }
        if (m1911e(this.f1665k, c0338m.f1665k)) {
            hashSet.add("scaleY");
        }
        if (m1911e(this.f1668n, c0338m.f1668n)) {
            hashSet.add("translationX");
        }
        if (m1911e(this.f1669o, c0338m.f1669o)) {
            hashSet.add("translationY");
        }
        if (m1911e(this.f1670p, c0338m.f1670p)) {
            hashSet.add("translationZ");
        }
    }

    /* renamed from: g */
    void mo2198g(float f, float f2, float f3, float f4) {
        this.f1674t = f;
        this.f1675u = f2;
        this.f1676v = f3;
        this.f1677w = f4;
    }

    /* renamed from: h */
    public void mo2199h(View view) {
        mo2198g(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        mo2193b(view);
    }

    /* renamed from: i */
    public void mo2200i(C0956e c0956e, C0397c c0397c, int i) {
        mo2198g(c0956e.mo5617V(), c0956e.mo5619W(), c0956e.mo5615U(), c0956e.mo5668y());
        mo2194c(c0397c.mo2468s(i));
    }
}
