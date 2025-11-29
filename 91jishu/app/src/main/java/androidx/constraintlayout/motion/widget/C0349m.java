package androidx.constraintlayout.motion.widget;

import android.os.Build;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.widget.AbstractC0357r;
import androidx.constraintlayout.widget.C0402a;
import androidx.constraintlayout.widget.C0408c;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import p006b.p021e.p022a.p023a.C0945c;
import p006b.p021e.p024b.p025k.C0974e;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.constraintlayout.motion.widget.m */
/* loaded from: classes.dex */
public class C0349m implements Comparable<C0349m> {

    /* renamed from: a */
    static String[] f1652a = {"position", "x", "y", "width", "height", "pathRotate"};

    /* renamed from: d */
    int f1658d;

    /* renamed from: q */
    private C0945c f1671q;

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
    LinkedHashMap<String, C0402a> f1680z = new LinkedHashMap<>();

    /* renamed from: A */
    int f1653A = 0;

    /* renamed from: B */
    double[] f1654B = new double[18];

    /* renamed from: C */
    double[] f1655C = new double[18];

    /* renamed from: e */
    private boolean m25127e(float f, float f2) {
        return (Float.isNaN(f) || Float.isNaN(f2)) ? Float.isNaN(f) != Float.isNaN(f2) : Math.abs(f - f2) > 1.0E-6f;
    }

