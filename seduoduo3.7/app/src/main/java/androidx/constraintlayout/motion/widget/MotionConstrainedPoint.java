package androidx.constraintlayout.motion.widget;

import android.os.Build;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.utils.Easing;
import androidx.constraintlayout.motion.widget.SplineSet;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public class MotionConstrainedPoint implements Comparable<MotionConstrainedPoint> {

    /* renamed from: a */
    public static String[] f1790a = {"position", "x", "y", "width", "height", "pathRotate"};

    /* renamed from: d */
    public int f1796d;

    /* renamed from: q */
    public Easing f1809q;

    /* renamed from: s */
    public float f1811s;

    /* renamed from: t */
    public float f1812t;

    /* renamed from: u */
    public float f1813u;

    /* renamed from: v */
    public float f1814v;

    /* renamed from: w */
    public float f1815w;

    /* renamed from: b */
    public float f1794b = 1.0f;

    /* renamed from: c */
    public int f1795c = 0;

    /* renamed from: e */
    public boolean f1797e = false;

    /* renamed from: f */
    public float f1798f = 0.0f;

    /* renamed from: g */
    public float f1799g = 0.0f;

    /* renamed from: h */
    public float f1800h = 0.0f;

    /* renamed from: i */
    public float f1801i = 0.0f;

    /* renamed from: j */
    public float f1802j = 1.0f;

    /* renamed from: k */
    public float f1803k = 1.0f;

    /* renamed from: l */
    public float f1804l = Float.NaN;

    /* renamed from: m */
    public float f1805m = Float.NaN;

    /* renamed from: n */
    public float f1806n = 0.0f;

    /* renamed from: o */
    public float f1807o = 0.0f;

    /* renamed from: p */
    public float f1808p = 0.0f;

    /* renamed from: r */
    public int f1810r = 0;

    /* renamed from: x */
    public float f1816x = Float.NaN;

    /* renamed from: y */
    public float f1817y = Float.NaN;

    /* renamed from: z */
    public LinkedHashMap<String, ConstraintAttribute> f1818z = new LinkedHashMap<>();

    /* renamed from: A */
    public int f1791A = 0;

    /* renamed from: B */
    public double[] f1792B = new double[18];

    /* renamed from: C */
    public double[] f1793C = new double[18];

    /* renamed from: a */
    public final boolean m41210a(float f, float f2) {
        return (Float.isNaN(f) || Float.isNaN(f2)) ? Float.isNaN(f) != Float.isNaN(f2) : Math.abs(f - f2) > 1.0E-6f;
    }

    /* renamed from: b */
    public void m41202b(View view) {
        m41209a(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        m41208a(view);
    }

    /* renamed from: a */
    public void m41206a(MotionConstrainedPoint motionConstrainedPoint, HashSet<String> hashSet) {
        if (m41210a(this.f1794b, motionConstrainedPoint.f1794b)) {
            hashSet.add("alpha");
        }
        if (m41210a(this.f1798f, motionConstrainedPoint.f1798f)) {
            hashSet.add("elevation");
        }
        int i = this.f1796d;
        int i2 = motionConstrainedPoint.f1796d;
        if (i != i2 && this.f1795c == 0 && (i == 0 || i2 == 0)) {
            hashSet.add("alpha");
        }
        if (m41210a(this.f1799g, motionConstrainedPoint.f1799g)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f1816x) || !Float.isNaN(motionConstrainedPoint.f1816x)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f1817y) || !Float.isNaN(motionConstrainedPoint.f1817y)) {
            hashSet.add("progress");
        }
        if (m41210a(this.f1800h, motionConstrainedPoint.f1800h)) {
            hashSet.add("rotationX");
        }
        if (m41210a(this.f1801i, motionConstrainedPoint.f1801i)) {
            hashSet.add("rotationY");
        }
        if (m41210a(this.f1804l, motionConstrainedPoint.f1804l)) {
            hashSet.add("transformPivotX");
        }
        if (m41210a(this.f1805m, motionConstrainedPoint.f1805m)) {
            hashSet.add("transformPivotY");
        }
        if (m41210a(this.f1802j, motionConstrainedPoint.f1802j)) {
            hashSet.add("scaleX");
        }
        if (m41210a(this.f1803k, motionConstrainedPoint.f1803k)) {
            hashSet.add("scaleY");
        }
        if (m41210a(this.f1806n, motionConstrainedPoint.f1806n)) {
            hashSet.add("translationX");
        }
        if (m41210a(this.f1807o, motionConstrainedPoint.f1807o)) {
            hashSet.add("translationY");
        }
        if (m41210a(this.f1808p, motionConstrainedPoint.f1808p)) {
            hashSet.add("translationZ");
        }
    }

    /* renamed from: a */
    public void m41209a(float f, float f2, float f3, float f4) {
        this.f1812t = f;
        this.f1813u = f2;
        this.f1814v = f3;
        this.f1815w = f4;
    }

    /* renamed from: a */
    public int compareTo(MotionConstrainedPoint motionConstrainedPoint) {
        return Float.compare(this.f1811s, motionConstrainedPoint.f1811s);
    }

    /* renamed from: a */
    public void m41208a(View view) {
        this.f1796d = view.getVisibility();
        this.f1794b = view.getVisibility() != 0 ? 0.0f : view.getAlpha();
        this.f1797e = false;
        if (Build.VERSION.SDK_INT >= 21) {
            this.f1798f = view.getElevation();
        }
        this.f1799g = view.getRotation();
        this.f1800h = view.getRotationX();
        this.f1801i = view.getRotationY();
        this.f1802j = view.getScaleX();
        this.f1803k = view.getScaleY();
        this.f1804l = view.getPivotX();
        this.f1805m = view.getPivotY();
        this.f1806n = view.getTranslationX();
        this.f1807o = view.getTranslationY();
        if (Build.VERSION.SDK_INT >= 21) {
            this.f1808p = view.getTranslationZ();
        }
    }

    /* renamed from: a */
    public void m41204a(ConstraintSet.Constraint constraint) {
        ConstraintSet.PropertySet propertySet = constraint.f2781b;
        this.f1795c = propertySet.f2859c;
        int i = propertySet.f2858b;
        this.f1796d = i;
        this.f1794b = (i == 0 || this.f1795c != 0) ? constraint.f2781b.f2860d : 0.0f;
        ConstraintSet.Transform transform = constraint.f2784e;
        this.f1797e = transform.f2874m;
        this.f1798f = transform.f2875n;
        this.f1799g = transform.f2864c;
        this.f1800h = transform.f2865d;
        this.f1801i = transform.f2866e;
        this.f1802j = transform.f2867f;
        this.f1803k = transform.f2868g;
        this.f1804l = transform.f2869h;
        this.f1805m = transform.f2870i;
        this.f1806n = transform.f2871j;
        this.f1807o = transform.f2872k;
        this.f1808p = transform.f2873l;
        this.f1809q = Easing.m41394a(constraint.f2782c.f2852d);
        ConstraintSet.Motion motion = constraint.f2782c;
        this.f1816x = motion.f2856h;
        this.f1810r = motion.f2854f;
        this.f1817y = constraint.f2781b.f2861e;
        for (String str : constraint.f2785f.keySet()) {
            ConstraintAttribute constraintAttribute = constraint.f2785f.get(str);
            if (constraintAttribute.m40554a() != ConstraintAttribute.AttributeType.STRING_TYPE) {
                this.f1818z.put(str, constraintAttribute);
            }
        }
    }

    /* renamed from: a */
    public void m41203a(HashMap<String, SplineSet> hashMap, int i) {
        for (String str : hashMap.keySet()) {
            SplineSet splineSet = hashMap.get(str);
            char c = 65535;
            switch (str.hashCode()) {
                case -1249320806:
                    if (str.equals("rotationX")) {
                        c = 3;
                        break;
                    }
                    break;
                case -1249320805:
                    if (str.equals("rotationY")) {
                        c = 4;
                        break;
                    }
                    break;
                case -1225497657:
                    if (str.equals("translationX")) {
                        c = 11;
                        break;
                    }
                    break;
                case -1225497656:
                    if (str.equals("translationY")) {
                        c = '\f';
                        break;
                    }
                    break;
                case -1225497655:
                    if (str.equals("translationZ")) {
                        c = '\r';
                        break;
                    }
                    break;
                case -1001078227:
                    if (str.equals("progress")) {
                        c = '\b';
                        break;
                    }
                    break;
                case -908189618:
                    if (str.equals("scaleX")) {
                        c = '\t';
                        break;
                    }
                    break;
                case -908189617:
                    if (str.equals("scaleY")) {
                        c = '\n';
                        break;
                    }
                    break;
                case -760884510:
                    if (str.equals("transformPivotX")) {
                        c = 5;
                        break;
                    }
                    break;
                case -760884509:
                    if (str.equals("transformPivotY")) {
                        c = 6;
                        break;
                    }
                    break;
                case -40300674:
                    if (str.equals("rotation")) {
                        c = 2;
                        break;
                    }
                    break;
                case -4379043:
                    if (str.equals("elevation")) {
                        c = 1;
                        break;
                    }
                    break;
                case 37232917:
                    if (str.equals("transitionPathRotate")) {
                        c = 7;
                        break;
                    }
                    break;
                case 92909918:
                    if (str.equals("alpha")) {
                        c = 0;
                        break;
                    }
                    break;
            }
            float f = 1.0f;
            float f2 = 0.0f;
            switch (c) {
                case 0:
                    if (!Float.isNaN(this.f1794b)) {
                        f = this.f1794b;
                    }
                    splineSet.mo40989a(i, f);
                    break;
                case 1:
                    if (!Float.isNaN(this.f1798f)) {
                        f2 = this.f1798f;
                    }
                    splineSet.mo40989a(i, f2);
                    break;
                case 2:
                    if (!Float.isNaN(this.f1799g)) {
                        f2 = this.f1799g;
                    }
                    splineSet.mo40989a(i, f2);
                    break;
                case 3:
                    if (!Float.isNaN(this.f1800h)) {
                        f2 = this.f1800h;
                    }
                    splineSet.mo40989a(i, f2);
                    break;
                case 4:
                    if (!Float.isNaN(this.f1801i)) {
                        f2 = this.f1801i;
                    }
                    splineSet.mo40989a(i, f2);
                    break;
                case 5:
                    if (!Float.isNaN(this.f1804l)) {
                        f2 = this.f1804l;
                    }
                    splineSet.mo40989a(i, f2);
                    break;
                case 6:
                    if (!Float.isNaN(this.f1805m)) {
                        f2 = this.f1805m;
                    }
                    splineSet.mo40989a(i, f2);
                    break;
                case 7:
                    if (!Float.isNaN(this.f1816x)) {
                        f2 = this.f1816x;
                    }
                    splineSet.mo40989a(i, f2);
                    break;
                case '\b':
                    if (!Float.isNaN(this.f1817y)) {
                        f2 = this.f1817y;
                    }
                    splineSet.mo40989a(i, f2);
                    break;
                case '\t':
                    if (!Float.isNaN(this.f1802j)) {
                        f = this.f1802j;
                    }
                    splineSet.mo40989a(i, f);
                    break;
                case '\n':
                    if (!Float.isNaN(this.f1803k)) {
                        f = this.f1803k;
                    }
                    splineSet.mo40989a(i, f);
                    break;
                case 11:
                    if (!Float.isNaN(this.f1806n)) {
                        f2 = this.f1806n;
                    }
                    splineSet.mo40989a(i, f2);
                    break;
                case '\f':
                    if (!Float.isNaN(this.f1807o)) {
                        f2 = this.f1807o;
                    }
                    splineSet.mo40989a(i, f2);
                    break;
                case '\r':
                    if (!Float.isNaN(this.f1808p)) {
                        f2 = this.f1808p;
                    }
                    splineSet.mo40989a(i, f2);
                    break;
                default:
                    if (str.startsWith("CUSTOM")) {
                        String str2 = str.split(",")[1];
                        if (this.f1818z.containsKey(str2)) {
                            ConstraintAttribute constraintAttribute = this.f1818z.get(str2);
                            if (splineSet instanceof SplineSet.CustomSet) {
                                ((SplineSet.CustomSet) splineSet).m40988a(i, constraintAttribute);
                                break;
                            } else {
                                Log.e("MotionPaths", str + " splineSet not a CustomSet frame = " + i + ", value" + constraintAttribute.m40546b() + splineSet);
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

    /* renamed from: a */
    public void m41205a(ConstraintWidget constraintWidget, ConstraintSet constraintSet, int i) {
        m41209a(constraintWidget.m40820B(), constraintWidget.m40819C(), constraintWidget.m40821A(), constraintWidget.m40768k());
        m41204a(constraintSet.m40475d(i));
    }
}
