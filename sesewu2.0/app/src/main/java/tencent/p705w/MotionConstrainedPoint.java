package tencent.p705w;

import android.util.Log;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Objects;
import tencent.p020a0.ConstraintAttribute;
import tencent.p020a0.ConstraintSet;
import tencent.p674v.Easing;
import tencent.p705w.SplineSet;
import tencent.p767y.ConstraintWidget;

/* renamed from: tencent.w.l */
/* loaded from: classes.dex */
public class MotionConstrainedPoint implements Comparable<MotionConstrainedPoint> {

    /* renamed from: c */
    public int f22950c;

    /* renamed from: a */
    public float f22948a = 1.0f;

    /* renamed from: b */
    public int f22949b = 0;

    /* renamed from: d */
    public float f22951d = 0.0f;

    /* renamed from: e */
    public float f22952e = 0.0f;

    /* renamed from: f */
    public float f22953f = 0.0f;

    /* renamed from: g */
    public float f22954g = 0.0f;

    /* renamed from: h */
    public float f22955h = 1.0f;

    /* renamed from: i */
    public float f22956i = 1.0f;

    /* renamed from: j */
    public float f22957j = Float.NaN;

    /* renamed from: k */
    public float f22958k = Float.NaN;

    /* renamed from: l */
    public float f22959l = 0.0f;

    /* renamed from: m */
    public float f22960m = 0.0f;

    /* renamed from: n */
    public float f22961n = 0.0f;

    /* renamed from: o */
    public float f22962o = Float.NaN;

    /* renamed from: p */
    public float f22963p = Float.NaN;

    /* renamed from: q */
    public LinkedHashMap<String, ConstraintAttribute> f22964q = new LinkedHashMap<>();