    /* renamed from: a */
    public void m25131a(HashMap<String, AbstractC0357r> hashMap, int i) {
        String str;
        for (String str2 : hashMap.keySet()) {
            AbstractC0357r abstractC0357r = hashMap.get(str2);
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
                    abstractC0357r.mo25001e(i, f2);
                    break;
                case 1:
                    if (!Float.isNaN(this.f1663i)) {
                        f2 = this.f1663i;
                    }
                    abstractC0357r.mo25001e(i, f2);
                    break;
                case 2:
                    if (!Float.isNaN(this.f1668n)) {
                        f2 = this.f1668n;
                    }
                    abstractC0357r.mo25001e(i, f2);
                    break;
                case 3:
                    if (!Float.isNaN(this.f1669o)) {
                        f2 = this.f1669o;
                    }
                    abstractC0357r.mo25001e(i, f2);
                    break;
                case 4:
                    if (!Float.isNaN(this.f1670p)) {
                        f2 = this.f1670p;
                    }
                    abstractC0357r.mo25001e(i, f2);
                    break;
                case 5:
                    if (!Float.isNaN(this.f1679y)) {
                        f2 = this.f1679y;
                    }
                    abstractC0357r.mo25001e(i, f2);
                    break;
                case 6:
                    if (!Float.isNaN(this.f1664j)) {
                        f = this.f1664j;
                    }
                    abstractC0357r.mo25001e(i, f);
                    break;
                case 7:
                    if (!Float.isNaN(this.f1665k)) {
                        f = this.f1665k;
                    }
                    abstractC0357r.mo25001e(i, f);
                    break;
                case '\b':
                    if (!Float.isNaN(this.f1666l)) {
                        f2 = this.f1666l;
                    }
                    abstractC0357r.mo25001e(i, f2);
                    break;
                case '\t':
                    if (!Float.isNaN(this.f1667m)) {
                        f2 = this.f1667m;
                    }
                    abstractC0357r.mo25001e(i, f2);
                    break;
                case '\n':
                    if (!Float.isNaN(this.f1661g)) {
                        f2 = this.f1661g;
                    }
                    abstractC0357r.mo25001e(i, f2);
                    break;
                case 11:
                    if (!Float.isNaN(this.f1660f)) {
                        f2 = this.f1660f;
                    }
                    abstractC0357r.mo25001e(i, f2);
                    break;
                case '\f':
                    if (!Float.isNaN(this.f1678x)) {
                        f2 = this.f1678x;
                    }
                    abstractC0357r.mo25001e(i, f2);
                    break;
                case '\r':
                    if (!Float.isNaN(this.f1656b)) {
                        f = this.f1656b;
                    }
                    abstractC0357r.mo25001e(i, f);
                    break;
                default:
                    if (str2.startsWith("CUSTOM")) {
                        String str3 = str2.split(",")[1];
                        if (this.f1680z.containsKey(str3)) {
                            C0402a c0402a = this.f1680z.get(str3);
                            if (abstractC0357r instanceof AbstractC0357r.C0359b) {
                                ((AbstractC0357r.C0359b) abstractC0357r).m24999i(i, c0402a);
                                break;
                            } else {
                                str = str2 + " splineSet not a CustomSet frame = " + i + ", value" + c0402a.m24895d() + abstractC0357r;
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
    public void m25130b(View view) {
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
    public void m25129c(C0408c.C0409a c0409a) {
        C0408c.C0412d c0412d = c0409a.f2031b;
        int i = c0412d.f2109c;
        this.f1657c = i;
        int i2 = c0412d.f2108b;
        this.f1658d = i2;
        this.f1656b = (i2 == 0 || i != 0) ? c0412d.f2110d : 0.0f;
        C0408c.C0413e c0413e = c0409a.f2034e;
        this.f1659e = c0413e.f2124m;
        this.f1660f = c0413e.f2125n;
        this.f1661g = c0413e.f2114c;
        this.f1662h = c0413e.f2115d;
        this.f1663i = c0413e.f2116e;
        this.f1664j = c0413e.f2117f;
        this.f1665k = c0413e.f2118g;
        this.f1666l = c0413e.f2119h;
        this.f1667m = c0413e.f2120i;
        this.f1668n = c0413e.f2121j;
        this.f1669o = c0413e.f2122k;
        this.f1670p = c0413e.f2123l;
        this.f1671q = C0945c.m22500c(c0409a.f2032c.f2102d);
        C0408c.C0411c c0411c = c0409a.f2032c;
        this.f1678x = c0411c.f2106h;
        this.f1672r = c0411c.f2104f;
        this.f1679y = c0409a.f2031b.f2111e;
        for (String str : c0409a.f2035f.keySet()) {
            C0402a c0402a = c0409a.f2035f.get(str);
            if (c0402a.m24896c() != C0402a.EnumC0404b.STRING_TYPE) {
                this.f1680z.put(str, c0402a);
            }
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: d */
    public int compareTo(C0349m c0349m) {
        return Float.compare(this.f1673s, c0349m.f1673s);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m25126f(C0349m c0349m, HashSet<String> hashSet) {
        if (m25127e(this.f1656b, c0349m.f1656b)) {
            hashSet.add("alpha");
        }
        if (m25127e(this.f1660f, c0349m.f1660f)) {
            hashSet.add("elevation");
        }
        int i = this.f1658d;
        int i2 = c0349m.f1658d;
        if (i != i2 && this.f1657c == 0 && (i == 0 || i2 == 0)) {
            hashSet.add("alpha");
        }
        if (m25127e(this.f1661g, c0349m.f1661g)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f1678x) || !Float.isNaN(c0349m.f1678x)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f1679y) || !Float.isNaN(c0349m.f1679y)) {
            hashSet.add("progress");
        }
        if (m25127e(this.f1662h, c0349m.f1662h)) {
            hashSet.add("rotationX");
        }
        if (m25127e(this.f1663i, c0349m.f1663i)) {
            hashSet.add("rotationY");
        }
        if (m25127e(this.f1666l, c0349m.f1666l)) {
            hashSet.add("transformPivotX");
        }
        if (m25127e(this.f1667m, c0349m.f1667m)) {
            hashSet.add("transformPivotY");
        }
        if (m25127e(this.f1664j, c0349m.f1664j)) {
            hashSet.add("scaleX");
        }
        if (m25127e(this.f1665k, c0349m.f1665k)) {
            hashSet.add("scaleY");
        }
        if (m25127e(this.f1668n, c0349m.f1668n)) {
            hashSet.add("translationX");
        }
        if (m25127e(this.f1669o, c0349m.f1669o)) {
            hashSet.add("translationY");
        }
        if (m25127e(this.f1670p, c0349m.f1670p)) {
            hashSet.add("translationZ");
        }
    }

    /* renamed from: g */
    void m25125g(float f, float f2, float f3, float f4) {
        this.f1674t = f;
        this.f1675u = f2;
        this.f1676v = f3;
        this.f1677w = f4;
    }

    /* renamed from: h */
    public void m25124h(View view) {
        m25125g(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        m25130b(view);
    }

    /* renamed from: i */
    public void m25123i(C0974e c0974e, C0408c c0408c, int i) {
        m25125g(c0974e.m22293V(), c0974e.m22291W(), c0974e.m22295U(), c0974e.m22244y());
        m25129c(c0408c.m24859s(i));
    }
}