    /* renamed from: a */
    public void m2021a(HashMap<String, SplineSet> hashMap, int i) {
        for (String str : hashMap.keySet()) {
            SplineSet qVar = hashMap.get(str);
            str.hashCode();
            char c = 65535;
            switch (str.hashCode()) {
                case -1249320806:
                    if (str.equals("rotationX")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1249320805:
                    if (str.equals("rotationY")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1225497657:
                    if (str.equals("translationX")) {
                        c = 2;
                        break;
                    }
                    break;
                case -1225497656:
                    if (str.equals("translationY")) {
                        c = 3;
                        break;
                    }
                    break;
                case -1225497655:
                    if (str.equals("translationZ")) {
                        c = 4;
                        break;
                    }
                    break;
                case -1001078227:
                    if (str.equals("progress")) {
                        c = 5;
                        break;
                    }
                    break;
                case -908189618:
                    if (str.equals("scaleX")) {
                        c = 6;
                        break;
                    }
                    break;
                case -908189617:
                    if (str.equals("scaleY")) {
                        c = 7;
                        break;
                    }
                    break;
                case -760884510:
                    if (str.equals("transformPivotX")) {
                        c = '\b';
                        break;
                    }
                    break;
                case -760884509:
                    if (str.equals("transformPivotY")) {
                        c = '\t';
                        break;
                    }
                    break;
                case -40300674:
                    if (str.equals("rotation")) {
                        c = '\n';
                        break;
                    }
                    break;
                case -4379043:
                    if (str.equals("elevation")) {
                        c = 11;
                        break;
                    }
                    break;
                case 37232917:
                    if (str.equals("transitionPathRotate")) {
                        c = '\f';
                        break;
                    }
                    break;
                case 92909918:
                    if (str.equals("alpha")) {
                        c = '\r';
                        break;
                    }
                    break;
            }
            float f = 1.0f;
            float f2 = 0.0f;
            switch (c) {
                case 0:
                    if (!Float.isNaN(this.f22953f)) {
                        f2 = this.f22953f;
                    }
                    qVar.mo1990b(i, f2);
                    break;
                case 1:
                    if (!Float.isNaN(this.f22954g)) {
                        f2 = this.f22954g;
                    }
                    qVar.mo1990b(i, f2);
                    break;
                case 2:
                    if (!Float.isNaN(this.f22959l)) {
                        f2 = this.f22959l;
                    }
                    qVar.mo1990b(i, f2);
                    break;
                case 3:
                    if (!Float.isNaN(this.f22960m)) {
                        f2 = this.f22960m;
                    }
                    qVar.mo1990b(i, f2);
                    break;
                case 4:
                    if (!Float.isNaN(this.f22961n)) {
                        f2 = this.f22961n;
                    }
                    qVar.mo1990b(i, f2);
                    break;
                case 5:
                    if (!Float.isNaN(this.f22963p)) {
                        f2 = this.f22963p;
                    }
                    qVar.mo1990b(i, f2);
                    break;
                case 6:
                    if (!Float.isNaN(this.f22955h)) {
                        f = this.f22955h;
                    }
                    qVar.mo1990b(i, f);
                    break;
                case 7:
                    if (!Float.isNaN(this.f22956i)) {
                        f = this.f22956i;
                    }
                    qVar.mo1990b(i, f);
                    break;
                case '\b':
                    if (!Float.isNaN(this.f22957j)) {
                        f2 = this.f22957j;
                    }
                    qVar.mo1990b(i, f2);
                    break;
                case '\t':
                    if (!Float.isNaN(this.f22958k)) {
                        f2 = this.f22958k;
                    }
                    qVar.mo1990b(i, f2);
                    break;
                case '\n':
                    if (!Float.isNaN(this.f22952e)) {
                        f2 = this.f22952e;
                    }
                    qVar.mo1990b(i, f2);
                    break;
                case 11:
                    if (!Float.isNaN(this.f22951d)) {
                        f2 = this.f22951d;
                    }
                    qVar.mo1990b(i, f2);
                    break;
                case '\f':
                    if (!Float.isNaN(this.f22962o)) {
                        f2 = this.f22962o;
                    }
                    qVar.mo1990b(i, f2);
                    break;
                case '\r':
                    if (!Float.isNaN(this.f22948a)) {
                        f = this.f22948a;
                    }
                    qVar.mo1990b(i, f);
                    break;
                default:
                    if (str.startsWith("CUSTOM")) {
                        String str2 = str.split(",")[1];
                        if (this.f22964q.containsKey(str2)) {
                            ConstraintAttribute aVar = this.f22964q.get(str2);
                            if (qVar instanceof SplineSet.C6005b) {
                                ((SplineSet.C6005b) qVar).f23051f.append(i, aVar);
                                break;
                            } else {
                                Log.e("MotionPaths", str + " splineSet not a CustomSet frame = " + i + ", value" + aVar.m9958b() + qVar);
                                break;
                            }
                        } else {
                            Log.e("MotionPaths", "UNKNOWN customName " + str2);
                            break;
                        }
                    } else {
                        Log.e("MotionPaths", "UNKNOWN spline " + str);
                        break;
                    }
            }
        }
    }

    /* renamed from: b */
    public final boolean m2020b(float f, float f2) {
        return (Float.isNaN(f) || Float.isNaN(f2)) ? Float.isNaN(f) != Float.isNaN(f2) : Math.abs(f - f2) > 1.0E-6f;
    }

    @Override // java.lang.Comparable
    public int compareTo(MotionConstrainedPoint lVar) {
        Objects.requireNonNull(lVar);
        return Float.compare(0.0f, 0.0f);
    }

    /* renamed from: f */
    public void m2019f(ConstraintWidget dVar, ConstraintSet cVar, int i) {
        dVar.m1152u();
        dVar.m1151v();
        ConstraintSet.C0814a g = cVar.m9942g(i);
        ConstraintSet.C0817d dVar2 = g.f5160b;
        int i2 = dVar2.f5238c;
        this.f22949b = i2;
        int i3 = dVar2.f5237b;
        this.f22950c = i3;
        this.f22948a = (i3 == 0 || i2 != 0) ? dVar2.f5239d : 0.0f;
        ConstraintSet.C0818e eVar = g.f5163e;
        boolean z = eVar.f5253l;
        this.f22951d = eVar.f5254m;
        this.f22952e = eVar.f5243b;
        this.f22953f = eVar.f5244c;
        this.f22954g = eVar.f5245d;
        this.f22955h = eVar.f5246e;
        this.f22956i = eVar.f5247f;
        this.f22957j = eVar.f5248g;
        this.f22958k = eVar.f5249h;
        this.f22959l = eVar.f5250i;
        this.f22960m = eVar.f5251j;
        this.f22961n = eVar.f5252k;
        Easing.m2976c(g.f5161c.f5231c);
        this.f22962o = g.f5161c.f5235g;
        this.f22963p = g.f5160b.f5240e;
        for (String str : g.f5164f.keySet()) {
            ConstraintAttribute aVar = g.f5164f.get(str);
            if (aVar.f5125b != ConstraintAttribute.EnumC0811a.STRING_TYPE) {
                this.f22964q.put(str, aVar);
            }
        }
    }
}
